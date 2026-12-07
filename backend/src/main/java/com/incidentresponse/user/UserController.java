package com.incidentresponse.user;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository users;

    public UserController(UserRepository users) {
        this.users = users;
    }

    /** The people list used by pickers (incident roles, action owners). Everyone signed in may read it. */
    @GetMapping
    public List<UserDto> list() {
        return users.findAllByActiveTrueOrderByDisplayNameAsc().stream().map(UserDto::from).toList();
    }
}
