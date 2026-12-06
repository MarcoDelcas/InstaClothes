package com.instaclothes.tiendaapi.product;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductRequest {

    @NotBlank(message =  "El nombre es obligatorio")
    private final String name;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe de ser mayor a 0")
    private final BigDecimal price;

    @NotNull(message = "El stock es obligatorio")
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private final Integer stock;

    @NotBlank(message = "La talla es obligatoria")
    private final String size;

    @NotBlank
    private final String color;

    public ProductRequest(String name, BigDecimal price, Integer stock, String size, String color){
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.size = size;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

}
