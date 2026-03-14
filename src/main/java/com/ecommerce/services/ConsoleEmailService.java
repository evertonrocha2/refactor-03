package com.ecommerce.services;

public class ConsoleEmailService implements EmailService {
    @Override
    public void sendEmail(String to, String message) {
        System.out.println("Enviando e-mail para " + to + ": " + message);
    }
}
