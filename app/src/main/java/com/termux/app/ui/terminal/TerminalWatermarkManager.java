package com.termux.app.ui.terminal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.data.models.Environment$$ExternalSyntheticBackport0;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import com.termux.terminal.TerminalColors;
import com.termux.terminal.TerminalEmulator;
import com.termux.terminal.TerminalSession;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TerminalWatermarkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0005J\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\u0018\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020 H\u0002J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+J\u0018\u0010,\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0016\u0010/\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u000eJ\u0010\u00101\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/termux/app/ui/terminal/TerminalWatermarkManager;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_ENABLED", "KEY_OPACITY", "KEY_OVERRIDE_DISTRO", "KEY_TINT_MODE", "TINT_MODE_STYLING", "TINT_MODE_FOREGROUND", "TINT_MODE_ORIGINAL", "isWatermarkEnabled", "", "context", "Landroid/content/Context;", "setWatermarkEnabled", "", "enabled", "getWatermarkOpacity", "", "setWatermarkOpacity", "opacity", "getOverrideDistro", "setOverrideDistro", "distroId", "getWatermarkTintMode", "setWatermarkTintMode", "mode", "isColorVibrant", "color", "", "bgColor", "findBestAccentColor", "colors", "", "bg", "getTerminalColors", "Lcom/termux/app/ui/terminal/TerminalWatermarkManager$TerminalColorsInfo;", "activity", "Lcom/termux/app/TermuxActivity;", "session", "Lcom/termux/terminal/TerminalSession;", "detectDistro", "matchDistroKey", "source", "getDistroDrawableRes", "isOriginalColor", "updateWatermark", "TerminalColorsInfo", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TerminalWatermarkManager {
    public static final TerminalWatermarkManager INSTANCE = new TerminalWatermarkManager();
    private static final String KEY_ENABLED = "watermark_enabled";
    private static final String KEY_OPACITY = "watermark_opacity";
    private static final String KEY_OVERRIDE_DISTRO = "watermark_override_distro";
    private static final String KEY_TINT_MODE = "watermark_tint_mode";
    private static final String PREFS_NAME = "terminalcode_watermark_prefs";
    public static final String TINT_MODE_FOREGROUND = "foreground";
    public static final String TINT_MODE_ORIGINAL = "original";
    public static final String TINT_MODE_STYLING = "styling";

    private TerminalWatermarkManager() {
    }

    public final boolean isWatermarkEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS_NAME, 0).getBoolean(KEY_ENABLED, true);
    }

    public final void setWatermarkEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putBoolean(KEY_ENABLED, enabled).apply();
    }

    public final float getWatermarkOpacity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS_NAME, 0).getFloat(KEY_OPACITY, 0.14f);
    }

    public final void setWatermarkOpacity(Context context, float opacity) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putFloat(KEY_OPACITY, opacity).apply();
    }

    public final String getOverrideDistro(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_OVERRIDE_DISTRO, "");
        return string == null ? "" : string;
    }

    public final void setOverrideDistro(Context context, String distroId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(distroId, "distroId");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_OVERRIDE_DISTRO, distroId).apply();
    }

    public final String getWatermarkTintMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences(PREFS_NAME, 0).getString(KEY_TINT_MODE, TINT_MODE_STYLING);
        return string == null ? TINT_MODE_STYLING : string;
    }

    public final void setWatermarkTintMode(Context context, String mode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(KEY_TINT_MODE, mode).apply();
    }

    /* JADX INFO: compiled from: TerminalWatermarkManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/termux/app/ui/terminal/TerminalWatermarkManager$TerminalColorsInfo;", "", "backgroundColor", "", "foregroundColor", "cursorColor", "accentColor", "isLightBackground", "", "<init>", "(IIIIZ)V", "getBackgroundColor", "()I", "getForegroundColor", "getCursorColor", "getAccentColor", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TerminalColorsInfo {
        private final int accentColor;
        private final int backgroundColor;
        private final int cursorColor;
        private final int foregroundColor;
        private final boolean isLightBackground;

        public static /* synthetic */ TerminalColorsInfo copy$default(TerminalColorsInfo terminalColorsInfo, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = terminalColorsInfo.backgroundColor;
            }
            if ((i5 & 2) != 0) {
                i2 = terminalColorsInfo.foregroundColor;
            }
            if ((i5 & 4) != 0) {
                i3 = terminalColorsInfo.cursorColor;
            }
            if ((i5 & 8) != 0) {
                i4 = terminalColorsInfo.accentColor;
            }
            if ((i5 & 16) != 0) {
                z = terminalColorsInfo.isLightBackground;
            }
            boolean z2 = z;
            int i6 = i3;
            return terminalColorsInfo.copy(i, i2, i6, i4, z2);
        }

        
        
        
        
        
        public final TerminalColorsInfo copy(int backgroundColor, int foregroundColor, int cursorColor, int accentColor, boolean isLightBackground) {
            return new TerminalColorsInfo(backgroundColor, foregroundColor, cursorColor, accentColor, isLightBackground);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TerminalColorsInfo)) {
                return false;
            }
            TerminalColorsInfo terminalColorsInfo = (TerminalColorsInfo) other;
            return this.backgroundColor == terminalColorsInfo.backgroundColor && this.foregroundColor == terminalColorsInfo.foregroundColor && this.cursorColor == terminalColorsInfo.cursorColor && this.accentColor == terminalColorsInfo.accentColor && this.isLightBackground == terminalColorsInfo.isLightBackground;
        }

        public int hashCode() {
            return (((((((this.backgroundColor * 31) + this.foregroundColor) * 31) + this.cursorColor) * 31) + this.accentColor) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isLightBackground);
        }

        public String toString() {
            return "TerminalColorsInfo(backgroundColor=" + this.backgroundColor + ", foregroundColor=" + this.foregroundColor + ", cursorColor=" + this.cursorColor + ", accentColor=" + this.accentColor + ", isLightBackground=" + this.isLightBackground + ')';
        }

        public TerminalColorsInfo(int i, int i2, int i3, int i4, boolean z) {
            this.backgroundColor = i;
            this.foregroundColor = i2;
            this.cursorColor = i3;
            this.accentColor = i4;
            this.isLightBackground = z;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getForegroundColor() {
            return this.foregroundColor;
        }

        public final int getCursorColor() {
            return this.cursorColor;
        }

        public final int getAccentColor() {
            return this.accentColor;
        }

        public final boolean isLightBackground() {
            return this.isLightBackground;
        }
    }

    private final boolean isColorVibrant(int color, int bgColor) {
        if (color != 0 && color != bgColor) {
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            float f = fArr[1];
            float f2 = fArr[2];
            if (f >= 0.22f && f2 >= 0.2f) {
                return true;
            }
        }
        return false;
    }

    private final int findBestAccentColor(int[] colors, int bg) {
        int[] iArr = {4, 6, 12, 14, 5, 13, 2, 10, 3, 11};
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            if (i2 < colors.length) {
                int i3 = colors[i2];
                if (isColorVibrant(i3, bg)) {
                    return i3;
                }
            }
        }
        return 0;
    }

    public final TerminalColorsInfo getTerminalColors(TermuxActivity activity, TerminalSession session) {
        int windowBackground;
        int textPrimary;
        int primaryAccent;
        int iFindBestAccentColor;
        int[] iArr;
        Intrinsics.checkNotNullParameter(activity, "activity");
        TerminalEmulator emulator = session != null ? session.getEmulator() : null;
        if (emulator == null || emulator.mColors == null || (iArr = emulator.mColors.mCurrentColors) == null || iArr.length <= 258) {
            windowBackground = 0;
            textPrimary = 0;
            primaryAccent = 0;
            iFindBestAccentColor = 0;
        } else {
            windowBackground = iArr[257];
            textPrimary = iArr[256];
            primaryAccent = iArr[258];
            iFindBestAccentColor = findBestAccentColor(iArr, windowBackground);
            if (iFindBestAccentColor == 0 && iArr.length > 6) {
                iFindBestAccentColor = iArr[4];
            }
        }
        if (windowBackground == 0 || textPrimary == 0) {
            try {
                int[] iArr2 = TerminalColors.COLOR_SCHEME.mDefaultColors;
                if (iArr2 != null && iArr2.length > 258) {
                    if (windowBackground == 0) {
                        windowBackground = iArr2[257];
                    }
                    if (textPrimary == 0) {
                        textPrimary = iArr2[256];
                    }
                    if (primaryAccent == 0) {
                        primaryAccent = iArr2[258];
                    }
                    if (iFindBestAccentColor == 0) {
                        iFindBestAccentColor = findBestAccentColor(iArr2, windowBackground);
                    }
                    if (iFindBestAccentColor == 0 && iArr2.length > 4) {
                        iFindBestAccentColor = iArr2[4];
                    }
                }
            } catch (Exception unused) {
            }
        }
        AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(activity);
        if (windowBackground == 0) {
            windowBackground = activeTheme.getWindowBackground();
        }
        int i = windowBackground;
        if (textPrimary == 0) {
            textPrimary = activeTheme.getTextPrimary();
        }
        int i2 = textPrimary;
        if (primaryAccent == 0) {
            primaryAccent = activeTheme.getPrimaryAccent();
        }
        int i3 = primaryAccent;
        if (iFindBestAccentColor == 0) {
            iFindBestAccentColor = activeTheme.getPrimaryAccent();
        }
        return new TerminalColorsInfo(i, i2, i3, iFindBestAccentColor, TerminalColors.getPerceivedBrightnessOfColor(i) > 130);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final String detectDistro(com.termux.app.TermuxActivity activity, com.termux.terminal.TerminalSession session) {
        if (session == null) return "termux";
        String title = session.getTitle();
        if (title != null) {
            String lower = title.toLowerCase();
            String matched = matchDistroKey(lower);
            if (!matched.isEmpty()) return matched;
        }
        return "termux";
    }

    private final String matchDistroKey(String source) {
        if (source == null) return "";
        String str = source.toLowerCase();
        if (str.contains("ubuntu")) return "ubuntu";
        if (str.contains("debian")) return "debian";
        if (str.contains("archlinux") || str.contains("arch linux") || str.contains("arch-")) return "archlinux";
        if (str.contains("alpine")) return "alpine";
        if (str.contains("fedora")) return "fedora";
        if (str.contains("void")) return "void";
        if (str.contains("opensuse") || str.contains("suse")) return "opensuse";
        if (str.contains("manjaro")) return "manjaro";
        if (str.contains("rockylinux") || str.contains("rocky")) return "rockylinux";
        if (str.contains("oracle")) return "oracle";
        return "";
    }

    public final int getDistroDrawableRes(String distroId, boolean isOriginalColor) {
        if (distroId == null) {
            return isOriginalColor ? com.termux.R.drawable.ic_distro_terminalcode : com.termux.R.drawable.ic_watermark_terminalcode;
        }
        String id = distroId.toLowerCase(java.util.Locale.ROOT);
        if (isOriginalColor) {
            switch (id) {
                case "ubuntu":
                    return com.termux.R.drawable.ic_distro_ubuntu;
                case "debian":
                    return com.termux.R.drawable.ic_distro_debian;
                case "arch":
                case "archlinux":
                    return com.termux.R.drawable.ic_distro_archlinux;
                case "alpine":
                    return com.termux.R.drawable.ic_distro_alpine;
                case "fedora":
                    return com.termux.R.drawable.ic_distro_fedora;
                case "void":
                    return com.termux.R.drawable.ic_distro_void;
                case "suse":
                case "opensuse":
                    return com.termux.R.drawable.ic_distro_opensuse;
                case "manjaro":
                    return com.termux.R.drawable.ic_distro_manjaro;
                case "rocky":
                case "rockylinux":
                    return com.termux.R.drawable.ic_distro_rockylinux;
                case "oracle":
                    return com.termux.R.drawable.ic_distro_oracle;
                default:
                    return com.termux.R.drawable.ic_distro_terminalcode;
            }
        } else {
            switch (id) {
                case "ubuntu":
                    return com.termux.R.drawable.ic_watermark_ubuntu;
                case "debian":
                    return com.termux.R.drawable.ic_watermark_debian;
                case "arch":
                case "archlinux":
                    return com.termux.R.drawable.ic_watermark_archlinux;
                case "alpine":
                    return com.termux.R.drawable.ic_distro_alpine;
                case "fedora":
                    return com.termux.R.drawable.ic_distro_fedora;
                case "void":
                    return com.termux.R.drawable.ic_distro_void;
                case "suse":
                case "opensuse":
                    return com.termux.R.drawable.ic_distro_opensuse;
                case "manjaro":
                    return com.termux.R.drawable.ic_distro_manjaro;
                case "rocky":
                case "rockylinux":
                    return com.termux.R.drawable.ic_distro_rockylinux;
                case "oracle":
                    return com.termux.R.drawable.ic_distro_oracle;
                default:
                    return com.termux.R.drawable.ic_watermark_terminalcode;
            }
        }
    }

    @JvmStatic
    public static final void updateWatermark(TermuxActivity activity) {
        int foregroundColor;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ImageView imageView = (ImageView) activity.findViewById(R.id.terminal_distro_watermark);
        if (imageView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.terminal_view_frame);
        TerminalWatermarkManager terminalWatermarkManager = INSTANCE;
        TermuxActivity termuxActivity = activity;
        if (!terminalWatermarkManager.isWatermarkEnabled(termuxActivity)) {
            imageView.setVisibility(8);
            return;
        }
        TerminalSession currentSession = activity.getCurrentSession();
        String strDetectDistro = terminalWatermarkManager.detectDistro(activity, currentSession);
        String watermarkTintMode = terminalWatermarkManager.getWatermarkTintMode(termuxActivity);
        boolean zAreEqual = Intrinsics.areEqual(watermarkTintMode, TINT_MODE_ORIGINAL);
        imageView.setImageResource(terminalWatermarkManager.getDistroDrawableRes(strDetectDistro, zAreEqual));
        imageView.setVisibility(0);
        TerminalColorsInfo terminalColors = terminalWatermarkManager.getTerminalColors(activity, currentSession);
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(terminalColors.getBackgroundColor());
        }
        activity.getWindow().getDecorView().setBackgroundColor(terminalColors.getBackgroundColor());
        activity.getWindow().setStatusBarColor(terminalColors.getBackgroundColor());
        activity.getWindow().setNavigationBarColor(terminalColors.getBackgroundColor());
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        insetsController.setAppearanceLightStatusBars(terminalColors.isLightBackground());
        insetsController.setAppearanceLightNavigationBars(terminalColors.isLightBackground());
        float watermarkOpacity = terminalWatermarkManager.getWatermarkOpacity(termuxActivity);
        if (zAreEqual) {
            imageView.setImageTintList(null);
            if (terminalColors.isLightBackground()) {
                watermarkOpacity *= 0.7f;
            }
            imageView.setAlpha(watermarkOpacity);
            return;
        }
        if (Intrinsics.areEqual(watermarkTintMode, TINT_MODE_FOREGROUND)) {
            foregroundColor = terminalColors.getForegroundColor();
        } else if (terminalWatermarkManager.isColorVibrant(terminalColors.getCursorColor(), terminalColors.getBackgroundColor())) {
            foregroundColor = terminalColors.getCursorColor();
        } else if ((terminalColors.getAccentColor() != 0 && terminalWatermarkManager.isColorVibrant(terminalColors.getAccentColor(), terminalColors.getBackgroundColor())) || terminalColors.getAccentColor() != 0) {
            foregroundColor = terminalColors.getAccentColor();
        } else {
            foregroundColor = terminalColors.getForegroundColor();
        }
        imageView.setImageTintList(ColorStateList.valueOf(foregroundColor));
        imageView.setImageTintMode(PorterDuff.Mode.SRC_IN);
        if (terminalColors.isLightBackground()) {
            watermarkOpacity *= 0.75f;
        }
        imageView.setAlpha(watermarkOpacity);
    }
}
