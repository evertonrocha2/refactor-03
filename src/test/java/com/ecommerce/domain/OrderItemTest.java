package com.ecommerce.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderItemTest {

    @Test
    void shouldCreateValidOrderItem() {
        OrderItem item = new OrderItem("Notebook", 2, 3500.0);
        
        assertEquals("Notebook", item.getProductName());
        assertEquals(2, item.getQuantity());
        assertEquals(3500.0, item.getUnitPrice());
    }

    @Test
    void shouldCalculateSubtotalCorrectly() {
        OrderItem item = new OrderItem("Mouse", 3, 80.0);
        
        assertEquals(240.0, item.getSubtotal(), 0.01);
    }

    @Test
    void shouldThrowExceptionForNullProductName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem(null, 1, 100.0);
        });
        
        assertEquals("Nome do produto não pode ser vazio", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForZeroQuantity() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem("Produto", 0, 100.0);
        });
        
        assertEquals("Quantidade deve ser maior que zero", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForNegativePrice() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem("Produto", 1, -100.0);
        });
        
        assertEquals("Preço unitário não pode ser negativo", exception.getMessage());
    }
}
