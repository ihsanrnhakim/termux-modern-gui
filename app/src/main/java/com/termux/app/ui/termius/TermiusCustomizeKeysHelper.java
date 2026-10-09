package com.termux.app.ui.termius;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.shared.termux.TermuxConstants;
import com.termux.shared.termux.settings.properties.TermuxPropertyConstants;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;
import java.util.concurrent.Executors;

public final class TermiusCustomizeKeysHelper {

    public static final String PRESET_TERMIUS_MODERN =
        "[['ESC', 'TAB', 'ALT', 'CTRL', 'LEFT', 'UP', 'DOWN', 'RIGHT', 'HOME', 'END']]";

    public static final String PRESET_TERMIUS_DUAL_ROW =
        "[['ESC', 'CTRL', 'ALT', 'TAB', 'SNIPPETS', 'HISTORY', 'CUSTOMIZE', 'UP', 'DOWN'], ['/', '-', '|', '~', '\"', 'LEFT', 'RIGHT', 'ENTER', 'MORE']]";

    public static final String PRESET_TMUX_VIM =
        "[['ESC', 'CTRL', 'ALT', 'TAB', 'SNIPPETS', 'HISTORY', 'CUSTOMIZE', 'UP', 'DOWN'], [':', '/', '~', '%', '\"', '|', 'LEFT', 'RIGHT', 'ENTER', 'MORE']]";

    public static final String PRESET_CLASSIC =
        "[['ESC', 'TAB', 'CTRL', 'ALT', 'UP', 'DOWN'], ['LEFT', 'RIGHT', 'HOME', 'END', 'PGUP', 'PGDN']]";

    private TermiusCustomizeKeysHelper() {}

    public static void showCustomizeDialog(@NonNull TermuxActivity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) return;

        Dialog dialog = new Dialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_termius_customize_keys, null);
        dialog.setContentView(view);

        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etCustomJson = view.findViewById(R.id.et_custom_keys_json);
        View btnPresetTermius = view.findViewById(R.id.btn_preset_termius);
        View btnPresetDual = view.findViewById(R.id.btn_preset_dual_row);
        View btnPresetTmux = view.findViewById(R.id.btn_preset_tmux_vim);
        View btnPresetClassic = view.findViewById(R.id.btn_preset_classic);
        View btnClose = view.findViewById(R.id.btn_close_customize);
        View btnCancel = view.findViewById(R.id.btn_cancel_customize);
        View btnApply = view.findViewById(R.id.btn_apply_customize);

        btnClose.setOnClickListener(v -> dialog.dismiss());
        btnCancel.setOnClickListener(v -> dialog.dismiss());

        // Load current extra-keys value
        String currentKeys = (String) activity.getProperties().getInternalPropertyValue(TermuxPropertyConstants.KEY_EXTRA_KEYS, true);
        if (!TextUtils.isEmpty(currentKeys)) {
            etCustomJson.setText(currentKeys);
        } else {
            etCustomJson.setText(PRESET_TERMIUS_MODERN);
        }

        btnPresetTermius.setOnClickListener(v -> etCustomJson.setText(PRESET_TERMIUS_MODERN));
        btnPresetDual.setOnClickListener(v -> etCustomJson.setText(PRESET_TERMIUS_DUAL_ROW));
        btnPresetTmux.setOnClickListener(v -> etCustomJson.setText(PRESET_TMUX_VIM));
        btnPresetClassic.setOnClickListener(v -> etCustomJson.setText(PRESET_CLASSIC));

        btnApply.setOnClickListener(v -> {
            String newKeys = etCustomJson.getText().toString().trim();
            if (TextUtils.isEmpty(newKeys)) {
                Toast.makeText(activity, "Keys definition cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            saveAndApplyProperties(activity, newKeys);
            dialog.dismiss();
        });

        dialog.show();
    }

    private static void saveAndApplyProperties(TermuxActivity activity, String extraKeysJson) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                File propFile = new File(TermuxConstants.TERMUX_PROPERTIES_PRIMARY_FILE_PATH);
                File parent = propFile.getParentFile();
                if (parent != null && !parent.exists()) {
                    parent.mkdirs();
                }

                Properties props = new Properties();
                if (propFile.exists()) {
                    try (FileInputStream fis = new FileInputStream(propFile)) {
                        props.load(fis);
                    } catch (Exception ignored) {}
                }

                props.setProperty(TermuxPropertyConstants.KEY_EXTRA_KEYS, extraKeysJson);

                try (FileOutputStream fos = new FileOutputStream(propFile)) {
                    props.store(fos, "Termux & Termius Extra Keys Configuration");
                }

                activity.runOnUiThread(() -> {
                    activity.reloadProperties();
                    Toast.makeText(activity, "Extra keys updated", Toast.LENGTH_SHORT).show();
                });
            } catch (Exception e) {
                activity.runOnUiThread(() -> {
                    Toast.makeText(activity, "Error saving keys: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }
}
