package com.example.E_seva_kendra.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.E_seva_kendra.model.Contact;

import jakarta.transaction.Transactional;

public interface ContactRepository extends JpaRepository<Contact, Long> {
	 @Modifying
	    @Transactional
	    @Query("DELETE FROM Contact c WHERE c.createdAt < :date")
	    void deleteContactsOlderThan(LocalDateTime date);

}