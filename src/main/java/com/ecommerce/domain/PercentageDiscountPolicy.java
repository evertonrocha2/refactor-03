package com.ecommerce.domain;

public class PercentageDiscountPolicy implements DiscountPolicy {
    private final double discountRate;

    public PercentageDiscountPolicy(double discountRate) {
        if (discountRate < 0 || discountRate > 1) {
            throw new IllegalArgumentException("Taxa de desconto deve estar entre 0 e 1");
        }
        this.discountRate = discountRate;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * discountRate;
    }
}
