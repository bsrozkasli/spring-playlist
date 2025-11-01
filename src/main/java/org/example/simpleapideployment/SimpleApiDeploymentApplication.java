package org.example.simpleapideployment;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "Group2 Songs API",
                version = "1.0.0",
                description = "A simple in-memory CRUD API for songs with Swagger UI."
        )
)
@SpringBootApplication
public class SimpleApiDeploymentApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleApiDeploymentApplication.class, args);
	}

}
