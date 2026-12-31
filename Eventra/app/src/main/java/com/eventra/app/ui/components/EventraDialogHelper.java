package com.eventra.app.ui.components;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.TextView;

import com.eventra.app.R;
import com.google.android.material.button.MaterialButton;

/**
 * Reusable styled alert dialog helper for Eventra.
 */
public final class EventraDialogHelper {

    private EventraDialogHelper() {
    }

    public static void showAlert(
            Context context,
            String title,
            String message,
            String positiveText,
            String negativeText,
            Runnable onPositive
    ) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        View view = LayoutInflater.from(context).inflate(R.layout.dialog_eventra_alert, null);
        dialog.setContentView(view);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        TextView tvTitle = view.findViewById(R.id.tvDialogTitle);
        TextView tvMessage = view.findViewById(R.id.tvDialogMessage);
        MaterialButton btnPositive = view.findViewById(R.id.btnDialogPositive);
        MaterialButton btnNegative = view.findViewById(R.id.btnDialogNegative);

        tvTitle.setText(title);
        tvMessage.setText(message);
        btnPositive.setText(positiveText != null ? positiveText : "OK");

        if (negativeText == null) {
            btnNegative.setVisibility(View.GONE);
        } else {
            btnNegative.setText(negativeText);
            btnNegative.setOnClickListener(v -> dialog.dismiss());
        }

        btnPositive.setOnClickListener(v -> {
            dialog.dismiss();
            if (onPositive != null) {
                onPositive.run();
            }
        });

        dialog.show();
    }
}
