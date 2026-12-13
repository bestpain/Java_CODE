package com.hackerearth.fullstack.backend.dto.request;

import java.time.LocalDate;

public class CalorieLimitRequest {
    private int limit;
    private LocalDate date;

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
