package net.tylerwade.userservice;

import net.tylerwade.userservice.config.KeycloakProperties;
import net.tylerwade.userservice.user.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableConfigurationProperties(KeycloakProperties.class)
@EnableMongoRepositories(basePackageClasses = UserRepository.class)
public class UserServiceApplication {

	static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
	}

}