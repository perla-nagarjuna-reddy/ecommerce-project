package com.codingshuttle.ecommerce.order_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


public class OrderRequestDto {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<OrderRequestItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderRequestItemDto> items) {
        this.items = items;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public OrderRequestDto(Long id, List<OrderRequestItemDto> items, BigDecimal totalPrice) {
        this.id = id;
        this.items = items;
        this.totalPrice = totalPrice;
    }
    public OrderRequestDto() {
    }
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    private Long id;
    private List<OrderRequestItemDto> items;
    @JsonProperty("totalPrice")
    private BigDecimal totalPrice;
}

