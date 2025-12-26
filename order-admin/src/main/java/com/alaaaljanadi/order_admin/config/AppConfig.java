package com.alaaaljanadi.order_admin.config;

import com.alaaaljanadi.order_admin.entity.Order;
import com.alaaaljanadi.order_admin.repo.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class AppConfig {
    private final OrderRepository orderRepository;

    public AppConfig(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    CommandLineRunner run() {
        return args -> {
            if (orderRepository.count() == 0) {
                Order order1 = new Order();
                order1.setUserId(1L);
                order1.setStatus("CREATED");
                order1.setTotal(BigDecimal.valueOf(129.99));

                Order order2 = new Order();
                order2.setUserId(1L);
                order2.setStatus("CREATED");
                order2.setTotal(BigDecimal.valueOf(59.49));

                Order order3 = new Order();
                order3.setUserId(1L);
                order3.setStatus("CREATED");
                order3.setTotal(BigDecimal.valueOf(89.00));

                Order order4 = new Order();
                order4.setUserId(2L);
                order4.setStatus("CREATED");
                order4.setTotal(BigDecimal.valueOf(200.00));

                Order order5 = new Order();
                order5.setUserId(3L);
                order5.setStatus("CREATED");
                order5.setTotal(BigDecimal.valueOf(15.75));

                Order order6 = new Order();
                order6.setUserId(3L);
                order6.setStatus("CREATED");
                order6.setTotal(BigDecimal.valueOf(45.30));

                orderRepository.saveAll(List.of(order1, order2, order3, order4, order5, order6));
            } else {
                System.out.println("Orders already exist in the database.");
            }
        };
    }
}
