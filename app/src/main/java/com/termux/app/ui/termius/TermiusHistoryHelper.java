package com.termux.app.ui.termius;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.terminal.TerminalSession;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;

public final class TermiusHistoryHelper {

    private static final List<String> sMemoryHistory = new ArrayList<>();

    private TermiusHistoryHelper() {}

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

    public static void showHistoryDialog(@NonNull TermuxActivity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) return;

        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_termius_history, null);
        dialog.setContentView(view);

        ListView listView = view.findViewById(R.id.list_history);
        TextView tvEmpty = view.findViewById(R.id.tv_empty_history);
        EditText etSearch = view.findViewById(R.id.et_search_history);
        View btnClose = view.findViewById(R.id.btn_close_history);

        btnClose.setOnClickListener(v -> dialog.dismiss());

        List<String> allHistory = new ArrayList<>();
        List<String> filteredHistory = new ArrayList<>();
        HistoryAdapter adapter = new HistoryAdapter(activity, filteredHistory, (cmd, runWithEnter) -> {
            executeCommand(activity, cmd, runWithEnter);
            dialog.dismiss();
        });
        listView.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString(), allHistory, filteredHistory, adapter, tvEmpty, listView);
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        loadHistory(activity, allHistory, filteredHistory, adapter, etSearch, tvEmpty, listView);

        dialog.show();
    }

    private static void loadHistory(Context context, List<String> allHistory, List<String> filteredHistory,
                                    HistoryAdapter adapter, EditText etSearch, TextView tvEmpty, ListView listView) {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<String> historyList = new ArrayList<>();
            Set<String> seen = new HashSet<>();

            // 1. From memory cache first
            synchronized (TermiusHistoryHelper.class) {
                for (String cmd : sMemoryHistory) {
                    if (seen.add(cmd)) {
                        historyList.add(cmd);
                    }
                }
            }

            // 2. From shell history files in Termux home
            File homeDir = new File(context.getFilesDir(), "home");
            File[] historyFiles = new File[] {
                new File(homeDir, ".bash_history"),
                new File(homeDir, ".zsh_history"),
                new File("/data/data/com.termux/files/home/.bash_history"),
                new File("/data/data/com.termux/files/home/.zsh_history")
            };

            for (File file : historyFiles) {
                if (file.exists() && file.canRead()) {
                    readHistoryFile(file, historyList, seen);
                }
            }

            listView.post(() -> {
                allHistory.clear();
                allHistory.addAll(historyList);
                String query = (etSearch != null && etSearch.getText() != null) ? etSearch.getText().toString() : "";
                filterList(query, allHistory, filteredHistory, adapter, tvEmpty, listView);
            });
        });
    }

    private static void readHistoryFile(File file, List<String> output, Set<String> seen) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String cmd = line.trim();
                // Strip zsh timestamp prefix: ": 1600000000:0;command"
                if (cmd.startsWith(": ") && cmd.contains(";")) {
                    cmd = cmd.substring(cmd.indexOf(';') + 1).trim();
                }
                if (!cmd.isEmpty()) {
                    lines.add(cmd);
                }
            }
        } catch (Exception ignored) {}

        // Reverse so most recent is first
        Collections.reverse(lines);
        for (String c : lines) {
            if (seen.add(c)) {
                output.add(c);
            }
            if (output.size() >= 300) break;
        }
    }

    private static void filterList(String query, List<String> all, List<String> filtered,
                                   HistoryAdapter adapter, TextView tvEmpty, ListView listView) {
        filtered.clear();
        String q = (query != null) ? query.trim().toLowerCase() : "";
        for (String item : all) {
            if (TextUtils.isEmpty(q) || item.toLowerCase().contains(q)) {
                filtered.add(item);
            }
        }
        adapter.notifyDataSetChanged();
        if (filtered.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
    }

    private static void executeCommand(TermuxActivity activity, String command, boolean runWithEnter) {
        TerminalSession session = activity.getCurrentSession();
        if (session != null) {
            recordCommand(command);
            String toWrite = runWithEnter ? (command + "\n") : command;
            session.write(toWrite);
            Toast.makeText(activity, runWithEnter ? "Command executed" : "Inserted to prompt", Toast.LENGTH_SHORT).show();
        }
    }

    interface OnHistoryActionListener {
        void onAction(String command, boolean runWithEnter);
    }

    private static class HistoryAdapter extends BaseAdapter {
        private final Context mContext;
        private final List<String> mList;
        private final OnHistoryActionListener mListener;

        HistoryAdapter(Context context, List<String> list, OnHistoryActionListener listener) {
            mContext = context;
            mList = list;
            mListener = listener;
        }

        @Override public int getCount() { return mList.size(); }
        @Override public Object getItem(int position) { return mList.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(mContext).inflate(R.layout.item_termius_history, parent, false);
            }

            String item = mList.get(position);
            TextView tvCmd = convertView.findViewById(R.id.tv_history_command);
            View btnInsert = convertView.findViewById(R.id.btn_insert_history);
            ImageView btnRun = convertView.findViewById(R.id.btn_run_history);

            tvCmd.setText(item);

            convertView.setOnClickListener(v -> mListener.onAction(item, true));
            btnInsert.setOnClickListener(v -> mListener.onAction(item, false));
            btnRun.setOnClickListener(v -> mListener.onAction(item, true));

            return convertView;
        }
    }
}
