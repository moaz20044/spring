package com.example.first_all.prod;

import java.util.List;

import com.example.first_all.order.OrderItem;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Product {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
private int id;

@Column(nullable = false)
private int price;

  
@Column(nullable=false)
private  String name;
@OneToMany(mappedBy="product")
    @JsonIgnore
List<OrderItem> orderItems ;
  public int getPrice() {
        return this.price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getCategory() {
        return this.Category;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }
private  String Category;

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }




}
