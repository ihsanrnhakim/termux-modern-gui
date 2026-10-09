package com.termux.app.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.R;
import com.termux.app.data.models.Environment;
import com.termux.shared.android.resource.ResourceUtils;
import com.termux.shared.net.uri.UriScheme;
import com.termux.shared.shell.command.environment.UnixShellEnvironment;
import com.termux.shared.termux.TermuxConstants;
import com.termux.shared.termux.shell.command.environment.TermuxShellEnvironment;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EnvironmentManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\"\u0010\u001a\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006 "}, d2 = {"Lcom/termux/app/domain/EnvironmentManager;", "", "<init>", "()V", "PROOT_CONTAINER_PATHS", "", "", "DISTRO_DEFINITIONS", "Lcom/termux/app/domain/EnvironmentManager$DistroDef;", "getDISTRO_DEFINITIONS", "()Ljava/util/List;", "isDistroInstalled", "", "distroId", "getAllDistroStatuses", "Lcom/termux/app/domain/DistroInfo;", "detectInstalledDistros", "detectInstalledEnvironments", "Lcom/termux/app/data/models/Environment;", "removeDistro", "makeWritableRecursively", "", UriScheme.SCHEME_FILE, "Ljava/io/File;", "getInstallScript", "getLoginScript", "getToolExecutionScript", "command", "workingDir", "getFullExecutionCommand", "rawCommand", "DistroDef", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnvironmentManager {
    public static final EnvironmentManager INSTANCE = new EnvironmentManager();
    private static final List<String> PROOT_CONTAINER_PATHS = java.util.Arrays.asList("/data/data/com.termux/files/usr/var/lib/proot-distro/containers", "/data/data/com.termux/files/usr/var/lib/proot-distro/installed-rootfs", "/data/data/com.termux/files/home/.local/share/proot-distro/installed-rootfs");
    private static final List<DistroDef> DISTRO_DEFINITIONS = java.util.Arrays.asList(new DistroDef("ubuntu", "Ubuntu", "Popular, user-friendly & modern Linux", "~1.2 GB", R.drawable.ic_distro_ubuntu), new DistroDef("debian", "Debian", "Rock solid stability & huge package repository", "~1.0 GB", R.drawable.ic_distro_debian), new DistroDef("archlinux", "Arch Linux", "Cutting-edge rolling release distro", "~800 MB", R.drawable.ic_distro_archlinux), new DistroDef("alpine", "Alpine Linux", "Ultra-lightweight & resource-efficient", "~150 MB", R.drawable.ic_distro_alpine), new DistroDef("fedora", "Fedora", "Modern innovations with RPM packages", "~1.1 GB", R.drawable.ic_distro_fedora), new DistroDef("void", "Void Linux", "Fast, independent distribution with XBPS", "~700 MB", R.drawable.ic_distro_void), new DistroDef("opensuse", "OpenSUSE", "Reliable Enterprise-grade Linux with Zypper", "~1.3 GB", R.drawable.ic_distro_opensuse), new DistroDef("manjaro", "Manjaro", "User-friendly Arch-based Linux system", "~1.2 GB", R.drawable.ic_distro_manjaro), new DistroDef("rockylinux", "Rocky Linux", "Enterprise Linux compatible with RHEL", "~1.1 GB", R.drawable.ic_distro_rockylinux), new DistroDef("oracle", "Oracle Linux", "High performance Enterprise distribution", "~1.2 GB", R.drawable.ic_distro_oracle));

    private EnvironmentManager() {
    }

    public final List<DistroDef> getDISTRO_DEFINITIONS() {
        return DISTRO_DEFINITIONS;
    }

    /* JADX INFO: compiled from: EnvironmentManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/termux/app/domain/EnvironmentManager$DistroDef;", "", ResourceUtils.RES_TYPE_ID, "", "name", "description", "storageEstimate", "logoResId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getStorageEstimate", "getLogoResId", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DistroDef {
        private final String description;
        private final String id;
        private final int logoResId;
        private final String name;
        private final String storageEstimate;

        public static /* synthetic */ DistroDef copy$default(DistroDef distroDef, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = distroDef.id;
            }
            if ((i2 & 2) != 0) {
                str2 = distroDef.name;
            }
            if ((i2 & 4) != 0) {
                str3 = distroDef.description;
            }
            if ((i2 & 8) != 0) {
                str4 = distroDef.storageEstimate;
            }
            if ((i2 & 16) != 0) {
                i = distroDef.logoResId;
            }
            int i3 = i;
            String str5 = str3;
            return distroDef.copy(str, str2, str5, str4, i3);
        }

        
        
        
        
        
        public final DistroDef copy(String id, String name, String description, String storageEstimate, int logoResId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(storageEstimate, "storageEstimate");
            return new DistroDef(id, name, description, storageEstimate, logoResId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DistroDef)) {
                return false;
            }
            DistroDef distroDef = (DistroDef) other;
            return Intrinsics.areEqual(this.id, distroDef.id) && Intrinsics.areEqual(this.name, distroDef.name) && Intrinsics.areEqual(this.description, distroDef.description) && Intrinsics.areEqual(this.storageEstimate, distroDef.storageEstimate) && this.logoResId == distroDef.logoResId;
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.storageEstimate.hashCode()) * 31) + this.logoResId;
        }

        public String toString() {
            return "DistroDef(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", storageEstimate=" + this.storageEstimate + ", logoResId=" + this.logoResId + ')';
        }

        public DistroDef(String id, String name, String description, String storageEstimate, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(storageEstimate, "storageEstimate");
            this.id = id;
            this.name = name;
            this.description = description;
            this.storageEstimate = storageEstimate;
            this.logoResId = i;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getStorageEstimate() {
            return this.storageEstimate;
        }

        public final int getLogoResId() {
            return this.logoResId;
        }
    }

    public final boolean isDistroInstalled(String distroId) {
        Intrinsics.checkNotNullParameter(distroId, "distroId");
        Iterator<String> it = PROOT_CONTAINER_PATHS.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            File file = new File(it.next(), distroId);
            if (file.exists() && file.isDirectory()) {
                boolean z = new File(file, "bin/sh").exists() || new File(file, "usr/bin/sh").exists();
                boolean z2 = new File(file, "bin/bash").exists() || new File(file, "usr/bin/bash").exists();
                boolean zExists = new File(file, "etc").exists();
                if (z || z2) {
                    if (zExists) {
                        return true;
                    }
                }
            }
        }
    }

    public final List<DistroInfo> getAllDistroStatuses() {
        List<DistroDef> list = DISTRO_DEFINITIONS;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DistroDef distroDef : list) {
            arrayList.add(new DistroInfo(distroDef.getId(), distroDef.getName(), distroDef.getDescription(), distroDef.getStorageEstimate(), distroDef.getLogoResId(), "proot-distro install " + distroDef.getId(), "proot-distro login " + distroDef.getId(), INSTANCE.isDistroInstalled(distroDef.getId())));
        }
        return arrayList;
    }

    public final List<DistroInfo> detectInstalledDistros() {
        String string;
        String strValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DistroDef distroDef : DISTRO_DEFINITIONS) {
            if (isDistroInstalled(distroDef.getId())) {
                linkedHashMap.put(distroDef.getId(), new DistroInfo(distroDef.getId(), distroDef.getName(), distroDef.getDescription(), distroDef.getStorageEstimate(), distroDef.getLogoResId(), "proot-distro install " + distroDef.getId(), "proot-distro login " + distroDef.getId(), true));
            }
        }
        Iterator<String> it = PROOT_CONTAINER_PATHS.iterator();
        while (it.hasNext()) {
            File file = new File(it.next());
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    if (file2.isDirectory() && !linkedHashMap.containsKey(name)) {
                        Intrinsics.checkNotNull(name);
                        if (name.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            char cCharAt = name.charAt(0);
                            if (Character.isLowerCase(cCharAt)) {
                                Locale ROOT = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                strValueOf = CharsKt.titlecase(cCharAt, ROOT);
                            } else {
                                strValueOf = String.valueOf(cCharAt);
                            }
                            sb.append((Object) strValueOf);
                            String strSubstring = name.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            string = sb.toString();
                        } else {
                            string = name;
                        }
                        linkedHashMap.put(name, new DistroInfo(name, string, "Custom Linux Environment", "Local Storage", R.drawable.ic_distro_void, "proot-distro install " + name, "proot-distro login " + name, true));
                    }
                }
            }
        }
        return CollectionsKt.toList(linkedHashMap.values());
    }

    public final List<Environment> detectInstalledEnvironments() {
        List<DistroInfo> listDetectInstalledDistros = detectInstalledDistros();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDetectInstalledDistros, 10));
        for (DistroInfo distroInfo : listDetectInstalledDistros) {
            arrayList.add(new Environment("proot_" + distroInfo.getId(), distroInfo.getName() + " Linux", "proot-distro", distroInfo.getId(), INSTANCE.getFullExecutionCommand("proot-distro login " + distroInfo.getId()), "~", null, true, 0L, 320, null));
        }
        return arrayList;
    }

    public final boolean removeDistro(String distroId) {
        Intrinsics.checkNotNullParameter(distroId, "distroId");
        try {
            new ProcessBuilder("pkill", "-9", "-f", "proot.*" + distroId).start().waitFor(2L, TimeUnit.SECONDS);
        } catch (Exception unused) {
        }
        try {
            File file = new File(TermuxConstants.TERMUX_BIN_PREFIX_DIR_PATH, "proot-distro");
            if (file.exists() && file.canExecute()) {
                ProcessBuilder processBuilder = new ProcessBuilder(file.getAbsolutePath(), "remove", distroId);
                Map<String, String> mapEnvironment = processBuilder.environment();
                Intrinsics.checkNotNull(mapEnvironment);
                mapEnvironment.put(TermuxShellEnvironment.ENV_PREFIX, TermuxConstants.TERMUX_PREFIX_DIR_PATH);
                mapEnvironment.put(UnixShellEnvironment.ENV_PATH, "/data/data/com.termux/files/usr/bin:/system/bin:/system/xbin");
                mapEnvironment.put(UnixShellEnvironment.ENV_HOME, "/data/data/com.termux/files/home");
                processBuilder.start().waitFor(15L, TimeUnit.SECONDS);
            }
        } catch (Exception unused2) {
        }
        Iterator<String> it = PROOT_CONTAINER_PATHS.iterator();
        while (it.hasNext()) {
            File file2 = new File(it.next(), distroId);
            if (file2.exists()) {
                makeWritableRecursively(file2);
                FilesKt.deleteRecursively(file2);
            }
        }
        Iterator<String> it2 = PROOT_CONTAINER_PATHS.iterator();
        while (it2.hasNext()) {
            File file3 = new File(it2.next(), distroId);
            if (file3.exists()) {
                try {
                    new ProcessBuilder("rm", "-rf", file3.getAbsolutePath()).start().waitFor(10L, TimeUnit.SECONDS);
                } catch (Exception unused3) {
                }
            }
        }
        return !isDistroInstalled(distroId);
    }

    private final void makeWritableRecursively(File file) {
        File[] fileArrListFiles;
        try {
            file.setWritable(true, false);
            file.setReadable(true, false);
            file.setExecutable(true, false);
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                EnvironmentManager environmentManager = INSTANCE;
                Intrinsics.checkNotNull(file2);
                environmentManager.makeWritableRecursively(file2);
            }
        } catch (Exception unused) {
        }
    }

    public final String getInstallScript(String distroId) {
        Intrinsics.checkNotNullParameter(distroId, "distroId");
        return StringsKt.trimIndent("\n            export PREFIX=/data/data/com.termux/files/usr\n            export PATH=$PREFIX/bin:$PREFIX/bin/applets:/system/bin:/system/xbin:$PATH\n            export HOME=/data/data/com.termux/files/home\n            export TERMINFO=$PREFIX/share/terminfo\n            export TERMINFO_DIRS=$PREFIX/share/terminfo\n            export TERM=xterm-256color\n            export TERMUX_APP_PACKAGE_MANAGER=apt\n            export TERMUX_MAIN_PACKAGE_FORMAT=debian\n            export APT_CONFIG=$PREFIX/etc/apt/apt.conf\n            export DPKG_ADMINDIR=$PREFIX/var/lib/dpkg\n            export MAGIC=$PREFIX/share/misc/magic\n            export PROOT_LOADER=$PREFIX/libexec/proot/loader\n            export PROOT_LOADER_32=$PREFIX/libexec/proot/loader32\n            export PROOT_TMP_DIR=$PREFIX/tmp\n            export LD_LIBRARY_PATH=$PREFIX/lib:${LD_LIBRARY_PATH:-}\n            export TERMUX_PKG_NO_MIRROR_SELECT=1\n            export DEBIAN_FRONTEND=noninteractive\n            export PAGER=cat\n            cd $HOME\n            clear\n\n            echo \"=================================================\"\n            echo \"       Installing " + distroId + " Environment          \"\n            echo \"=================================================\"\n            echo \"\"\n\n            # Flow step 8: Safely verify shell configuration file permissions\n            if [ -f \"$PREFIX/etc/bash.bashrc\" ] && [ ! -r \"$PREFIX/etc/bash.bashrc\" ]; then\n                chmod u+rw \"$PREFIX/etc/bash.bashrc\" 2>/dev/null\n            fi\n            if [ -f \"$PREFIX/etc/profile\" ] && [ ! -r \"$PREFIX/etc/profile\" ]; then\n                chmod u+rw \"$PREFIX/etc/profile\" 2>/dev/null\n            fi\n\n            # Flow step 1: Check Termux repository & APT configuration\n            echo \"[1/6] Checking Termux repository & APT configuration...\"\n            mkdir -p \"$PREFIX/etc/apt/apt.conf.d\"\n            mkdir -p \"$PREFIX/etc/apt/preferences.d\"\n            mkdir -p \"$PREFIX/etc/apt/sources.list.d\"\n            mkdir -p \"$PREFIX/etc/apt/trusted.gpg.d\"\n            mkdir -p \"$PREFIX/var/lib/apt/lists/partial\"\n            mkdir -p \"$PREFIX/var/cache/apt/archives/partial\"\n            mkdir -p \"$PREFIX/var/log/apt\"\n            mkdir -p \"$PREFIX/var/lib/dpkg\"\n            if [ ! -f \"$PREFIX/var/lib/dpkg/status\" ]; then\n                touch \"$PREFIX/var/lib/dpkg/status\"\n            fi\n\n            if [ -d \"$PREFIX/share/termux-keyring\" ]; then\n                for k in \"$PREFIX/share/termux-keyring\"/*.gpg; do\n                    [ -f \"$k\" ] && cp -f \"$k\" \"$PREFIX/etc/apt/trusted.gpg.d/\" 2>/dev/null || true\n                done\n                if [ -f \"$PREFIX/share/termux-keyring/termux-autobuilds.gpg\" ]; then\n                    cp -f \"$PREFIX/share/termux-keyring/termux-autobuilds.gpg\" \"$PREFIX/etc/apt/trusted.gpg\" 2>/dev/null || true\n                fi\n            fi\n\n            cat << 'EOF' > \"$PREFIX/etc/apt/apt.conf\"\nDir \"/data/data/com.termux/files/usr\";\nDir::State \"var/lib/apt/\";\nDir::State::status \"/data/data/com.termux/files/usr/var/lib/dpkg/status\";\nDir::Cache \"var/cache/apt/\";\nDir::Etc \"etc/apt/\";\nDir::Etc::trusted \"trusted.gpg\";\nDir::Etc::trustedparts \"trusted.gpg.d\";\nDir::Bin::methods \"/data/data/com.termux/files/usr/lib/apt/methods\";\nDir::Bin::dpkg \"/data/data/com.termux/files/usr/bin/dpkg\";\nDir::Log \"var/log/apt\";\nDPKG::Options {\"--admindir=/data/data/com.termux/files/usr/var/lib/dpkg\"};\nAcquire::http::Timeout \"15\";\nAcquire::https::Timeout \"15\";\nAcquire::Force-IPv4 \"true\";\nEOF\n\n            if ! command -v apt-get >/dev/null 2>&1; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] ERROR: 'apt-get' utility not found!\"\n                echo \"=================================================\"\n                echo \"APT package manager is missing in $PREFIX/bin.\"\n                echo \"Please restart TerminalCode to re-extract base files.\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n            echo \" [✓] APT configuration verified.\"\n            echo \"\"\n\n            # Flow step 3 & 4: Validate repository/mirror. Fallback to official mirror on failure\n            echo \"[2/6] Validating repository mirror...\"\n            test_mirror_conn() {\n                local target=\"$1\"\n                curl -4 -s -f -L -A \"Termux-APT\" --connect-timeout 4 -m 8 -I \"${target%/}/dists/stable/InRelease\" >/dev/null 2>&1 || \\\n                curl -s -f -L -A \"Termux-APT\" --connect-timeout 4 -m 8 -I \"${target%/}/dists/stable/InRelease\" >/dev/null 2>&1 || \\\n                curl -4 -s -f -L -A \"Termux-APT\" --connect-timeout 4 -m 8 -I \"${target%/}/dists/stable/Release\" >/dev/null 2>&1 || \\\n                curl -s -f -L -A \"Termux-APT\" --connect-timeout 4 -m 8 -I \"${target%/}/dists/stable/Release\" >/dev/null 2>&1\n            }\n\n            OFFICIAL_PRIMARY=\"https://packages-cf.termux.dev/apt/termux-main\"\n            OFFICIAL_FALLBACK=\"https://packages.termux.dev/apt/termux-main\"\n\n            VALID_MIRROR=\"\"\n            if [ -f \"$PREFIX/etc/apt/sources.list\" ]; then\n                ACTIVE_MIRROR=$(grep -E '^[[:space:]]*deb[[:space:]]+' \"$PREFIX/etc/apt/sources.list\" | head -n 1 | awk '{print $2}')\n                if [ -n \"$ACTIVE_MIRROR\" ]; then\n                    echo \"Validating active repository mirror: $ACTIVE_MIRROR...\"\n                    if test_mirror_conn \"$ACTIVE_MIRROR\"; then\n                        VALID_MIRROR=\"$ACTIVE_MIRROR\"\n                        echo \" [✓] Active mirror is reachable.\"\n                    else\n                        echo \" [!] Active mirror $ACTIVE_MIRROR is not responding. Switching to official repository...\"\n                    fi\n                fi\n            fi\n\n            if [ -z \"$VALID_MIRROR\" ]; then\n                echo \"Testing official repository connectivity ($OFFICIAL_FALLBACK)...\"\n                if test_mirror_conn \"$OFFICIAL_PRIMARY\"; then\n                    VALID_MIRROR=\"$OFFICIAL_PRIMARY\"\n                    echo \"deb $OFFICIAL_PRIMARY/ stable main\" > \"$PREFIX/etc/apt/sources.list\"\n                    echo \" [✓] Connected to official repository (Cloudflare CDN).\"\n                elif test_mirror_conn \"$OFFICIAL_FALLBACK\"; then\n                    VALID_MIRROR=\"$OFFICIAL_FALLBACK\"\n                    echo \"deb $OFFICIAL_FALLBACK/ stable main\" > \"$PREFIX/etc/apt/sources.list\"\n                    echo \" [✓] Connected to official repository (packages.termux.dev).\"\n                elif test_mirror_conn \"https://mirrors.tuna.tsinghua.edu.cn/termux/apt/termux-main\"; then\n                    VALID_MIRROR=\"https://mirrors.tuna.tsinghua.edu.cn/termux/apt/termux-main\"\n                    echo \"deb $VALID_MIRROR/ stable main\" > \"$PREFIX/etc/apt/sources.list\"\n                    echo \" [✓] Connected to official global mirror.\"\n                fi\n            fi\n\n            if [ -n \"$VALID_MIRROR\" ]; then\n                echo \" [✓] Termux repository & mirror validated: $VALID_MIRROR\"\n            else\n                if command -v file >/dev/null 2>&1; then\n                    echo \" [!] Repository mirror connectivity check timed out on mobile network.\"\n                    echo \" [*] Core utilities ('file', 'proot', 'proot-distro') are already installed locally.\"\n                    echo \" [*] Defaulting to official repository ($OFFICIAL_FALLBACK) and proceeding...\"\n                    echo \"deb https://packages-cf.termux.dev/apt/termux-main/ stable main\" > \"$PREFIX/etc/apt/sources.list\"\n                else\n                    echo \"\"\n                    echo \"=================================================\"\n                    echo \" [✗] ERROR: Unable to reach official repository ($OFFICIAL_FALLBACK)!\"\n                    echo \"=================================================\"\n                    echo \"Cannot install missing dependency 'file' without repository access.\"\n                    echo \"Please check your internet connection and try again.\"\n                    echo \"=================================================\"\n                    exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n                fi\n            fi\n            echo \"\"\n\n            # Flow step 2: Pastikan package \"file\" tersedia dan terinstall. Jika belum, install dengan apt\n            echo \"[3/6] Checking package 'file'...\"\n            if ! command -v file >/dev/null 2>&1; then\n                echo \"Package 'file' is not found. Installing via APT...\"\n                echo \"Updating package repository index...\"\n                apt-get update -o Acquire::Force-IPv4=true -o Acquire::http::Timeout=15\n                APT_UPDATE_STATUS=$?\n                if [ $APT_UPDATE_STATUS -ne 0 ]; then\n                    echo \"\"\n                    echo \"=================================================\"\n                    echo \" [✗] ERROR: 'apt-get update' failed (exit code $APT_UPDATE_STATUS)!\"\n                    echo \"=================================================\"\n                    exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n                fi\n\n                echo \"Running 'apt-get install -y file'...\"\n                apt-get install -y --no-install-recommends file\n                APT_INSTALL_STATUS=$?\n                if [ $APT_INSTALL_STATUS -ne 0 ]; then\n                    echo \"\"\n                    echo \"=================================================\"\n                    echo \" [✗] ERROR: 'apt-get install file' failed (exit code $APT_INSTALL_STATUS)!\"\n                    echo \"=================================================\"\n                    exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n                fi\n\n                if ! command -v file >/dev/null 2>&1; then\n                    echo \"\"\n                    echo \"=================================================\"\n                    echo \" [✗] ERROR: 'file' binary not found after installation!\"\n                    echo \"=================================================\"\n                    exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n                fi\n                echo \" [✓] Package 'file' installed successfully.\"\n            else\n                echo \" [✓] Package 'file' is available.\"\n            fi\n            echo \"\"\n\n            # Prerequisite check: Proot & container engine\n            echo \"[4/6] Verifying installer prerequisites...\"\n            if [ -f \"$PREFIX/bin/proot-distro\" ] && [ ! -x \"$PREFIX/bin/proot-distro\" ]; then\n                chmod u+x \"$PREFIX/bin/proot-distro\"\n            fi\n            if ! command -v proot-distro >/dev/null 2>&1; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] ERROR: 'proot-distro' utility not found!\"\n                echo \"=================================================\"\n                echo \"Core utility is missing from $PREFIX/bin.\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            if [ -f \"$PREFIX/bin/proot\" ] && [ ! -x \"$PREFIX/bin/proot\" ]; then\n                chmod u+x \"$PREFIX/bin/proot\"\n            fi\n            if ! command -v proot >/dev/null 2>&1; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] ERROR: 'proot' binary not found or not executable!\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            PLUGIN_FILE=\"$PREFIX/etc/proot-distro/" + distroId + ".sh\"\n            if [ ! -f \"$PLUGIN_FILE\" ]; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] ERROR: Distribution profile for '" + distroId + "' not found!\"\n                echo \"=================================================\"\n                echo \"Missing profile: $PLUGIN_FILE\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            DISTRO_ROOTFS=\"$PREFIX/var/lib/proot-distro/installed-rootfs/" + distroId + "\"\n            if [ -d \"$DISTRO_ROOTFS\" ]; then\n                if [ -d \"$DISTRO_ROOTFS/bin\" ] && [ -d \"$DISTRO_ROOTFS/etc\" ]; then\n                    echo \"Checking operational state of existing " + distroId + " rootfs...\"\n                    if proot-distro login \"" + distroId + "\" -- /bin/bash -c \"exit 0\" >/dev/null 2>&1 || \\\n                       proot-distro login \"" + distroId + "\" -- /bin/sh -c \"exit 0\" >/dev/null 2>&1; then\n                        echo \"\"\n                        echo \"=================================================\"\n                        echo \" [*] Distribution '" + distroId + "' is ALREADY installed and operational.\"\n                        echo \"=================================================\"\n                        echo \"To log in directly: proot-distro login " + distroId + "\"\n                        echo \"To reinstall clean: proot-distro reset " + distroId + "\"\n                        echo \"=================================================\"\n                        echo \"Launching " + distroId + " session now...\"\n                        sleep 1\n                        proot-distro login \"" + distroId + "\" --shared-tmp\n                        exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n                    else\n                        echo \" [!] Existing installation appears incomplete or broken. Cleaning up before clean install...\"\n                        chmod -R u+rwx \"$DISTRO_ROOTFS\" 2>/dev/null\n                        rm -rf \"$DISTRO_ROOTFS\"\n                    fi\n                else\n                    echo \" [!] Cleaning up incomplete files from previous attempt...\"\n                    chmod -R u+rwx \"$DISTRO_ROOTFS\" 2>/dev/null\n                    rm -rf \"$DISTRO_ROOTFS\"\n                fi\n            fi\n            echo \" [✓] Prerequisites verified.\"\n            echo \"\"\n\n            # Flow step 5 & 6: Run proot-distro install " + distroId + " dan cek exit code\n            echo \"[5/6] Downloading and installing " + distroId + " rootfs...\"\n            echo \"-------------------------------------------------\"\n            proot-distro install \"" + distroId + "\"\n            INSTALL_STATUS=$?\n            echo \"-------------------------------------------------\"\n\n            if [ $INSTALL_STATUS -ne 0 ]; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] ERROR: 'proot-distro install " + distroId + "' FAILED!\"\n                echo \"=================================================\"\n                echo \"Command exited with status code: $INSTALL_STATUS\"\n                echo \"Installation failed. Terminating process immediately.\"\n                echo \"=================================================\"\n                if [ -d \"$DISTRO_ROOTFS\" ] && [ ! -f \"$DISTRO_ROOTFS/bin/sh\" ]; then\n                    echo \"Cleaning up incomplete rootfs files...\"\n                    chmod -R u+rwx \"$DISTRO_ROOTFS\" 2>/dev/null\n                    rm -rf \"$DISTRO_ROOTFS\"\n                fi\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n            echo \" [✓] Rootfs extraction completed.\"\n            echo \"\"\n\n            # Flow step 7 & 9: Validasi proot-distro login " + distroId + " dan cek apakah bash bisa berjalan\n            echo \"[6/6] Validating " + distroId + " container & bash execution...\"\n            if [ ! -d \"$DISTRO_ROOTFS\" ]; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] VALIDATION ERROR: Rootfs directory was not created!\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            if [ ! -f \"$DISTRO_ROOTFS/bin/bash\" ] && [ ! -f \"$DISTRO_ROOTFS/usr/bin/bash\" ] && \\\n               [ ! -f \"$DISTRO_ROOTFS/bin/sh\" ] && [ ! -f \"$DISTRO_ROOTFS/usr/bin/sh\" ]; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] VALIDATION ERROR: Shell binary missing inside " + distroId + "!\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            echo \"Testing shell execution inside " + distroId + "...\"\n            if [ -f \"$DISTRO_ROOTFS/bin/bash\" ] || [ -f \"$DISTRO_ROOTFS/usr/bin/bash\" ]; then\n                VALIDATION_OUTPUT=$(proot-distro login \"" + distroId + "\" -- /bin/bash -c \"echo '__TERMINALCODE_CONTAINER_OK__'\" 2>&1)\n            else\n                VALIDATION_OUTPUT=$(proot-distro login \"" + distroId + "\" -- /bin/sh -c \"echo '__TERMINALCODE_CONTAINER_OK__'\" 2>&1)\n            fi\n            VALIDATION_STATUS=$?\n\n            if [ $VALIDATION_STATUS -ne 0 ] || ! echo \"$VALIDATION_OUTPUT\" | grep -q \"__TERMINALCODE_CONTAINER_OK__\"; then\n                echo \"\"\n                echo \"=================================================\"\n                echo \" [✗] VALIDATION ERROR: Shell failed to execute in container!\"\n                echo \"=================================================\"\n                echo \"Exit code: $VALIDATION_STATUS\"\n                echo \"Details:\"\n                echo \"$VALIDATION_OUTPUT\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            # Flow step 9: Only display success banner when all validation steps passed\n            echo \"\"\n            echo \"=================================================\"\n            echo \" [✓] " + distroId + " installed successfully!          \"\n            echo \"=================================================\"\n            echo \"Validation summary:\"\n            echo \" • Termux repository: OK\"\n            echo \" • Package 'file': OK\"\n            echo \" • Mirror verification: OK\"\n            echo \" • Rootfs installation: OK (code 0)\"\n            echo \" • Container & bash validation: OK (code 0)\"\n            echo \"=================================================\"\n            echo \"\"\n            echo \"Starting " + distroId + " session now...\"\n            sleep 1\n            proot-distro login \"" + distroId + "\" --shared-tmp\n            exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n        ");
    }

    public final String getLoginScript(String distroId) {
        Intrinsics.checkNotNullParameter(distroId, "distroId");
        return StringsKt.trimIndent("\n            export PREFIX=/data/data/com.termux/files/usr\n            export PATH=$PREFIX/bin:$PREFIX/bin/applets:/system/bin:/system/xbin:$PATH\n            export HOME=/data/data/com.termux/files/home\n            export TERMINFO=$PREFIX/share/terminfo\n            export TERMINFO_DIRS=$PREFIX/share/terminfo\n            export TERM=xterm-256color\n            export TERMUX_APP_PACKAGE_MANAGER=apt\n            export TERMUX_MAIN_PACKAGE_FORMAT=debian\n            export APT_CONFIG=$PREFIX/etc/apt/apt.conf\n            export DPKG_ADMINDIR=$PREFIX/var/lib/dpkg\n            export MAGIC=$PREFIX/share/misc/magic\n            export PROOT_LOADER=$PREFIX/libexec/proot/loader\n            export PROOT_LOADER_32=$PREFIX/libexec/proot/loader32\n            export PROOT_TMP_DIR=$PREFIX/tmp\n            export LD_LIBRARY_PATH=$PREFIX/lib:${LD_LIBRARY_PATH:-}\n            export TERMUX_PKG_NO_MIRROR_SELECT=1\n            cd $HOME\n            clear\n\n            # Safely verify user readability of configuration files\n            if [ -f \"$PREFIX/etc/bash.bashrc\" ] && [ ! -r \"$PREFIX/etc/bash.bashrc\" ]; then\n                chmod u+rw \"$PREFIX/etc/bash.bashrc\" 2>/dev/null\n            fi\n            if [ -f \"$PREFIX/etc/profile\" ] && [ ! -r \"$PREFIX/etc/profile\" ]; then\n                chmod u+rw \"$PREFIX/etc/profile\" 2>/dev/null\n            fi\n\n            DISTRO_ROOTFS=\"$PREFIX/var/lib/proot-distro/installed-rootfs/" + distroId + "\"\n            if [ ! -d \"$DISTRO_ROOTFS\" ] || [ ! -f \"$DISTRO_ROOTFS/bin/sh\" ]; then\n                echo \"=================================================\"\n                echo \" [✗] Environment '" + distroId + "' is NOT installed!\"\n                echo \"=================================================\"\n                echo \"To install " + distroId + ", run:\"\n                echo \"   proot-distro install " + distroId + "\"\n                echo \"=================================================\"\n                exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n            fi\n\n            printf \"\\033]0;%s\\007\" \"" + distroId + "\"\n            echo \"=================================================\"\n            echo \"  Logging into " + distroId + " Environment...          \"\n            echo \"=================================================\"\n            proot-distro login " + distroId + " --shared-tmp\n            printf \"\\033]0;TerminalCode\\007\"\n            exec bash --noprofile --rcfile \"$PREFIX/etc/bash.bashrc\"\n        ");
    }

    public static /* synthetic */ String getToolExecutionScript$default(EnvironmentManager environmentManager, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "~";
        }
        return environmentManager.getToolExecutionScript(str, str2, str3);
    }

    public final String getToolExecutionScript(String distroId, String command, String workingDir) {
        String str;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(workingDir, "workingDir");
        if (StringsKt.isBlank(workingDir) || Intrinsics.areEqual(workingDir, "~") || Intrinsics.areEqual(workingDir, "Default")) {
            str = "cd ~";
        } else {
            str = "cd " + workingDir;
        }
        if (distroId == null || Intrinsics.areEqual(distroId, TermuxConstants.TERMUX_GITHUB_ORGANIZATION_NAME) || StringsKt.isBlank(distroId)) {
            return StringsKt.trimIndent("\n                export PREFIX=/data/data/com.termux/files/usr\n                export PATH=$PREFIX/bin:$PREFIX/bin/applets:/system/bin:/system/xbin:$PATH\n                export HOME=/data/data/com.termux/files/home\n                export TERMINFO=$PREFIX/share/terminfo\n                export TERMINFO_DIRS=$PREFIX/share/terminfo\n                export TERM=xterm-256color\n                export TERMUX_APP_PACKAGE_MANAGER=apt\n                export TERMUX_MAIN_PACKAGE_FORMAT=debian\n                export APT_CONFIG=$PREFIX/etc/apt/apt.conf\n                export DPKG_ADMINDIR=$PREFIX/var/lib/dpkg\n                export MAGIC=$PREFIX/share/misc/magic\n                export PROOT_LOADER=$PREFIX/libexec/proot/loader\n                export PROOT_LOADER_32=$PREFIX/libexec/proot/loader32\n                export PROOT_TMP_DIR=$PREFIX/tmp\n                export LD_LIBRARY_PATH=$PREFIX/lib:${LD_LIBRARY_PATH:-}\n                export TERMUX_PKG_NO_MIRROR_SELECT=1\n                cd $HOME\n                clear\n                " + str + "\n                " + command + "\n                exec bash --noprofile --rcfile $PREFIX/etc/bash.bashrc\n            ");
        }
        return StringsKt.trimIndent("\n                export PREFIX=/data/data/com.termux/files/usr\n                export PATH=$PREFIX/bin:$PREFIX/bin/applets:/system/bin:/system/xbin:$PATH\n                export HOME=/data/data/com.termux/files/home\n                export TERMINFO=$PREFIX/share/terminfo\n                export TERMINFO_DIRS=$PREFIX/share/terminfo\n                export TERM=xterm-256color\n                export TERMUX_APP_PACKAGE_MANAGER=apt\n                export TERMUX_MAIN_PACKAGE_FORMAT=debian\n                export APT_CONFIG=$PREFIX/etc/apt/apt.conf\n                export DPKG_ADMINDIR=$PREFIX/var/lib/dpkg\n                export MAGIC=$PREFIX/share/misc/magic\n                export PROOT_LOADER=$PREFIX/libexec/proot/loader\n                export PROOT_LOADER_32=$PREFIX/libexec/proot/loader32\n                export PROOT_TMP_DIR=$PREFIX/tmp\n                export LD_LIBRARY_PATH=$PREFIX/lib:${LD_LIBRARY_PATH:-}\n                export TERMUX_PKG_NO_MIRROR_SELECT=1\n                cd $HOME\n                clear\n\n                DISTRO_ROOTFS=\"$PREFIX/var/lib/proot-distro/installed-rootfs/" + distroId + "\"\n                if [ ! -d \"$DISTRO_ROOTFS\" ] || [ ! -f \"$DISTRO_ROOTFS/bin/sh\" ]; then\n                    echo \"=================================================\"\n                    echo \" [✗] Environment '" + distroId + "' is NOT installed!\"\n                    echo \"=================================================\"\n                    echo \"Please install " + distroId + " first before running tools in it.\"\n                    echo \"Command: proot-distro install " + distroId + "\"\n                    echo \"=================================================\"\n                    exec bash --noprofile --rcfile $PREFIX/etc/bash.bashrc\n                fi\n\n                echo \"=================================================\"\n                echo \"  Launching Tool in " + distroId + "...                 \"\n                echo \"=================================================\"\n                proot-distro login " + distroId + " --shared-tmp -- bash -c \"" + str + "; " + command + "; exec bash\"\n                exec bash --noprofile --rcfile $PREFIX/etc/bash.bashrc\n            ");
    }

    public final String getFullExecutionCommand(String rawCommand) {
        Intrinsics.checkNotNullParameter(rawCommand, "rawCommand");
        return StringsKt.trimIndent("\n            export PREFIX=/data/data/com.termux/files/usr\n            export PATH=$PREFIX/bin:$PREFIX/bin/applets:/system/bin:/system/xbin:$PATH\n            export HOME=/data/data/com.termux/files/home\n            export TERMINFO=$PREFIX/share/terminfo\n            export TERMINFO_DIRS=$PREFIX/share/terminfo\n            export TERM=xterm-256color\n            export TERMUX_APP_PACKAGE_MANAGER=apt\n            export TERMUX_MAIN_PACKAGE_FORMAT=debian\n            export APT_CONFIG=$PREFIX/etc/apt/apt.conf\n            export DPKG_ADMINDIR=$PREFIX/var/lib/dpkg\n            export MAGIC=$PREFIX/share/misc/magic\n            export PROOT_LOADER=$PREFIX/libexec/proot/loader\n            export PROOT_LOADER_32=$PREFIX/libexec/proot/loader32\n            export PROOT_TMP_DIR=$PREFIX/tmp\n            export LD_LIBRARY_PATH=$PREFIX/lib:${LD_LIBRARY_PATH:-}\n            export TERMUX_PKG_NO_MIRROR_SELECT=1\n            cd $HOME\n            " + rawCommand + "\n        ");
    }
}
