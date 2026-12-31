package com.eventra.app.firebase;

import android.content.Context;

/**
 * Checks Firebase availability and reports whether the app should run
 * in live Firebase mode or offline SQLite demo mode.
 */
public final class FirebaseHelper {

    private FirebaseHelper() {
    }

    /**
     * Returns true only when FirebaseApp is initialized (i.e., google-services.json
     * is present and the Firebase SDK is configured). Otherwise returns false so
     * Eventra seamlessly falls back to SQLite demo mode.
     */
    public static boolean isFirebaseConfigured(Context context) {
        try {
            Class<?> firebaseAppClass = Class.forName("com.google.firebase.FirebaseApp");
            Object apps = firebaseAppClass.getMethod("getApps", Context.class).invoke(null, context);
            if (apps instanceof java.util.List) {
                return !((java.util.List<?>) apps).isEmpty();
            }
            return false;
        } catch (Exception ignored) {
            return false;
        }
    }

    public static String getActiveModeLabel(Context context) {
        return isFirebaseConfigured(context) ? "Firebase Cloud Mode" : "SQLite Demo Mode (Offline)";
    }
}
