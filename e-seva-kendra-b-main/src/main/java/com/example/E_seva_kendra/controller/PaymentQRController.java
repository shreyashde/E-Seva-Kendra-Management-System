package com.example.E_seva_kendra.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.E_seva_kendra.model.AppSetting;
import com.example.E_seva_kendra.repository.AppSettingRepository;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentQRController {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private AppSettingRepository appSettingRepository;

    @PostMapping("/upload-qr")
    public ResponseEntity<?> uploadQR(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File is empty");
            }

            String type = file.getContentType();
            if (!(type.equals("image/png") || type.equals("image/jpeg") || type.equals("image/jpg"))) {
                return ResponseEntity.badRequest().body("Only PNG/JPG images allowed");
            }

            if (file.getSize() > 5 * 1024 * 1024) {
                return ResponseEntity.badRequest().body("Image must be less than 5MB");
            }

            // Upload to Cloudinary with fixed public_id so it overwrites previous QR
            Map uploadResult = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap(
                    "folder", "eseva/qr",
                    "public_id", "upi-qr",
                    "overwrite", true,
                    "resource_type", "image"
                )
            );

            String qrUrl = (String) uploadResult.get("secure_url");

            // Save URL to DB
            AppSetting setting = appSettingRepository.findById("QR_URL").orElse(new AppSetting());
            setting.setKey("QR_URL");
            setting.setValue(qrUrl);
            appSettingRepository.save(setting);

            return ResponseEntity.ok("QR Uploaded Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Upload Failed");
        }
    }

    @GetMapping("/qr")
    public String getQR() {
        Optional<AppSetting> setting = appSettingRepository.findById("QR_URL");
        return setting.map(AppSetting::getValue).orElse("");
    }
}
