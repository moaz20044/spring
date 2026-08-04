package com.example.first_all.order;
import com.example.first_all.prod.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class OrderItem {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
private int id;


@Column(nullable=false)
private  int qunttity;


@ManyToOne
@JoinColumn(name = "product_id")
private Product product;

@ManyToOne
@JoinColumn(name = "order_id")
@JsonIgnore
private orders order;


    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQunttity() {
        return this.qunttity;
    }

    public void setQunttity(int qunttity) {
        this.qunttity = qunttity;
    }

    public Product getProduct() {
        return this.product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public orders getOrder() {
        return this.order;
    }

    public void setOrder(orders order) {
        this.order = order;
    }
 
}
