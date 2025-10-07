package com.velislav.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer quantity;
    private Double price;

    public Item() {}
    public Item(String name, Integer quantity, Double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getId() {return id;}

    public void setName(String name) {this.name = name;}
    public String getName() {return name;}

    public void setQuantity(Integer quantity) {this.quantity = quantity;}
    public Integer getQuantity() {return quantity;}

    public void setPrice(Double price) {this.price = price;}
    public Double getPrice() {return price;}

    @Override
    public String toString() {
        return "ID: " + getId() + ", Name: " + getName() + ", Quantity: " + getQuantity() + ", Price: " + getPrice();
    }
}
