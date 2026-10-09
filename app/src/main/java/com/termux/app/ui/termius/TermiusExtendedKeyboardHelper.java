package com.termux.app.ui.termius;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.terminal.TerminalSession;
import com.termux.view.TerminalView;

public final class TermiusExtendedKeyboardHelper {

    private TermiusExtendedKeyboardHelper() {}

    public static void showExtendedKeyboard(@NonNull TermuxActivity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) return;

        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_termius_extended_keyboard, null);
        dialog.setContentView(view);

        View btnCustomize = view.findViewById(R.id.btn_extended_customize);
        View btnClose = view.findViewById(R.id.btn_close_extended);
        LinearLayout container = view.findViewById(R.id.container_extended_grid);

        btnClose.setOnClickListener(v -> dialog.dismiss());
        btnCustomize.setOnClickListener(v -> {
            dialog.dismiss();
            TermiusCustomizeKeysHelper.showCustomizeDialog(activity);
        });

        // 1. Navigation & Modifiers
        addSection(activity, container, "NAVIGATION", new KeyDef[] {
            new KeyDef("ESC", "\u001b"),
            new KeyDef("TAB", "\t"),
            new KeyDef("HOME", "\u001b[1~"),
            new KeyDef("END", "\u001b[4~"),
            new KeyDef("PGUP", "\u001b[5~"),
            new KeyDef("PGDN", "\u001b[6~"),
            new KeyDef("INS", "\u001b[2~"),
            new KeyDef("DEL", "\u001b[3~")
        });

        // 2. Tmux & Shortcuts
        addSection(activity, container, "TMUX SHORTCUTS", new KeyDef[] {
            new KeyDef("tmux", "tmux\n"),
            new KeyDef("split |", "\u0002%"),
            new KeyDef("split -", "\u0002\""),
            new KeyDef("next pane", "\u0002o"),
            new KeyDef("zoom", "\u0002z"),
            new KeyDef("kill pane", "\u0002x"),
            new KeyDef("detach", "\u0002d")
        });

        // 3. Control Keys
        addSection(activity, container, "CONTROL SIGNALS", new KeyDef[] {
            new KeyDef("^C", "\u0003"),
            new KeyDef("^D", "\u0004"),
            new KeyDef("^Z", "\u001a"),
            new KeyDef("^L", "\u000c"),
            new KeyDef("^A", "\u0001"),
            new KeyDef("^E", "\u0005"),
            new KeyDef("^K", "\u000b"),
            new KeyDef("^U", "\u0015"),
            new KeyDef("^R", "\u0012"),
            new KeyDef("^W", "\u0017")
        });

        // 4. Symbols
        addSection(activity, container, "SYMBOLS", new KeyDef[] {
            new KeyDef("/", "/"),
            new KeyDef("\\", "\\"),
            new KeyDef("-", "-"),
            new KeyDef("_", "_"),
            new KeyDef("|", "|"),
            new KeyDef("~", "~"),
            new KeyDef(":", ":"),
            new KeyDef(";", ";"),
            new KeyDef("!", "!"),
            new KeyDef("?", "?"),
            new KeyDef("=", "="),
            new KeyDef("@", "@"),
            new KeyDef("$", "$"),
            new KeyDef("*", "*"),
            new KeyDef("&", "&"),
            new KeyDef("%", "%"),
            new KeyDef("#", "#"),
            new KeyDef("^", "^"),
            new KeyDef("\"", "\""),
            new KeyDef("'", "'"),
            new KeyDef("`", "`"),
            new KeyDef("<", "<"),
            new KeyDef(">", ">"),
            new KeyDef("(", "("),
            new KeyDef(")", ")"),
            new KeyDef("[", "["),
            new KeyDef("]", "]"),
            new KeyDef("{", "{"),
            new KeyDef("}", "}")
        });

        // 5. Function Keys F1 - F12
        addSection(activity, container, "FUNCTION KEYS", new KeyDef[] {
            new KeyDef("F1", "\u001bOP"),
            new KeyDef("F2", "\u001bOQ"),
            new KeyDef("F3", "\u001bOR"),
            new KeyDef("F4", "\u001bOS"),
            new KeyDef("F5", "\u001b[15~"),
            new KeyDef("F6", "\u001b[17~"),
            new KeyDef("F7", "\u001b[18~"),
            new KeyDef("F8", "\u001b[19~"),
            new KeyDef("F9", "\u001b[20~"),
            new KeyDef("F10", "\u001b[21~"),
            new KeyDef("F11", "\u001b[23~"),
            new KeyDef("F12", "\u001b[24~")
        });

        dialog.show();
    }

    private static void addSection(TermuxActivity activity, LinearLayout container, String title, KeyDef[] keys) {
        TextView tv = new TextView(activity);
        tv.setText(title);
        tv.setTextColor(Color.parseColor("#82AAFF"));
        tv.setTextSize(11f);
        tv.setTypeface(null, android.graphics.Typeface.BOLD);
        tv.setPadding(4, 16, 4, 8);
        container.addView(tv);

        int dp4 = (int) (4 * activity.getResources().getDisplayMetrics().density);
        int dp8 = (int) (8 * activity.getResources().getDisplayMetrics().density);

        LinearLayout currentRow = null;
        int buttonsInRow = 0;
        int maxButtonsPerRow = 5;

        for (KeyDef k : keys) {
            if (currentRow == null || buttonsInRow >= maxButtonsPerRow) {
                currentRow = new LinearLayout(activity);
                currentRow.setOrientation(LinearLayout.HORIZONTAL);
                currentRow.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
                ));
                container.addView(currentRow);
                buttonsInRow = 0;
            }

            MaterialButton btn = new MaterialButton(activity);
            btn.setText(k.display);
            btn.setTextColor(Color.parseColor("#EEFFFF"));
            btn.setTextSize(11f);
            btn.setAllCaps(false);
            btn.setBackgroundColor(Color.parseColor("#202438"));
            btn.setCornerRadius((int) (6 * activity.getResources().getDisplayMetrics().density));
            btn.setInsetTop(0);
            btn.setInsetBottom(0);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, (int) (38 * activity.getResources().getDisplayMetrics().density), 1f);
            lp.setMargins(dp4, dp4, dp4, dp4);
            btn.setLayoutParams(lp);

            btn.setOnClickListener(v -> {
                TerminalSession currentSession = activity.getCurrentSession();
                if (currentSession != null) {
                    currentSession.write(k.sequence);
                }
            });

            currentRow.addView(btn);
            buttonsInRow++;
        }
    }

    private static class KeyDef {
        final String display;
        final String sequence;
        KeyDef(String display, String sequence) {
            this.display = display;
            this.sequence = sequence;
        }
    }
}
