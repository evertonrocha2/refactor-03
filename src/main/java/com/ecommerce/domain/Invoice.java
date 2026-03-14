package com.ecommerce.domain;

import java.util.List;

public class Invoice {
    private final Client client;
    private final List<OrderItem> items;
    private final double subtotal;
    private final double discount;
    private final double total;

    public Invoice(Order order) {
        this.client = order.getClient();
        this.items = order.getItems();
        this.subtotal = order.calculateSubtotal();
        this.discount = order.calculateDiscount();
        this.total = order.calculateTotal();
    }

    public void print() {
        printHeader();
        printItems();
        printSummary();
    }

    private void printHeader() {
        System.out.println("Cliente: " + client.getName());
    }

    private void printItems() {
        for (OrderItem item : items) {
            System.out.println(item.getQuantity() + "x " + item.getProductName() + " - R$" + item.getUnitPrice());
        }
    }

    private void printSummary() {
        System.out.println("Subtotal: R$" + subtotal);
        System.out.println("Desconto: R$" + discount);
        System.out.println("Total final: R$" + total);
    }

    public Client getClient() {
        return client;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotal() {
        return total;
    }
}
