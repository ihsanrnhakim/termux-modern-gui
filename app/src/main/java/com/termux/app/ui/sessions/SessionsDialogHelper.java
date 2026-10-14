package com.termux.app.ui.sessions;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxInstaller;
import com.termux.app.TermuxService;
import com.termux.app.domain.EnvironmentManager;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import com.termux.shared.termux.shell.command.runner.terminal.TermuxSession;
import com.termux.shared.termux.settings.preferences.TermuxAppSharedPreferences;
import com.termux.terminal.TerminalSession;

public final class SessionsDialogHelper {
    public static final SessionsDialogHelper INSTANCE = new SessionsDialogHelper();

    private SessionsDialogHelper() {
    }

    public void showSessionsManagerDialog(final AppCompatActivity activity, final TermuxService service) {
        if (service == null) {
            openTermuxActivity(activity);
            return;
        }

        final AppUiTheme theme = AppThemeManager.INSTANCE.getActiveTheme(activity);
        final BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View dialogView = LayoutInflater.from(activity).inflate(R.layout.dialog_sessions_manager, null);
        dialog.setContentView(dialogView);

        Window window = dialog.getWindow();
        if (window != null) {
            View sheetInternal = window.findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (sheetInternal != null) {
                sheetInternal.setBackgroundResource(android.R.color.transparent);
            }
        }

        float density = activity.getResources().getDisplayMetrics().density;

        // Apply theme background to bottom sheet content
        GradientDrawable sheetBg = new GradientDrawable();
        int sheetColor = theme.isDark() ? theme.getWindowBackground() : Color.parseColor("#F8FAFC");
        sheetBg.setColor(sheetColor);
        float cornerRadius = 18f * density;
        sheetBg.setCornerRadii(new float[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius, 0, 0, 0, 0});
        dialogView.setBackground(sheetBg);

        // Drag handle styling
        View dragHandle = dialogView.findViewById(R.id.sheet_drag_handle);
        if (dragHandle != null) {
            GradientDrawable handleDrawable = new GradientDrawable();
            handleDrawable.setColor(theme.isDark() ? Color.parseColor("#44FFFFFF") : Color.parseColor("#CBD5E1"));
            handleDrawable.setCornerRadius(2.5f * density);
            dragHandle.setBackground(handleDrawable);
        }

        TextView tvTitle = dialogView.findViewById(R.id.tv_sessions_title);
        TextView tvSubtitle = dialogView.findViewById(R.id.tv_sessions_subtitle);
        ImageButton btnCloseSheet = dialogView.findViewById(R.id.btn_close_sheet);
        LinearLayout layoutContainer = dialogView.findViewById(R.id.layout_sessions_container);
        MaterialButton btnAddSession = dialogView.findViewById(R.id.btn_add_session);
        MaterialButton btnAddUbuntuSession = dialogView.findViewById(R.id.btn_add_ubuntu_session);

        tvTitle.setTextColor(theme.getTextPrimary());
        tvSubtitle.setTextColor(theme.getTextSecondary());
        btnCloseSheet.setImageTintList(ColorStateList.valueOf(theme.getTextSecondary()));

        // Dividers
        int dividerColor = theme.isDark() ? Color.parseColor("#22FFFFFF") : Color.parseColor("#E2E8F0");
        View divTop = dialogView.findViewById(R.id.divider_sessions_top);
        if (divTop != null) divTop.setBackgroundColor(dividerColor);
        View divBottom = dialogView.findViewById(R.id.divider_sessions_bottom);
        if (divBottom != null) divBottom.setBackgroundColor(dividerColor);

        // Add Session button styling
        btnAddSession.setStrokeColor(ColorStateList.valueOf(theme.getPrimaryAccent()));
        btnAddSession.setTextColor(theme.getPrimaryAccent());
        btnAddSession.setRippleColor(ColorStateList.valueOf(Color.argb(35, Color.red(theme.getPrimaryAccent()), Color.green(theme.getPrimaryAccent()), Color.blue(theme.getPrimaryAccent()))));

        // Add Ubuntu button styling
        int ubuntuColor = Color.parseColor("#E95420");
        btnAddUbuntuSession.setBackgroundTintList(ColorStateList.valueOf(ubuntuColor));
        btnAddUbuntuSession.setTextColor(Color.WHITE);

        refreshSessionList(layoutContainer, service, activity, tvTitle, tvSubtitle, dialog, theme);

        btnCloseSheet.setOnClickListener(v -> dialog.dismiss());

        btnAddSession.setOnClickListener(v -> {
            TermuxInstaller.setupBootstrapIfNeeded(activity, () -> {
                TermuxSession newTermuxSession = service.createTermuxSession(null, null, null, null, false, null);
                if (newTermuxSession != null) {
                    setCurrentSessionHandle(activity, newTermuxSession.getTerminalSession().mHandle);
                }
                dialog.dismiss();
                openTermuxActivity(activity);
            });
        });

        boolean hasUbuntu = EnvironmentManager.INSTANCE.isDistroInstalled("ubuntu");

        if (hasUbuntu) {
            btnAddUbuntuSession.setVisibility(View.VISIBLE);
            btnAddUbuntuSession.setOnClickListener(v -> {
                TermuxInstaller.setupBootstrapIfNeeded(activity, () -> {
                    String cmd = "proot-distro login ubuntu --shared-tmp";
                    String[] args = new String[]{"-c", cmd};
                    TermuxSession newTermuxSession = service.createTermuxSession(null, args, null, null, false, "Ubuntu");
                    if (newTermuxSession != null) {
                        setCurrentSessionHandle(activity, newTermuxSession.getTerminalSession().mHandle);
                    }
                    dialog.dismiss();
                    openTermuxActivity(activity);
                });
            });
        } else {
            btnAddUbuntuSession.setVisibility(View.GONE);
        }

        dialog.setOnDismissListener(dialogInterface -> {
            if (activity instanceof TermuxActivity && service.getTermuxSessionsSize() == 0) {
                activity.finish();
            }
        });

        dialog.show();
    }

    private void refreshSessionList(final LinearLayout layoutContainer,
                                    final TermuxService service,
                                    final AppCompatActivity activity,
                                    final TextView tvTitle,
                                    final TextView tvSubtitle,
                                    final BottomSheetDialog dialog,
                                    final AppUiTheme theme) {
        layoutContainer.removeAllViews();
        float density = activity.getResources().getDisplayMetrics().density;

        int sessionCount = service.getTermuxSessionsSize();
        tvTitle.setText("Active Sessions");
        tvSubtitle.setText(sessionCount + " active session" + (sessionCount > 1 ? "s" : ""));

        if (sessionCount == 0) {
            TextView emptyView = new TextView(activity);
            emptyView.setText("No active sessions");
            emptyView.setTextColor(theme.getTextSecondary());
            emptyView.setTextSize(14f);
            emptyView.setPadding(0, (int)(24f * density), 0, (int)(24f * density));
            emptyView.setGravity(android.view.Gravity.CENTER);
            layoutContainer.addView(emptyView);
            return;
        }

        String currentSessionHandle = TermuxAppSharedPreferences.build(activity, true).getCurrentSession();

        for (int i = 0; i < sessionCount; i++) {
            final int sessionNum = i + 1;
            TermuxSession termuxSession = service.getTermuxSession(i);
            if (termuxSession == null) continue;

            final TerminalSession terminalSession = termuxSession.getTerminalSession();
            if (terminalSession == null) continue;

            View itemView = LayoutInflater.from(activity).inflate(R.layout.item_dialog_session, layoutContainer, false);
            MaterialCardView cardView = itemView.findViewById(R.id.card_session_item);
            ImageView ivIcon = itemView.findViewById(R.id.iv_session_icon);
            TextView tvName = itemView.findViewById(R.id.tv_session_number_and_name);
            TextView tvBadge = itemView.findViewById(R.id.tv_session_badge_active);
            TextView tvSubtitleItem = itemView.findViewById(R.id.tv_session_subtitle);
            MaterialButton btnSwitch = itemView.findViewById(R.id.btn_switch_session);
            ImageButton btnKill = itemView.findViewById(R.id.btn_kill_session);

            String rawName = terminalSession.mSessionName;
            String sessionTitle = terminalSession.getTitle();
            String displayName;
            if (rawName != null && !rawName.trim().isEmpty()) {
                displayName = rawName;
            } else if (sessionTitle != null && !sessionTitle.trim().isEmpty()) {
                displayName = sessionTitle;
            } else {
                displayName = "Session " + sessionNum;
            }

            tvName.setText("[" + sessionNum + "] " + displayName);
            tvName.setTextColor(theme.getTextPrimary());

            String cwd = terminalSession.getCwd();
            if (cwd == null || cwd.trim().isEmpty()) {
                cwd = "~";
            }
            tvSubtitleItem.setText(cwd);
            tvSubtitleItem.setTextColor(theme.getTextSecondary());

            boolean isCurrent = (currentSessionHandle != null && currentSessionHandle.equals(terminalSession.mHandle))
                    || (currentSessionHandle == null && i == 0);

            if (displayName.toLowerCase().contains("ubuntu") || (cwd != null && cwd.contains("ubuntu"))) {
                ivIcon.setImageResource(R.drawable.ic_distro_ubuntu);
                ivIcon.setImageTintList(null);
            } else {
                ivIcon.setImageResource(R.drawable.ic_terminal);
                ivIcon.setImageTintList(ColorStateList.valueOf(theme.getPrimaryAccent()));
            }

            if (isCurrent) {
                tvBadge.setVisibility(View.VISIBLE);
                tvBadge.setTextColor(theme.getPrimaryAccent());

                GradientDrawable badgeBg = new GradientDrawable();
                badgeBg.setColor(Color.argb(35, Color.red(theme.getPrimaryAccent()), Color.green(theme.getPrimaryAccent()), Color.blue(theme.getPrimaryAccent())));
                badgeBg.setCornerRadius(10f * density);
                badgeBg.setStroke((int)(1f * density), theme.getPrimaryAccent());
                tvBadge.setBackground(badgeBg);

                int activeCardBg = theme.isDark()
                        ? ColorUtils.blendARGB(theme.getCardBackground(), theme.getPrimaryAccent(), 0.12f)
                        : ColorUtils.blendARGB(theme.getCardBackground(), theme.getPrimaryAccent(), 0.08f);
                cardView.setCardBackgroundColor(activeCardBg);
                cardView.setStrokeColor(theme.getPrimaryAccent());

                btnSwitch.setText("CURRENT");
                btnSwitch.setEnabled(false);
                btnSwitch.setTextColor(theme.getPrimaryAccent());
            } else {
                tvBadge.setVisibility(View.GONE);
                cardView.setCardBackgroundColor(theme.getCardBackground());
                cardView.setStrokeColor(theme.getCardStroke());

                btnSwitch.setText("SWITCH");
                btnSwitch.setEnabled(true);
                btnSwitch.setTextColor(theme.getPrimaryAccent());
            }

            int dangerColor = theme.isDark() ? Color.parseColor("#F38BA8") : Color.parseColor("#EF4444");
            btnKill.setImageTintList(ColorStateList.valueOf(dangerColor));

            View.OnClickListener switchAction = v -> {
                setCurrentSessionHandle(activity, terminalSession.mHandle);
                dialog.dismiss();
                openTermuxActivity(activity);
            };

            cardView.setOnClickListener(switchAction);
            btnSwitch.setOnClickListener(switchAction);

            btnKill.setOnClickListener(v -> showKillConfirmDialog(activity, displayName, () -> {
                try {
                    if (activity instanceof TermuxActivity) {
                        ((TermuxActivity) activity).getTermuxTerminalSessionClient().deleteSession(terminalSession);
                    } else {
                        terminalSession.finishIfRunning();
                        service.removeTermuxSession(terminalSession);
                    }
                    Toast.makeText(activity, "Closed Session " + sessionNum, Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                refreshSessionList(layoutContainer, service, activity, tvTitle, tvSubtitle, dialog, theme);
            }));

            layoutContainer.addView(itemView);
        }
    }

    private void showKillConfirmDialog(Context context, String sessionName, Runnable onConfirm) {
        final AppUiTheme theme = AppThemeManager.INSTANCE.getActiveTheme(context);
        final Dialog confirmDialog = new Dialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_delete_environment, null);
        confirmDialog.setContentView(view);
        if (confirmDialog.getWindow() != null) {
            confirmDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            confirmDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        MaterialCardView dialogCard = view.findViewById(R.id.dialog_card);
        if (dialogCard != null) {
            dialogCard.setCardBackgroundColor(theme.getCardBackground());
            dialogCard.setStrokeColor(theme.getCardStroke());
        }

        ImageView ivHeaderIcon = view.findViewById(R.id.iv_dialog_header_icon);
        int dangerColor = theme.isDark() ? Color.parseColor("#F38BA8") : Color.parseColor("#EF4444");
        if (ivHeaderIcon != null) {
            ivHeaderIcon.setImageTintList(ColorStateList.valueOf(dangerColor));
        }

        TextView tvTitle = view.findViewById(R.id.tv_dialog_title);
        TextView tvMessage = view.findViewById(R.id.tv_dialog_message);
        TextView btnYes = view.findViewById(R.id.btn_dialog_yes);
        TextView btnNo = view.findViewById(R.id.btn_dialog_no);

        tvTitle.setText(R.string.title_delete_session);
        tvTitle.setTextColor(theme.getTextPrimary());

        tvMessage.setText(context.getString(R.string.msg_confirm_delete_session, sessionName));
        tvMessage.setTextColor(theme.getTextSecondary());

        btnNo.setTextColor(theme.getTextSecondary());
        btnNo.setOnClickListener(v -> confirmDialog.dismiss());

        btnYes.setTextColor(dangerColor);
        btnYes.setOnClickListener(v -> {
            confirmDialog.dismiss();
            if (onConfirm != null) {
                onConfirm.run();
            }
        });

        confirmDialog.show();
    }

    private void setCurrentSessionHandle(Context context, String handle) {
        TermuxAppSharedPreferences prefs = TermuxAppSharedPreferences.build(context, true);
        if (prefs != null && handle != null) {
            prefs.setCurrentSession(handle);
        }
    }

    private void openTermuxActivity(Context context) {
        Intent intent = new Intent(context, TermuxActivity.class);
        context.startActivity(intent);
    }
}
