package com.hackerearth.fullstack.backend.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.hackerearth.fullstack.backend.model.FoodListItem;

import java.time.LocalDate;
import java.util.List;

public class DietRequest {
    @JsonProperty("items")
    private List<FoodListItem> list;
    private LocalDate date;

    public List<FoodListItem> getList() {
        return list;
    }

    public void setList(List<FoodListItem> list) {
        this.list = list;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
