package com.techie.microservices.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.junit.jupiter.Container;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;


@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class InventoryServiceApplicationTests {

	@Container
	static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
			.withDatabaseName("inventory_service")
			.withUsername("inventory_user")
			.withPassword("inventory_pass");

	@Autowired
	private MockMvc mockMvc;

	@DynamicPropertySource
	static void configureProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", mysql::getJdbcUrl);
		registry.add("spring.datasource.username", mysql::getUsername);
		registry.add("spring.datasource.password", mysql::getPassword);
	}

	@Test
	void shouldReturnTrueWhenProductIsInStock() throws Exception {
		mockMvc.perform(get("/api/inventory/isInStock")
						.param("skuCode", "iphone_15")
						.param("quantity", "10"))
				.andExpect(status().isOk())
				.andExpect(content().string("true"));
	}

	@Test
	void shouldReturnFalseWhenProductIsOutOfStock() throws Exception {
		mockMvc.perform(get("/api/inventory/isInStock")
						.param("skuCode", "pixel_8")
						.param("quantity", "200"))
				.andExpect(status().isOk())
				.andExpect(content().string("false"));
	}
}

