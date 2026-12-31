package com.eventra.app.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Helper class for formatting dates, times, and timestamps.
 */
public final class DateTimeFormatterHelper {

    private static final String DATE_PATTERN = "MMM dd, yyyy";
    private static final String TIME_PATTERN = "hh:mm a";
    private static final String DATE_TIME_PATTERN = "MMM dd, yyyy • hh:mm a";

    private DateTimeFormatterHelper() {
    }

    public static String formatDate(long timestampMillis) {
        return new SimpleDateFormat(DATE_PATTERN, Locale.getDefault()).format(new Date(timestampMillis));
    }

    public static String formatTime(long timestampMillis) {
        return new SimpleDateFormat(TIME_PATTERN, Locale.getDefault()).format(new Date(timestampMillis));
    }

    public static String formatDateTime(long timestampMillis) {
        return new SimpleDateFormat(DATE_TIME_PATTERN, Locale.getDefault()).format(new Date(timestampMillis));
    }

    public static String formatRelativeTime(long timestampMillis) {
        long diff = System.currentTimeMillis() - timestampMillis;
        long minutes = diff / (60 * 1000);
        long hours = minutes / 60;
        long days = hours / 24;

        if (minutes < 1) {
            return "Just now";
        } else if (minutes < 60) {
            return minutes + "m ago";
        } else if (hours < 24) {
            return hours + "h ago";
        } else {
            return days + "d ago";
        }
    }
}
