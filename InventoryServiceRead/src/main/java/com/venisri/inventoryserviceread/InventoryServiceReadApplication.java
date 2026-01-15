package com.venisri.inventoryserviceread;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.axonframework.eventhandling.tokenstore.TokenStore;
import org.axonframework.eventhandling.tokenstore.inmemory.InMemoryTokenStore;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@EnableJpaRepositories(basePackages="com.venisri.inventoryserviceread.*")
@SpringBootApplication
public class InventoryServiceReadApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceReadApplication.class, args);
	}
	@Bean
	public ModelMapper modelMapper()
	{
		return new ModelMapper();
	}
    @Bean
    public TokenStore tokenStore() {
        return new InMemoryTokenStore();
    }
}
