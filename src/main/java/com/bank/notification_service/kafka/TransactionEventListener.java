package com.bank.notification_service.kafka;

import com.bank.notification_service.model.TransactionEventDTO;
import com.bank.notification_service.service.EmailService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionEventListener {

    @Autowired
    private EmailService emailService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "transaction_events", groupId = "notification-group")
    public void listen(String message) {
        try {
            TransactionEventDTO event = objectMapper.readValue(message, TransactionEventDTO.class);
            emailService.sendTransactionEmail(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
