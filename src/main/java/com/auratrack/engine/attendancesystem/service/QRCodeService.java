package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.entity.QrToken;
import com.google.zxing.WriterException;
import org.springframework.core.io.Resource;

import java.awt.image.BufferedImage;
import java.io.IOException;

public interface QRCodeService {
    Resource generateQRDownload(String kode, int width, int height) throws WriterException, IOException;
    String generateFilename(String kode);
    QrToken getCurrentToken();
    QrToken regenerateToken();
}
