package com.pronet.backend_cashout.client;

import com.pronet.backend_cashout.request.PagoRequest;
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
public class PagoClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final AuthClient authClient;

    public PagoClient(AuthClient authClient) {
        this.authClient = authClient;
    }

    public Map<String, Object> pagar(PagoRequest pagoRequest) {
        String token = authClient.authenticate();
        String url = "https://trxdvpy.akisi.com:8443/cashout/api/pago";

        Map<String, Object> body = new HashMap<>();
        body.put("strIdentificador01", pagoRequest.getStrIdentificador01());
        body.put("strIdentificador02", pagoRequest.getStrIdentificador02());
        body.put("strIdentificador03", pagoRequest.getStrIdentificador03());
        body.put("dblCashAmount", pagoRequest.getDblCashAmount());
        body.put("strCurrency", pagoRequest.getStrCurrency());
        body.put("strPin", pagoRequest.getStrPin());
        body.put("strAutorizationCode", pagoRequest.getStrAutorizationCode());

        System.out.println("BODY PAGO: " + body);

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