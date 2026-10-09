package com.termux.app.ui.backup;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.BuildConfig;
import com.termux.app.data.AppDatabase;
import com.termux.app.data.models.Environment$$ExternalSyntheticBackport0;
import com.termux.app.data.models.QuickCommand;
import com.termux.shared.android.resource.ResourceUtils;
import com.termux.shared.net.uri.UriScheme;
import com.termux.shared.termux.TermuxConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BackupManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/termux/app/ui/backup/BackupManager;", "", "<init>", "()V", "BACKUP_DIR_PATH", "", "getBackupDirectory", "Ljava/io/File;", "listAvailableBackups", "", "createBackup", "Lcom/termux/app/ui/backup/BackupManager$BackupResult;", "context", "Landroid/content/Context;", "restoreBackup", "Lcom/termux/app/ui/backup/BackupManager$RestoreResult;", "backupFile", "BackupResult", "RestoreResult", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BackupManager {
    private static final String BACKUP_DIR_PATH = "/sdcard/TermuxGUI_Backup";
    public static final BackupManager INSTANCE = new BackupManager();

    private BackupManager() {
    }

    /* JADX INFO: compiled from: BackupManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/termux/app/ui/backup/BackupManager$BackupResult;", "", "success", "", UriScheme.SCHEME_FILE, "Ljava/io/File;", "toolsCount", "", "message", "", "<init>", "(ZLjava/io/File;ILjava/lang/String;)V", "getSuccess", "()Z", "getFile", "()Ljava/io/File;", "getToolsCount", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BackupResult {
        private final File file;
        private final String message;
        private final boolean success;
        private final int toolsCount;

        public static /* synthetic */ BackupResult copy$default(BackupResult backupResult, boolean z, File file, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = backupResult.success;
            }
            if ((i2 & 2) != 0) {
                file = backupResult.file;
            }
            if ((i2 & 4) != 0) {
                i = backupResult.toolsCount;
            }
            if ((i2 & 8) != 0) {
                str = backupResult.message;
            }
            return backupResult.copy(z, file, i, str);
        }

        
        
        
        
        public final BackupResult copy(boolean success, File file, int toolsCount, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new BackupResult(success, file, toolsCount, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackupResult)) {
                return false;
            }
            BackupResult backupResult = (BackupResult) other;
            return this.success == backupResult.success && Intrinsics.areEqual(this.file, backupResult.file) && this.toolsCount == backupResult.toolsCount && Intrinsics.areEqual(this.message, backupResult.message);
        }

        public int hashCode() {
            int iM = Environment$$ExternalSyntheticBackport0.m(this.success) * 31;
            File file = this.file;
            return ((((iM + (file == null ? 0 : file.hashCode())) * 31) + this.toolsCount) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "BackupResult(success=" + this.success + ", file=" + this.file + ", toolsCount=" + this.toolsCount + ", message=" + this.message + ')';
        }

        public BackupResult(boolean z, File file, int i, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.success = z;
            this.file = file;
            this.toolsCount = i;
            this.message = message;
        }

        public /* synthetic */ BackupResult(boolean z, File file, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i2 & 2) != 0 ? null : file, (i2 & 4) != 0 ? 0 : i, str);
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final File getFile() {
            return this.file;
        }

        public final int getToolsCount() {
            return this.toolsCount;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BackupManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/termux/app/ui/backup/BackupManager$RestoreResult;", "", "success", "", "toolsCount", "", "configsCount", "message", "", "<init>", "(ZIILjava/lang/String;)V", "getSuccess", "()Z", "getToolsCount", "()I", "getConfigsCount", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RestoreResult {
        private final int configsCount;
        private final String message;
        private final boolean success;
        private final int toolsCount;

        public static /* synthetic */ RestoreResult copy$default(RestoreResult restoreResult, boolean z, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = restoreResult.success;
            }
            if ((i3 & 2) != 0) {
                i = restoreResult.toolsCount;
            }
            if ((i3 & 4) != 0) {
                i2 = restoreResult.configsCount;
            }
            if ((i3 & 8) != 0) {
                str = restoreResult.message;
            }
            return restoreResult.copy(z, i, i2, str);
        }

        
        
        
        
        public final RestoreResult copy(boolean success, int toolsCount, int configsCount, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new RestoreResult(success, toolsCount, configsCount, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestoreResult)) {
                return false;
            }
            RestoreResult restoreResult = (RestoreResult) other;
            return this.success == restoreResult.success && this.toolsCount == restoreResult.toolsCount && this.configsCount == restoreResult.configsCount && Intrinsics.areEqual(this.message, restoreResult.message);
        }

        public int hashCode() {
            return (((((Environment$$ExternalSyntheticBackport0.m(this.success) * 31) + this.toolsCount) * 31) + this.configsCount) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "RestoreResult(success=" + this.success + ", toolsCount=" + this.toolsCount + ", configsCount=" + this.configsCount + ", message=" + this.message + ')';
        }

        public RestoreResult(boolean z, int i, int i2, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.success = z;
            this.toolsCount = i;
            this.configsCount = i2;
            this.message = message;
        }

        public /* synthetic */ RestoreResult(boolean z, int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, str);
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final int getToolsCount() {
            return this.toolsCount;
        }

        public final int getConfigsCount() {
            return this.configsCount;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    public final File getBackupDirectory() {
        File file = new File(BACKUP_DIR_PATH);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final List<File> listAvailableBackups() {
        File[] fileArrListFiles = getBackupDirectory().listFiles(new FilenameFilter() { // from class: com.termux.app.ui.backup.BackupManager$$ExternalSyntheticLambda0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return BackupManager.listAvailableBackups$lambda$0(file, str);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        return ArraysKt.sortedWith(fileArrListFiles, new Comparator<File>() {
            @Override
            public final int compare(File t, File t2) {
                return ComparisonsKt.compareValues(Long.valueOf(t2.lastModified()), Long.valueOf(t.lastModified()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listAvailableBackups$lambda$0(File file, String str) {
        return str != null && str.endsWith(".zip");
    }

    public final BackupResult createBackup(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File file = new File(getBackupDirectory(), "TermuxGUI_Backup_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".zip");
            List<QuickCommand> allQuickCommandsSync = AppDatabase.INSTANCE.getDatabase(context).quickCommandDao().getAllQuickCommandsSync();
            File file2 = new File(context.getFilesDir(), "home");
            File file3 = new File(file2, ".termux");
            try (ZipOutputStream zipOut = new ZipOutputStream(new FileOutputStream(file))) {
                JSONArray jSONArray = new JSONArray();
                for (QuickCommand quickCommand : allQuickCommandsSync) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ResourceUtils.RES_TYPE_ID, quickCommand.getId());
                    jSONObject.put("name", quickCommand.getName());
                    jSONObject.put("command", quickCommand.getCommand());
                    jSONObject.put("workingDirectory", quickCommand.getWorkingDirectory());
                    String environmentId = quickCommand.getEnvironmentId();
                    if (environmentId == null) {
                        environmentId = TermuxConstants.TERMUX_GITHUB_ORGANIZATION_NAME;
                    }
                    jSONObject.put("environmentId", environmentId);
                    jSONObject.put("isFavorite", quickCommand.isFavorite());
                    if (quickCommand.getIconPath() != null) {
                        jSONObject.put("iconPath", quickCommand.getIconPath());
                    }
                    jSONArray.put(jSONObject);
                }
                zipOut.putNextEntry(new ZipEntry("quick_commands.json"));
                String string = jSONArray.toString(2);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                zipOut.write(bytes);
                zipOut.closeEntry();

                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("backup_timestamp", System.currentTimeMillis());
                jSONObject2.put("date_formatted", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()));
                jSONObject2.put("app_version", BuildConfig.VERSION_NAME);
                jSONObject2.put("package", context.getPackageName());
                jSONObject2.put("tools_count", allQuickCommandsSync.size());
                zipOut.putNextEntry(new ZipEntry("metadata.json"));
                String string2 = jSONObject2.toString(2);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                zipOut.write(bytes2);
                zipOut.closeEntry();

                if (file3.exists()) {
                    String[] configFiles = new String[]{"colors.properties", "font.ttf", "termux.properties"};
                    for (String str : configFiles) {
                        File file4 = new File(file3, str);
                        if (file4.exists() && file4.isFile()) {
                            zipOut.putNextEntry(new ZipEntry("termux_config/" + str));
                            try (FileInputStream fis = new FileInputStream(file4)) {
                                byte[] buf = new byte[8192];
                                int len;
                                while ((len = fis.read(buf)) > 0) {
                                    zipOut.write(buf, 0, len);
                                }
                            }
                            zipOut.closeEntry();
                        }
                    }
                }
                if (file2.exists()) {
                    String[] scriptFiles = new String[]{".bashrc", ".profile"};
                    for (String str2 : scriptFiles) {
                        File file5 = new File(file2, str2);
                        if (file5.exists() && file5.isFile()) {
                            zipOut.putNextEntry(new ZipEntry("home_scripts/" + str2));
                            try (FileInputStream fis2 = new FileInputStream(file5)) {
                                byte[] buf2 = new byte[8192];
                                int len2;
                                while ((len2 = fis2.read(buf2)) > 0) {
                                    zipOut.write(buf2, 0, len2);
                                }
                            }
                            zipOut.closeEntry();
                        }
                    }
                }
                return new BackupResult(true, file, allQuickCommandsSync.size(), "Backup created successfully at " + file.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new BackupResult(false, null, 0, "Backup failed: " + e.getMessage());
        }
    }

    public final RestoreResult restoreBackup(Context context, File backupFile) {
        int i = 0;
        String str = "environmentId";
        String str2 = "getString(...)";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backupFile, "backupFile");
        try {
            if (!backupFile.exists()) {
                return new RestoreResult(false, 0, 0, "Backup file not found");
            }
            File file = new File(context.getFilesDir(), "home");
            File file2 = new File(file, ".termux");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            try (ZipFile zipFile = new ZipFile(backupFile)) {
                ZipEntry entry = zipFile.getEntry("quick_commands.json");
                if (entry != null) {
                    try (InputStream inputStream = zipFile.getInputStream(entry);
                         BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8))) {
                        String text = TextStreamsKt.readText(reader);
                        JSONArray jSONArray = new JSONArray(text);
                        AppDatabase database = AppDatabase.INSTANCE.getDatabase(context);
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            String string = jSONObject.getString(ResourceUtils.RES_TYPE_ID);
                            Intrinsics.checkNotNullExpressionValue(string, str2);
                            String string2 = jSONObject.getString("name");
                            Intrinsics.checkNotNullExpressionValue(string2, str2);
                            String string3 = jSONObject.getString("command");
                            Intrinsics.checkNotNullExpressionValue(string3, str2);
                            String strOptString = jSONObject.optString("workingDirectory", "~");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            database.quickCommandDao().insertQuickCommand(new QuickCommand(string, string2, string3, strOptString, (!jSONObject.has(str) || jSONObject.isNull(str)) ? null : jSONObject.getString(str), jSONObject.optBoolean("isFavorite", false), (!jSONObject.has("iconPath") || jSONObject.isNull("iconPath")) ? null : jSONObject.getString("iconPath")));
                            i++;
                        }
                    }
                }
                int i3 = 0;
                String[] configFiles = new String[]{"colors.properties", "font.ttf", "termux.properties"};
                for (String str5 : configFiles) {
                    ZipEntry entry2 = zipFile.getEntry("termux_config/" + str5);
                    if (entry2 != null) {
                        File file3 = new File(file2, str5);
                        try (InputStream is = zipFile.getInputStream(entry2);
                             FileOutputStream fos = new FileOutputStream(file3)) {
                            byte[] buf = new byte[8192];
                            int len;
                            while ((len = is.read(buf)) > 0) {
                                fos.write(buf, 0, len);
                            }
                            i3++;
                        }
                    }
                }
                String[] scriptFiles = new String[]{".bashrc", ".profile"};
                for (String str6 : scriptFiles) {
                    ZipEntry entry3 = zipFile.getEntry("home_scripts/" + str6);
                    if (entry3 != null) {
                        File file4 = new File(file, str6);
                        try (InputStream is2 = zipFile.getInputStream(entry3);
                             FileOutputStream fos2 = new FileOutputStream(file4)) {
                            byte[] buf2 = new byte[8192];
                            int len2;
                            while ((len2 = is2.read(buf2)) > 0) {
                                fos2.write(buf2, 0, len2);
                            }
                            i3++;
                        }
                    }
                }
                return new RestoreResult(true, i, i3, "Successfully restored " + i + " tool(s) and " + i3 + " configuration file(s).");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new RestoreResult(false, 0, 0, "Restore failed: " + e.getMessage());
        }
    }
}
