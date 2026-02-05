package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.entity.QrToken;
import com.auratrack.engine.attendancesystem.repository.QrTokenRepository;
import com.auratrack.engine.attendancesystem.service.QRCodeService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class QRCodeServiceImpl implements QRCodeService {
    private final QrTokenRepository qrTokenRepository;

    @Override
    public QrToken getCurrentToken() {
        // Mengembalikan null jika tidak ditemukan, Controller yang akan handle response 404
        return qrTokenRepository.findTopByOrderByCreatedAtDesc().orElse(null);
    }

    @Override
    @Transactional
    public QrToken regenerateToken() {
        QrToken qrToken = qrTokenRepository.findTopByOrderByCreatedAtDesc().orElse(null);
        if (Objects.nonNull(qrToken)) {
            qrToken.setActive(Boolean.FALSE);
        }

        // Logic Bisnis: Generate String Unik
        String randomStr = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String newCode = "OFFICE-" + randomStr;

        // Logic Bisnis: Buat Entity
        QrToken newToken = new QrToken();
        newToken.setTokenCode(newCode);
        newToken.setCreatedAt(LocalDateTime.now());
        newToken.setValidUntil(LocalDateTime.now().plusHours(24)); // Berlaku 24 Jam

        log.info("Generating new Office QR Token: {}", newCode);

        // Simpan ke DB
        return qrTokenRepository.save(newToken);
    }

    @Override
    public Resource generateQRDownload(String kode, int width, int height) throws WriterException, IOException {
        BufferedImage qrImage = generateQRImage(kode, width, height);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(qrImage, "png", baos);
        byte[] imageBytes = baos.toByteArray();

        ByteArrayResource resource = new ByteArrayResource(imageBytes);
        log.info("QR download ready for kode: {}, size: {} bytes", kode, imageBytes.length);

        return resource;
    }

    public BufferedImage generateQRImage(String kode, int width, int height) throws WriterException {
        log.info("Generating QR for kode: {}", kode);

        QRCodeWriter qrWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrWriter.encode(kode, BarcodeFormat.QR_CODE, width, height);
        return MatrixToImageWriter.toBufferedImage(bitMatrix);
    }

    public String generateFilename(String kode) {
        return "qr_" + kode + ".png";
    }
}
