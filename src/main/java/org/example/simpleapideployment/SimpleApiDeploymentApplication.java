package org.example.simpleapideployment;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.example.simpleapideployment.song.Song;
import org.example.simpleapideployment.song.SongService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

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

    @Bean
    CommandLineRunner seedData(SongService service) {
        return args -> {
            // Seed only if empty
            if (service.findAll().isEmpty()) {
                service.create(new Song(null, "Imagine", "John Lennon", 183));
                service.create(new Song(null, "Billie Jean", "Michael Jackson", 294));
                service.create(new Song(null, "Smells Like Teen Spirit", "Nirvana", 301));
            }
        };
    }
}
