package com.example.E_seva_kendra.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.E_seva_kendra.model.Document;
import com.example.E_seva_kendra.model.Order;
import com.example.E_seva_kendra.model.Payment;
import com.example.E_seva_kendra.repository.DocumentRepository;
import com.example.E_seva_kendra.repository.OrderRepository;
import com.example.E_seva_kendra.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private Cloudinary cloudinary;

    public String confirmPayment(Long userId,
            String name,
            String mobile,
            String serviceName,
            String extraData,
            Double amount,
            MultipartFile screenshot,
            MultipartFile[] documents,
            String[] documentTypes) {

        try {

            // UPLOAD SCREENSHOT TO CLOUDINARY
            Map uploadResult = cloudinary.uploader().upload(
                screenshot.getBytes(),
                ObjectUtils.asMap(
                    "folder", "eseva/screenshots",
                    "resource_type", "auto"
                )
            );
            String screenshotUrl = (String) uploadResult.get("secure_url");

            // SAVE ORDER
            Order order = new Order();
            order.setUserId(userId);
            order.setName(name);
            order.setMobile(mobile);
            order.setServiceName(serviceName);
            order.setExtraData(extraData);
            order.setStatus("Pending");

            Order savedOrder = orderRepository.save(order);

            // SAVE PAYMENT
            Payment payment = new Payment();
            payment.setOrderId(savedOrder.getId());
            payment.setUserId(userId);
            payment.setName(name);
            payment.setServiceName(serviceName);
            payment.setAmount(amount);
            payment.setScreenshot(screenshotUrl);
            payment.setPaymentStatus("Success");

            paymentRepository.save(payment);

            // UPLOAD DOCUMENTS TO CLOUDINARY
            if (documents != null) {
                for (int i = 0; i < documents.length; i++) {

                    MultipartFile file = documents[i];
                    if (file == null || file.isEmpty() || "placeholder.txt".equals(file.getOriginalFilename())) continue;

                    Map docUpload = cloudinary.uploader().upload(
                        file.getBytes(),
                        ObjectUtils.asMap(
                            "folder", "eseva/documents",
                            "resource_type", "auto"
                        )
                    );
                    String fileUrl = (String) docUpload.get("secure_url");
                    String fileName = file.getOriginalFilename();

                    Document doc = new Document();
                    doc.setOrderId(savedOrder.getId());
                    String docType = (documentTypes != null && i < documentTypes.length) ? documentTypes[i] : fileName;
                    doc.setDocumentType(docType);
                    doc.setFileName(fileName);
                    doc.setFileUrl(fileUrl);

                    documentRepository.save(doc);
                }
            }

            // CREATE NOTIFICATION
            notificationService.createNotification(
                userId,
                savedOrder.getId(),
                "Payment Successful",
                "Your payment for " + serviceName + " has been received successfully.",
                "payment"
            );

            return "Order Placed Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Payment Failed";
        }
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Double getTodayEarnings() {
        Double total = paymentRepository.getTodayEarnings();
        return total == null ? 0.0 : total;
    }

    public List<Payment> getPaymentsByUserId(Long userId) {
        return paymentRepository.findByUserId(userId);
    }
}
