package com.example.creatorstore;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CreatorStoreApplication {

    public static void main(String[] args) {
        // Configuration of dotenv-java
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

        dotenv.entries().forEach(entry -> System.setProperty(
                entry.getKey(), entry.getValue()
        ));
        String databaseUrl = dotenv.get("DATABASE_URL");
        if (databaseUrl != null) {
            System.setProperty("spring.datasource.url", databaseUrl);
        }
        SpringApplication.run(CreatorStoreApplication.class, args);
    }

}
