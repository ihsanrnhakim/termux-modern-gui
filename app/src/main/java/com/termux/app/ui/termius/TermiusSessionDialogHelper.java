package com.termux.app.ui.termius;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxService;
import com.termux.shared.termux.shell.command.runner.terminal.TermuxSession;
import com.termux.terminal.TerminalSession;

import java.util.List;

/**
 * Modern Termius-like Session Switcher & Manager.
 */
public final class TermiusSessionDialogHelper {

    public static void showSessionsDialog(@NonNull TermuxActivity activity) {
        TermuxService service = activity.getTermuxService();
        if (service == null) return;

        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_termius_sessions, null);
        dialog.setContentView(view);

        ImageButton btnClose = view.findViewById(R.id.btn_close_sessions_sheet);
        btnClose.setOnClickListener(v -> dialog.dismiss());

        MaterialButton btnNewSession = view.findViewById(R.id.btn_create_new_session);
        btnNewSession.setOnClickListener(v -> {
            dialog.dismiss();
            activity.getTermuxTerminalSessionClient().addNewSession(false, null);
        });

        LinearLayout listContainer = view.findViewById(R.id.layout_sessions_list);
        populateSessions(activity, dialog, listContainer);

        dialog.show();
    }

    private static void populateSessions(
            @NonNull TermuxActivity activity,
            @NonNull BottomSheetDialog dialog,
            @NonNull LinearLayout listContainer
    ) {
        listContainer.removeAllViews();
        TermuxService service = activity.getTermuxService();
        if (service == null) return;

        List<TermuxSession> sessions = service.getTermuxSessions();
        TerminalSession currentSession = activity.getCurrentSession();
        LayoutInflater inflater = LayoutInflater.from(activity);

        for (int i = 0; i < sessions.size(); i++) {
            TermuxSession termuxSession = sessions.get(i);
            TerminalSession session = termuxSession.getTerminalSession();
            if (session == null) continue;

            View itemView = inflater.inflate(R.layout.item_termius_session, listContainer, false);
            View statusDot = itemView.findViewById(R.id.session_status_dot);
            TextView tvName = itemView.findViewById(R.id.tv_session_name);
            TextView tvSubtitle = itemView.findViewById(R.id.tv_session_subtitle);
            ImageButton btnRename = itemView.findViewById(R.id.btn_rename_session);
            ImageButton btnClose = itemView.findViewById(R.id.btn_close_session);

            boolean isCurrent = (currentSession != null && currentSession.equals(session));
            boolean isRunning = session.isRunning();

            // Highlight border if current
            if (isCurrent) {
                itemView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#252A44")));
            }

            statusDot.setBackgroundTintList(ColorStateList.valueOf(isRunning ? Color.parseColor("#4ECCA3") : Color.parseColor("#FF5370")));

            String customName = session.mSessionName;
            String title = session.getTitle();
            String displayName = "[" + (i + 1) + "] " + (TextUtils.isEmpty(customName) ? (TextUtils.isEmpty(title) ? "Terminal" : title) : customName);
            tvName.setText(displayName);
            tvSubtitle.setText(isRunning ? (isCurrent ? "Active (Current)" : "Running") : "Finished (Code: " + session.getExitStatus() + ")");

            final TerminalSession targetSession = session;
            itemView.setOnClickListener(v -> {
                dialog.dismiss();
                activity.getTermuxTerminalSessionClient().setCurrentSession(targetSession);
            });

            btnRename.setOnClickListener(v -> {
                dialog.dismiss();
                activity.getTermuxTerminalSessionClient().renameSession(targetSession);
            });

            btnClose.setOnClickListener(v -> {
                activity.getTermuxTerminalSessionClient().deleteSession(targetSession);
                if (activity.getTermuxService() != null && activity.getTermuxService().getTermuxSessionsSize() == 0) {
                    dialog.dismiss();
                } else {
                    populateSessions(activity, dialog, listContainer);
                }
            });

            listContainer.addView(itemView);
        }
    }
}
