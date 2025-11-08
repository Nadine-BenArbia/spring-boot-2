package tn.esprit.nadinebenarbia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NadinebenarbiaApplication {

    public static void main(String[] args) {
        SpringApplication.run(NadinebenarbiaApplication.class, args);
    }

}
