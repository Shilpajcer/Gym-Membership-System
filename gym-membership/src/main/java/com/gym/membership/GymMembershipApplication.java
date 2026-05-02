package com.gym.membership;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling   // enables the expiry alert scheduler
public class GymMembershipApplication {

    public static void main(String[] args) {
        SpringApplication.run(GymMembershipApplication.class, args);
    }
}
