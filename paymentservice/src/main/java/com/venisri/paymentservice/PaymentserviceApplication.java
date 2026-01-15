package com.venisri.paymentservice;

import java.util.UUID;

import org.axonframework.common.jpa.EntityManagerProvider;
import org.axonframework.eventhandling.EventBus;
import org.axonframework.eventhandling.tokenstore.TokenStore;
import org.axonframework.eventhandling.tokenstore.inmemory.InMemoryTokenStore;
import org.axonframework.modelling.command.GenericJpaRepository;
import org.axonframework.modelling.command.Repository;
import org.axonframework.modelling.saga.repository.SagaStore;
import org.axonframework.modelling.saga.repository.inmemory.InMemorySagaStore;
import org.axonframework.springboot.util.jpa.ContainerManagedEntityManagerProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.venisri.paymentservice.entity.Payment;

import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.TransactionManager;

@SpringBootApplication
@EnableJpaRepositories(basePackages="com.venisri.paymentservice")
@EnableFeignClients(basePackages="com.venisri.paymentservice")
public class PaymentserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymentserviceApplication.class, args);
	}
    @Bean
    public EntityManagerProvider entityManagerProvider(EntityManagerFactory emf) {
        return new ContainerManagedEntityManagerProvider();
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
    public Repository<Payment> axonPaymentRepository(EntityManagerProvider entityManagerProvider,
                                                 EventBus eventBus) {
        return GenericJpaRepository.builder(Payment.class)
                .entityManagerProvider(entityManagerProvider)
                .eventBus(eventBus)
                .identifierConverter(id -> UUID.fromString(id.toString()))
                .build();
    }
}
