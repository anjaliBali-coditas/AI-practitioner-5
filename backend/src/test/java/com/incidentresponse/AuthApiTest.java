package com.incidentresponse;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

/** Sign-in, roles and the people/systems lists (requirements FR-1 to FR-5, E31, E32). */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles({"dev", "demo"})
class AuthApiTest {

    @Autowired
    MockMvc mvc;

    private String login(String username, String password) throws Exception {
        String body = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.token");
    }

    @Test
    void everyDemoPersonCanSignInWithTheirRole() throws Exception {
        String[][] people = {
                {"priya", "COMMANDER"}, {"arjun", "COMMANDER"}, {"meera", "RESPONDER"},
                {"karan", "RESPONDER"}, {"neha", "VIEWER"}};
        for (String[] person : people) {
            mvc.perform(post("/api/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"username\":\"" + person[0] + "\",\"password\":\"demo1234\"}"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.tokenType").value("Bearer"))
                    .andExpect(jsonPath("$.user.role").value(person[1]))
                    .andExpect(jsonPath("$.user.passwordHash").doesNotExist());
        }
    }

    @Test
    void wrongPasswordAndUnknownUserGetTheSameMessage() throws Exception {
        String wrongPassword = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"meera\",\"password\":\"nope\"}"))
                .andExpect(status().isUnauthorized())
                .andReturn().getResponse().getContentAsString();
        String unknownUser = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"nobody\",\"password\":\"nope\"}"))
                .andExpect(status().isUnauthorized())
                .andReturn().getResponse().getContentAsString();
        // E31: nothing reveals which part was wrong.
        org.assertj.core.api.Assertions.assertThat((String) JsonPath.read(wrongPassword, "$.detail"))
                .isEqualTo(JsonPath.read(unknownUser, "$.detail"));
    }

    @Test
    void blankDetailsAreRejectedWithPlainMessages() throws Exception {
        mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"\",\"password\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fields.length()").value(2));
    }

    @Test
    void meReturnsTheSignedInPerson() throws Exception {
        String token = login("karan", "demo1234");
        mvc.perform(get("/api/auth/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.displayName").value("Karan Shah"))
                .andExpect(jsonPath("$.roleLabel").value("Responder"));
    }

    @Test
    void protectedEndpointsNeedASignIn() throws Exception {
        mvc.perform(get("/api/users")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/systems")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/auth/me")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/users").header("Authorization", "Bearer not-a-real-token"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void signedInPeopleSeeTheFivePeopleAndSixSystems() throws Exception {
        String token = login("neha", "demo1234"); // a Viewer may read lists
        mvc.perform(get("/api/users").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5));
        mvc.perform(get("/api/systems").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(6))
                .andExpect(jsonPath("$[?(@.name=='Payments')].ownerTeam").value("Payments Team"));
    }

    @Test
    void healthIsPublicAndOtherActuatorEndpointsAreNot() throws Exception {
        mvc.perform(get("/actuator/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
        mvc.perform(get("/actuator/env")).andExpect(status().is4xxClientError());
    }

    @Test
    void everyResponseCarriesARequestId() throws Exception {
        mvc.perform(get("/actuator/health")).andExpect(header().exists("X-Request-Id"));
        mvc.perform(get("/api/users").header("X-Request-Id", "abc12345-test"))
                .andExpect(status().isUnauthorized())
                .andExpect(header().string("X-Request-Id", "abc12345-test"))
                .andExpect(jsonPath("$.requestId").value("abc12345-test"));
    }
}
