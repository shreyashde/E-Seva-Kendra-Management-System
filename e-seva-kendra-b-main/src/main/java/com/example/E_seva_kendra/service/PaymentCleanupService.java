package com.example.E_seva_kendra.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.E_seva_kendra.repository.PaymentRepository;

@Service
public class PaymentCleanupService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Daily run hoga (12 AM)
    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteOldPayments(){

        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);

        paymentRepository.deletePaymentsOlderThan(sixMonthsAgo);

        System.out.println("Old payments deleted automatically");

    }
}