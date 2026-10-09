package com.termux.app.ui.termius;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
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
import com.termux.app.data.AppDatabase;
import com.termux.app.data.models.QuickCommand;
import com.termux.terminal.TerminalSession;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;

public final class TermiusSnippetsHelper {

    private TermiusSnippetsHelper() {}

    public static void showSnippetsDialog(@NonNull TermuxActivity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) return;

        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_termius_snippets, null);
        dialog.setContentView(view);

        ListView listView = view.findViewById(R.id.list_snippets);
        TextView tvEmpty = view.findViewById(R.id.tv_empty_snippets);
        EditText etSearch = view.findViewById(R.id.et_search_snippets);
        View btnAdd = view.findViewById(R.id.btn_add_snippet);
        View btnClose = view.findViewById(R.id.btn_close_snippets);

        btnClose.setOnClickListener(v -> dialog.dismiss());

        List<QuickCommand> allSnippets = new ArrayList<>();
        List<QuickCommand> filteredSnippets = new ArrayList<>();
        final SnippetAdapter[] adapterRef = new SnippetAdapter[1];
        SnippetAdapter adapter = new SnippetAdapter(activity, filteredSnippets, (command, execute) -> {
            executeCommand(activity, command, execute);
            dialog.dismiss();
        }, (snippet) -> {
            deleteSnippet(activity, snippet, () -> loadSnippets(activity, allSnippets, filteredSnippets, adapterRef[0], etSearch, tvEmpty, listView));
        });
        adapterRef[0] = adapter;
        listView.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString(), allSnippets, filteredSnippets, adapter, tvEmpty, listView);
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnAdd.setOnClickListener(v -> showAddSnippetDialog(activity, () -> {
            loadSnippets(activity, allSnippets, filteredSnippets, adapter, etSearch, tvEmpty, listView);
        }));

        loadSnippets(activity, allSnippets, filteredSnippets, adapter, etSearch, tvEmpty, listView);

        dialog.show();
    }

    private static void loadSnippets(Context context, List<QuickCommand> allSnippets, List<QuickCommand> filteredSnippets,
                                     SnippetAdapter adapter, EditText etSearch, TextView tvEmpty, ListView listView) {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<QuickCommand> list = AppDatabase.INSTANCE.getDatabase(context).quickCommandDao().getAllQuickCommandsSync();
            if (list == null || list.isEmpty()) {
                seedDefaultSnippets(context);
                list = AppDatabase.INSTANCE.getDatabase(context).quickCommandDao().getAllQuickCommandsSync();
            }

            final List<QuickCommand> finalList = (list != null) ? list : new ArrayList<>();
            listView.post(() -> {
                allSnippets.clear();
                allSnippets.addAll(finalList);
                String query = (etSearch != null && etSearch.getText() != null) ? etSearch.getText().toString() : "";
                filterList(query, allSnippets, filteredSnippets, adapter, tvEmpty, listView);
            });
        });
    }

    private static void seedDefaultSnippets(Context context) {
        QuickCommand[] defaults = new QuickCommand[] {
            new QuickCommand(UUID.randomUUID().toString(), "Update Packages", "pkg update && pkg upgrade", "~", "local", false, null),
            new QuickCommand(UUID.randomUUID().toString(), "Git Status", "git status", "~", "local", false, null),
            new QuickCommand(UUID.randomUUID().toString(), "Disk Usage", "df -h", "~", "local", false, null),
            new QuickCommand(UUID.randomUUID().toString(), "Memory Info", "free -h", "~", "local", false, null),
            new QuickCommand(UUID.randomUUID().toString(), "My IP Address", "ip a || ifconfig", "~", "local", false, null),
            new QuickCommand(UUID.randomUUID().toString(), "Python HTTP Server", "python3 -m http.server 8080", "~", "local", false, null),
            new QuickCommand(UUID.randomUUID().toString(), "Process List", "ps aux", "~", "local", false, null)
        };
        for (QuickCommand cmd : defaults) {
            try {
                AppDatabase.INSTANCE.getDatabase(context).quickCommandDao().insertQuickCommand(cmd);
            } catch (Exception ignored) {}
        }
    }

    private static void filterList(String query, List<QuickCommand> all, List<QuickCommand> filtered,
                                   SnippetAdapter adapter, TextView tvEmpty, ListView listView) {
        filtered.clear();
        String q = (query != null) ? query.trim().toLowerCase() : "";
        for (QuickCommand item : all) {
            if (TextUtils.isEmpty(q) || item.getName().toLowerCase().contains(q) || item.getCommand().toLowerCase().contains(q)) {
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
            String toWrite = runWithEnter ? (command + "\n") : command;
            session.write(toWrite);
            Toast.makeText(activity, "Snippet executed", Toast.LENGTH_SHORT).show();
        }
    }

    private static void deleteSnippet(Context context, QuickCommand snippet, Runnable onDeleted) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                AppDatabase.INSTANCE.getDatabase(context).quickCommandDao().deleteQuickCommand(snippet);
            } catch (Exception ignored) {}
            if (onDeleted != null) {
                onDeleted.run();
            }
        });
    }

    private static void showAddSnippetDialog(Context context, Runnable onSaved) {
        Dialog dialog = new Dialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_termius_add_snippet, null);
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
                Toast.makeText(context, "Please enter both name and command", Toast.LENGTH_SHORT).show();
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
                    AppDatabase.INSTANCE.getDatabase(context).quickCommandDao().insertQuickCommand(newCmd);
                } catch (Exception ignored) {}
                if (onSaved != null) {
                    onSaved.run();
                }
            });

            dialog.dismiss();
            Toast.makeText(context, "Snippet saved", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }

    interface OnSnippetActionListener {
        void onAction(String command, boolean runWithEnter);
    }

    interface OnSnippetDeleteListener {
        void onDelete(QuickCommand snippet);
    }

    private static class SnippetAdapter extends BaseAdapter {
        private final Context mContext;
        private final List<QuickCommand> mList;
        private final OnSnippetActionListener mActionListener;
        private final OnSnippetDeleteListener mDeleteListener;

        SnippetAdapter(Context context, List<QuickCommand> list, OnSnippetActionListener actionListener, OnSnippetDeleteListener deleteListener) {
            mContext = context;
            mList = list;
            mActionListener = actionListener;
            mDeleteListener = deleteListener;
        }

        @Override public int getCount() { return mList.size(); }
        @Override public Object getItem(int position) { return mList.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(mContext).inflate(R.layout.item_termius_snippet, parent, false);
            }

            QuickCommand item = mList.get(position);
            TextView tvTitle = convertView.findViewById(R.id.tv_snippet_title);
            TextView tvCommand = convertView.findViewById(R.id.tv_snippet_command);
            ImageView btnRun = convertView.findViewById(R.id.btn_run_snippet);
            ImageView btnDelete = convertView.findViewById(R.id.btn_delete_snippet);

            tvTitle.setText(item.getName());
            tvCommand.setText(item.getCommand());

            convertView.setOnClickListener(v -> mActionListener.onAction(item.getCommand(), true));
            btnRun.setOnClickListener(v -> mActionListener.onAction(item.getCommand(), true));
            btnDelete.setOnClickListener(v -> mDeleteListener.onDelete(item));

            return convertView;
        }
    }
}
