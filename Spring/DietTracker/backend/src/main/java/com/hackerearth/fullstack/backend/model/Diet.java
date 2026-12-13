package com.hackerearth.fullstack.backend.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "diet")
public class Diet implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User user;
    @JsonProperty("date")
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate localDate;
    @Transient
    private CalorieLimit calorieLimit;

    @OneToMany(fetch = FetchType.EAGER)
    @JsonProperty("items")
    private List<FoodListItem> list;


    public Diet(User user, LocalDate localDate,  CalorieLimit calorieLimit, List<FoodListItem> list) {
        this.user = user;
        this.localDate = localDate;
        this.calorieLimit = calorieLimit;
        this.list = list;
    }

    public Diet() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public List<FoodListItem> getList() {
        return list;
    }

    public void setList(List<FoodListItem> list) {
        this.list = list;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public CalorieLimit getCalorieLimit() {
        return calorieLimit;
    }

    public void setCalorieLimit(CalorieLimit calorieLimit) {
        this.calorieLimit = calorieLimit;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }
}
