package com.termux.app.ui.termius;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.button.MaterialButton;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.data.AppDatabase;
import com.termux.app.data.models.QuickCommand;
import com.termux.app.ui.styling.TerminalStylingActivity;
import com.termux.shared.termux.TermuxConstants;
import com.termux.shared.view.KeyboardUtils;
import com.termux.terminal.TerminalSession;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;

public class TermiusExtendedPanelController {

    public static final int TAB_KEYPAD = 0;
    public static final int TAB_SNIPPETS = 1;
    public static final int TAB_HISTORY = 2;

    private static final List<String> sMemoryHistory = new ArrayList<>();

    private final TermuxActivity mActivity;
    private View mRootPanel;
    private View mViewKeypad;
    private View mViewSnippets;
    private View mViewHistory;

    private FrameLayout mBtnNavKeypad;
    private FrameLayout mBtnNavSnippets;
    private FrameLayout mBtnNavHistory;
    private FrameLayout mBtnNavThemes;
    private FrameLayout mBtnNavKeyboard;

    private ImageView mIvNavKeypad;
    private ImageView mIvNavSnippets;
    private ImageView mIvNavHistory;
    private ImageView mIvNavThemes;
    private ImageView mIvNavKeyboard;

    // Snippets views
    private View mLayoutSnippetsEmpty;
    private View mLayoutSnippetsPopulated;
    private EditText mEtSearchSnippets;
    private ListView mListSnippets;
    private final List<QuickCommand> mAllSnippets = new ArrayList<>();
    private final List<QuickCommand> mFilteredSnippets = new ArrayList<>();
    private SnippetListAdapter mSnippetAdapter;

    // History views
    private EditText mEtSearchHistory;
    private ListView mListHistory;
    private final List<String> mAllHistory = new ArrayList<>();
    private final List<String> mFilteredHistory = new ArrayList<>();
    private HistoryListAdapter mHistoryAdapter;

    private int mCurrentTab = TAB_KEYPAD;
    private boolean mIsVisible = false;
    private int mAccentColor = 0;

    public void applyTheme(com.termux.app.ui.theme.AppUiTheme theme) {
        if (theme == null) return;
        mAccentColor = theme.getPrimaryAccent();
        if (mRootPanel != null) {
            mRootPanel.setBackgroundColor(theme.getWindowBackground());
        }
        selectTab(mCurrentTab);
    }

    public TermiusExtendedPanelController(@NonNull TermuxActivity activity) {
        this.mActivity = activity;
    }

    public static synchronized void recordCommand(String cmd) {
        if (!TextUtils.isEmpty(cmd)) {
            String trimmed = cmd.trim();
            sMemoryHistory.remove(trimmed);
            sMemoryHistory.add(0, trimmed);
            if (sMemoryHistory.size() > 200) {
                sMemoryHistory.remove(sMemoryHistory.size() - 1);
            }
        }
    }

    public void init(@NonNull View rootLayout) {
        mRootPanel = rootLayout.findViewById(R.id.termius_extended_panel_root);
        if (mRootPanel == null) {
            com.termux.shared.logger.Logger.logError("TermiusExtendedPanelController", "termius_extended_panel_root View not found!");
            return;
        }

        mViewKeypad = mRootPanel.findViewById(R.id.view_extended_keypad);
        mViewSnippets = mRootPanel.findViewById(R.id.view_extended_snippets);
        mViewHistory = mRootPanel.findViewById(R.id.view_extended_history);

        mBtnNavKeypad = mRootPanel.findViewById(R.id.btn_nav_keypad);
        mBtnNavSnippets = mRootPanel.findViewById(R.id.btn_nav_snippets);
        mBtnNavHistory = mRootPanel.findViewById(R.id.btn_nav_history);
        mBtnNavThemes = mRootPanel.findViewById(R.id.btn_nav_themes);
        mBtnNavKeyboard = mRootPanel.findViewById(R.id.btn_nav_keyboard);

        mIvNavKeypad = mRootPanel.findViewById(R.id.iv_nav_keypad);
        mIvNavSnippets = mRootPanel.findViewById(R.id.iv_nav_snippets);
        mIvNavHistory = mRootPanel.findViewById(R.id.iv_nav_history);
        mIvNavThemes = mRootPanel.findViewById(R.id.iv_nav_themes);
        mIvNavKeyboard = mRootPanel.findViewById(R.id.iv_nav_keyboard);

        initKeypadView(mRootPanel);
        initSnippetsView(mRootPanel);
        initHistoryView(mRootPanel);
        initNavClicks();
    }

    private void initNavClicks() {
        if (mBtnNavKeypad != null) {
            mBtnNavKeypad.setOnClickListener(v -> selectTab(TAB_KEYPAD));
        }
        if (mBtnNavSnippets != null) {
            mBtnNavSnippets.setOnClickListener(v -> selectTab(TAB_SNIPPETS));
        }
        if (mBtnNavHistory != null) {
            mBtnNavHistory.setOnClickListener(v -> selectTab(TAB_HISTORY));
        }
        if (mBtnNavThemes != null) {
            mBtnNavThemes.setOnClickListener(v -> {
                Intent intent = new Intent(mActivity, TerminalStylingActivity.class);
                mActivity.startActivity(intent);
            });
        }
        if (mBtnNavKeyboard != null) {
            mBtnNavKeyboard.setOnClickListener(v -> {
                // Switch back to soft keyboard (Photo 2)
                hide();
                KeyboardUtils.showSoftKeyboard(mActivity, mActivity.getTerminalView());
            });
        }
    }

    private void initKeypadView(View rootLayout) {
        View btnCustomize = rootLayout.findViewById(R.id.btn_keypad_customize);
        if (btnCustomize != null) {
            btnCustomize.setOnClickListener(v -> TermiusCustomizeKeysHelper.showCustomizeDialog(mActivity));
        }

        View btnSparkle = rootLayout.findViewById(R.id.btn_keypad_sparkle);
        if (btnSparkle != null) {
            btnSparkle.setOnClickListener(v -> selectTab(TAB_SNIPPETS));
        }

        View btnKey = rootLayout.findViewById(R.id.btn_keypad_key);
        if (btnKey != null) {
            btnKey.setOnClickListener(v -> sendTerminalSequence("sudo "));
        }

        View btnMove = rootLayout.findViewById(R.id.btn_keypad_move);
        if (btnMove != null) {
            btnMove.setOnClickListener(v -> sendTerminalSequence("\u0002%"));
        }

        View btnPaste = rootLayout.findViewById(R.id.btn_keypad_paste);
        if (btnPaste != null) {
            btnPaste.setOnClickListener(v -> {
                if (mActivity.getTermuxTerminalSessionClient() != null) {
                    mActivity.getTermuxTerminalSessionClient().onPasteTextFromClipboard(null);
                }
            });
        }

        LinearLayout containerRows = rootLayout.findViewById(R.id.container_keypad_rows);
        if (containerRows != null) {
            buildKeypadRows(containerRows);
        }
    }

    private void buildKeypadRows(LinearLayout container) {
        // Row 2: shift+tab, esc, ctrl, ←, ↑, ↓, →
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("shift+tab", "\u001b[Z"),
            new KeyDef("esc", "\u001b"),
            new KeyDef("ctrl", "\u0003"), // Or Ctrl signal
            new KeyDef("←", "\u001b[D"),
            new KeyDef("↑", "\u001b[A"),
            new KeyDef("↓", "\u001b[B"),
            new KeyDef("→", "\u001b[C")
        });

        // Row 3: ctrl+B, %, ctrl+B, ", ctrl+B, O, ctrl+B, X
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("ctrl+B, %", "\u0002%"),
            new KeyDef("ctrl+B, \"", "\u0002\""),
            new KeyDef("ctrl+B, O", "\u0002o"),
            new KeyDef("ctrl+B, X", "\u0002x")
        });

        // Row 4: alt, tab, ins, del, home, pgUp, pgDn, end
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("alt", "\u001b"),
            new KeyDef("tab", "\t"),
            new KeyDef("ins", "\u001b[2~"),
            new KeyDef("del", "\u001b[3~"),
            new KeyDef("home", "\u001b[1~"),
            new KeyDef("pgUp", "\u001b[5~"),
            new KeyDef("pgDn", "\u001b[6~"),
            new KeyDef("end", "\u001b[4~")
        });

        // Row 5: /, \, ?, -, |, :, ;, !
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("/", "/"),
            new KeyDef("\\", "\\"),
            new KeyDef("?", "?"),
            new KeyDef("-", "-"),
            new KeyDef("|", "|"),
            new KeyDef(":", ":"),
            new KeyDef(";", ";"),
            new KeyDef("!", "!")
        });

        // Row 6: ~, @, $, *, ^, %, =, '
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("~", "~"),
            new KeyDef("@", "@"),
            new KeyDef("$", "$"),
            new KeyDef("*", "*"),
            new KeyDef("^", "^"),
            new KeyDef("%", "%"),
            new KeyDef("=", "="),
            new KeyDef("'", "'")
        });

        // Row 7: <, >, (, ), {, }, [, ]
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("<", "<"),
            new KeyDef(">", ">"),
            new KeyDef("(", "("),
            new KeyDef(")", ")"),
            new KeyDef("{", "{"),
            new KeyDef("}", "}"),
            new KeyDef("[", "["),
            new KeyDef("]", "]")
        });

        // Row 8: F1, F2, F3, F4, F5, F6, F7, F8
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("F1", "\u001bOP"),
            new KeyDef("F2", "\u001bOQ"),
            new KeyDef("F3", "\u001bOR"),
            new KeyDef("F4", "\u001bOS"),
            new KeyDef("F5", "\u001b[15~"),
            new KeyDef("F6", "\u001b[17~"),
            new KeyDef("F7", "\u001b[18~"),
            new KeyDef("F8", "\u001b[19~")
        });

        // Row 9: F9, F10, F11, F12, ^_, ^W, ^R, ^XX
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("F9", "\u001b[20~"),
            new KeyDef("F10", "\u001b[21~"),
            new KeyDef("F11", "\u001b[23~"),
            new KeyDef("F12", "\u001b[24~"),
            new KeyDef("^_", "\u001f"),
            new KeyDef("^W", "\u0017"),
            new KeyDef("^R", "\u0012"),
            new KeyDef("^XX", "\u0018\u0018")
        });

        // Row 10: ^C, ^L, ^S, ^Z, ^X, ^G, ^N, ^P
        addKeypadRow(container, new KeyDef[] {
            new KeyDef("^C", "\u0003"),
            new KeyDef("^L", "\u000c"),
            new KeyDef("^S", "\u0013"),
            new KeyDef("^Z", "\u001a"),
            new KeyDef("^X", "\u0018"),
            new KeyDef("^G", "\u0007"),
            new KeyDef("^N", "\u000e"),
            new KeyDef("^P", "\u0010")
        });
    }

    private void addKeypadRow(LinearLayout container, KeyDef[] keys) {
        LinearLayout row = new LinearLayout(mActivity);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            (int) (36 * mActivity.getResources().getDisplayMetrics().density)
        ));
        ((LinearLayout.LayoutParams) row.getLayoutParams()).bottomMargin =
            (int) (4 * mActivity.getResources().getDisplayMetrics().density);

        int marginHorizontal = (int) (2 * mActivity.getResources().getDisplayMetrics().density);

        for (KeyDef k : keys) {
            AppCompatButton btn = new AppCompatButton(mActivity);
            btn.setText(k.display);
            btn.setTextColor(Color.parseColor("#EEFFFF"));
            btn.setTextSize(11f);
            btn.setAllCaps(false);
            btn.setBackgroundResource(R.drawable.bg_termius_key);
            btn.setPadding(0, 0, 0, 0);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(marginHorizontal, 0, marginHorizontal, 0);
            btn.setLayoutParams(lp);

            btn.setOnClickListener(v -> sendTerminalSequence(k.sequence));
            row.addView(btn);
        }

        container.addView(row);
    }

    private void sendTerminalSequence(String seq) {
        TerminalSession session = mActivity.getCurrentSession();
        if (session != null && seq != null) {
            session.write(seq);
        }
    }

    private void initSnippetsView(View rootLayout) {
        mLayoutSnippetsEmpty = rootLayout.findViewById(R.id.layout_snippets_empty);
        mLayoutSnippetsPopulated = rootLayout.findViewById(R.id.layout_snippets_populated);
        mEtSearchSnippets = rootLayout.findViewById(R.id.et_search_snippets);
        mListSnippets = rootLayout.findViewById(R.id.list_snippets);

        mSnippetAdapter = new SnippetListAdapter(mActivity, mFilteredSnippets, (command) -> {
            sendTerminalSequence(command + "\n");
            Toast.makeText(mActivity, "Snippet executed", Toast.LENGTH_SHORT).show();
        }, (snippet) -> deleteSnippet(snippet));
        if (mListSnippets != null) {
            mListSnippets.setAdapter(mSnippetAdapter);
        }

        View btnCreateEmpty = rootLayout.findViewById(R.id.btn_create_snippet_empty);
        if (btnCreateEmpty != null) {
            btnCreateEmpty.setOnClickListener(v -> showAddSnippetDialog());
        }

        View btnAdd = rootLayout.findViewById(R.id.btn_add_snippet);
        if (btnAdd != null) {
            btnAdd.setOnClickListener(v -> showAddSnippetDialog());
        }

        if (mEtSearchSnippets != null) {
            mEtSearchSnippets.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                    filterSnippets(s.toString());
                }
                @Override public void afterTextChanged(Editable s) {}
            });
        }
    }

    private void loadSnippets() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<QuickCommand> list = null;
            try {
                list = AppDatabase.INSTANCE.getDatabase(mActivity).quickCommandDao().getAllQuickCommandsSync();
            } catch (Exception ignored) {}

            final List<QuickCommand> finalList = (list != null) ? list : new ArrayList<>();
            mActivity.runOnUiThread(() -> {
                mAllSnippets.clear();
                mAllSnippets.addAll(finalList);
                String q = (mEtSearchSnippets != null && mEtSearchSnippets.getText() != null)
                    ? mEtSearchSnippets.getText().toString() : "";
                filterSnippets(q);
            });
        });
    }

    private void filterSnippets(String query) {
        mFilteredSnippets.clear();
        String q = (query != null) ? query.trim().toLowerCase() : "";
        for (QuickCommand item : mAllSnippets) {
            if (TextUtils.isEmpty(q) || item.getName().toLowerCase().contains(q) || item.getCommand().toLowerCase().contains(q)) {
                mFilteredSnippets.add(item);
            }
        }
        if (mSnippetAdapter != null) {
            mSnippetAdapter.notifyDataSetChanged();
        }

        if (mAllSnippets.isEmpty()) {
            if (mLayoutSnippetsEmpty != null) mLayoutSnippetsEmpty.setVisibility(View.VISIBLE);
            if (mLayoutSnippetsPopulated != null) mLayoutSnippetsPopulated.setVisibility(View.GONE);
        } else {
            if (mLayoutSnippetsEmpty != null) mLayoutSnippetsEmpty.setVisibility(View.GONE);
            if (mLayoutSnippetsPopulated != null) mLayoutSnippetsPopulated.setVisibility(View.VISIBLE);
        }
    }

    private void deleteSnippet(QuickCommand snippet) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase.INSTANCE.getDatabase(mActivity).quickCommandDao().deleteQuickCommand(snippet);
            } catch (Exception ignored) {}
            loadSnippets();
        });
    }

    private void showAddSnippetDialog() {
        Dialog dialog = new Dialog(mActivity);
        View view = LayoutInflater.from(mActivity).inflate(R.layout.dialog_termius_add_snippet, null);
        dialog.setContentView(view);

        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etName = view.findViewById(R.id.et_snippet_name);
        EditText etCommand = view.findViewById(R.id.et_snippet_command);
        View btnCancel = view.findViewById(R.id.btn_cancel_snippet);
        View btnSave = view.findViewById(R.id.btn_save_snippet);

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String command = etCommand.getText().toString().trim();
            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(command)) {
                Toast.makeText(mActivity, "Please enter name and command", Toast.LENGTH_SHORT).show();
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                QuickCommand newCmd = new QuickCommand(
                    UUID.randomUUID().toString(),
                    name,
                    command,
                    "~",
                    "local",
                    false,
                    null
                );
                try {
                    AppDatabase.INSTANCE.getDatabase(mActivity).quickCommandDao().insertQuickCommand(newCmd);
                } catch (Exception ignored) {}
                loadSnippets();
            });

            dialog.dismiss();
            Toast.makeText(mActivity, "Snippet saved", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }

    private void initHistoryView(View rootLayout) {
        mEtSearchHistory = rootLayout.findViewById(R.id.et_search_history);
        mListHistory = rootLayout.findViewById(R.id.list_history);

        mHistoryAdapter = new HistoryListAdapter(mActivity, mFilteredHistory, (command) -> {
            sendTerminalSequence(command + "\n");
        });
        if (mListHistory != null) {
            mListHistory.setAdapter(mHistoryAdapter);
        }

        if (mEtSearchHistory != null) {
            mEtSearchHistory.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                    filterHistory(s.toString());
                }
                @Override public void afterTextChanged(Editable s) {}
            });
        }
    }

    private void loadHistory() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<String> list = new ArrayList<>();
            Set<String> seen = new HashSet<>();

            synchronized (TermiusExtendedPanelController.class) {
                for (String cmd : sMemoryHistory) {
                    if (seen.add(cmd)) list.add(cmd);
                }
            }

            // Also read history from ~/.bash_history and ~/.zsh_history
            String home = TermuxConstants.TERMUX_HOME_DIR_PATH;
            File[] histFiles = new File[] {
                new File(home, ".bash_history"),
                new File(home, ".zsh_history")
            };

            for (File hf : histFiles) {
                if (hf.exists() && hf.canRead()) {
                    try (BufferedReader br = new BufferedReader(new FileReader(hf))) {
                        String line;
                        List<String> fileLines = new ArrayList<>();
                        while ((line = br.readLine()) != null) {
                            String trimmed = line.trim();
                            if (trimmed.startsWith(": ") && trimmed.contains(";")) {
                                trimmed = trimmed.substring(trimmed.indexOf(";") + 1).trim();
                            }
                            if (!TextUtils.isEmpty(trimmed) && trimmed.length() > 1) {
                                fileLines.add(trimmed);
                            }
                        }
                        for (int i = fileLines.size() - 1; i >= 0 && list.size() < 150; i--) {
                            String item = fileLines.get(i);
                            if (seen.add(item)) list.add(item);
                        }
                    } catch (Exception ignored) {}
                }
            }

            mActivity.runOnUiThread(() -> {
                mAllHistory.clear();
                mAllHistory.addAll(list);
                String q = (mEtSearchHistory != null && mEtSearchHistory.getText() != null)
                    ? mEtSearchHistory.getText().toString() : "";
                filterHistory(q);
            });
        });
    }

    private void filterHistory(String query) {
        mFilteredHistory.clear();
        String q = (query != null) ? query.trim().toLowerCase() : "";
        for (String item : mAllHistory) {
            if (TextUtils.isEmpty(q) || item.toLowerCase().contains(q)) {
                mFilteredHistory.add(item);
            }
        }
        if (mHistoryAdapter != null) {
            mHistoryAdapter.notifyDataSetChanged();
        }
    }

    public void selectTab(int tab) {
        mCurrentTab = tab;

        if (mViewKeypad != null) mViewKeypad.setVisibility(tab == TAB_KEYPAD ? View.VISIBLE : View.GONE);
        if (mViewSnippets != null) mViewSnippets.setVisibility(tab == TAB_SNIPPETS ? View.VISIBLE : View.GONE);
        if (mViewHistory != null) mViewHistory.setVisibility(tab == TAB_HISTORY ? View.VISIBLE : View.GONE);

        // Update nav indicators
        updateNavTab(mBtnNavKeypad, mIvNavKeypad, tab == TAB_KEYPAD);
        updateNavTab(mBtnNavSnippets, mIvNavSnippets, tab == TAB_SNIPPETS);
        updateNavTab(mBtnNavHistory, mIvNavHistory, tab == TAB_HISTORY);
        updateNavTab(mBtnNavThemes, mIvNavThemes, false);
        updateNavTab(mBtnNavKeyboard, mIvNavKeyboard, false);

        if (tab == TAB_SNIPPETS) {
            loadSnippets();
        } else if (tab == TAB_HISTORY) {
            loadHistory();
        }
    }

    private void updateNavTab(FrameLayout layout, ImageView icon, boolean isActive) {
        if (layout == null || icon == null) return;
        int accent = mAccentColor != 0 ? mAccentColor : Color.parseColor("#4ECCA3");
        if (isActive) {
            android.graphics.drawable.GradientDrawable gd = new android.graphics.drawable.GradientDrawable();
            gd.setCornerRadius(layout.getResources().getDisplayMetrics().density * 18.0f);
            gd.setColor(Color.argb(45, Color.red(accent), Color.green(accent), Color.blue(accent)));
            layout.setBackground(gd);
            icon.setColorFilter(accent);
        } else {
            layout.setBackgroundColor(Color.TRANSPARENT);
            icon.setColorFilter(Color.parseColor("#8F9BA8"));
        }
    }

    public void show(int tab) {
        if (mRootPanel == null) return;
        mIsVisible = true;

        KeyboardUtils.hideSoftKeyboard(mActivity, mActivity.getTerminalView());

        View toolbarViewPager = mActivity.findViewById(R.id.terminal_toolbar_view_pager);
        if (toolbarViewPager != null) {
            toolbarViewPager.setVisibility(View.GONE);
        }

        mRootPanel.setVisibility(View.VISIBLE);
        selectTab(tab);

        mActivity.updateKeyboardToggleIcon(true);
    }

    public void hide() {
        if (mRootPanel == null) return;
        mIsVisible = false;
        mRootPanel.setVisibility(View.GONE);

        View toolbarViewPager = mActivity.findViewById(R.id.terminal_toolbar_view_pager);
        if (toolbarViewPager != null) {
            toolbarViewPager.setVisibility(View.VISIBLE);
        }

        mActivity.updateKeyboardToggleIcon(false);
    }

    public void toggle(int tab) {
        if (mIsVisible) {
            hide();
        } else {
            show(tab);
        }
    }

    public boolean isVisible() {
        return mIsVisible;
    }

    public int getCurrentTab() {
        return mCurrentTab;
    }

    private static class KeyDef {
        final String display;
        final String sequence;
        KeyDef(String display, String sequence) {
            this.display = display;
            this.sequence = sequence;
        }
    }

    private static class SnippetListAdapter extends BaseAdapter {
        private final Context mContext;
        private final List<QuickCommand> mList;
        private final SnippetClickListener mClickListener;
        private final SnippetDeleteListener mDeleteListener;

        SnippetListAdapter(Context context, List<QuickCommand> list, SnippetClickListener clickListener, SnippetDeleteListener deleteListener) {
            mContext = context;
            mList = list;
            mClickListener = clickListener;
            mDeleteListener = deleteListener;
        }

        @Override public int getCount() { return mList.size(); }
        @Override public Object getItem(int position) { return mList.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(mContext).inflate(R.layout.item_termius_snippet_row, parent, false);
            }
            QuickCommand item = mList.get(position);
            TextView tvTitle = convertView.findViewById(R.id.tv_snippet_title);
            TextView tvCommand = convertView.findViewById(R.id.tv_snippet_command);
            View btnDelete = convertView.findViewById(R.id.btn_delete_snippet);

            tvTitle.setText(item.getName());
            tvCommand.setText(item.getCommand());

            convertView.setOnClickListener(v -> mClickListener.onClick(item.getCommand()));
            btnDelete.setOnClickListener(v -> mDeleteListener.onDelete(item));

            return convertView;
        }

        interface SnippetClickListener {
            void onClick(String command);
        }
        interface SnippetDeleteListener {
            void onDelete(QuickCommand snippet);
        }
    }

    private static class HistoryListAdapter extends BaseAdapter {
        private final Context mContext;
        private final List<String> mList;
        private final HistoryClickListener mClickListener;

        HistoryListAdapter(Context context, List<String> list, HistoryClickListener clickListener) {
            mContext = context;
            mList = list;
            mClickListener = clickListener;
        }

        @Override public int getCount() { return mList.size(); }
        @Override public Object getItem(int position) { return mList.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(mContext).inflate(R.layout.item_termius_history_row, parent, false);
            }
            String command = mList.get(position);
            TextView tvCmd = convertView.findViewById(R.id.tv_history_command);
            tvCmd.setText(command);

            convertView.setOnClickListener(v -> mClickListener.onClick(command));
            return convertView;
        }

        interface HistoryClickListener {
            void onClick(String command);
        }
    }
}
