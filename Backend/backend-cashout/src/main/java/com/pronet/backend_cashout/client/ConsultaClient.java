package com.pronet.backend_cashout.client;

import com.pronet.backend_cashout.request.ConsultaRequest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class ConsultaClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final AuthClient authClient;

    public ConsultaClient(AuthClient authClient) {
        this.authClient = authClient;
    }

    public Map<String, Object> consultar(ConsultaRequest consultaRequest) {
        String token = authClient.authenticate();
        String url = "https://trxdvpy.akisi.com:8443/cashout/api/consulta";

        Map<String, Object> body = new HashMap<>();
        body.put("strIdentificador01", consultaRequest.getStrIdentificador01());
        body.put("strIdentificador02", consultaRequest.getStrIdentificador02());
        body.put("strIdentificador03", consultaRequest.getStrIdentificador03());
        body.put("dblCashAmount", consultaRequest.getDblCashAmount());
        body.put("strCurrency", consultaRequest.getStrCurrency());

        System.out.println("BODY CONSULTA: " + body);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                request,
                Map.class
        );

        return response.getBody();
    }
}