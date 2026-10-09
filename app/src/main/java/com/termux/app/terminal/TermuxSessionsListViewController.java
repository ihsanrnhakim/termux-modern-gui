package com.termux.app.terminal;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.shared.termux.shell.command.runner.terminal.TermuxSession;
import com.termux.shared.theme.NightMode;
import com.termux.shared.theme.ThemeUtils;
import com.termux.terminal.TerminalSession;

import java.util.List;

public class TermuxSessionsListViewController extends ArrayAdapter<TermuxSession> implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {

    final TermuxActivity mActivity;

    final StyleSpan boldSpan = new StyleSpan(Typeface.BOLD);
    final StyleSpan italicSpan = new StyleSpan(Typeface.ITALIC);

    public TermuxSessionsListViewController(TermuxActivity activity, List<TermuxSession> sessionList) {
        super(activity.getApplicationContext(), R.layout.item_terminal_sessions_list, sessionList);
        this.mActivity = activity;
    }

    @SuppressLint("SetTextI18n")
    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        View sessionRowView = convertView;
        if (sessionRowView == null) {
            LayoutInflater inflater = mActivity.getLayoutInflater();
            sessionRowView = inflater.inflate(R.layout.item_terminal_sessions_list, parent, false);
        }

        TextView sessionTitleView = sessionRowView.findViewById(R.id.session_title);

        TerminalSession sessionAtRow = getItem(position).getTerminalSession();
        if (sessionAtRow == null) {
            sessionTitleView.setText("null session");
            return sessionRowView;
        }

        com.termux.app.ui.theme.AppUiTheme theme = com.termux.app.ui.theme.AppThemeManager.INSTANCE.getActiveTheme(mActivity);
        int accent = theme.getPrimaryAccent();
        TerminalSession currentSession = mActivity.getCurrentSession();
        boolean isCurrent = (currentSession != null && currentSession.equals(sessionAtRow));
        float density = mActivity.getResources().getDisplayMetrics().density;

        if (isCurrent) {
            android.graphics.drawable.GradientDrawable activeGd = new android.graphics.drawable.GradientDrawable();
            activeGd.setCornerRadius(density * 8.0f);
            activeGd.setColor(Color.argb(45, Color.red(accent), Color.green(accent), Color.blue(accent)));
            activeGd.setStroke((int) (density * 1.5f), accent);
            sessionRowView.setBackground(activeGd);
            sessionTitleView.setBackground(null);
        } else {
            sessionRowView.setBackground(null);
            sessionTitleView.setBackground(null);
        }

        String name = sessionAtRow.mSessionName;
        String sessionTitle = sessionAtRow.getTitle();

        String numberPart = "[" + (position + 1) + "] ";
        String sessionNamePart = (TextUtils.isEmpty(name) ? "" : name);
        String sessionTitlePart = (TextUtils.isEmpty(sessionTitle) ? "" : ((sessionNamePart.isEmpty() ? "" : "\n") + sessionTitle));

        String fullSessionTitle = numberPart + sessionNamePart + sessionTitlePart;
        SpannableString fullSessionTitleStyled = new SpannableString(fullSessionTitle);
        fullSessionTitleStyled.setSpan(boldSpan, 0, numberPart.length() + sessionNamePart.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        fullSessionTitleStyled.setSpan(italicSpan, numberPart.length() + sessionNamePart.length(), fullSessionTitle.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        sessionTitleView.setText(fullSessionTitleStyled);

        View sessionDotView = sessionRowView.findViewById(R.id.drawer_session_dot);
        View deleteButton = sessionRowView.findViewById(R.id.btn_drawer_session_delete);

        boolean sessionRunning = sessionAtRow.isRunning();

        if (sessionDotView != null) {
            int dotColor = sessionRunning ? (isCurrent ? accent : Color.argb(180, Color.red(accent), Color.green(accent), Color.blue(accent))) : Color.parseColor("#FF5370");
            sessionDotView.setBackgroundTintList(android.content.res.ColorStateList.valueOf(dotColor));
        }

        if (deleteButton instanceof android.widget.ImageView) {
            ((android.widget.ImageView) deleteButton).setImageTintList(android.content.res.ColorStateList.valueOf(theme.getTextSecondary()));
            deleteButton.setOnClickListener(v -> {
                mActivity.getTermuxTerminalSessionClient().deleteSession(sessionAtRow);
            });
        }

        if (sessionRunning) {
            sessionTitleView.setPaintFlags(sessionTitleView.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            sessionTitleView.setPaintFlags(sessionTitleView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        sessionTitleView.setTextColor(isCurrent ? accent : theme.getTextSecondary());
        return sessionRowView;
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        TermuxSession clickedSession = getItem(position);
        mActivity.getTermuxTerminalSessionClient().setCurrentSession(clickedSession.getTerminalSession());
        mActivity.getDrawer().closeDrawers();
    }

    @Override
    public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
        final TermuxSession selectedSession = getItem(position);
        mActivity.getTermuxTerminalSessionClient().renameSession(selectedSession.getTerminalSession());
        return true;
    }

}
