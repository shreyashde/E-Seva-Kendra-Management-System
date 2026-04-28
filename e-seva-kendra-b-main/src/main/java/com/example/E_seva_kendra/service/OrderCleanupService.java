package com.example.E_seva_kendra.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.E_seva_kendra.repository.OrderRepository;

@Service
public class OrderCleanupService {

    @Autowired
    private OrderRepository orderRepository;

    // Runs every day at 12 AM
    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteOldOrders(){

        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);

        orderRepository.deleteOrdersOlderThan(sixMonthsAgo);

        System.out.println("Old orders deleted automatically");
    }
}