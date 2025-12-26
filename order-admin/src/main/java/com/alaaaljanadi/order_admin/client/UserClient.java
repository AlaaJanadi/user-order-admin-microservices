package com.alaaaljanadi.order_admin.client;

import com.alaaaljanadi.order_admin.exception.ServiceCommunicationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class UserClient {
    private final RestTemplate restTemplate;

    @Value("${user.service.url}")
    private String userServiceUrl;

    public UserClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean usersExist(Long userId) {
        try {
            restTemplate.getForEntity(
                    userServiceUrl + "/users/" + userId,
                    Void.class
            );
            return true;
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        } catch (RestClientException e) {
            throw new ServiceCommunicationException("User", e);
        }
    }
}
