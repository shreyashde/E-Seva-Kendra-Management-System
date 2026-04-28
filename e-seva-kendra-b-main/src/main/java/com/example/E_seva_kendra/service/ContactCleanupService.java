package com.example.E_seva_kendra.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.E_seva_kendra.repository.ContactRepository;

@Service
public class ContactCleanupService {

    @Autowired
    private ContactRepository contactRepository;

    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteOldMessages(){

        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);

        contactRepository.deleteContactsOlderThan(sixMonthsAgo);

        System.out.println("Old contact messages deleted");
    }
}