package com.termux.app.ui.splash;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplashPreferences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/termux/app/ui/splash/SplashPreferences;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_LOADING_SCREEN_ENABLED", "getPrefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "isLoadingScreenEnabled", "", "setLoadingScreenEnabled", "", "enabled", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashPreferences {
    public static final SplashPreferences INSTANCE = new SplashPreferences();
    public static final String KEY_LOADING_SCREEN_ENABLED = "key_loading_screen_enabled";
    private static final String PREFS_NAME = "terminalcode_app_prefs";

    private SplashPreferences() {
    }

    private final SharedPreferences getPrefs(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @JvmStatic
    public static final boolean isLoadingScreenEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getBoolean(KEY_LOADING_SCREEN_ENABLED, true);
    }

    @JvmStatic
    public static final void setLoadingScreenEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.getPrefs(context).edit().putBoolean(KEY_LOADING_SCREEN_ENABLED, enabled).apply();
    }
}
