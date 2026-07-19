package com.example.employee;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int price;

    public Product() {}
        
    public Product(String name, int price) {
        this.name  = name;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
        
    }

    public int getPrice() {
        return price;
    }

    public String getCategory() {
        if (price >= 1000) {
            return "高級品";
        } else if (price >= 500) {
            return "通常価格";
        } else {
            return "お買い得品";
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
