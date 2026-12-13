package com.hackerearth.fullstack.backend.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
public class CalorieLimit implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @JsonIgnore
    private long id;

    @OneToOne
    @JsonIgnore
    private User user;

    @JsonProperty("limit")
    private int calorieLimit;
    @JsonProperty("date")
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate localDate;

    public CalorieLimit(int calorieLimit, LocalDate localDate, User user) {
        this.calorieLimit = calorieLimit;
        this.localDate = localDate;
        this.user = user;
    }

    public CalorieLimit() {
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getCalorieLimit() {
        return calorieLimit;
    }

    public void setCalorieLimit(int limit) {
        this.calorieLimit = limit;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate date) {
        this.localDate = date;
    }
}
