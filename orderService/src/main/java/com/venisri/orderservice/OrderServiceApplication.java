package com.venisri.orderservice;

import java.util.UUID;

import javax.sql.DataSource;

import org.axonframework.common.jpa.EntityManagerProvider;
import org.axonframework.eventhandling.EventBus;
import org.axonframework.eventhandling.tokenstore.TokenStore;
import org.axonframework.eventhandling.tokenstore.inmemory.InMemoryTokenStore;
import org.axonframework.modelling.command.GenericJpaRepository;
import org.axonframework.modelling.command.Repository;
import org.axonframework.modelling.saga.repository.SagaStore;
import org.axonframework.modelling.saga.repository.jdbc.JdbcSagaStore;
import org.axonframework.serialization.Serializer;
import org.axonframework.serialization.json.JacksonSerializer;
import org.axonframework.springboot.util.jpa.ContainerManagedEntityManagerProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.axonframework.modelling.saga.repository.inmemory.InMemorySagaStore;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.venisri.orderservice.entity.Order;


import jakarta.persistence.EntityManagerFactory;


@EnableFeignClients(basePackages="com.venisri.orderservice")
@SpringBootApplication
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}
    @Bean
    public TokenStore tokenStore() {
        return new InMemoryTokenStore();
    }
    @Bean
    public SagaStore<Object> sagaStore() {
        return new InMemorySagaStore();
    }
    @Bean
    public Repository<Order> axonOrderRepository(EntityManagerProvider entityManagerProvider,
                                                 EventBus eventBus) {
        return GenericJpaRepository.builder(Order.class)
                .entityManagerProvider(entityManagerProvider)
                .eventBus(eventBus)
                .identifierConverter(id -> UUID.fromString(id.toString()))
                .build();
    }
}
