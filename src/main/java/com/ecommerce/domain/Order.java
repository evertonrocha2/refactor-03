package com.ecommerce.domain;

import com.ecommerce.services.EmailService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final Client client;
    private final List<OrderItem> items;
    private final DiscountPolicy discountPolicy;

    public Order(Client client, DiscountPolicy discountPolicy) {
        if (client == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        }
        if (discountPolicy == null) {
            throw new IllegalArgumentException("Política de desconto não pode ser nula");
        }
        this.client = client;
        this.items = new ArrayList<>();
        this.discountPolicy = discountPolicy;
    }

    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }
        items.add(item);
    }

    public Client getClient() {
        return client;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double calculateSubtotal() {
        return items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    public double calculateDiscount() {
        return discountPolicy.calculateDiscount(calculateSubtotal());
    }

    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount();
    }

    public Invoice generateInvoice() {
        return new Invoice(this);
    }

    public void sendConfirmationEmail(EmailService emailService) {
        String message = "Pedido recebido! Obrigado pela compra.";
        emailService.sendEmail(client.getEmail(), message);
    }
}
