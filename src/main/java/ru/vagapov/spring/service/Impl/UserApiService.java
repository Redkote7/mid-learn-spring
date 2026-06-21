package ru.vagapov.spring.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;


@Service
public class UserApiService {

    @Autowired
    RestTemplate restTemplate;

    private String sessionId;

    public ResponseEntity<String> apiUsersGet() {

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        HttpEntity<String> entity = new HttpEntity<>(headers);

        return restTemplate.exchange("http://94.198.50.185:7081/api/users",
                HttpMethod.GET,
                entity,
                String.class);
    }

    // Делает Get-запрос, сохраняет cookie
    public void getSessionId() {
        ResponseEntity<String> response = apiUsersGet();
        String setCookieHeader = response.getHeaders().getFirst("Set-Cookie");

        if (setCookieHeader != null) {
            String[] cookieComponents = setCookieHeader.split("=");
            sessionId = (cookieComponents[1].split(";"))[0];
        }
    }

    // Выполнение POST запроса
    public ResponseEntity<String> apiUsersPost() {
        HttpHeaders headers = new HttpHeaders();

        String body = "{\"id\":3,\"name\":\"James\",\"lastName\":\"Brown\",\"age\":20}";

        headers.add("Cookie", "JSESSIONID=" + sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        return restTemplate.exchange("http://94.198.50.185:7081/api/users",
                HttpMethod.POST,
                entity,
                String.class);
    }

    // Выполнение PUT запроса
    public ResponseEntity<String> apiUsersPut() {

        HttpHeaders headers = new HttpHeaders();

        String body = "{\"id\":3,\"name\":\"Thomas\",\"lastName\":\"Shelby\",\"age\":20}";

        headers.add("Cookie", "JSESSIONID=" + sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        return restTemplate.exchange("http://94.198.50.185:7081/api/users/",
                HttpMethod.PUT,
                entity,
                String.class);
    }

    public ResponseEntity<String> apiUsersDelete() {
        int id = 3;

        HttpHeaders headers = new HttpHeaders();

        headers.add("Cookie", "JSESSIONID=" + sessionId);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        return restTemplate.exchange("http://94.198.50.185:7081/api/users/{id}",
                HttpMethod.DELETE,
                entity,
                String.class,
                id);
    }

    public void containMethod() {
        getSessionId();
        String result = apiUsersPost().getBody().concat(apiUsersPut().getBody()).concat(apiUsersDelete().getBody());
        System.out.println(result);
    }
}
