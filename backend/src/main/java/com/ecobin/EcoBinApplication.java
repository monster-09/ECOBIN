package com.ecobin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main application class for EcoBin E-Waste Management System.
 *
 * @author EcoBin Team
 * @version 1.0
 * @since 2024-01-01
 */
@SpringBootApplication
@EnableAsync
@EnableScheduling
public class EcoBinApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoBinApplication.class, args);
    }
}