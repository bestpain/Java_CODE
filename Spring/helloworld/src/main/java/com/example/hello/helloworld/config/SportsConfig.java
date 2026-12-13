package com.example.hello.helloworld.config;

import com.example.hello.helloworld.common.Coach;
import com.example.hello.helloworld.common.SwimmerCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportsConfig {

    @Bean
    public Coach getSwimming() {
        return new SwimmerCoach();
    }
}
