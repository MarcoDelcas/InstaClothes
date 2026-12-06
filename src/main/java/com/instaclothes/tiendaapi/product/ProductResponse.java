package com.instaclothes.tiendaapi.product;

import java.math.BigDecimal;

public class ProductResponse {
    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final int stock;
    private final String size;
    private final String color;

    public ProductResponse(Long id, String name, BigDecimal price, int stock, String size,
                            String color){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.size = size;
        this.color = color;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

}


