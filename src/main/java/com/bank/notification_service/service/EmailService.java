package com.bank.notification_service.service;


import com.bank.notification_service.entity.Customer;
import com.bank.notification_service.model.TransactionEventDTO;

import com.bank.notification_service.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private CustomerRepository customerRepository;

    public void sendTransactionEmail(TransactionEventDTO event) {
        String accountNumber = event.getAccountNumber();

        Customer customer = customerRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Customer not found for account: " + accountNumber));

        String to = customer.getEmail();

        String subject = "Transaction Alert: " + event.getTransactionType();
        String body = "Dear Customer,\n\nA " + event.getTransactionType() + " transaction of ₹" +
                event.getAmount() + " has been processed on your account: " + accountNumber +
                ".\n\nTimestamp: " + event.getTimestamp() + "\n\nThank you,\nBank Team";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}
