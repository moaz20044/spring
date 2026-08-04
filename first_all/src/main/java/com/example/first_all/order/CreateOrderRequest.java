package com.example.first_all.order;

import java.util.List;

public class CreateOrderRequest { 
    private int userId;
    private List<OrderItemRequest> items;

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<OrderItemRequest> getItems() {
        return this.items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }


    }
