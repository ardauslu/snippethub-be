package com.snippethub.user.web;

import com.snippethub.shared.AuthenticatedUser;

public record AuthResponse(String token, AuthenticatedUser user) {
}
