package com.auratrack.engine.attendancesystem.helper;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ClassSessionHelper {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private static final DateTimeFormatter FULL_DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy HH:mm", new Locale("id", "ID"));

    public static String formatAttendanceTimestamp(LocalDateTime timestamp) {
        if (timestamp == null) return "";
        return timestamp.format(FULL_DATE_TIME_FORMATTER);
    }

    public static String formatStartTime(LocalDateTime startTime) {
        return startTime.format(TIME_FORMATTER); // "08:00"
    }

    public static String formatEndTime(LocalDateTime endTime) {
        return endTime.format(TIME_FORMATTER); // "10:00"
    }

    public static String calculateDuration(LocalDateTime startTime, LocalDateTime endTime) {
        Duration duration = Duration.between(startTime, endTime);
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();
        return String.format("%02d:%02d", hours, minutes); // "02:00"
    }

    public static String getTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        return formatStartTime(startTime) + " - " + formatEndTime(endTime); // "08:00 - 10:00"
    }

    public static boolean isTimeExpiredAbsent(LocalDateTime endTime) {
        LocalTime nowTime = LocalTime.now();
        LocalTime endTimeOnly = endTime.toLocalTime();
        return nowTime.isAfter(endTimeOnly);
    }

    public static String formatEnrolledDate(LocalDateTime enrolledAt) {
        return formatDateTime(enrolledAt);
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return dateTime.format(DATE_TIME_FORMATTER);
    }
}
