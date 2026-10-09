package com.termux.shared.termux.interact;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Selection;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.LinearLayout;

public final class TextInputDialogUtils {

    public interface TextSetListener {
        void onTextSet(String text);
    }

    public static void textInput(Activity activity, int titleText, String initialText,
                                 int positiveButtonText, final TextSetListener onPositive,
                                 int neutralButtonText, final TextSetListener onNeutral,
                                 int negativeButtonText, final TextSetListener onNegative,
                                 final DialogInterface.OnDismissListener onDismiss) {
        final EditText input = new EditText(activity);
        input.setSingleLine();
        if (initialText != null) {
            input.setText(initialText);
            Selection.setSelection(input.getText(), initialText.length());
        }

        final AlertDialog[] dialogHolder = new AlertDialog[1];
        input.setImeActionLabel(activity.getResources().getString(positiveButtonText), KeyEvent.KEYCODE_ENTER);
        input.setOnEditorActionListener((v, actionId, event) -> {
            onPositive.onTextSet(input.getText().toString());
            dialogHolder[0].dismiss();
            return true;
        });

        float dipInPixels = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 1, activity.getResources().getDisplayMetrics());

        // Read theme preferences
        android.content.SharedPreferences prefs = activity.getSharedPreferences("terminalcode_theme_prefs", 0);
        String themeId = prefs.getString("active_theme_id", "dark_obsidian");
        int windowBg = android.graphics.Color.parseColor("#0F1117");
        int cardBg = android.graphics.Color.parseColor("#222A3A");
        int cardStroke = android.graphics.Color.parseColor("#33FFFFFF");
        int accent = android.graphics.Color.parseColor("#2979FF");
        int textPrimary = android.graphics.Color.parseColor("#FFFFFF");
        int textSecondary = android.graphics.Color.parseColor("#A0AEC0");

        if ("light_crystal".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#FFFFFF");
            cardBg = android.graphics.Color.parseColor("#F4F6F9");
            cardStroke = android.graphics.Color.parseColor("#E2E8F0");
            accent = android.graphics.Color.parseColor("#2563EB");
            textPrimary = android.graphics.Color.parseColor("#0F172A");
            textSecondary = android.graphics.Color.parseColor("#475569");
        } else if ("cyberpunk_neon".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#0B0813");
            cardBg = android.graphics.Color.parseColor("#1F1538");
            cardStroke = android.graphics.Color.parseColor("#4D00E5FF");
            accent = android.graphics.Color.parseColor("#00E5FF");
            textPrimary = android.graphics.Color.parseColor("#F3F0FF");
            textSecondary = android.graphics.Color.parseColor("#A397C8");
        } else if ("emerald_forest".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#07120D");
            cardBg = android.graphics.Color.parseColor("#10291D");
            cardStroke = android.graphics.Color.parseColor("#4000E676");
            accent = android.graphics.Color.parseColor("#00E676");
            textPrimary = android.graphics.Color.parseColor("#E8F5E9");
            textSecondary = android.graphics.Color.parseColor("#81C784");
        } else if ("sunset_amber".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#140E0A");
            cardBg = android.graphics.Color.parseColor("#2C1A11");
            cardStroke = android.graphics.Color.parseColor("#4DFF9100");
            accent = android.graphics.Color.parseColor("#FF9100");
            textPrimary = android.graphics.Color.parseColor("#FFF3E0");
            textSecondary = android.graphics.Color.parseColor("#FFB74D");
        } else if ("dracula".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#282A36");
            cardBg = android.graphics.Color.parseColor("#21222C");
            cardStroke = android.graphics.Color.parseColor("#44475A");
            accent = android.graphics.Color.parseColor("#BD93F9");
            textPrimary = android.graphics.Color.parseColor("#F8F8F2");
            textSecondary = android.graphics.Color.parseColor("#6272A4");
        } else if ("one_dark".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#282C34");
            cardBg = android.graphics.Color.parseColor("#21252B");
            cardStroke = android.graphics.Color.parseColor("#3E4451");
            accent = android.graphics.Color.parseColor("#61AFEF");
            textPrimary = android.graphics.Color.parseColor("#ABB2BF");
            textSecondary = android.graphics.Color.parseColor("#5C6370");
        } else if ("nord".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#2E3440");
            cardBg = android.graphics.Color.parseColor("#3B4252");
            cardStroke = android.graphics.Color.parseColor("#4C566A");
            accent = android.graphics.Color.parseColor("#88C0D0");
            textPrimary = android.graphics.Color.parseColor("#ECEFF4");
            textSecondary = android.graphics.Color.parseColor("#D8DEE9");
        } else if ("monokai".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#272822");
            cardBg = android.graphics.Color.parseColor("#1E1F1C");
            cardStroke = android.graphics.Color.parseColor("#3E3D32");
            accent = android.graphics.Color.parseColor("#F92672");
            textPrimary = android.graphics.Color.parseColor("#F8F8F2");
            textSecondary = android.graphics.Color.parseColor("#75715E");
        } else if ("gruvbox".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#282828");
            cardBg = android.graphics.Color.parseColor("#1D2021");
            cardStroke = android.graphics.Color.parseColor("#3C3836");
            accent = android.graphics.Color.parseColor("#FABD2F");
            textPrimary = android.graphics.Color.parseColor("#EBDBB2");
            textSecondary = android.graphics.Color.parseColor("#A89984");
        } else if ("tokyo_night".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#1A1B26");
            cardBg = android.graphics.Color.parseColor("#16161E");
            cardStroke = android.graphics.Color.parseColor("#292E42");
            accent = android.graphics.Color.parseColor("#7AA2F7");
            textPrimary = android.graphics.Color.parseColor("#C0CAF5");
            textSecondary = android.graphics.Color.parseColor("#565F89");
        } else if ("catppuccin".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#1E1E2E");
            cardBg = android.graphics.Color.parseColor("#181825");
            cardStroke = android.graphics.Color.parseColor("#313244");
            accent = android.graphics.Color.parseColor("#CBA6F7");
            textPrimary = android.graphics.Color.parseColor("#CDD6F4");
            textSecondary = android.graphics.Color.parseColor("#6C7086");
        } else if ("cyberpunk".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#0D1117");
            cardBg = android.graphics.Color.parseColor("#161B22");
            cardStroke = android.graphics.Color.parseColor("#30363D");
            accent = android.graphics.Color.parseColor("#00FF66");
            textPrimary = android.graphics.Color.parseColor("#00FF66");
            textSecondary = android.graphics.Color.parseColor("#33FF99");
        } else if ("solarized_dark".equals(themeId)) {
            windowBg = android.graphics.Color.parseColor("#002B36");
            cardBg = android.graphics.Color.parseColor("#073642");
            cardStroke = android.graphics.Color.parseColor("#586E75");
            accent = android.graphics.Color.parseColor("#268BD2");
            textPrimary = android.graphics.Color.parseColor("#93A1A1");
            textSecondary = android.graphics.Color.parseColor("#657B83");
        }

        int paddingH = Math.round(20 * dipInPixels);
        int paddingV = Math.round(18 * dipInPixels);

        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setLayoutParams(new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        layout.setPadding(paddingH, paddingV, paddingH, Math.round(14 * dipInPixels));

        android.graphics.drawable.GradientDrawable dialogBg = new android.graphics.drawable.GradientDrawable();
        dialogBg.setCornerRadius(18 * dipInPixels);
        dialogBg.setColor(windowBg);
        dialogBg.setStroke(Math.round(1.5f * dipInPixels), cardStroke);
        layout.setBackground(dialogBg);

        android.widget.TextView tvTitle = new android.widget.TextView(activity);
        tvTitle.setText(titleText);
        tvTitle.setTextColor(textPrimary);
        tvTitle.setTextSize(17.5f);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setPadding(0, 0, 0, Math.round(14 * dipInPixels));
        layout.addView(tvTitle);

        android.graphics.drawable.GradientDrawable inputBg = new android.graphics.drawable.GradientDrawable();
        inputBg.setCornerRadius(10 * dipInPixels);
        inputBg.setColor(cardBg);
        inputBg.setStroke(Math.round(1.5f * dipInPixels), accent);
        input.setBackground(inputBg);
        input.setTextColor(textPrimary);
        input.setHintTextColor(textSecondary);
        input.setPadding(Math.round(12 * dipInPixels), Math.round(10 * dipInPixels), Math.round(12 * dipInPixels), Math.round(10 * dipInPixels));
        layout.addView(input);

        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
            .setView(layout)
            .setPositiveButton(positiveButtonText, (d, whichButton) -> onPositive.onTextSet(input.getText().toString()));

        if (onNeutral != null) {
            builder.setNeutralButton(neutralButtonText, (dialog, which) -> onNeutral.onTextSet(input.getText().toString()));
        }

        if (onNegative == null) {
            builder.setNegativeButton(android.R.string.cancel, null);
        } else {
            builder.setNegativeButton(negativeButtonText, (dialog, which) -> onNegative.onTextSet(input.getText().toString()));
        }

        if (onDismiss != null)
            builder.setOnDismissListener(onDismiss);

        final int finalAccent = accent;
        final int finalTextSecondary = textSecondary;
        dialogHolder[0] = builder.create();
        dialogHolder[0].setCanceledOnTouchOutside(false);
        if (dialogHolder[0].getWindow() != null) {
            dialogHolder[0].getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
        }
        dialogHolder[0].setOnShowListener(d -> {
            android.widget.Button pos = dialogHolder[0].getButton(DialogInterface.BUTTON_POSITIVE);
            if (pos != null) {
                pos.setTextColor(finalAccent);
                pos.setTypeface(null, android.graphics.Typeface.BOLD);
            }
            android.widget.Button neg = dialogHolder[0].getButton(DialogInterface.BUTTON_NEGATIVE);
            if (neg != null) {
                neg.setTextColor(finalTextSecondary);
            }
            android.widget.Button neu = dialogHolder[0].getButton(DialogInterface.BUTTON_NEUTRAL);
            if (neu != null) {
                neu.setTextColor(finalTextSecondary);
            }
        });
        dialogHolder[0].show();
    }

}
