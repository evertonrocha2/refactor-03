package com.ecommerce.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PercentageDiscountPolicyTest {

    @Test
    void shouldCalculate10PercentDiscount() {
        PercentageDiscountPolicy policy = new PercentageDiscountPolicy(0.1);
        
        assertEquals(100.0, policy.calculateDiscount(1000.0), 0.01);
    }

    @Test
    void shouldCalculateZeroDiscount() {
        PercentageDiscountPolicy policy = new PercentageDiscountPolicy(0.0);
        
        assertEquals(0.0, policy.calculateDiscount(1000.0), 0.01);
    }

    @Test
    void shouldThrowExceptionForNegativeRate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new PercentageDiscountPolicy(-0.1);
        });
        
        assertEquals("Taxa de desconto deve estar entre 0 e 1", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForRateGreaterThanOne() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new PercentageDiscountPolicy(1.5);
        });
        
        assertEquals("Taxa de desconto deve estar entre 0 e 1", exception.getMessage());
    }
}
