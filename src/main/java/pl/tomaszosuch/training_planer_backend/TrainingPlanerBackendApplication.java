package pl.tomaszosuch.training_planer_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.session.jdbc.autoconfigure.JdbcSessionAutoConfiguration;

@SpringBootApplication(exclude = {JdbcSessionAutoConfiguration.class})
public class TrainingPlanerBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrainingPlanerBackendApplication.class, args);
	}

}
