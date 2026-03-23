package com.pronet.backend_cashout.controller;

import com.pronet.backend_cashout.client.AuthClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthClient authClient;

    public AuthController(AuthClient authClient) {
        this.authClient = authClient;
    }

    @GetMapping("/api/authenticate")
    public String authenticate() {
        return authClient.authenticate();
    }
}