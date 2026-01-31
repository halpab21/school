package sc._251120_spring_scurity;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Profile("demo")
    @Bean
    CommandLineRunner initDatabase(BookRepository repository){
        return args -> {
            repository.save(new Book("Book1", "Author1"));
            repository.save(new Book("Book2", "Author2"));
            repository.save(new Book("Book3", "Author3"));
            repository.save(new Book("Book4", "Author4"));
        };
    }


}
