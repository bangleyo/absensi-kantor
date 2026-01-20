package com.auratrack.engine.attendancesystem.helper;

import com.auratrack.engine.attendancesystem.entity.Attendance;
import com.auratrack.engine.attendancesystem.entity.ClassSession;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelHelper {
    public static ByteArrayInputStream attendanceToExcel(List<Attendance> attendances) {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Kehadiran Mahasiswa");

            // 1. BUAT STYLE BOLD
            CellStyle boldStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            boldStyle.setFont(font);

            int currentRow = 0;

            if (!attendances.isEmpty()) {
                ClassSession classSession = attendances.get(0).getClassSession();

                // Info Sesi dengan Bold pada Label
                String[][] info = {
                        {"Mata Kuliah:", classSession.getCourse().getName()},
                        {"Pengajar:", classSession.getLecturer()},
                        {"Lokasi Sesi:", classSession.getPlace()},
                        {"Waktu Sesi:", ClassSessionHelper.getTimeRange(classSession.getStartTime(), classSession.getEndTime())}
                };

                for (String[] data : info) {
                    Row row = sheet.createRow(currentRow++);

                    // Cell Label (Bold)
                    Cell labelCell = row.createCell(0);
                    labelCell.setCellValue(data[0]);
                    labelCell.setCellStyle(boldStyle);

                    // Cell Value (Normal)
                    row.createCell(1).setCellValue(data[1]);
                }

                currentRow++; // Baris kosong
            }

            // 2. HEADER TABEL (Juga dibuat Bold)
            Row headerRow = sheet.createRow(currentRow++);
            String[] columns = {"Nama", "NIM", "Waktu Absen", "Lokasi Valid?"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(boldStyle); // Set bold untuk header tabel
            }

            // 3. DATA MAHASISWA
            for (Attendance attendance : attendances) {
                Row row = sheet.createRow(currentRow++);
                row.createCell(0).setCellValue(attendance.getStudent().getName());
                row.createCell(1).setCellValue(attendance.getStudent().getNim());
                row.createCell(2).setCellValue(ClassSessionHelper.formatAttendanceTimestamp(attendance.getTimestamp()));
                row.createCell(3).setCellValue(attendance.getValid() ? "YA" : "TIDAK");
            }

            // Auto-size kolom agar rapi
            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("Gagal export ke Excel: " + e.getMessage());
        }
    }
}
