package com.ecommerce.domain;

import com.ecommerce.services.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderTest {

    private Client client;
    private DiscountPolicy discountPolicy;

    @BeforeEach
    void setUp() {
        client = new Client("João", "joao@email.com");
        discountPolicy = new PercentageDiscountPolicy(0.1);
    }

    @Test
    void shouldCreateEmptyOrder() {
        Order order = new Order(client, discountPolicy);
        
        assertEquals(0, order.getItems().size());
        assertEquals(0.0, order.calculateSubtotal(), 0.01);
    }

    @Test
    void shouldAddMultipleItems() {
        Order order = new Order(client, discountPolicy);
        order.addItem(new OrderItem("Notebook", 1, 3500.0));
        order.addItem(new OrderItem("Mouse", 2, 80.0));
        
        assertEquals(2, order.getItems().size());
        assertEquals(3660.0, order.calculateSubtotal(), 0.01);
    }

    @Test
    void shouldCalculateTotalWithDiscount() {
        Order order = new Order(client, discountPolicy);
        order.addItem(new OrderItem("Notebook", 1, 3500.0));
        order.addItem(new OrderItem("Mouse", 2, 80.0));
        
        assertEquals(3660.0, order.calculateSubtotal(), 0.01);
        assertEquals(366.0, order.calculateDiscount(), 0.01);
        assertEquals(3294.0, order.calculateTotal(), 0.01);
    }

    @Test
    void shouldSendConfirmationEmailWithCorrectParameters() {
        Order order = new Order(client, discountPolicy);
        EmailService mockEmailService = mock(EmailService.class);
        
        order.sendConfirmationEmail(mockEmailService);
        
        verify(mockEmailService).sendEmail(
            eq("joao@email.com"),
            eq("Pedido recebido! Obrigado pela compra.")
        );
    }

    @Test
    void shouldThrowExceptionForNullClient() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Order(null, discountPolicy);
        });
        
        assertEquals("Cliente não pode ser nulo", exception.getMessage());
    }

    @Test
    void shouldReturnUnmodifiableItemsList() {
        Order order = new Order(client, discountPolicy);
        order.addItem(new OrderItem("Produto", 1, 100.0));
        
        assertThrows(UnsupportedOperationException.class, () -> {
            order.getItems().add(new OrderItem("Outro", 1, 50.0));
        });
    }
}
