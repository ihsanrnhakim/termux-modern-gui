package com.termux.app.terminal.io;

import android.annotation.SuppressLint;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.drawerlayout.widget.DrawerLayout;

import com.termux.app.TermuxActivity;
import com.termux.app.terminal.TermuxTerminalSessionActivityClient;
import com.termux.app.terminal.TermuxTerminalViewClient;
import com.termux.shared.logger.Logger;
import com.termux.shared.termux.extrakeys.ExtraKeysConstants;
import com.termux.shared.termux.extrakeys.ExtraKeysInfo;
import com.termux.shared.termux.settings.properties.TermuxPropertyConstants;
import com.termux.shared.termux.settings.properties.TermuxSharedProperties;
import com.termux.shared.termux.terminal.io.TerminalExtraKeys;
import com.termux.view.TerminalView;

import org.json.JSONException;

public class TermuxTerminalExtraKeys extends TerminalExtraKeys {

    public static final String TERMIUS_SINGLE_ROW_EXTRA_KEYS =
        "[['ESC','TAB','ALT','CTRL','LEFT','UP','DOWN','RIGHT','HOME','END']]";

    public static final String TERMIUS_EXPANDED_EXTRA_KEYS = "[" +
        "['ESC','CTRL','ALT','TAB','SNIPPETS','HISTORY','CUSTOMIZE','UP','DOWN','COLLAPSE']," +
        "['/','-','|','~','\"','\\'','{','}',':','BKSP']," +
        "['<','>','$','&','%','#','^','*','(',')']," +
        "['F1','F2','F3','F4','F5','F6','LEFT','DOWN','UP','RIGHT','ENTER']" +
    "]";

    private ExtraKeysInfo mExtraKeysInfo;
    private boolean mIsMoreKeysExpanded = false;

    final TermuxActivity mActivity;
    final TermuxTerminalViewClient mTermuxTerminalViewClient;
    final TermuxTerminalSessionActivityClient mTermuxTerminalSessionActivityClient;

    private static final String LOG_TAG = "TermuxTerminalExtraKeys";

    public TermuxTerminalExtraKeys(TermuxActivity activity, @NonNull TerminalView terminalView,
                                   TermuxTerminalViewClient termuxTerminalViewClient,
                                   TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
        super(terminalView);

        mActivity = activity;
        mTermuxTerminalViewClient = termuxTerminalViewClient;
        mTermuxTerminalSessionActivityClient = termuxTerminalSessionActivityClient;

        setExtraKeys();
    }

    public boolean isMoreKeysExpanded() {
        return mIsMoreKeysExpanded;
    }

    public void setMoreKeysExpanded(boolean expanded) {
        this.mIsMoreKeysExpanded = expanded;
        setExtraKeys();
        if (mActivity != null) {
            mActivity.runOnUiThread(() -> {
                if (mActivity.getExtraKeysView() != null) {
                    mActivity.getExtraKeysView().reload(mExtraKeysInfo, mActivity.getTerminalToolbarDefaultHeight());
                    mActivity.setTerminalToolbarHeight();
                }
            });
        }
    }

    public void toggleExpandMoreKeys() {
        setMoreKeysExpanded(!mIsMoreKeysExpanded);
    }

    /**
     * Set the terminal extra keys and style.
     */
    public void setExtraKeys() {
        mExtraKeysInfo = null;

        try {
            String extrakeys;
            if (mIsMoreKeysExpanded) {
                extrakeys = TERMIUS_EXPANDED_EXTRA_KEYS;
            } else {
                extrakeys = (String) mActivity.getProperties().getInternalPropertyValue(TermuxPropertyConstants.KEY_EXTRA_KEYS, true);
                if (extrakeys == null || extrakeys.isEmpty() ||
                    extrakeys.contains("SNIPPETS") || extrakeys.contains("CUSTOMIZE") ||
                    extrakeys.contains("MORE") || extrakeys.contains("],[") || extrakeys.contains("], [") ||
                    extrakeys.contains("SPARKLE")) {
                    extrakeys = TERMIUS_SINGLE_ROW_EXTRA_KEYS;
                }
            }
            String extraKeysStyle = (String) mActivity.getProperties().getInternalPropertyValue(TermuxPropertyConstants.KEY_EXTRA_KEYS_STYLE, true);

            ExtraKeysConstants.ExtraKeyDisplayMap extraKeyDisplayMap = ExtraKeysInfo.getCharDisplayMapForStyle(extraKeysStyle);
            if (ExtraKeysConstants.EXTRA_KEY_DISPLAY_MAPS.DEFAULT_CHAR_DISPLAY.equals(extraKeyDisplayMap) && !TermuxPropertyConstants.DEFAULT_IVALUE_EXTRA_KEYS_STYLE.equals(extraKeysStyle)) {
                Logger.logError(TermuxSharedProperties.LOG_TAG, "The style \"" + extraKeysStyle + "\" for the key \"" + TermuxPropertyConstants.KEY_EXTRA_KEYS_STYLE + "\" is invalid. Using default style instead.");
                extraKeysStyle = TermuxPropertyConstants.DEFAULT_IVALUE_EXTRA_KEYS_STYLE;
            }

            mExtraKeysInfo = new ExtraKeysInfo(extrakeys, extraKeysStyle, ExtraKeysConstants.CONTROL_CHARS_ALIASES);
        } catch (JSONException e) {
            Logger.showToast(mActivity, "Could not load and set the \"" + TermuxPropertyConstants.KEY_EXTRA_KEYS + "\" property from the properties file: " + e.toString(), true);
            Logger.logStackTraceWithMessage(LOG_TAG, "Could not load and set the \"" + TermuxPropertyConstants.KEY_EXTRA_KEYS + "\" property from the properties file: ", e);

            try {
                mExtraKeysInfo = new ExtraKeysInfo(TermuxPropertyConstants.DEFAULT_IVALUE_EXTRA_KEYS, TermuxPropertyConstants.DEFAULT_IVALUE_EXTRA_KEYS_STYLE, ExtraKeysConstants.CONTROL_CHARS_ALIASES);
            } catch (JSONException e2) {
                Logger.showToast(mActivity, "Can't create default extra keys", true);
                Logger.logStackTraceWithMessage(LOG_TAG, "Could create default extra keys: ", e2);
                mExtraKeysInfo = null;
            }
        }
    }

    public ExtraKeysInfo getExtraKeysInfo() {
        return mExtraKeysInfo;
    }

    @SuppressLint("RtlHardcoded")
    @Override
    public void onTerminalExtraKeyButtonClick(View view, String key, boolean ctrlDown, boolean altDown, boolean shiftDown, boolean fnDown) {
        if ("KEYBOARD".equals(key)) {
            if (mTermuxTerminalViewClient != null)
                mTermuxTerminalViewClient.onToggleSoftKeyboardRequest();
        } else if ("DRAWER".equals(key) || "SESSION".equals(key)) {
            if (mActivity != null) {
                DrawerLayout drawerLayout = mActivity.getDrawer();
                if (drawerLayout != null) {
                    if (drawerLayout.isDrawerOpen(Gravity.LEFT))
                        drawerLayout.closeDrawer(Gravity.LEFT);
                    else
                        drawerLayout.openDrawer(Gravity.LEFT);
                    return;
                }
                com.termux.app.ui.termius.TermiusSessionDialogHelper.showSessionsDialog(mActivity);
                return;
            }
        } else if ("PASTE".equals(key) || "CLIPBOARD".equals(key)) {
            if (mTermuxTerminalSessionActivityClient != null)
                mTermuxTerminalSessionActivityClient.onPasteTextFromClipboard(null);
        } else if ("SCROLL".equals(key)) {
            TerminalView terminalView = mTermuxTerminalViewClient.getActivity().getTerminalView();
            if (terminalView != null && terminalView.mEmulator != null)
                terminalView.mEmulator.toggleAutoScrollDisabled();
        } else if ("SPARKLE".equals(key)) {
            if (mActivity != null) {
                mActivity.showExtendedPanel(com.termux.app.ui.termius.TermiusExtendedPanelController.TAB_SNIPPETS);
            }
        } else if ("KEY".equals(key)) {
            if (mActivity != null && mActivity.getCurrentSession() != null) {
                mActivity.getCurrentSession().write("sudo ");
            }
        } else if ("MOVE".equals(key)) {
            if (mActivity != null) {
                mActivity.showExtendedPanel(com.termux.app.ui.termius.TermiusExtendedPanelController.TAB_KEYPAD);
            }
        } else if ("SHIFT_TAB".equals(key)) {
            if (mActivity != null && mActivity.getCurrentSession() != null) {
                mActivity.getCurrentSession().write("\u001b[Z");
            }
        } else if ("SNIPPETS".equals(key) || "SNIPPET".equals(key) || "{}".equals(key)) {
            if (mActivity != null) {
                mActivity.showExtendedPanel(com.termux.app.ui.termius.TermiusExtendedPanelController.TAB_SNIPPETS);
            }
        } else if ("HISTORY".equals(key) || "HIST".equals(key) || "🕒".equals(key)) {
            if (mActivity != null) {
                mActivity.showExtendedPanel(com.termux.app.ui.termius.TermiusExtendedPanelController.TAB_HISTORY);
            }
        } else if ("CUSTOMIZE".equals(key) || "CUSTOM".equals(key)) {
            if (mActivity != null) {
                com.termux.app.ui.termius.TermiusCustomizeKeysHelper.showCustomizeDialog(mActivity);
            }
        } else if ("EXPAND".equals(key) || "MORE".equals(key) || "...".equals(key)) {
            if (mActivity != null) {
                mActivity.showExtendedPanel(com.termux.app.ui.termius.TermiusExtendedPanelController.TAB_KEYPAD);
            }
        } else if ("COLLAPSE".equals(key) || "LESS".equals(key)) {
            if (mActivity != null) {
                mActivity.hideExtendedPanel();
            }
        } else if ("EXTENDED".equals(key) || "GRID".equals(key) || "KEYPAD".equals(key)) {
            if (mActivity != null) {
                mActivity.showExtendedPanel(com.termux.app.ui.termius.TermiusExtendedPanelController.TAB_KEYPAD);
            }
        } else {
            super.onTerminalExtraKeyButtonClick(view, key, ctrlDown, altDown, shiftDown, fnDown);
        }
    }

}
