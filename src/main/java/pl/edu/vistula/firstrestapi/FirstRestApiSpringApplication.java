package pl.edu.vistula.firstrestapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "Movies API",
        version = "1.0",
        description = "REST API for managing movies"
))
public class FirstRestApiSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstRestApiSpringApplication.class, args);
    }

}
