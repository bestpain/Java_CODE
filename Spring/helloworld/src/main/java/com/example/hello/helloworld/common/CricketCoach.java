package com.example.hello.helloworld.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class CricketCoach implements Coach {

    public CricketCoach() {
        System.out.println("Cricket Coach Constructor");
    }

    ;

    @Override
    public String getDailyWorkout() {
        return "Practice bowling for 15 mins daily.";
    }

    @PostConstruct
    public void onLoad() {
        System.out.println("Load :::" + getClass().getName());
    }

    ;

    @PreDestroy
    public void onExit() {
        System.out.println("Exit :::" + getClass().getName());
    }

    ;
}
