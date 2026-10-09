package com.termux.app.ui.terminal;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxService;
import com.termux.app.activities.SettingsActivity;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import com.termux.shared.termux.interact.TextInputDialogUtils;
import com.termux.shared.termux.settings.preferences.TermuxAppSharedPreferences;
import kotlin.text.StringsKt;
import com.termux.shared.termux.shell.command.runner.terminal.TermuxSession;
import com.termux.shared.view.KeyboardUtils;
import com.termux.terminal.TerminalSession;
import com.termux.view.TerminalView;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionsOverlayDialogHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/termux/app/ui/terminal/SessionsOverlayDialogHelper;", "", "<init>", "()V", "currentDialog", "Landroidx/appcompat/app/AlertDialog;", "currentAdapter", "Lcom/termux/app/ui/terminal/SessionsOverlayDialogHelper$SessionsAdapter;", "show", "", "activity", "Lcom/termux/app/TermuxActivity;", "notifySessionListChanged", "showSoftKeyboard", "SessionsAdapter", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionsOverlayDialogHelper {
    public static final SessionsOverlayDialogHelper INSTANCE = new SessionsOverlayDialogHelper();
    private static SessionsAdapter currentAdapter;
    private static AlertDialog currentDialog;

    private SessionsOverlayDialogHelper() {
    }

    public final void show(final TermuxActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        AlertDialog alertDialog = currentDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        currentDialog = null;
        TermuxActivity termuxActivity = activity;
        View viewInflate = LayoutInflater.from(termuxActivity).inflate(R.layout.dialog_sessions_overlay, (ViewGroup) null);
        MaterialCardView materialCardView = (MaterialCardView) viewInflate.findViewById(R.id.dialog_card);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_overlay_header_icon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_overlay_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_session_count);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.btn_overlay_close);
        ImageButton imageButton2 = (ImageButton) viewInflate.findViewById(R.id.btn_overlay_settings);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_sessions);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.btn_overlay_new_session);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.btn_overlay_keyboard);
        AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(termuxActivity);
        if (activeTheme.isDark()) {
            materialCardView.setCardBackgroundColor(Color.parseColor("#161A22"));
            materialCardView.setStrokeColor(Color.parseColor("#22FFFFFF"));
            textView.setTextColor(-1);
            textView2.setTextColor(Color.parseColor("#888888"));
            materialButton2.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
            materialButton2.setTextColor(-1);
        } else {
            materialCardView.setCardBackgroundColor(-1);
            materialCardView.setStrokeColor(Color.parseColor("#22000000"));
            textView.setTextColor(Color.parseColor("#1A1D24"));
            textView2.setTextColor(Color.parseColor("#666666"));
            materialButton2.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#33000000")));
            materialButton2.setTextColor(Color.parseColor("#1A1D24"));
        }
        imageView.setImageTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
        imageView.setBackgroundTintList(ColorStateList.valueOf(ColorUtils.setAlphaComponent(activeTheme.getPrimaryAccent(), 35)));
        materialButton.setBackgroundTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(termuxActivity).setView(viewInflate).setCancelable(true).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        currentDialog = alertDialogCreate;
        show$updateHeaderCount(textView2, show$getSessionList(activity).size());
        SessionsAdapter sessionsAdapter = new SessionsAdapter(activity, CollectionsKt.toMutableList((Collection) show$getSessionList(activity)), new Function1<TermuxSession, Unit>() {
            @Override
            public final Unit invoke(TermuxSession obj) {
                return SessionsOverlayDialogHelper.show$lambda$0(alertDialogCreate, activity, obj);
            }
        }, new Function1<TermuxSession, Unit>() {
            @Override
            public final Unit invoke(TermuxSession obj) {
                return SessionsOverlayDialogHelper.show$lambda$1(alertDialogCreate, activity, obj);
            }
        }, new Function2<TermuxSession, Integer, Unit>() {
            @Override
            public final Unit invoke(TermuxSession obj, Integer obj2) {
                return SessionsOverlayDialogHelper.show$lambda$4(activity, alertDialogCreate, obj, obj2.intValue());
            }
        });
        currentAdapter = sessionsAdapter;
        recyclerView.setLayoutManager(new LinearLayoutManager(termuxActivity));
        recyclerView.setAdapter(sessionsAdapter);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SessionsOverlayDialogHelper.show$lambda$6(alertDialogCreate, activity, view);
            }
        });
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SessionsOverlayDialogHelper.show$lambda$7(alertDialogCreate, activity, view);
            }
        });
        materialButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SessionsOverlayDialogHelper.show$lambda$10(alertDialogCreate, activity, view);
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SessionsOverlayDialogHelper.show$lambda$11(alertDialogCreate, activity, view);
            }
        });
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SessionsOverlayDialogHelper.show$lambda$12(dialogInterface);
            }
        });
        alertDialogCreate.show();
    }

    private static final List<TermuxSession> show$getSessionList(TermuxActivity termuxActivity) {
        List<TermuxSession> termuxSessions;
        TermuxService termuxService = termuxActivity.getTermuxService();
        return (termuxService == null || (termuxSessions = termuxService.getTermuxSessions()) == null) ? CollectionsKt.emptyList() : termuxSessions;
    }

    private static final void show$updateHeaderCount(TextView textView, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" Active Session");
        sb.append(i != 1 ? "s" : "");
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$0(AlertDialog alertDialog, TermuxActivity termuxActivity, TermuxSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        alertDialog.dismiss();
        termuxActivity.getTermuxTerminalSessionClient().setCurrentSession(session.getTerminalSession());
        INSTANCE.showSoftKeyboard(termuxActivity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$1(AlertDialog alertDialog, TermuxActivity termuxActivity, TermuxSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        alertDialog.dismiss();
        termuxActivity.getTermuxTerminalSessionClient().renameSession(session.getTerminalSession());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit show$lambda$4(final com.termux.app.TermuxActivity r7, final androidx.appcompat.app.AlertDialog r8, com.termux.shared.termux.shell.command.runner.terminal.TermuxSession r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "session");
        TerminalSession terminalSession = r9.getTerminalSession();
        if (terminalSession == null) {
            return Unit.INSTANCE;
        }

        if (!terminalSession.isRunning()) {
            r7.getTermuxTerminalSessionClient().deleteSession(terminalSession);
            int sessionCount = r7.getTermuxService() != null ? r7.getTermuxService().getTermuxSessionsSize() : 0;
            if (sessionCount == 0) {
                r8.dismiss();
            } else {
                INSTANCE.notifySessionListChanged(r7);
            }
            return Unit.INSTANCE;
        }

        String name = terminalSession.mSessionName;
        if (name == null || StringsKt.isBlank(name)) {
            name = "Session " + r10;
        }

        new MaterialAlertDialogBuilder(r7)
            .setTitle(R.string.title_delete_session)
            .setMessage(r7.getString(R.string.msg_confirm_delete_session, "[" + r10 + "] " + name))
            .setPositiveButton(R.string.action_delete, (dialogInterface, which) -> {
                show$lambda$4$lambda$3(r7, terminalSession, r8, dialogInterface, which);
            })
            .setNegativeButton(android.R.string.cancel, null)
            .show();

        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$4$lambda$3(TermuxActivity termuxActivity, TerminalSession terminalSession, AlertDialog alertDialog, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        termuxActivity.getTermuxTerminalSessionClient().deleteSession(terminalSession);
        TermuxService termuxService = termuxActivity.getTermuxService();
        if ((termuxService != null ? termuxService.getTermuxSessionsSize() : 0) == 0) {
            alertDialog.dismiss();
        } else {
            INSTANCE.notifySessionListChanged(termuxActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$6(AlertDialog alertDialog, TermuxActivity termuxActivity, View view) {
        alertDialog.dismiss();
        termuxActivity.startActivity(new Intent(termuxActivity, (Class<?>) SettingsActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$7(AlertDialog alertDialog, TermuxActivity termuxActivity, View view) {
        alertDialog.dismiss();
        termuxActivity.getTermuxTerminalSessionClient().addNewSession(false, null);
        INSTANCE.showSoftKeyboard(termuxActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean show$lambda$10(AlertDialog alertDialog, final TermuxActivity termuxActivity, View view) {
        alertDialog.dismiss();
        TextInputDialogUtils.textInput(termuxActivity, R.string.title_create_named_session, null, R.string.action_create_named_session_confirm, new TextInputDialogUtils.TextSetListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda7
            @Override // com.termux.shared.termux.interact.TextInputDialogUtils.TextSetListener
            public final void onTextSet(String str) {
                SessionsOverlayDialogHelper.show$lambda$10$lambda$8(termuxActivity, str);
            }
        }, R.string.action_new_session_failsafe, new TextInputDialogUtils.TextSetListener() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda8
            @Override // com.termux.shared.termux.interact.TextInputDialogUtils.TextSetListener
            public final void onTextSet(String str) {
                SessionsOverlayDialogHelper.show$lambda$10$lambda$9(termuxActivity, str);
            }
        }, -1, null, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$10$lambda$8(TermuxActivity termuxActivity, String str) {
        termuxActivity.getTermuxTerminalSessionClient().addNewSession(false, str);
        INSTANCE.showSoftKeyboard(termuxActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$10$lambda$9(TermuxActivity termuxActivity, String str) {
        termuxActivity.getTermuxTerminalSessionClient().addNewSession(true, str);
        INSTANCE.showSoftKeyboard(termuxActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$11(AlertDialog alertDialog, TermuxActivity termuxActivity, View view) {
        alertDialog.dismiss();
        INSTANCE.showSoftKeyboard(termuxActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$12(DialogInterface dialogInterface) {
        currentDialog = null;
        currentAdapter = null;
    }

    public final void notifySessionListChanged(TermuxActivity activity) {
        List<TermuxSession> listEmptyList;
        TextView textView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        SessionsAdapter sessionsAdapter = currentAdapter;
        if (sessionsAdapter == null) {
            return;
        }
        TermuxService termuxService = activity.getTermuxService();
        if (termuxService == null || (listEmptyList = termuxService.getTermuxSessions()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        sessionsAdapter.updateSessions(listEmptyList);
        AlertDialog alertDialog = currentDialog;
        if (alertDialog == null || (textView = (TextView) alertDialog.findViewById(R.id.tv_session_count)) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(listEmptyList.size());
        sb.append(" Active Session");
        sb.append(listEmptyList.size() != 1 ? "s" : "");
        textView.setText(sb.toString());
    }

    private final void showSoftKeyboard(final TermuxActivity activity) {
        TermuxAppSharedPreferences preferences = activity.getPreferences();
        if (preferences != null) {
            preferences.setSoftKeyboardEnabled(true);
        }
        KeyboardUtils.clearDisableSoftKeyboardFlags(activity);
        final TerminalView terminalView = activity.getTerminalView();
        if (terminalView == null) {
            return;
        }
        terminalView.requestFocus();
        KeyboardUtils.showSoftKeyboard(activity, terminalView);
        terminalView.postDelayed(new Runnable() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SessionsOverlayDialogHelper.showSoftKeyboard$lambda$13(activity, terminalView);
            }
        }, 150L);
        terminalView.postDelayed(new Runnable() { // from class: com.termux.app.ui.terminal.SessionsOverlayDialogHelper$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SessionsOverlayDialogHelper.showSoftKeyboard$lambda$14(activity, terminalView);
            }
        }, 350L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSoftKeyboard$lambda$13(TermuxActivity termuxActivity, TerminalView terminalView) {
        if (termuxActivity.isFinishing() || termuxActivity.isDestroyed()) {
            return;
        }
        terminalView.requestFocus();
        KeyboardUtils.showSoftKeyboard(termuxActivity, terminalView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSoftKeyboard$lambda$14(TermuxActivity termuxActivity, TerminalView terminalView) {
        if (termuxActivity.isFinishing() || termuxActivity.isDestroyed()) {
            return;
        }
        terminalView.requestFocus();
        KeyboardUtils.showSoftKeyboard(termuxActivity, terminalView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SessionsOverlayDialogHelper.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eH\u0016J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/termux/app/ui/terminal/SessionsOverlayDialogHelper$SessionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/termux/app/ui/terminal/SessionsOverlayDialogHelper$SessionsAdapter$SessionViewHolder;", "activity", "Lcom/termux/app/TermuxActivity;", "sessions", "", "Lcom/termux/shared/termux/shell/command/runner/terminal/TermuxSession;", "onSessionClick", "Lkotlin/Function1;", "", "onSessionLongClick", "onSessionDelete", "Lkotlin/Function2;", "", "<init>", "(Lcom/termux/app/TermuxActivity;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "updateSessions", "newSessions", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "SessionViewHolder", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class SessionsAdapter extends RecyclerView.Adapter<SessionsOverlayDialogHelper.SessionsAdapter.SessionViewHolder> {
        private final TermuxActivity activity;
        private final Function1<TermuxSession, Unit> onSessionClick;
        private final Function2<TermuxSession, Integer, Unit> onSessionDelete;
        private final Function1<TermuxSession, Unit> onSessionLongClick;
        private List<TermuxSession> sessions;

        public SessionsAdapter(TermuxActivity activity, List<TermuxSession> sessions, Function1<TermuxSession, Unit> onSessionClick, Function1<TermuxSession, Unit> onSessionLongClick, Function2<TermuxSession, Integer, Unit> onSessionDelete) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sessions, "sessions");
            Intrinsics.checkNotNullParameter(onSessionClick, "onSessionClick");
            Intrinsics.checkNotNullParameter(onSessionLongClick, "onSessionLongClick");
            Intrinsics.checkNotNullParameter(onSessionDelete, "onSessionDelete");
            this.activity = activity;
            this.sessions = sessions;
            this.onSessionClick = onSessionClick;
            this.onSessionLongClick = onSessionLongClick;
            this.onSessionDelete = onSessionDelete;
        }

        /* JADX INFO: compiled from: SessionsOverlayDialogHelper.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/termux/app/ui/terminal/SessionsOverlayDialogHelper$SessionsAdapter$SessionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "card", "Lcom/google/android/material/card/MaterialCardView;", "getCard", "()Lcom/google/android/material/card/MaterialCardView;", "tvNumber", "Landroid/widget/TextView;", "getTvNumber", "()Landroid/widget/TextView;", "tvName", "getTvName", "tvTitle", "getTvTitle", "tvActiveBadge", "getTvActiveBadge", "btnDelete", "Landroid/widget/ImageButton;", "getBtnDelete", "()Landroid/widget/ImageButton;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class SessionViewHolder extends RecyclerView.ViewHolder {
            private final ImageButton btnDelete;
            private final MaterialCardView card;
            private final TextView tvActiveBadge;
            private final TextView tvName;
            private final TextView tvNumber;
            private final TextView tvTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionViewHolder(View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R.id.card_session_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.card = (MaterialCardView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R.id.tv_session_number);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvNumber = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R.id.tv_session_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvName = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R.id.tv_session_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.tvTitle = (TextView) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R.id.tv_session_active_badge);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.tvActiveBadge = (TextView) viewFindViewById5;
                View viewFindViewById6 = itemView.findViewById(R.id.btn_delete_session);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.btnDelete = (ImageButton) viewFindViewById6;
            }

            public final MaterialCardView getCard() {
                return this.card;
            }

            public final TextView getTvNumber() {
                return this.tvNumber;
            }

            public final TextView getTvName() {
                return this.tvName;
            }

            public final TextView getTvTitle() {
                return this.tvTitle;
            }

            public final TextView getTvActiveBadge() {
                return this.tvActiveBadge;
            }

            public final ImageButton getBtnDelete() {
                return this.btnDelete;
            }
        }

        public final void updateSessions(List<? extends TermuxSession> newSessions) {
            Intrinsics.checkNotNullParameter(newSessions, "newSessions");
            this.sessions.clear();
            this.sessions.addAll(newSessions);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public SessionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_session_overlay, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new SessionViewHolder(viewInflate);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(SessionViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            TermuxSession termuxSession = this.sessions.get(position);
            TerminalSession terminalSession = termuxSession.getTerminalSession();
            AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(this.activity);
            int displayPos = position + 1;

            holder.getTvNumber().setText(String.valueOf(displayPos));

            String name = null;
            if (terminalSession != null && terminalSession.mSessionName != null && !StringsKt.isBlank(terminalSession.mSessionName)) {
                name = terminalSession.mSessionName;
            }
            if (name == null) {
                name = "Session " + displayPos;
            }
            holder.getTvName().setText(name);

            String title = null;
            if (terminalSession != null && terminalSession.getTitle() != null && !StringsKt.isBlank(terminalSession.getTitle())) {
                title = terminalSession.getTitle();
            }
            if (title == null) {
                title = "~";
            }
            holder.getTvTitle().setText(title);

            if (terminalSession != null && Intrinsics.areEqual(terminalSession, this.activity.getCurrentSession())) {
                holder.getTvActiveBadge().setVisibility(View.VISIBLE);
                holder.getTvActiveBadge().setBackgroundTintList(ColorStateList.valueOf(ColorUtils.setAlphaComponent(activeTheme.getPrimaryAccent(), 35)));
                holder.getTvActiveBadge().setTextColor(activeTheme.getPrimaryAccent());

                holder.getCard().setStrokeColor(activeTheme.getPrimaryAccent());
                holder.getCard().setStrokeWidth((int) (this.activity.getResources().getDisplayMetrics().density * 1.5f));
                holder.getCard().setCardBackgroundColor(ColorUtils.setAlphaComponent(activeTheme.getPrimaryAccent(), 30));

                holder.getTvNumber().setBackgroundTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
                holder.getTvNumber().setTextColor(ColorUtils.calculateLuminance(activeTheme.getPrimaryAccent()) > 0.5d ? Color.BLACK : Color.WHITE);
            } else {
                holder.getTvActiveBadge().setVisibility(View.GONE);

                int cardBg = Color.parseColor(activeTheme.isDark() ? "#0CFFFFFF" : "#08000000");
                int strokeColor = Color.parseColor(activeTheme.isDark() ? "#18FFFFFF" : "#15000000");
                holder.getCard().setStrokeColor(strokeColor);
                holder.getCard().setStrokeWidth((int) (this.activity.getResources().getDisplayMetrics().density * 1.0f));
                holder.getCard().setCardBackgroundColor(cardBg);

                holder.getTvNumber().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(activeTheme.isDark() ? "#202530" : "#E2E8F0")));
                holder.getTvNumber().setTextColor(activeTheme.isDark() ? Color.WHITE : Color.BLACK);
            }

            if (activeTheme.isDark()) {
                holder.getTvName().setTextColor(Color.WHITE);
                holder.getTvTitle().setTextColor(Color.parseColor("#888888"));
            } else {
                holder.getTvName().setTextColor(Color.parseColor("#1A1D24"));
                holder.getTvTitle().setTextColor(Color.parseColor("#666666"));
            }

            holder.getCard().setOnClickListener(v -> SessionsOverlayDialogHelper.SessionsAdapter.onBindViewHolder$lambda$2(this, termuxSession, v));
            holder.getCard().setOnLongClickListener(v -> SessionsOverlayDialogHelper.SessionsAdapter.onBindViewHolder$lambda$3(this, termuxSession, v));
            holder.getBtnDelete().setOnClickListener(v -> SessionsOverlayDialogHelper.SessionsAdapter.onBindViewHolder$lambda$4(this, termuxSession, displayPos, v));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$2(SessionsAdapter sessionsAdapter, TermuxSession termuxSession, View view) {
            sessionsAdapter.onSessionClick.invoke(termuxSession);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onBindViewHolder$lambda$3(SessionsAdapter sessionsAdapter, TermuxSession termuxSession, View view) {
            sessionsAdapter.onSessionLongClick.invoke(termuxSession);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$4(SessionsAdapter sessionsAdapter, TermuxSession termuxSession, int i, View view) {
            sessionsAdapter.onSessionDelete.invoke(termuxSession, Integer.valueOf(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.sessions.size();
        }
    }
}
