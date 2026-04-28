package com.example.E_seva_kendra.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="documents")
public class Document {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private Long orderId;

 private String documentType;

 private String fileName;

 private String fileUrl;
 

 private LocalDateTime createdAt = LocalDateTime.now();

 public LocalDateTime getCreatedAt() {
	return createdAt;
}

 public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
 }

 public Long getId() { return id; }

 public Long getOrderId() { return orderId; }

 public String getDocumentType() { return documentType; }

 public String getFileName() { return fileName; }

 public String getFileUrl() { return fileUrl; }

 public void setId(Long id) { this.id = id; }

 public void setOrderId(Long orderId) { this.orderId = orderId; }

 public void setDocumentType(String documentType) { this.documentType = documentType; }

 public void setFileName(String fileName) { this.fileName = fileName; }

 public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
}