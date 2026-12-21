package se.iths.alfred.mongodbgrupparbete4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MongoDBgrupparbete4Application implements CommandLineRunner {
    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public static void main(String[] args) {
        SpringApplication.run(MongoDBgrupparbete4Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (!runEnabled) {
            return;
        }
    }
}
