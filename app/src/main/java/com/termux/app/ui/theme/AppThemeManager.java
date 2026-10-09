package com.termux.app.ui.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.shared.termux.extrakeys.ExtraKeysView;
import com.termux.app.terminal.io.TermuxTerminalExtraKeys;
import kotlin.jvm.internal.Intrinsics;

public final class AppThemeManager {
    public static final AppThemeManager INSTANCE = new AppThemeManager();
    private static final String KEY_THEME_ID = "active_theme_id";
    private static final String PREFS_NAME = "terminalcode_theme_prefs";

    private AppThemeManager() {
    }

    public final AppUiTheme getActiveTheme(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_THEME_ID, AppUiTheme.INSTANCE.getDARK_OBSIDIAN().getId());
        if (string == null) {
            string = AppUiTheme.INSTANCE.getDARK_OBSIDIAN().getId();
        }
        return AppUiTheme.INSTANCE.findById(string);
    }

    public final void setActiveTheme(Context context, String themeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_THEME_ID, themeId).apply();
    }

    public final void applyToActivity(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AppUiTheme activeTheme = getActiveTheme(activity);
        activity.getWindow().setStatusBarColor(activeTheme.getWindowBackground());
        activity.getWindow().setNavigationBarColor(activeTheme.getNavBackground());
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        insetsController.setAppearanceLightStatusBars(!activeTheme.isDark());
        insetsController.setAppearanceLightNavigationBars(!activeTheme.isDark());
        View viewFindViewById = activity.findViewById(R.id.workspace_root_layout);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(activeTheme.getWindowBackground());
        }
        BottomNavigationView bottomNavigationView = (BottomNavigationView) activity.findViewById(R.id.bottom_navigation);
        if (bottomNavigationView != null) {
            bottomNavigationView.setBackgroundColor(activeTheme.getNavBackground());
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[]{-16842912}}, new int[]{activeTheme.getPrimaryAccent(), Color.parseColor(activeTheme.isDark() ? "#8E8E93" : "#757575")});
            bottomNavigationView.setItemIconTintList(colorStateList);
            bottomNavigationView.setItemTextColor(colorStateList);
            bottomNavigationView.setItemRippleColor(ColorStateList.valueOf(Color.argb(40, Color.red(activeTheme.getPrimaryAccent()), Color.green(activeTheme.getPrimaryAccent()), Color.blue(activeTheme.getPrimaryAccent()))));
        }
        MaterialCardView materialCardView = (MaterialCardView) activity.findViewById(R.id.btn_center_terminal);
        if (materialCardView != null) {
            materialCardView.setCardBackgroundColor(activeTheme.getCenterButtonColor());
            materialCardView.setStrokeWidth(0);
            materialCardView.setStrokeColor(0);
            int i = ColorUtils.calculateLuminance(activeTheme.getCenterButtonColor()) > 0.5d ? ViewCompat.MEASURED_STATE_MASK : -1;
            ImageView imageView = (ImageView) materialCardView.findViewById(R.id.iv_center_terminal);
            if (imageView == null) {
                View childAt = materialCardView.getChildAt(0);
                imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
            }
            if (imageView != null) {
                imageView.setImageTintList(ColorStateList.valueOf(i));
            }
        }
    }

    public final void applyToTermuxActivity(TermuxActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AppUiTheme theme = getActiveTheme(activity);
        int accent = theme.getPrimaryAccent();

        // 1. Status bar & Navigation bar
        activity.getWindow().setStatusBarColor(theme.getWindowBackground());
        activity.getWindow().setNavigationBarColor(theme.getNavBackground());
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(!theme.isDark());
            insetsController.setAppearanceLightNavigationBars(!theme.isDark());
        }

        // 2. Left Drawer (Sessions Drawer)
        View leftDrawer = activity.findViewById(R.id.left_drawer);
        if (leftDrawer != null) {
            leftDrawer.setBackgroundColor(theme.getWindowBackground());
        }
        ImageView settingsBtn = (ImageView) activity.findViewById(R.id.settings_button);
        if (settingsBtn != null) {
            settingsBtn.setImageTintList(ColorStateList.valueOf(accent));
        }
        TextView drawerTitle = (TextView) activity.findViewById(R.id.drawer_sessions_title);
        if (drawerTitle != null) {
            drawerTitle.setTextColor(theme.getTextPrimary());
        }
        Button btnToggleKbd = (Button) activity.findViewById(R.id.toggle_keyboard_button);
        if (btnToggleKbd instanceof MaterialButton) {
            MaterialButton mb = (MaterialButton) btnToggleKbd;
            mb.setBackgroundTintList(ColorStateList.valueOf(theme.getCardBackground()));
            mb.setStrokeColor(ColorStateList.valueOf(theme.getCardStroke()));
            mb.setTextColor(accent);
        }
        Button btnNewSession = (Button) activity.findViewById(R.id.new_session_button);
        if (btnNewSession instanceof MaterialButton) {
            MaterialButton mb = (MaterialButton) btnNewSession;
            mb.setBackgroundTintList(ColorStateList.valueOf(theme.getCardBackground()));
            mb.setStrokeColor(ColorStateList.valueOf(theme.getCardStroke()));
            mb.setTextColor(accent);
        }

        // 3. Termius Bottom Session Tab Bar
        View tabBar = activity.findViewById(R.id.termius_session_tab_bar);
        if (tabBar != null) {
            GradientDrawable gd = new GradientDrawable();
            gd.setColor(theme.getNavBackground());
            tabBar.setBackground(gd);
        }
        ImageView btnDrawer = (ImageView) activity.findViewById(R.id.btn_bottom_bar_drawer);
        if (btnDrawer != null) {
            btnDrawer.setImageTintList(ColorStateList.valueOf(accent));
            GradientDrawable gd = new GradientDrawable();
            gd.setColor(theme.getCardBackground());
            gd.setCornerRadius(activity.getResources().getDisplayMetrics().density * 8.0f);
            btnDrawer.setBackground(gd);
        }
        ImageView btnNewTab = (ImageView) activity.findViewById(R.id.btn_bottom_bar_new_session);
        if (btnNewTab != null) {
            btnNewTab.setImageTintList(ColorStateList.valueOf(accent));
            GradientDrawable gd = new GradientDrawable();
            gd.setColor(theme.getCardBackground());
            gd.setCornerRadius(activity.getResources().getDisplayMetrics().density * 8.0f);
            btnNewTab.setBackground(gd);
        }
        ImageView btnKbd = (ImageView) activity.findViewById(R.id.btn_bottom_bar_keyboard);
        if (btnKbd != null) {
            btnKbd.setImageTintList(ColorStateList.valueOf(accent));
            GradientDrawable gd = new GradientDrawable();
            gd.setColor(theme.getCardBackground());
            gd.setCornerRadius(activity.getResources().getDisplayMetrics().density * 8.0f);
            btnKbd.setBackground(gd);
        }

        // 4. Accessory Bar (ExtraKeysView)
        ExtraKeysView ekv = activity.getExtraKeysView();
        if (ekv != null) {
            ekv.setButtonBackgroundColor(theme.getCardBackground());
            ekv.setButtonStrokeColor(theme.getCardStroke());
            ekv.setButtonTextColor(theme.getTextSecondary());
            ekv.setButtonActiveBackgroundColor(Color.argb(50, Color.red(accent), Color.green(accent), Color.blue(accent)));
            ekv.setButtonActiveStrokeColor(accent);
            ekv.setButtonActiveTextColor(accent);
            ekv.setButtonRippleColor(Color.argb(40, Color.red(accent), Color.green(accent), Color.blue(accent)));
            TermuxTerminalExtraKeys extraKeys = activity.getTermuxTerminalExtraKeys();
            if (extraKeys != null) {
                ekv.reload(extraKeys.getExtraKeysInfo(), activity.getTerminalToolbarDefaultHeight());
            }
        }
        View toolbarViewPager = activity.findViewById(R.id.terminal_toolbar_view_pager);
        if (toolbarViewPager != null) {
            toolbarViewPager.setBackgroundColor(theme.getWindowBackground());
        }

        // 5. Extended Keyboard Panel
        if (activity.getTermiusExtendedPanelController() != null) {
            activity.getTermiusExtendedPanelController().applyTheme(theme);
        }

        // 6. Refresh Session Tabs
        activity.updateTermiusSessionsTabBar();

        // 7. Refresh Drawer session list
        if (activity.getTermuxSessionListViewController() != null) {
            activity.getTermuxSessionListViewController().notifyDataSetChanged();
        }
    }

    public final void applyToFragment(Fragment fragment, View rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Context context = fragment.getContext();
        if (context == null) {
            return;
        }
        AppUiTheme activeTheme = getActiveTheme(context);
        rootView.setBackgroundColor(activeTheme.getWindowBackground());
        styleViewTree(rootView, activeTheme);
    }

    public final void applyToCard(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        styleViewTree(view, getActiveTheme(context));
    }

    private final void styleViewTree(View view, AppUiTheme theme) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        int id = view.getId();
        if (id == R.id.btn_center_terminal) {
            return;
        }
        if (id == R.id.tv_env_count) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(!theme.isDark() ? Color.parseColor("#E2E8F0") : Color.parseColor("#22FFFFFF"));
            gradientDrawable.setCornerRadius(24.0f);
            view.setBackground(gradientDrawable);
            TextView textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setTextColor(theme.isDark() ? -1 : theme.getTextPrimary());
                return;
            }
            return;
        }
        if (id == R.id.layout_empty_env) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Color.parseColor(!theme.isDark() ? "#E8EEF5" : "#15FFFFFF"));
            gradientDrawable2.setCornerRadius(16.0f);
            view.setBackground(gradientDrawable2);
        }
        if (id == R.id.layout_search_box) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(!theme.isDark() ? -1 : Color.parseColor("#1E2430"));
            gradientDrawable3.setStroke((int) (view.getResources().getDisplayMetrics().density * 1.5f), Color.parseColor(!theme.isDark() ? "#CBD5E1" : "#334155"));
            gradientDrawable3.setCornerRadius(view.getResources().getDisplayMetrics().density * 14.0f);
            view.setBackground(gradientDrawable3);
        }
        if (id == R.id.et_search_tools && (view instanceof TextView)) {
            TextView textView2 = (TextView) view;
            textView2.setTextColor(theme.getTextPrimary());
            textView2.setHintTextColor(Color.parseColor("#94A3B8"));
            return;
        }
        if (id == R.id.iv_search_icon || id == R.id.btn_clear_search) {
            ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
            if (imageView != null) {
                imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor("#94A3B8")));
                return;
            }
            return;
        }
        boolean z = view instanceof MaterialCardView;
        if (z) {
            if (id == R.id.card_icon_container) {
                return;
            }
            MaterialCardView materialCardView = (MaterialCardView) view;
            materialCardView.setCardBackgroundColor(theme.getCardBackground());
            materialCardView.setStrokeColor(theme.getCardStroke());
        }
        boolean z2 = view instanceof ViewGroup;
        if (!z2 && !(view instanceof TextView) && !z && (layoutParams = view.getLayoutParams()) != null && 1 <= (i = layoutParams.height) && i < 5) {
            view.setBackgroundColor(!theme.isDark() ? Color.parseColor("#E2E8F0") : Color.parseColor("#22FFFFFF"));
        }
        if (view instanceof MaterialButton) {
            if (id == R.id.btn_run_update || id == R.id.btn_run_storage || id == R.id.btn_run_sysinfo || id == R.id.btn_go_to_distros || id == R.id.btn_add_tool || id == R.id.btn_create_first_tool || id == R.id.btn_play_tool) {
                MaterialButton materialButton = (MaterialButton) view;
                materialButton.setBackgroundTintList(ColorStateList.valueOf(theme.getPrimaryAccent()));
                int i2 = ColorUtils.calculateLuminance(theme.getPrimaryAccent()) > 0.5d ? ViewCompat.MEASURED_STATE_MASK : -1;
                materialButton.setTextColor(i2);
                materialButton.setIconTint(ColorStateList.valueOf(i2));
                return;
            }
            return;
        }
        if (view instanceof Button) {
            return;
        }
        if (view instanceof TextView) {
            if (id == R.id.tv_device_info || id == R.id.tv_status_badge || id == R.id.tv_env_status || id == R.id.tv_tool_env_badge || id == R.id.tv_theme_tag || id == R.id.tv_theme_check_icon) {
                return;
            }
            TextView textView3 = (TextView) view;
            if (textView3.getCurrentTextColor() == Color.parseColor("#2979FF")) {
                textView3.setTextColor(theme.getPrimaryAccent());
                return;
            }
            float textSize = textView3.getTextSize() / textView3.getResources().getDisplayMetrics().scaledDensity;
            Typeface typeface = textView3.getTypeface();
            if ((typeface != null && typeface.isBold()) || textSize >= 14.5f) {
                textView3.setTextColor(theme.getTextPrimary());
            } else {
                textView3.setTextColor(theme.getTextSecondary());
            }
        }
        if (z2) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                styleViewTree(childAt, theme);
            }
        }
    }
}
