package com.termux.app.ui.termius;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.shared.termux.TermuxConstants;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Termius-inspired Terminal Appearance & Controls Helper.
 * Handles live font size adjustments and 10 built-in color themes.
 */
public final class TermiusThemeFontHelper {

    public static class TerminalTheme {
        public final String name;
        public final String bg;
        public final String fg;
        public final String cursor;
        public final String[] colors; // 16 ANSI colors

        public TerminalTheme(String name, String bg, String fg, String cursor, String[] colors) {
            this.name = name;
            this.bg = bg;
            this.fg = fg;
            this.cursor = cursor;
            this.colors = colors;
        }
    }

    private static final List<TerminalTheme> THEMES = new ArrayList<>();

    static {
        // 1. Termius Dark
        THEMES.add(new TerminalTheme("Termius Dark", "#121526", "#EEFFFF", "#22D3EE", new String[]{
            "#16192B", "#FF5370", "#C3E88D", "#FFCB6B", "#82AAFF", "#C792EA", "#89DDFF", "#EEFFFF",
            "#434758", "#FF5370", "#C3E88D", "#FFCB6B", "#82AAFF", "#C792EA", "#89DDFF", "#FFFFFF"
        }));

        // 2. Termius Light
        THEMES.add(new TerminalTheme("Termius Light", "#F8FAFC", "#0F172A", "#0284C7", new String[]{
            "#E2E8F0", "#DC2626", "#16A34A", "#CA8A04", "#2563EB", "#9333EA", "#0891B2", "#0F172A",
            "#94A3B8", "#EF4444", "#22C55E", "#EAB308", "#3B82F6", "#A855F7", "#06B6D4", "#020617"
        }));

        // 3. Flexoki Dark
        THEMES.add(new TerminalTheme("Flexoki Dark", "#100F0F", "#CECDC3", "#DA702C", new String[]{
            "#100F0F", "#AF3029", "#66800B", "#AD8301", "#205EA6", "#5E409D", "#24837B", "#CECDC3",
            "#575653", "#D14D41", "#879A39", "#D0A215", "#4385BE", "#8B7EC8", "#3AA99F", "#FFFCF0"
        }));

        // 4. Flexoki Light
        THEMES.add(new TerminalTheme("Flexoki Light", "#FFFCF0", "#100F0F", "#AF3029", new String[]{
            "#FFFCF0", "#AF3029", "#66800B", "#AD8301", "#205EA6", "#5E409D", "#24837B", "#100F0F",
            "#B7B5AC", "#D14D41", "#879A39", "#D0A215", "#4385BE", "#8B7EC8", "#3AA99F", "#100F0F"
        }));

        // 5. Dracula
        THEMES.add(new TerminalTheme("Dracula", "#282A36", "#F8F8F2", "#FF79C6", new String[]{
            "#21222C", "#FF5555", "#50FA7B", "#F1FA8C", "#BD93F9", "#FF79C6", "#8BE9FD", "#F8F8F2",
            "#6272A4", "#FF6E6E", "#69FF94", "#FFFFA5", "#D6ACFF", "#FF92DF", "#A4FFFF", "#FFFFFF"
        }));

        // 6. Gruvbox Dark
        THEMES.add(new TerminalTheme("Gruvbox Dark", "#282828", "#EBDBB2", "#FE8019", new String[]{
            "#282828", "#CC241D", "#98971A", "#D79921", "#458588", "#B16286", "#689D6A", "#A89984",
            "#928374", "#FB4934", "#B8BB26", "#FABD2F", "#83A598", "#D3869B", "#8EC07C", "#EBDBB2"
        }));

        // 7. Nord
        THEMES.add(new TerminalTheme("Nord", "#2E3440", "#ECEFF4", "#88C0D0", new String[]{
            "#3B4252", "#BF616A", "#A3BE8C", "#EBCB8B", "#81A1C1", "#B48EAD", "#88C0D0", "#E5E9F0",
            "#4C566A", "#BF616A", "#A3BE8C", "#EBCB8B", "#81A1C1", "#B48EAD", "#8FBCBB", "#ECEFF4"
        }));

        // 8. Solarized Dark
        THEMES.add(new TerminalTheme("Solarized Dark", "#002B36", "#839496", "#2AA198", new String[]{
            "#073642", "#DC322F", "#859900", "#B58900", "#268BD2", "#D33682", "#2AA198", "#EEE8D5",
            "#002B36", "#CB4B16", "#586E75", "#657B83", "#839496", "#6C71C4", "#93A1A1", "#FDF6E3"
        }));

        // 9. Solarized Light
        THEMES.add(new TerminalTheme("Solarized Light", "#FDF6E3", "#657B83", "#2AA198", new String[]{
            "#EEE8D5", "#DC322F", "#859900", "#B58900", "#268BD2", "#D33682", "#2AA198", "#073642",
            "#FDF6E3", "#CB4B16", "#93A1A1", "#839496", "#657B83", "#6C71C4", "#586E75", "#002B36"
        }));

        // 10. Monokai
        THEMES.add(new TerminalTheme("Monokai", "#272822", "#F8F8F2", "#F92672", new String[]{
            "#272822", "#F92672", "#A6E22E", "#E6DB74", "#66D9EF", "#FD971F", "#AE81FF", "#F8F8F2",
            "#75715E", "#F92672", "#A6E22E", "#E6DB74", "#66D9EF", "#FD971F", "#AE81FF", "#F8F8F2"
        }));
    }

    public static void showTerminalControlsDialog(@NonNull TermuxActivity activity) {
        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_termius_terminal_controls, null);
        dialog.setContentView(view);

        ImageButton btnClose = view.findViewById(R.id.btn_close_controls);
        btnClose.setOnClickListener(v -> dialog.dismiss());

        // Font Size handling
        TextView tvFontSize = view.findViewById(R.id.tv_font_size_display);
        MaterialButton btnDecrease = view.findViewById(R.id.btn_font_decrease);
        MaterialButton btnIncrease = view.findViewById(R.id.btn_font_increase);

        final int[] currentSize = new int[]{activity.getPreferences().getFontSize()};
        tvFontSize.setText(currentSize[0] + " pt");

        btnDecrease.setOnClickListener(v -> {
            if (currentSize[0] > 8) {
                currentSize[0] -= 1;
                applyFontSize(activity, currentSize[0], tvFontSize);
            }
        });

        btnIncrease.setOnClickListener(v -> {
            if (currentSize[0] < 36) {
                currentSize[0] += 1;
                applyFontSize(activity, currentSize[0], tvFontSize);
            }
        });

        // Theme list population
        LinearLayout themesContainer = view.findViewById(R.id.layout_themes_container);
        LayoutInflater inflater = LayoutInflater.from(activity);

        for (TerminalTheme theme : THEMES) {
            View itemView = inflater.inflate(R.layout.item_termius_theme, themesContainer, false);
            View swatchBg = itemView.findViewById(R.id.swatch_bg);
            View swatchFg = itemView.findViewById(R.id.swatch_fg);
            View swatchAccent = itemView.findViewById(R.id.swatch_accent);
            TextView tvName = itemView.findViewById(R.id.tv_theme_name);

            try {
                swatchBg.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(theme.bg)));
                swatchFg.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(theme.fg)));
                swatchAccent.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(theme.cursor)));
            } catch (Exception ignored) {}

            tvName.setText(theme.name);

            itemView.setOnClickListener(v -> {
                applyTheme(activity, theme);
                Toast.makeText(activity, "Applied: " + theme.name, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            });

            themesContainer.addView(itemView);
        }

        // Action Buttons
        MaterialButton btnKeys = view.findViewById(R.id.btn_open_key_customizer);
        btnKeys.setOnClickListener(v -> {
            dialog.dismiss();
            TermiusCustomizeKeysHelper.showCustomizeDialog(activity);
        });

        MaterialButton btnSnippets = view.findViewById(R.id.btn_open_snippets);
        btnSnippets.setOnClickListener(v -> {
            dialog.dismiss();
            TermiusSnippetsHelper.showSnippetsDialog(activity);
        });

        dialog.show();
    }

    private static void applyFontSize(@NonNull TermuxActivity activity, int newSize, @NonNull TextView tvDisplay) {
        activity.getPreferences().setFontSize(newSize);
        if (activity.getTerminalView() != null) {
            activity.getTerminalView().setTextSize(newSize);
        }
        tvDisplay.setText(newSize + " pt");
    }

    public static void applyTheme(@NonNull TermuxActivity activity, @NonNull TerminalTheme theme) {
        try {
            File propFile = TermuxConstants.TERMUX_COLOR_PROPERTIES_FILE;
            File parent = propFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try (PrintWriter writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(propFile), StandardCharsets.UTF_8))) {
                writer.println("# Termius Modern Theme - " + theme.name);
                writer.println("background=" + theme.bg);
                writer.println("foreground=" + theme.fg);
                writer.println("cursor=" + theme.cursor);
                for (int i = 0; i < theme.colors.length; i++) {
                    writer.println("color" + i + "=" + theme.colors[i]);
                }
                writer.flush();
            }

            // Trigger reload in Terminal
            if (activity.getTermuxTerminalSessionClient() != null) {
                activity.getTermuxTerminalSessionClient().checkForFontAndColors();
            }
            if (activity.getTerminalView() != null) {
                activity.getTerminalView().onScreenUpdated();
            }
        } catch (Exception e) {
            Toast.makeText(activity, "Failed to apply theme: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
