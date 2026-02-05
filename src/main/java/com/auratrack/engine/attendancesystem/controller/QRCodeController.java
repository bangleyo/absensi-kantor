package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.response.ErrorResponseDTO;
import com.auratrack.engine.attendancesystem.entity.QrToken;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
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

    @PostMapping("/regenerate")
    public ResponseEntity<?> regenerateQr() {
        try {
            // Panggil Service (Logic generate & simpan DB ada di sana)
            QrToken savedToken = qrCodeService.regenerateToken();

            // Return JSON response sukses
            return GlobalResponseHandler.buildSuccessResponse(
                    savedToken,
                    HttpStatus.OK
            );
        } catch (Exception e) {
            log.error("Gagal generate token baru", e);
            // Return JSON response error
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("GENERATE_FAILED", "Gagal membuat token baru"),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // --- 1. GET CURRENT QR ---
    @GetMapping("/current")
    public ResponseEntity<?> getCurrentQr() {
        // Panggil Service
        QrToken token = qrCodeService.getCurrentToken();

        if (token != null) {
            return GlobalResponseHandler.buildSuccessResponse(token, HttpStatus.OK);
        } else {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("NOT_FOUND", "Belum ada token aktif. Silakan generate baru."),
                    HttpStatus.NOT_FOUND
            );
        }
    }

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
