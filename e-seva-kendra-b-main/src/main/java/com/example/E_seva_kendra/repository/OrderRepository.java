package com.example.E_seva_kendra.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.E_seva_kendra.model.Order;

import jakarta.transaction.Transactional;

public interface OrderRepository extends JpaRepository<Order, Long> {
	   long countByStatus(String status);
	   List<Order> findByUserId(Long userId);
	// Delete orders older than given date
	    @Modifying
	    @Transactional
	    @Query("DELETE FROM Order o WHERE o.createdAt < :date")
	    void deleteOrdersOlderThan(LocalDateTime date);
}