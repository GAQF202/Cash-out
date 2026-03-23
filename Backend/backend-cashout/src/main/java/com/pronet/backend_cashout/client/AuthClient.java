package com.pronet.backend_cashout.client;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class AuthClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String authenticate() {
        String url = "https://trxdvpy.akisi.com:8443/cashout/authenticate";

        Map<String, String> body = new HashMap<>();
        body.put("username", "user");
        body.put("password", "TU37.qaprUv**yq");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                request,
                Map.class
        );

        Object token = response.getBody().get("token");
        return token != null ? token.toString() : null;
    }
}