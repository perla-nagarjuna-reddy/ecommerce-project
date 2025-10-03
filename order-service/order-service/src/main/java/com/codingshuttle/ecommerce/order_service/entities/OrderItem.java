package com.codingshuttle.ecommerce.order_service.entities;

import jakarta.persistence.*;

@Entity
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private Integer quantity;

    public Orders getOrders() {
        return order;
    }

    public void setOrders(Orders orders) {
        this.order = orders;
    }

    @ManyToOne()
    @JoinColumn(name = "order_id")
    private Orders order;

    public Long getId() {
        return id;
    }

    public OrderItem() {
    }

    public OrderItem(Long id, Long productId, Integer quantity, Orders orders) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.order = orders;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
