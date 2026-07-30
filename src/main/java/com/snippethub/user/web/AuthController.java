package com.snippethub.user.web;

import com.snippethub.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        UserService.AuthResult result = userService.register(
                request.username(), request.email(), request.password(), request.displayName());
        return new AuthResponse(result.token(), result.user());
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        UserService.AuthResult result = userService.login(request.username(), request.password());
        return new AuthResponse(result.token(), result.user());
    }
}
