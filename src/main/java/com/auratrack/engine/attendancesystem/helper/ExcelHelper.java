package com.auratrack.engine.attendancesystem.helper;

import com.auratrack.engine.attendancesystem.entity.DailyAttendance;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExcelHelper {

    // Formatter untuk Tanggal dan Jam agar tampilan rapi
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public static ByteArrayInputStream attendanceToExcel(List<DailyAttendance> attendances) {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Laporan Absensi Karyawan");

            // 1. BUAT STYLE
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);

            // Style untuk Cell biasa (optional)
            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);

            int currentRow = 0;

            // 2. HEADER TABEL
            Row headerRow = sheet.createRow(currentRow++);
            String[] columns = {
                    "No",
                    "Tanggal",
                    "NIK",
                    "Nama Karyawan",
                    "Departemen",
                    "Jam Masuk",
                    "Lokasi Masuk",
                    "Jam Pulang",
                    "Lokasi Pulang",
                    "Catatan"
            };

            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            // 3. ISI DATA
            int rowNum = 1;
            for (DailyAttendance item : attendances) {
                Row row = sheet.createRow(currentRow++);

                // Col 0: No
                createCell(row, 0, String.valueOf(rowNum++), dataStyle);

                // Col 1: Tanggal
                String dateStr = item.getAttendanceDate() != null ?
                        item.getAttendanceDate().format(DATE_FORMATTER) : "-";
                createCell(row, 1, dateStr, dataStyle);

                // Col 2-4: Data Karyawan (Null Safety)
                if (item.getEmployee() != null) {
                    createCell(row, 2, item.getEmployee().getEmployeeCode(), dataStyle);
                    createCell(row, 3, item.getEmployee().getFullName(), dataStyle); // Note: Pastikan field fullName string
                    createCell(row, 4, item.getEmployee().getDepartment(), dataStyle);
                } else {
                    createCell(row, 2, "-", dataStyle);
                    createCell(row, 3, "Unknown", dataStyle);
                    createCell(row, 4, "-", dataStyle);
                }

                // Col 5: Jam Masuk
                String inTime = item.getClockInTime() != null ?
                        item.getClockInTime().format(TIME_FORMATTER) : "-";
                createCell(row, 5, inTime, dataStyle);

                // Col 6: Lokasi Masuk
                String inLoc = (item.getClockInLatitude() != null) ?
                        item.getClockInLatitude() + ", " + item.getClockInLongitude() : "-";
                createCell(row, 6, inLoc, dataStyle);

                // Col 7: Jam Pulang
                String outTime = item.getClockOutTime() != null ?
                        item.getClockOutTime().format(TIME_FORMATTER) : "Belum Pulang";
                createCell(row, 7, outTime, dataStyle);

                // Col 8: Lokasi Pulang
                String outLoc = (item.getClockOutLatitude() != null) ?
                        item.getClockOutLatitude() + ", " + item.getClockOutLongitude() : "-";
                createCell(row, 8, outLoc, dataStyle);

                // Col 9: Catatan
                createCell(row, 9, item.getNotes() != null ? item.getNotes() : "-", dataStyle);
            }

            // 4. AUTO SIZE COLUMN
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());

        } catch (IOException e) {
            throw new RuntimeException("Gagal export ke Excel: " + e.getMessage());
        }
    }

    // Helper kecil untuk membuat cell dengan style
    private static void createCell(Row row, int colIndex, String value, CellStyle style) {
        Cell cell = row.createCell(colIndex);
        cell.setCellValue(value);
        cell.setCellStyle(style);
    }
}