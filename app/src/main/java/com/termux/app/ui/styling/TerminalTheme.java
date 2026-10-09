package com.termux.app.ui.styling;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.app.ui.terminal.TerminalWatermarkManager;
import com.termux.shared.android.resource.ResourceUtils;
import java.io.File;
import java.util.Iterator;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;

public final /* data */ class TerminalTheme {
    private final String background;
    private final Map<String, String> colors;
    private final String cursor;
    private final String foreground;
    private final String id;
    private final String name;
    private final List<String> previewColors;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Companion Companion = INSTANCE;
    private static final List<TerminalTheme> ALL_THEMES = Arrays.asList(new TerminalTheme[]{new TerminalTheme("dracula", "Dracula", "#282A36", "#F8F8F2", "#F8F8F2", Arrays.asList(new String[]{"#282A36", "#BD93F9", "#50FA7B", "#FF79C6"}), MapsKt.mapOf(TuplesKt.to("color0", "#000000"), TuplesKt.to("color1", "#FF5555"), TuplesKt.to("color2", "#50FA7B"), TuplesKt.to("color3", "#F1FA8C"), TuplesKt.to("color4", "#BD93F9"), TuplesKt.to("color5", "#FF79C6"), TuplesKt.to("color6", "#8BE9FD"), TuplesKt.to("color7", "#BFBFBF"), TuplesKt.to("color8", "#4D4D4D"), TuplesKt.to("color9", "#FF6E67"), TuplesKt.to("color10", "#5AF78E"), TuplesKt.to("color11", "#F4F99D"), TuplesKt.to("color12", "#CAA9FA"), TuplesKt.to("color13", "#FF92D0"), TuplesKt.to("color14", "#9AEDFE"), TuplesKt.to("color15", "#E6E6E6"))), new TerminalTheme("one_dark", "One Dark", "#282C34", "#ABB2BF", "#528BFF", Arrays.asList(new String[]{"#282C34", "#61AFEF", "#98C379", "#E5C07B"}), MapsKt.mapOf(TuplesKt.to("color0", "#282C34"), TuplesKt.to("color1", "#E06C75"), TuplesKt.to("color2", "#98C379"), TuplesKt.to("color3", "#E5C07B"), TuplesKt.to("color4", "#61AFEF"), TuplesKt.to("color5", "#C678DD"), TuplesKt.to("color6", "#56B6C2"), TuplesKt.to("color7", "#ABB2BF"), TuplesKt.to("color8", "#5C6370"), TuplesKt.to("color9", "#E06C75"), TuplesKt.to("color10", "#98C379"), TuplesKt.to("color11", "#E5C07B"), TuplesKt.to("color12", "#61AFEF"), TuplesKt.to("color13", "#C678DD"), TuplesKt.to("color14", "#56B6C2"), TuplesKt.to("color15", "#FFFFFF"))), new TerminalTheme("nord", "Nord", "#2E3440", "#D8DEE9", "#D8DEE9", Arrays.asList(new String[]{"#2E3440", "#88C0D0", "#81A1C1", "#A3BE8C"}), MapsKt.mapOf(TuplesKt.to("color0", "#3B4252"), TuplesKt.to("color1", "#BF616A"), TuplesKt.to("color2", "#A3BE8C"), TuplesKt.to("color3", "#EBCB8B"), TuplesKt.to("color4", "#81A1C1"), TuplesKt.to("color5", "#B48EAD"), TuplesKt.to("color6", "#88C0D0"), TuplesKt.to("color7", "#E5E9F0"), TuplesKt.to("color8", "#4C566A"), TuplesKt.to("color9", "#BF616A"), TuplesKt.to("color10", "#A3BE8C"), TuplesKt.to("color11", "#EBCB8B"), TuplesKt.to("color12", "#81A1C1"), TuplesKt.to("color13", "#B48EAD"), TuplesKt.to("color14", "#8FBCBB"), TuplesKt.to("color15", "#ECEFF4"))), new TerminalTheme("monokai", "Monokai", "#272822", "#F8F8F2", "#F8F8F0", Arrays.asList(new String[]{"#272822", "#F92672", "#A6E22E", "#66D9EF"}), MapsKt.mapOf(TuplesKt.to("color0", "#272822"), TuplesKt.to("color1", "#F92672"), TuplesKt.to("color2", "#A6E22E"), TuplesKt.to("color3", "#F4BF75"), TuplesKt.to("color4", "#66D9EF"), TuplesKt.to("color5", "#AE81FF"), TuplesKt.to("color6", "#A1EFE4"), TuplesKt.to("color7", "#F8F8F2"), TuplesKt.to("color8", "#75715E"), TuplesKt.to("color9", "#F92672"), TuplesKt.to("color10", "#A6E22E"), TuplesKt.to("color11", "#F4BF75"), TuplesKt.to("color12", "#66D9EF"), TuplesKt.to("color13", "#AE81FF"), TuplesKt.to("color14", "#A1EFE4"), TuplesKt.to("color15", "#F9F8F5"))), new TerminalTheme("gruvbox", "Gruvbox Dark", "#282828", "#EBDBB2", "#EBDBB2", Arrays.asList(new String[]{"#282828", "#FABD2F", "#B8BB26", "#83A598"}), MapsKt.mapOf(TuplesKt.to("color0", "#282828"), TuplesKt.to("color1", "#CC241D"), TuplesKt.to("color2", "#98971A"), TuplesKt.to("color3", "#D79921"), TuplesKt.to("color4", "#458588"), TuplesKt.to("color5", "#B16286"), TuplesKt.to("color6", "#689D6A"), TuplesKt.to("color7", "#A89984"), TuplesKt.to("color8", "#928374"), TuplesKt.to("color9", "#FB4934"), TuplesKt.to("color10", "#B8BB26"), TuplesKt.to("color11", "#FABD2F"), TuplesKt.to("color12", "#83A598"), TuplesKt.to("color13", "#D3869B"), TuplesKt.to("color14", "#8EC07C"), TuplesKt.to("color15", "#EBDBB2"))), new TerminalTheme("tokyo_night", "Tokyo Night", "#1A1B26", "#A9B1D6", "#C0CAF5", Arrays.asList(new String[]{"#1A1B26", "#7AA2F7", "#7DCFFF", "#BB9AF7"}), MapsKt.mapOf(TuplesKt.to("color0", "#15161E"), TuplesKt.to("color1", "#F7768E"), TuplesKt.to("color2", "#9ECE6A"), TuplesKt.to("color3", "#E0AF68"), TuplesKt.to("color4", "#7AA2F7"), TuplesKt.to("color5", "#BB9AF7"), TuplesKt.to("color6", "#7DCFFF"), TuplesKt.to("color7", "#A9B1D6"), TuplesKt.to("color8", "#414868"), TuplesKt.to("color9", "#F7768E"), TuplesKt.to("color10", "#9ECE6A"), TuplesKt.to("color11", "#E0AF68"), TuplesKt.to("color12", "#7AA2F7"), TuplesKt.to("color13", "#BB9AF7"), TuplesKt.to("color14", "#7DCFFF"), TuplesKt.to("color15", "#C0CAF5"))), new TerminalTheme("catppuccin", "Catppuccin Mocha", "#1E1E2E", "#CDD6F4", "#F5E0DC", Arrays.asList(new String[]{"#1E1E2E", "#CBA6F7", "#89B4FA", "#A6E3A1"}), MapsKt.mapOf(TuplesKt.to("color0", "#45475A"), TuplesKt.to("color1", "#F38BA8"), TuplesKt.to("color2", "#A6E3A1"), TuplesKt.to("color3", "#F9E2AF"), TuplesKt.to("color4", "#89B4FA"), TuplesKt.to("color5", "#F5C2E7"), TuplesKt.to("color6", "#94E2D5"), TuplesKt.to("color7", "#BAC2DE"), TuplesKt.to("color8", "#585B70"), TuplesKt.to("color9", "#F38BA8"), TuplesKt.to("color10", "#A6E3A1"), TuplesKt.to("color11", "#F9E2AF"), TuplesKt.to("color12", "#89B4FA"), TuplesKt.to("color13", "#F5C2E7"), TuplesKt.to("color14", "#94E2D5"), TuplesKt.to("color15", "#A6ADC8"))), new TerminalTheme("cyberpunk", "Matrix Green", "#0D1117", "#00FF66", "#00FF66", Arrays.asList(new String[]{"#0D1117", "#00FF66", "#33FF99", "#00CC55"}), MapsKt.mapOf(TuplesKt.to("color0", "#000000"), TuplesKt.to("color1", "#00AA33"), TuplesKt.to("color2", "#00FF66"), TuplesKt.to("color3", "#33FF99"), TuplesKt.to("color4", "#009944"), TuplesKt.to("color5", "#00CC55"), TuplesKt.to("color6", "#00FFAA"), TuplesKt.to("color7", "#88FFAA"), TuplesKt.to("color8", "#224422"), TuplesKt.to("color9", "#00CC44"), TuplesKt.to("color10", "#33FF77"), TuplesKt.to("color11", "#66FFAA"), TuplesKt.to("color12", "#00BB55"), TuplesKt.to("color13", "#00EE66"), TuplesKt.to("color14", "#33FFCC"), TuplesKt.to("color15", "#FFFFFF"))), new TerminalTheme("solarized_dark", "Solarized Dark", "#002B36", "#839496", "#93A1A1", Arrays.asList(new String[]{"#002B36", "#268BD2", "#2AA198", "#859900"}), MapsKt.mapOf(TuplesKt.to("color0", "#073642"), TuplesKt.to("color1", "#DC322F"), TuplesKt.to("color2", "#859900"), TuplesKt.to("color3", "#B58900"), TuplesKt.to("color4", "#268BD2"), TuplesKt.to("color5", "#D33682"), TuplesKt.to("color6", "#2AA198"), TuplesKt.to("color7", "#EEE8D5"), TuplesKt.to("color8", "#002B36"), TuplesKt.to("color9", "#CB4B16"), TuplesKt.to("color10", "#586E75"), TuplesKt.to("color11", "#657B83"), TuplesKt.to("color12", "#839496"), TuplesKt.to("color13", "#6C71C4"), TuplesKt.to("color14", "#93A1A1"), TuplesKt.to("color15", "#FDF6E3"))), new TerminalTheme("classic", "Classic Termux", "#000000", "#FFFFFF", "#FFFFFF", Arrays.asList(new String[]{"#000000", "#FFFFFF", "#6495ED", "#00CD00"}), MapsKt.mapOf(TuplesKt.to("color0", "#000000"), TuplesKt.to("color1", "#CD0000"), TuplesKt.to("color2", "#00CD00"), TuplesKt.to("color3", "#CDCD00"), TuplesKt.to("color4", "#6495ED"), TuplesKt.to("color5", "#CD00CD"), TuplesKt.to("color6", "#00CDCD"), TuplesKt.to("color7", "#E5E5E5"), TuplesKt.to("color8", "#7F7F7F"), TuplesKt.to("color9", "#FF0000"), TuplesKt.to("color10", "#00FF00"), TuplesKt.to("color11", "#FFFF00"), TuplesKt.to("color12", "#5C5CFF"), TuplesKt.to("color13", "#FF00FF"), TuplesKt.to("color14", "#00FFFF"), TuplesKt.to("color15", "#FFFFFF"))), new TerminalTheme("dark_obsidian", "Dark Obsidian Glass", "#0F1117", "#F8FAFC", "#2979FF", Arrays.asList(new String[]{"#0F1117", "#1E293B", "#2979FF", "#38BDF8"}), MapsKt.mapOf(TuplesKt.to("color0", "#0F1117"), TuplesKt.to("color1", "#F87171"), TuplesKt.to("color2", "#4ADE80"), TuplesKt.to("color3", "#FBBF24"), TuplesKt.to("color4", "#60A5FA"), TuplesKt.to("color5", "#C084FC"), TuplesKt.to("color6", "#38BDF8"), TuplesKt.to("color7", "#F8FAFC"), TuplesKt.to("color8", "#475569"), TuplesKt.to("color9", "#EF4444"), TuplesKt.to("color10", "#22C55E"), TuplesKt.to("color11", "#EAB308"), TuplesKt.to("color12", "#3B82F6"), TuplesKt.to("color13", "#A855F7"), TuplesKt.to("color14", "#06B6D4"), TuplesKt.to("color15", "#FFFFFF"))), new TerminalTheme("light_crystal", "Light Crystal Glass", "#F4F6F9", "#0F172A", "#2563EB", Arrays.asList(new String[]{"#F4F6F9", "#FFFFFF", "#2563EB", "#0F172A"}), MapsKt.mapOf(TuplesKt.to("color0", "#1E293B"), TuplesKt.to("color1", "#DC2626"), TuplesKt.to("color2", "#16A34A"), TuplesKt.to("color3", "#D97706"), TuplesKt.to("color4", "#2563EB"), TuplesKt.to("color5", "#9333EA"), TuplesKt.to("color6", "#0891B2"), TuplesKt.to("color7", "#0F172A"), TuplesKt.to("color8", "#64748B"), TuplesKt.to("color9", "#EF4444"), TuplesKt.to("color10", "#22C55E"), TuplesKt.to("color11", "#F59E0B"), TuplesKt.to("color12", "#3B82F6"), TuplesKt.to("color13", "#A855F7"), TuplesKt.to("color14", "#06B6D4"), TuplesKt.to("color15", "#020617"))), new TerminalTheme("cyberpunk_neon", "Cyberpunk Neon Glass", "#0B0813", "#F3F0FF", "#00E5FF", Arrays.asList(new String[]{"#0B0813", "#1A102F", "#00E5FF", "#D946EF"}), MapsKt.mapOf(TuplesKt.to("color0", "#0B0813"), TuplesKt.to("color1", "#FF2A6D"), TuplesKt.to("color2", "#05D9E8"), TuplesKt.to("color3", "#FEE801"), TuplesKt.to("color4", "#00E5FF"), TuplesKt.to("color5", "#D946EF"), TuplesKt.to("color6", "#01F7F6"), TuplesKt.to("color7", "#F3F0FF"), TuplesKt.to("color8", "#3A2E59"), TuplesKt.to("color9", "#FF5285"), TuplesKt.to("color10", "#2CE8F5"), TuplesKt.to("color11", "#FFF043"), TuplesKt.to("color12", "#40EBF8"), TuplesKt.to("color13", "#E06AF2"), TuplesKt.to("color14", "#5BFBFA"), TuplesKt.to("color15", "#FFFFFF"))), new TerminalTheme("emerald_forest", "Emerald Forest Glass", "#07120D", "#E8F5E9", "#00E676", Arrays.asList(new String[]{"#07120D", "#10291D", "#00E676", "#2D6A4F"}), MapsKt.mapOf(TuplesKt.to("color0", "#07120D"), TuplesKt.to("color1", "#EF5350"), TuplesKt.to("color2", "#00E676"), TuplesKt.to("color3", "#FFCA28"), TuplesKt.to("color4", "#42A5F5"), TuplesKt.to("color5", "#AB47BC"), TuplesKt.to("color6", "#26A69A"), TuplesKt.to("color7", "#E8F5E9"), TuplesKt.to("color8", "#1E4230"), TuplesKt.to("color9", "#E57373"), TuplesKt.to("color10", "#69F0AE"), TuplesKt.to("color11", "#FFE082"), TuplesKt.to("color12", "#64B5F6"), TuplesKt.to("color13", "#BA68C8"), TuplesKt.to("color14", "#80CBC4"), TuplesKt.to("color15", "#FFFFFF"))), new TerminalTheme("sunset_amber", "Sunset Amber Glass", "#140E0A", "#FFF3E0", "#FF9100", Arrays.asList(new String[]{"#140E0A", "#2C1A11", "#FF9100", "#FFB74D"}), MapsKt.mapOf(TuplesKt.to("color0", "#140E0A"), TuplesKt.to("color1", "#FF5252"), TuplesKt.to("color2", "#69F0AE"), TuplesKt.to("color3", "#FFB300"), TuplesKt.to("color4", "#448AFF"), TuplesKt.to("color5", "#E040FB"), TuplesKt.to("color6", "#18FFFF"), TuplesKt.to("color7", "#FFF3E0"), TuplesKt.to("color8", "#452E22"), TuplesKt.to("color9", "#FF8A80"), TuplesKt.to("color10", "#B9F6CA"), TuplesKt.to("color11", "#FFD54F"), TuplesKt.to("color12", "#82B1FF"), TuplesKt.to("color13", "#EA80FC"), TuplesKt.to("color14", "#84FFFF"), TuplesKt.to("color15", "#FFFFFF")))});

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TerminalTheme copy$default(TerminalTheme terminalTheme, String str, String str2, String str3, String str4, String str5, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = terminalTheme.id;
        }
        if ((i & 2) != 0) {
            str2 = terminalTheme.name;
        }
        if ((i & 4) != 0) {
            str3 = terminalTheme.background;
        }
        if ((i & 8) != 0) {
            str4 = terminalTheme.foreground;
        }
        if ((i & 16) != 0) {
            str5 = terminalTheme.cursor;
        }
        if ((i & 32) != 0) {
            list = terminalTheme.previewColors;
        }
        if ((i & 64) != 0) {
            map = terminalTheme.colors;
        }
        List list2 = list;
        Map map2 = map;
        String str6 = str5;
        String str7 = str3;
        return terminalTheme.copy(str, str2, str7, str4, str6, list2, map2);
    }

    
    
    
    
    
    public final List<String> component6() {
        return this.previewColors;
    }

    public final Map<String, String> component7() {
        return this.colors;
    }

    public final TerminalTheme copy(String id, String name, String background, String foreground, String cursor, List<String> previewColors, Map<String, String> colors) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(previewColors, "previewColors");
        Intrinsics.checkNotNullParameter(colors, "colors");
        return new TerminalTheme(id, name, background, foreground, cursor, previewColors, colors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TerminalTheme)) {
            return false;
        }
        TerminalTheme terminalTheme = (TerminalTheme) other;
        return Intrinsics.areEqual(this.id, terminalTheme.id) && Intrinsics.areEqual(this.name, terminalTheme.name) && Intrinsics.areEqual(this.background, terminalTheme.background) && Intrinsics.areEqual(this.foreground, terminalTheme.foreground) && Intrinsics.areEqual(this.cursor, terminalTheme.cursor) && Intrinsics.areEqual(this.previewColors, terminalTheme.previewColors) && Intrinsics.areEqual(this.colors, terminalTheme.colors);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.background.hashCode()) * 31) + this.foreground.hashCode()) * 31) + this.cursor.hashCode()) * 31) + this.previewColors.hashCode()) * 31) + this.colors.hashCode();
    }

    public String toString() {
        return "TerminalTheme(id=" + this.id + ", name=" + this.name + ", background=" + this.background + ", foreground=" + this.foreground + ", cursor=" + this.cursor + ", previewColors=" + this.previewColors + ", colors=" + this.colors + ')';
    }

    public TerminalTheme(String id, String name, String background, String foreground, String cursor, List<String> previewColors, Map<String, String> colors) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(previewColors, "previewColors");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.id = id;
        this.name = name;
        this.background = background;
        this.foreground = foreground;
        this.cursor = cursor;
        this.previewColors = previewColors;
        this.colors = colors;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getForeground() {
        return this.foreground;
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final List<String> getPreviewColors() {
        return this.previewColors;
    }

    public final Map<String, String> getColors() {
        return this.colors;
    }

    public final String toPropertiesString() {
        StringBuilder sb = new StringBuilder("# Termux GUI Theme: ");
        sb.append(this.name);
        sb.append("\nbackground=");
        sb.append(this.background);
        sb.append("\nforeground=");
        sb.append(this.foreground);
        sb.append("\ncursor=");
        sb.append(this.cursor);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        for (Map.Entry<String, String> entry : this.colors.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append(key);
            sb.append("=");
            sb.append(value);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<TerminalTheme> getALL_THEMES() {
            return TerminalTheme.ALL_THEMES;
        }

        public final TerminalTheme getThemeForAppTheme(String appThemeId) {
            Intrinsics.checkNotNullParameter(appThemeId, "appThemeId");
            for (TerminalTheme theme : getALL_THEMES()) {
                if (Intrinsics.areEqual(theme.getId(), appThemeId)) {
                    return theme;
                }
            }
            for (TerminalTheme terminalTheme2 : getALL_THEMES()) {
                if (Intrinsics.areEqual(terminalTheme2.getId(), "dark_obsidian")) {
                    return terminalTheme2;
                }
            }
            return getALL_THEMES().get(0);
        }

        public final boolean syncWithAppTheme(Context context, String appThemeId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appThemeId, "appThemeId");
            return applyTheme(context, getThemeForAppTheme(appThemeId));
        }

        public final boolean applyTheme(Context context, TerminalTheme theme) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(theme, "theme");
            try {
                File file = new File(new File(context.getFilesDir(), "home"), ".termux");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File target = new File(file, "colors.properties");
                byte[] bytes = theme.toPropertiesString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
                try (java.io.FileOutputStream fos = new java.io.FileOutputStream(target)) {
                    fos.write(bytes);
                }
                try {
                    File constTarget = com.termux.shared.termux.TermuxConstants.TERMUX_COLOR_PROPERTIES_FILE;
                    if (constTarget != null && !constTarget.getAbsolutePath().equals(target.getAbsolutePath())) {
                        File p = constTarget.getParentFile();
                        if (p != null && !p.exists()) p.mkdirs();
                        try (java.io.FileOutputStream fos2 = new java.io.FileOutputStream(constTarget)) {
                            fos2.write(bytes);
                        }
                    }
                } catch (Exception ignored) {}
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }
}
