package com.termux.app.ui.theme;

import android.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.app.data.models.Environment$$ExternalSyntheticBackport0;
import com.termux.shared.android.resource.ResourceUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final /* data */ class AppUiTheme {
    private static final List<AppUiTheme> ALL_THEMES;
    public static final Companion Companion = new Companion(null);
    public static final Companion INSTANCE = Companion;

    public static final AppUiTheme DARK_OBSIDIAN;
    public static final AppUiTheme LIGHT_CRYSTAL;
    public static final AppUiTheme CYBERPUNK_NEON;
    public static final AppUiTheme EMERALD_FOREST;
    public static final AppUiTheme SUNSET_AMBER;
    public static final AppUiTheme DRACULA;
    public static final AppUiTheme ONE_DARK;
    public static final AppUiTheme NORD;
    public static final AppUiTheme MONOKAI;
    public static final AppUiTheme GRUVBOX;
    public static final AppUiTheme TOKYO_NIGHT;
    public static final AppUiTheme CATPPUCCIN;
    public static final AppUiTheme CYBERPUNK;
    public static final AppUiTheme SOLARIZED_DARK;
    public static final AppUiTheme CLASSIC;

    private final int cardBackground;
    private final int cardStroke;
    private final int centerButtonColor;
    private final String desc;
    private final String id;
    private final boolean isDark;
    private final boolean isGlass;
    private final String name;
    private final int navBackground;
    private final List<Integer> previewColors;
    private final int primaryAccent;
    private final String tag;
    private final int textPrimary;
    private final int textSecondary;
    private final int windowBackground;

    public final List<Integer> component15() {
        return this.previewColors;
    }

    public final AppUiTheme copy(String id, String name, String tag, String desc, boolean isDark, boolean isGlass, int windowBackground, int cardBackground, int cardStroke, int primaryAccent, int textPrimary, int textSecondary, int navBackground, int centerButtonColor, List<Integer> previewColors) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(previewColors, "previewColors");
        return new AppUiTheme(id, name, tag, desc, isDark, isGlass, windowBackground, cardBackground, cardStroke, primaryAccent, textPrimary, textSecondary, navBackground, centerButtonColor, previewColors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUiTheme)) {
            return false;
        }
        AppUiTheme appUiTheme = (AppUiTheme) other;
        return Intrinsics.areEqual(this.id, appUiTheme.id) && Intrinsics.areEqual(this.name, appUiTheme.name) && Intrinsics.areEqual(this.tag, appUiTheme.tag) && Intrinsics.areEqual(this.desc, appUiTheme.desc) && this.isDark == appUiTheme.isDark && this.isGlass == appUiTheme.isGlass && this.windowBackground == appUiTheme.windowBackground && this.cardBackground == appUiTheme.cardBackground && this.cardStroke == appUiTheme.cardStroke && this.primaryAccent == appUiTheme.primaryAccent && this.textPrimary == appUiTheme.textPrimary && this.textSecondary == appUiTheme.textSecondary && this.navBackground == appUiTheme.navBackground && this.centerButtonColor == appUiTheme.centerButtonColor && Intrinsics.areEqual(this.previewColors, appUiTheme.previewColors);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.desc.hashCode()) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isDark)) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isGlass)) * 31) + this.windowBackground) * 31) + this.cardBackground) * 31) + this.cardStroke) * 31) + this.primaryAccent) * 31) + this.textPrimary) * 31) + this.textSecondary) * 31) + this.navBackground) * 31) + this.centerButtonColor) * 31) + this.previewColors.hashCode();
    }

    public String toString() {
        return "AppUiTheme(id=" + this.id + ", name=" + this.name + ", tag=" + this.tag + ", desc=" + this.desc + ", isDark=" + this.isDark + ", isGlass=" + this.isGlass + ", windowBackground=" + this.windowBackground + ", cardBackground=" + this.cardBackground + ", cardStroke=" + this.cardStroke + ", primaryAccent=" + this.primaryAccent + ", textPrimary=" + this.textPrimary + ", textSecondary=" + this.textSecondary + ", navBackground=" + this.navBackground + ", centerButtonColor=" + this.centerButtonColor + ", previewColors=" + this.previewColors + ')';
    }

    public AppUiTheme(String id, String name, String tag, String desc, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, List<Integer> previewColors) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(previewColors, "previewColors");
        this.id = id;
        this.name = name;
        this.tag = tag;
        this.desc = desc;
        this.isDark = z;
        this.isGlass = z2;
        this.windowBackground = i;
        this.cardBackground = i2;
        this.cardStroke = i3;
        this.primaryAccent = i4;
        this.textPrimary = i5;
        this.textSecondary = i6;
        this.navBackground = i7;
        this.centerButtonColor = i8;
        this.previewColors = previewColors;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean isDark() {
        return this.isDark;
    }

    public final boolean isGlass() {
        return this.isGlass;
    }

    public final int getWindowBackground() {
        return this.windowBackground;
    }

    public final int getCardBackground() {
        return this.cardBackground;
    }

    public final int getCardStroke() {
        return this.cardStroke;
    }

    public final int getPrimaryAccent() {
        return this.primaryAccent;
    }

    public final int getTextPrimary() {
        return this.textPrimary;
    }

    public final int getTextSecondary() {
        return this.textSecondary;
    }

    public final int getNavBackground() {
        return this.navBackground;
    }

    public final int getCenterButtonColor() {
        return this.centerButtonColor;
    }

    public final List<Integer> getPreviewColors() {
        return this.previewColors;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppUiTheme getDARK_OBSIDIAN() {
            return AppUiTheme.DARK_OBSIDIAN;
        }

        public final AppUiTheme getLIGHT_CRYSTAL() {
            return AppUiTheme.LIGHT_CRYSTAL;
        }

        public final AppUiTheme getCYBERPUNK_NEON() {
            return AppUiTheme.CYBERPUNK_NEON;
        }

        public final AppUiTheme getEMERALD_FOREST() {
            return AppUiTheme.EMERALD_FOREST;
        }

        public final AppUiTheme getSUNSET_AMBER() {
            return AppUiTheme.SUNSET_AMBER;
        }

        public final List<AppUiTheme> getALL_THEMES() {
            return AppUiTheme.ALL_THEMES;
        }

        public final AppUiTheme findById(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            for (AppUiTheme theme : getALL_THEMES()) {
                if (Intrinsics.areEqual(theme.getId(), id)) {
                    return theme;
                }
            }
            return getDARK_OBSIDIAN();
        }
    }

    static {
        DARK_OBSIDIAN = new AppUiTheme("dark_obsidian", "Dark Obsidian Glass", "Dark Glass", "Dark obsidian with Electric Blue accents", true, true, Color.parseColor("#0F1117"), Color.parseColor("#222A3A"), Color.parseColor("#33FFFFFF"), Color.parseColor("#2979FF"), Color.parseColor("#FFFFFF"), Color.parseColor("#A0AEC0"), Color.parseColor("#131620"), Color.parseColor("#2979FF"), Arrays.asList(Integer.valueOf(Color.parseColor("#161B22")), Integer.valueOf(Color.parseColor("#1F6FEB")), Integer.valueOf(Color.parseColor("#58A6FF"))));
        LIGHT_CRYSTAL = new AppUiTheme("light_crystal", "Light Crystal Glass", "Light Glass", "Clean crystal with Sapphire Blue accents", false, true, Color.parseColor("#F4F6F9"), Color.parseColor("#FFFFFF"), Color.parseColor("#E2E8F0"), Color.parseColor("#2563EB"), Color.parseColor("#0F172A"), Color.parseColor("#475569"), Color.parseColor("#FFFFFF"), Color.parseColor("#2563EB"), Arrays.asList(Integer.valueOf(Color.parseColor("#CBD5E1")), Integer.valueOf(Color.parseColor("#FFFFFF")), Integer.valueOf(Color.parseColor("#2563EB"))));
        CYBERPUNK_NEON = new AppUiTheme("cyberpunk_neon", "Cyberpunk Neon Glass", "Neon Glass", "Futuristic void with Neon Cyan accents", true, true, Color.parseColor("#0B0813"), Color.parseColor("#1F1538"), Color.parseColor("#4D00E5FF"), Color.parseColor("#00E5FF"), Color.parseColor("#F3F0FF"), Color.parseColor("#A397C8"), Color.parseColor("#120D22"), Color.parseColor("#00E5FF"), Arrays.asList(Integer.valueOf(Color.parseColor("#1A102F")), Integer.valueOf(Color.parseColor("#9D4EDD")), Integer.valueOf(Color.parseColor("#00E5FF"))));
        EMERALD_FOREST = new AppUiTheme("emerald_forest", "Emerald Forest Glass", "Emerald Glass", "Pine forest with Emerald Mint accents", true, true, Color.parseColor("#07120D"), Color.parseColor("#10291D"), Color.parseColor("#4000E676"), Color.parseColor("#00E676"), Color.parseColor("#E8F5E9"), Color.parseColor("#81C784"), Color.parseColor("#0A1A12"), Color.parseColor("#00E676"), Arrays.asList(Integer.valueOf(Color.parseColor("#0D2818")), Integer.valueOf(Color.parseColor("#2D6A4F")), Integer.valueOf(Color.parseColor("#00E676"))));
        SUNSET_AMBER = new AppUiTheme("sunset_amber", "Sunset Amber Glass", "Amber Glass", "Warm dusk with Golden Amber accents", true, true, Color.parseColor("#140E0A"), Color.parseColor("#2C1A11"), Color.parseColor("#4DFF9100"), Color.parseColor("#FF9100"), Color.parseColor("#FFF3E0"), Color.parseColor("#FFB74D"), Color.parseColor("#1C130D"), Color.parseColor("#FF9100"), Arrays.asList(Integer.valueOf(Color.parseColor("#2A1810")), Integer.valueOf(Color.parseColor("#D97706")), Integer.valueOf(Color.parseColor("#FF9100"))));

        DRACULA = new AppUiTheme("dracula", "Dracula", "Vampire Dark", "Iconic dark theme with Vampire Purple accents", true, true, Color.parseColor("#282A36"), Color.parseColor("#21222C"), Color.parseColor("#44475A"), Color.parseColor("#BD93F9"), Color.parseColor("#F8F8F2"), Color.parseColor("#6272A4"), Color.parseColor("#1E1F29"), Color.parseColor("#BD93F9"), Arrays.asList(Integer.valueOf(Color.parseColor("#282A36")), Integer.valueOf(Color.parseColor("#BD93F9")), Integer.valueOf(Color.parseColor("#50FA7B"))));
        ONE_DARK = new AppUiTheme("one_dark", "One Dark", "Atom Dark", "Deep dark with vibrant Blue accents", true, true, Color.parseColor("#282C34"), Color.parseColor("#21252B"), Color.parseColor("#3E4451"), Color.parseColor("#61AFEF"), Color.parseColor("#ABB2BF"), Color.parseColor("#5C6370"), Color.parseColor("#1E2227"), Color.parseColor("#61AFEF"), Arrays.asList(Integer.valueOf(Color.parseColor("#282C34")), Integer.valueOf(Color.parseColor("#61AFEF")), Integer.valueOf(Color.parseColor("#98C379"))));
        NORD = new AppUiTheme("nord", "Nord", "Arctic Dark", "Cold arctic palette with Ice Blue accents", true, true, Color.parseColor("#2E3440"), Color.parseColor("#3B4252"), Color.parseColor("#4C566A"), Color.parseColor("#88C0D0"), Color.parseColor("#ECEFF4"), Color.parseColor("#D8DEE9"), Color.parseColor("#242933"), Color.parseColor("#88C0D0"), Arrays.asList(Integer.valueOf(Color.parseColor("#2E3440")), Integer.valueOf(Color.parseColor("#88C0D0")), Integer.valueOf(Color.parseColor("#81A1C1"))));
        MONOKAI = new AppUiTheme("monokai", "Monokai", "Code Classic", "Classic high-contrast dark with Hot Pink accents", true, true, Color.parseColor("#272822"), Color.parseColor("#1E1F1C"), Color.parseColor("#3E3D32"), Color.parseColor("#F92672"), Color.parseColor("#F8F8F2"), Color.parseColor("#75715E"), Color.parseColor("#191A17"), Color.parseColor("#F92672"), Arrays.asList(Integer.valueOf(Color.parseColor("#272822")), Integer.valueOf(Color.parseColor("#F92672")), Integer.valueOf(Color.parseColor("#A6E22E"))));
        GRUVBOX = new AppUiTheme("gruvbox", "Gruvbox Dark", "Retro Groove", "Retro warm groove with Golden Yellow accents", true, true, Color.parseColor("#282828"), Color.parseColor("#1D2021"), Color.parseColor("#3C3836"), Color.parseColor("#FABD2F"), Color.parseColor("#EBDBB2"), Color.parseColor("#A89984"), Color.parseColor("#191B1C"), Color.parseColor("#FABD2F"), Arrays.asList(Integer.valueOf(Color.parseColor("#282828")), Integer.valueOf(Color.parseColor("#FABD2F")), Integer.valueOf(Color.parseColor("#B8BB26"))));
        TOKYO_NIGHT = new AppUiTheme("tokyo_night", "Tokyo Night", "Neon Metropolis", "Tokyo nocturnal aesthetic with Indigo Blue accents", true, true, Color.parseColor("#1A1B26"), Color.parseColor("#16161E"), Color.parseColor("#292E42"), Color.parseColor("#7AA2F7"), Color.parseColor("#C0CAF5"), Color.parseColor("#565F89"), Color.parseColor("#13141C"), Color.parseColor("#7AA2F7"), Arrays.asList(Integer.valueOf(Color.parseColor("#1A1B26")), Integer.valueOf(Color.parseColor("#7AA2F7")), Integer.valueOf(Color.parseColor("#7DCFFF"))));
        CATPPUCCIN = new AppUiTheme("catppuccin", "Catppuccin Mocha", "Pastel Velvet", "Soothing mocha dark with Lavender accents", true, true, Color.parseColor("#1E1E2E"), Color.parseColor("#181825"), Color.parseColor("#313244"), Color.parseColor("#CBA6F7"), Color.parseColor("#CDD6F4"), Color.parseColor("#6C7086"), Color.parseColor("#11111B"), Color.parseColor("#CBA6F7"), Arrays.asList(Integer.valueOf(Color.parseColor("#1E1E2E")), Integer.valueOf(Color.parseColor("#CBA6F7")), Integer.valueOf(Color.parseColor("#89B4FA"))));
        CYBERPUNK = new AppUiTheme("cyberpunk", "Matrix Green", "Cyber Matrix", "Deep dark terminal with Neon Green accents", true, true, Color.parseColor("#0D1117"), Color.parseColor("#161B22"), Color.parseColor("#30363D"), Color.parseColor("#00FF66"), Color.parseColor("#00FF66"), Color.parseColor("#33FF99"), Color.parseColor("#080B0F"), Color.parseColor("#00FF66"), Arrays.asList(Integer.valueOf(Color.parseColor("#0D1117")), Integer.valueOf(Color.parseColor("#00FF66")), Integer.valueOf(Color.parseColor("#33FF99"))));
        SOLARIZED_DARK = new AppUiTheme("solarized_dark", "Solarized Dark", "Engineered Precision", "Calibrated precision palette with Cyan Blue accents", true, true, Color.parseColor("#002B36"), Color.parseColor("#073642"), Color.parseColor("#586E75"), Color.parseColor("#268BD2"), Color.parseColor("#93A1A1"), Color.parseColor("#657B83"), Color.parseColor("#00212B"), Color.parseColor("#268BD2"), Arrays.asList(Integer.valueOf(Color.parseColor("#002B36")), Integer.valueOf(Color.parseColor("#268BD2")), Integer.valueOf(Color.parseColor("#2AA198"))));
        CLASSIC = new AppUiTheme("classic", "Classic Termux", "Terminal Retro", "Authentic black terminal with Cornflower accents", true, true, Color.parseColor("#000000"), Color.parseColor("#161616"), Color.parseColor("#333333"), Color.parseColor("#6495ED"), Color.parseColor("#FFFFFF"), Color.parseColor("#808080"), Color.parseColor("#0A0A0A"), Color.parseColor("#6495ED"), Arrays.asList(Integer.valueOf(Color.parseColor("#000000")), Integer.valueOf(Color.parseColor("#6495ED")), Integer.valueOf(Color.parseColor("#00CD00"))));

        ALL_THEMES = Arrays.asList(DARK_OBSIDIAN, LIGHT_CRYSTAL, CYBERPUNK_NEON, EMERALD_FOREST, SUNSET_AMBER, DRACULA, ONE_DARK, NORD, MONOKAI, GRUVBOX, TOKYO_NIGHT, CATPPUCCIN, CYBERPUNK, SOLARIZED_DARK, CLASSIC);
    }
}
