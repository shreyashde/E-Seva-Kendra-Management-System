package com.example.E_seva_kendra.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.E_seva_kendra.repository.DocumentRepository;

@Service
public class DocumentCleanupService {

    @Autowired
    private DocumentRepository documentRepository;

    // daily run hoga
    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteOldDocuments(){

        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);

        documentRepository.deleteDocumentsOlderThan(sixMonthsAgo);

        System.out.println("Old documents deleted automatically");

    }
}