package com.hackerearth.fullstack.backend.model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
public class FoodListItem implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    private Food food;

    private int quantity;

    public FoodListItem(Food food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public FoodListItem() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Food getFood() {
        return food;
    }

    public void setFood(Food food) {
        this.food = food;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
