package com.example.first_all.order;

import org.antlr.v4.runtime.misc.NotNull;

public class OrderItemRequest {
   @NotNull
    private int productId;
    @NotNull
    private int quantity;



    public int getProductId() {
        return this.productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


}
