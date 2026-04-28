package com.example.E_seva_kendra.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.E_seva_kendra.model.Document;

import jakarta.transaction.Transactional;

public interface DocumentRepository extends JpaRepository<Document,Long>{

 List<Document> findByOrderId(Long orderId);
//delete old documents
 @Modifying
 @Transactional
 @Query("DELETE FROM Document d WHERE d.createdAt < :date")
 void deleteDocumentsOlderThan(LocalDateTime date);

}