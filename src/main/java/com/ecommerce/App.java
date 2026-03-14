package com.ecommerce;

import com.ecommerce.domain.*;
import com.ecommerce.services.*;

public class App {
    public static void main(String[] args) {
        Client client = new Client("João", "joao@email.com");
        
        DiscountPolicy discountPolicy = new PercentageDiscountPolicy(0.1);
        
        Order order = new Order(client, discountPolicy);
        
        order.addItem(new OrderItem("Notebook", 1, 3500.0));
        order.addItem(new OrderItem("Mouse", 2, 80.0));
        
        Invoice invoice = order.generateInvoice();
        invoice.print();
        
        EmailService emailService = new ConsoleEmailService();
        order.sendConfirmationEmail(emailService);
    }
}
