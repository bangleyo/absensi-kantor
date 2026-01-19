package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.service.QRCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/qr")
@RequiredArgsConstructor
@Slf4j
public class QRCodeController {

    private final QRCodeService qrCodeService;

    @GetMapping("/download/{kode}")
    public ResponseEntity<Resource> downloadQR(
            @PathVariable String kode,
            @RequestParam(defaultValue = "300") int size) {

        try {
            Resource qrResource = qrCodeService.generateQRDownload(kode, size, size);
            String filename = qrCodeService.generateFilename(kode);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.IMAGE_PNG)
                    .contentLength(qrResource.contentLength())
                    .body(qrResource);
        } catch (Exception e) {
            log.error("Failed to download QR for kode: {}", kode, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
