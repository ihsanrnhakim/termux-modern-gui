package com.termux.app.ui.styling;

import android.content.Context;
import android.graphics.Typeface;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.app.data.models.Environment$$ExternalSyntheticBackport0;
import com.termux.shared.android.resource.ResourceUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final /* data */ class TerminalFont {
    private final String assetPath;
    private final File customFile;
    private final String id;
    private final boolean isCustom;
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Companion Companion = INSTANCE;
    private static final List<TerminalFont> ALL_FONTS = java.util.Arrays.asList(new TerminalFont("jetbrains_mono", "JetBrains Mono", "fonts/jetbrains_mono.ttf", false, null, 24, null), new TerminalFont("fira_code", "Fira Code", "fonts/fira_code.ttf", false, null, 24, null), new TerminalFont("cascadia_mono", "Cascadia Code", "fonts/cascadia_mono.ttf", false, null, 24, null), new TerminalFont("dejavu_sans_mono", "DejaVu Sans Mono", "fonts/dejavu_sans_mono.ttf", false, null, 24, null), new TerminalFont("anonymous_pro", "Anonymous Pro", "fonts/anonymous_pro.ttf", false, null, 24, null), new TerminalFont("system_monospace", "System Monospace", null, false, null, 24, null));

    public static /* synthetic */ TerminalFont copy$default(TerminalFont terminalFont, String str, String str2, String str3, boolean z, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = terminalFont.id;
        }
        if ((i & 2) != 0) {
            str2 = terminalFont.name;
        }
        if ((i & 4) != 0) {
            str3 = terminalFont.assetPath;
        }
        if ((i & 8) != 0) {
            z = terminalFont.isCustom;
        }
        if ((i & 16) != 0) {
            file = terminalFont.customFile;
        }
        File file2 = file;
        String str4 = str3;
        return terminalFont.copy(str, str2, str4, z, file2);
    }

    
    
    
    
    
    public final TerminalFont copy(String id, String name, String assetPath, boolean isCustom, File customFile) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new TerminalFont(id, name, assetPath, isCustom, customFile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TerminalFont)) {
            return false;
        }
        TerminalFont terminalFont = (TerminalFont) other;
        return Intrinsics.areEqual(this.id, terminalFont.id) && Intrinsics.areEqual(this.name, terminalFont.name) && Intrinsics.areEqual(this.assetPath, terminalFont.assetPath) && this.isCustom == terminalFont.isCustom && Intrinsics.areEqual(this.customFile, terminalFont.customFile);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.assetPath;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isCustom)) * 31;
        File file = this.customFile;
        return iHashCode2 + (file != null ? file.hashCode() : 0);
    }

    public String toString() {
        return "TerminalFont(id=" + this.id + ", name=" + this.name + ", assetPath=" + this.assetPath + ", isCustom=" + this.isCustom + ", customFile=" + this.customFile + ')';
    }

    public TerminalFont(String id, String name, String str, boolean z, File file) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.assetPath = str;
        this.isCustom = z;
        this.customFile = file;
    }

    public /* synthetic */ TerminalFont(String str, String str2, String str3, boolean z, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : file);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getAssetPath() {
        return this.assetPath;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final File getCustomFile() {
        return this.customFile;
    }

    public final Typeface getTypeface(Context context) {
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (this.isCustom && (file = this.customFile) != null && file.exists()) {
                return Typeface.createFromFile(this.customFile);
            }
            if (this.assetPath != null) {
                return Typeface.createFromAsset(context.getAssets(), this.assetPath);
            }
            return Typeface.MONOSPACE;
        } catch (Exception unused) {
            return Typeface.MONOSPACE;
        }
    }

    public final boolean applyFont(Context context) {
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File file2 = new File(new File(context.getFilesDir(), "home"), ".termux");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(file2, "font.ttf");
            if (this.isCustom && (file = this.customFile) != null && file.exists()) {
                java.nio.file.Files.copy(this.customFile.toPath(), file3.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                return true;
            }
            if (this.assetPath != null) {
                try (InputStream inputStream = context.getAssets().open(this.assetPath);
                     FileOutputStream fos = new FileOutputStream(file3)) {
                    byte[] buffer = new byte[8192];
                    int len;
                    while ((len = inputStream.read(buffer)) != -1) {
                        fos.write(buffer, 0, len);
                    }
                }
            }
            try {
                File constTarget = com.termux.shared.termux.TermuxConstants.TERMUX_FONT_FILE;
                if (constTarget != null && !constTarget.getAbsolutePath().equals(file3.getAbsolutePath())) {
                    if (file3.exists()) {
                        File p = constTarget.getParentFile();
                        if (p != null && !p.exists()) p.mkdirs();
                        java.nio.file.Files.copy(file3.toPath(), constTarget.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    } else if (constTarget.exists()) {
                        constTarget.delete();
                    }
                }
            } catch (Exception ignored) {}
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<TerminalFont> getALL_FONTS() {
            return TerminalFont.ALL_FONTS;
        }
    }
}
