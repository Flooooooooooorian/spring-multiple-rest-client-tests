package de.neuefische.java.springmultiplerestclienttests;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ServiceA {

    private final RestClient restClient;

    public ServiceA(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    public String getData() {
        return restClient.get()
                .uri("https://jsonplaceholder.typicode.com/posts/1")
                .retrieve()
                .toEntity(String.class)
                .getBody();
    }
}
