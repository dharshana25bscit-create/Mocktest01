package com.eventra.app.utils;

import android.text.TextUtils;
import android.util.Patterns;

/**
 * Helper class for validating user inputs in Eventra.
 */
public final class ValidationHelper {

    private ValidationHelper() {
    }

    public static boolean isNotEmpty(String text) {
        return !TextUtils.isEmpty(text) && !text.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return isNotEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches();
    }

    public static boolean isValidPhone(String phone) {
        return isNotEmpty(phone) && phone.trim().length() >= 10 && Patterns.PHONE.matcher(phone.trim()).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isPositiveNumber(int value) {
        return value > 0;
    }

    public static boolean isValidProgress(int percent) {
        return percent >= 0 && percent <= 100;
    }
}
