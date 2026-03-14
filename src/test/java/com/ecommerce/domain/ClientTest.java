package com.ecommerce.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClientTest {

    @Test
    void shouldCreateValidClient() {
        Client client = new Client("João Silva", "joao@email.com");
        
        assertEquals("João Silva", client.getName());
        assertEquals("joao@email.com", client.getEmail());
    }

    @Test
    void shouldThrowExceptionForNullName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Client(null, "joao@email.com");
        });
        
        assertEquals("Nome do cliente não pode ser vazio", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForEmptyName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Client("   ", "joao@email.com");
        });
        
        assertEquals("Nome do cliente não pode ser vazio", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForInvalidEmail() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Client("João", "invalid-email");
        });
        
        assertEquals("E-mail inválido", exception.getMessage());
    }
}
