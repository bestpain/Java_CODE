package com.pm.apigateway;

import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EnvVarPrinter implements CommandLineRunner {
    @Override
    public void run(String... args) {
        System.out.println("=== All OS Environment Variables ===");
        Map<String, String> env = System.getenv();
        env.forEach((key, value) -> System.out.println(key + " = " + value));
    }
}
