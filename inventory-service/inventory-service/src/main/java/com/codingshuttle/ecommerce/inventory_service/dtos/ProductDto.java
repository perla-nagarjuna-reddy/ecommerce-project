package com.codingshuttle.ecommerce.inventory_service.dtos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ProductDto {
        public Long getId() {
            return id;
        }

        public ProductDto() {
        }

        public ProductDto(Long id, String name, Integer stock, Double price) {
            this.id = id;
            this.name = name;
            this.stock = stock;
            this.price = price;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

        public Double getPrice() {
            return price;
        }

        public void setPrice(Double price) {
            this.price = price;
        }

        private Long id;
        private String name;
        private Integer stock;
        private Double price;

}
