package com.instaclothes.tiendaapi.product;

import java.math.BigDecimal;

public record Product(Long id, String name, BigDecimal price, int stock, String size, String color, boolean active) {}

