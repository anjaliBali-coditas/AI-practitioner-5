package com.incidentresponse.common;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

/** Writes RFC 7807 style error bodies from the security layer, which runs before controllers. */
public final class ProblemResponses {

    private ProblemResponses() {}

    /** Only fixed, trusted text is passed in, so no escaping of user input is needed. */
    public static void write(HttpServletResponse response, HttpStatus status, String title, String detail)
            throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        String requestId = MDC.get(RequestIdFilter.MDC_KEY);
        String body = "{\"type\":\"about:blank\",\"title\":\"" + title + "\",\"status\":" + status.value()
                + ",\"detail\":\"" + detail + "\""
                + (requestId != null ? ",\"requestId\":\"" + requestId + "\"" : "") + "}";
        response.getWriter().write(body);
    }
}
