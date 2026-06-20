package com.eventhub.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * EventHub Service Registry.
 *
 * @EnableEurekaServer is what makes this app a Eureka registry.
 * Every other microservice will register itself here on startup,
 * and discover each other by service name instead of hardcoded URLs.
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
