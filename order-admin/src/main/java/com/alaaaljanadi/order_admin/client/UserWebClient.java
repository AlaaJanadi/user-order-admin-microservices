package com.alaaaljanadi.order_admin.client;

import com.alaaaljanadi.order_admin.exception.ServiceCommunicationException;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;


@Component
public class UserWebClient {
    private final WebClient webClient;

    public UserWebClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("http://USER-SERVICE")
                .build();
    }

    public Boolean userExist(Long userId) {
        try {
            webClient.get()
                    .uri("/users/{id}", userId)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
            return true;
        } catch (WebClientResponseException.NotFound e) {
            return false;
        } catch (Exception e) {
            throw new ServiceCommunicationException("User", e);
        }
    }
}
