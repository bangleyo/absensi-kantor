package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.service.QRCodeService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
@Slf4j
public class QRCodeServiceImpl implements QRCodeService {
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
