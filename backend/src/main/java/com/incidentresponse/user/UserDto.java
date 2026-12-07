package com.incidentresponse.user;

import java.util.UUID;

/** What the outside world may see about a person. Never includes the password hash. */
public record UserDto(UUID id, String username, String displayName, Role role, String roleLabel) {

    public static UserDto from(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getDisplayName(),
                user.getRole(), user.getRole().label());
    }
}
