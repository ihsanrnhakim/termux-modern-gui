package com.termux.app.ui.commands;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.termux.R;
import com.termux.app.data.AppDatabase;
import com.termux.app.data.models.QuickCommand;
import com.termux.app.domain.DistroInfo;
import com.termux.app.domain.EnvironmentManager;
import com.termux.shared.android.resource.ResourceUtils;
import com.termux.shared.termux.TermuxConstants;
import com.termux.terminal.TerminalSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SaveCommandDialogHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001f B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J4\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0013H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007Jj\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\"\b\u0002\u0010\u0016\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u0017\u0012\u0004\u0012\u00020\f\u0018\u00010\u00172\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0013H\u0007J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005¨\u0006!"}, d2 = {"Lcom/termux/app/ui/commands/SaveCommandDialogHelper;", "", "<init>", "()V", "copyUriToToolIcon", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "toolId", "showSaveCommandDialog", "", "activity", "Landroid/app/Activity;", "prefilledCommand", "session", "Lcom/termux/terminal/TerminalSession;", "onSaved", "Lkotlin/Function0;", "existingTool", "Lcom/termux/app/data/models/QuickCommand;", "onPickIconRequest", "Lkotlin/Function1;", "autoDetectFromSession", "Lcom/termux/app/ui/commands/SaveCommandDialogHelper$DetectedTerminalState;", "isEligibleCommand", "", "cmd", "generateSmartName", "command", "EnvOption", "DetectedTerminalState", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SaveCommandDialogHelper {
    public static final SaveCommandDialogHelper INSTANCE = new SaveCommandDialogHelper();

    private SaveCommandDialogHelper() {
    }

    /* JADX INFO: compiled from: SaveCommandDialogHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/termux/app/ui/commands/SaveCommandDialogHelper$EnvOption;", "", ResourceUtils.RES_TYPE_ID, "", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "toString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class EnvOption {
        private final String displayName;
        private final String id;

        public static /* synthetic */ EnvOption copy$default(EnvOption envOption, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = envOption.id;
            }
            if ((i & 2) != 0) {
                str2 = envOption.displayName;
            }
            return envOption.copy(str, str2);
        }

        
        
        public final EnvOption copy(String id, String displayName) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            return new EnvOption(id, displayName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnvOption)) {
                return false;
            }
            EnvOption envOption = (EnvOption) other;
            return Intrinsics.areEqual(this.id, envOption.id) && Intrinsics.areEqual(this.displayName, envOption.displayName);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.displayName.hashCode();
        }

        public EnvOption(String id, String displayName) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.id = id;
            this.displayName = displayName;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getId() {
            return this.id;
        }

        public String toString() {
            return this.displayName;
        }
    }

    /* JADX INFO: compiled from: SaveCommandDialogHelper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/termux/app/ui/commands/SaveCommandDialogHelper$DetectedTerminalState;", "", "command", "", "workingDir", "environmentId", "suggestedName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCommand", "()Ljava/lang/String;", "getWorkingDir", "getEnvironmentId", "getSuggestedName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DetectedTerminalState {
        private final String command;
        private final String environmentId;
        private final String suggestedName;
        private final String workingDir;

        public static /* synthetic */ DetectedTerminalState copy$default(DetectedTerminalState detectedTerminalState, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = detectedTerminalState.command;
            }
            if ((i & 2) != 0) {
                str2 = detectedTerminalState.workingDir;
            }
            if ((i & 4) != 0) {
                str3 = detectedTerminalState.environmentId;
            }
            if ((i & 8) != 0) {
                str4 = detectedTerminalState.suggestedName;
            }
            return detectedTerminalState.copy(str, str2, str3, str4);
        }

        
        
        
        
        public final DetectedTerminalState copy(String command, String workingDir, String environmentId, String suggestedName) {
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(workingDir, "workingDir");
            Intrinsics.checkNotNullParameter(environmentId, "environmentId");
            Intrinsics.checkNotNullParameter(suggestedName, "suggestedName");
            return new DetectedTerminalState(command, workingDir, environmentId, suggestedName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetectedTerminalState)) {
                return false;
            }
            DetectedTerminalState detectedTerminalState = (DetectedTerminalState) other;
            return Intrinsics.areEqual(this.command, detectedTerminalState.command) && Intrinsics.areEqual(this.workingDir, detectedTerminalState.workingDir) && Intrinsics.areEqual(this.environmentId, detectedTerminalState.environmentId) && Intrinsics.areEqual(this.suggestedName, detectedTerminalState.suggestedName);
        }

        public int hashCode() {
            return (((((this.command.hashCode() * 31) + this.workingDir.hashCode()) * 31) + this.environmentId.hashCode()) * 31) + this.suggestedName.hashCode();
        }

        public String toString() {
            return "DetectedTerminalState(command=" + this.command + ", workingDir=" + this.workingDir + ", environmentId=" + this.environmentId + ", suggestedName=" + this.suggestedName + ')';
        }

        public DetectedTerminalState(String command, String workingDir, String environmentId, String suggestedName) {
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(workingDir, "workingDir");
            Intrinsics.checkNotNullParameter(environmentId, "environmentId");
            Intrinsics.checkNotNullParameter(suggestedName, "suggestedName");
            this.command = command;
            this.workingDir = workingDir;
            this.environmentId = environmentId;
            this.suggestedName = suggestedName;
        }

        public final String getCommand() {
            return this.command;
        }

        public final String getWorkingDir() {
            return this.workingDir;
        }

        public final String getEnvironmentId() {
            return this.environmentId;
        }

        public final String getSuggestedName() {
            return this.suggestedName;
        }
    }

    public final String copyUriToToolIcon(Context context, Uri uri, String toolId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(toolId, "toolId");
        try {
            File file = new File(context.getFilesDir(), "tool_icons");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "icon_" + toolId + '_' + System.currentTimeMillis() + ".png");
            try (InputStream inputStream = context.getContentResolver().openInputStream(uri)) {
                if (inputStream != null) {
                    try (FileOutputStream fileOutputStream = new FileOutputStream(file2)) {
                        byte[] buf = new byte[8192];
                        int len;
                        while ((len = inputStream.read(buf)) > 0) {
                            fileOutputStream.write(buf, 0, len);
                        }
                    }
                }
            }
            if (!file2.exists() || file2.length() <= 0) {
                return null;
            }
            return file2.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @JvmStatic
    public static final void showSaveCommandDialog(Activity activity, String prefilledCommand, TerminalSession session, Function0<Unit> onSaved) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showSaveCommandDialog(activity, prefilledCommand, session, null, null, onSaved);
    }

    @JvmStatic
    public static final void showSaveCommandDialog(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showSaveCommandDialog(activity, null, null, null, null, null);
    }

    public static /* synthetic */ void showSaveCommandDialog$default(Activity activity, String str, TerminalSession terminalSession, QuickCommand quickCommand, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            terminalSession = null;
        }
        if ((i & 8) != 0) {
            quickCommand = null;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        showSaveCommandDialog(activity, str, terminalSession, quickCommand, function1, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void showSaveCommandDialog(final Activity activity, String prefilledCommand, TerminalSession session, final QuickCommand existingTool, final Function1<? super Function1<? super Uri, Unit>, Unit> onPickIconRequest, final Function0<Unit> onSaved) {
        String suggestedName;
        String workingDir;
        String str;
        MaterialButton materialButton;
        boolean zIsFavorite;
        String command;
        String str2 = prefilledCommand;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(R.layout.dialog_save_command, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_dialog_subtitle);
        final EditText editText = (EditText) viewInflate.findViewById(R.id.et_dialog_command);
        EditText editText2 = (EditText) viewInflate.findViewById(R.id.et_dialog_name);
        final Spinner spinner = (Spinner) viewInflate.findViewById(R.id.spinner_dialog_environment);
        EditText editText3 = (EditText) viewInflate.findViewById(R.id.et_dialog_working_dir);
        final TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_dialog_flow_preview);
        final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_dialog_logo_preview);
        final TextView textView4 = (TextView) viewInflate.findViewById(R.id.tv_dialog_logo_subtitle);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.btn_dialog_gallery);
        final CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.cb_dialog_pin_home);
        MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.btn_dialog_cancel);
        MaterialButton materialButton4 = (MaterialButton) viewInflate.findViewById(R.id.btn_dialog_save);
        boolean z = existingTool != null;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = existingTool != null ? existingTool.getIconPath() : null;
        if (z) {
            textView.setText("Edit Saved Tool");
            textView2.setText("Create a direct launch path into your active environment");
            materialButton4.setText("UPDATE");
        } else {
            textView.setText("New Saved Tool");
            textView2.setText("Create a direct launch path into your active environment");
            materialButton4.setText("SAVE TOOL");
        }
        DetectedTerminalState detectedTerminalStateAutoDetectFromSession = !z ? INSTANCE.autoDetectFromSession(activity2, session, str2) : null;
        if (existingTool == null || (suggestedName = existingTool.getName()) == null) {
            suggestedName = detectedTerminalStateAutoDetectFromSession != null ? detectedTerminalStateAutoDetectFromSession.getSuggestedName() : "";
        }
        if (existingTool != null && (command = existingTool.getCommand()) != null) {
            str2 = command;
        } else if (str2 == null) {
            String command2 = detectedTerminalStateAutoDetectFromSession != null ? detectedTerminalStateAutoDetectFromSession.getCommand() : null;
            str2 = command2 == null ? "" : command2;
        }
        if (existingTool == null || (workingDir = existingTool.getWorkingDirectory()) == null) {
            workingDir = detectedTerminalStateAutoDetectFromSession != null ? detectedTerminalStateAutoDetectFromSession.getWorkingDir() : "~";
        }
        String str3 = str2;
        if (existingTool != null && existingTool.getEnvironmentId() != null) {
            str = existingTool.getEnvironmentId();
        } else if (detectedTerminalStateAutoDetectFromSession != null) {
            String detectedEnvId = detectedTerminalStateAutoDetectFromSession.getEnvironmentId();
            str = detectedEnvId;
        } else {
            str = "ubuntu";
        }
        if (existingTool != null) {
            materialButton = materialButton4;
            zIsFavorite = existingTool.isFavorite();
        } else {
            materialButton = materialButton4;
            zIsFavorite = true;
        }
        editText2.setText(suggestedName);
        editText.setText(str3);
        editText3.setText(workingDir);
        checkBox.setChecked(zIsFavorite);
        List<DistroInfo> listDetectInstalledDistros = EnvironmentManager.INSTANCE.detectInstalledDistros();
        ArrayList arrayList = new ArrayList();
        Iterator<DistroInfo> it = listDetectInstalledDistros.iterator();
        while (it.hasNext()) {
            DistroInfo next = it.next();
            arrayList.add(new EnvOption(next.getId(), next.getName() + " (Proot)"));
            it = it;
            editText2 = editText2;
            editText3 = editText3;
        }
        final EditText editText4 = editText2;
        final EditText editText5 = editText3;
        ArrayList arrayList2 = arrayList;
        boolean z2 = arrayList2 instanceof Collection;
        if (z2 && arrayList2.isEmpty()) {
            arrayList.add(new EnvOption("ubuntu", "Ubuntu (Proot)"));
        } else {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((EnvOption) it2.next()).getId(), "ubuntu")) {
                    break;
                }
            }
            arrayList.add(new EnvOption("ubuntu", "Ubuntu (Proot)"));
        }
        if (z2 && arrayList2.isEmpty()) {
            arrayList.add(new EnvOption("debian", "Debian (Proot)"));
        } else {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (Intrinsics.areEqual(((EnvOption) it3.next()).getId(), "debian")) {
                    break;
                }
            }
            arrayList.add(new EnvOption("debian", "Debian (Proot)"));
        }
        arrayList.add(new EnvOption(TermuxConstants.TERMUX_GITHUB_ORGANIZATION_NAME, "Termux (Host)"));
        ArrayAdapter arrayAdapter = new ArrayAdapter(activity2, R.layout.spinner_item_dark, arrayList);
        arrayAdapter.setDropDownViewResource(R.layout.spinner_dropdown_item_dark);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        Iterator it4 = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it4.hasNext()) {
                i = -1;
                break;
            } else if (StringsKt.equals(((EnvOption) it4.next()).getId(), str, true)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            spinner.setSelection(i);
        }
        showSaveCommandDialog$updateFlowPreview(spinner, editText, textView3);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.termux.app.ui.commands.SaveCommandDialogHelper.showSaveCommandDialog.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                SaveCommandDialogHelper.showSaveCommandDialog$updateFlowPreview(spinner, editText, textView3);
            }
        });
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.termux.app.ui.commands.SaveCommandDialogHelper.showSaveCommandDialog.4
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SaveCommandDialogHelper.showSaveCommandDialog$updateFlowPreview(spinner, editText, textView3);
            }
        });
        showSaveCommandDialog$updateLogoDisplay(objectRef, imageView, textView4);
        MaterialButton materialButton5 = materialButton;
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.commands.SaveCommandDialogHelper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SaveCommandDialogHelper.showSaveCommandDialog$lambda$6(onPickIconRequest, activity, existingTool, objectRef, imageView, textView4, view);
            }
        });
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(activity2).setView(viewInflate).setCancelable(true).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        materialButton3.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.commands.SaveCommandDialogHelper$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        final boolean z3 = z;
        materialButton5.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.commands.SaveCommandDialogHelper$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SaveCommandDialogHelper.showSaveCommandDialog$lambda$10(editText, editText4, spinner, editText5, checkBox, activity, existingTool, objectRef, z3, alertDialogCreate, onSaved, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void showSaveCommandDialog$updateFlowPreview(Spinner spinner, EditText editText, TextView textView) {
        Object selected = spinner.getSelectedItem();
        EnvOption envOption = selected instanceof EnvOption ? (EnvOption) selected : null;
        String idLower = envOption != null && envOption.getId() != null ? envOption.getId().toLowerCase(Locale.ROOT) : null;
        String envName;
        if (idLower == null) {
            envName = "Ubuntu";
        } else {
            switch (idLower) {
                case "termux":
                    envName = "Termux";
                    break;
                case "debian":
                    envName = "Debian";
                    break;
                case "alpine":
                    envName = "Alpine";
                    break;
                case "archlinux":
                    envName = "Arch Linux";
                    break;
                case "ubuntu":
                    envName = "Ubuntu";
                    break;
                default:
                    String displayName = envOption.getDisplayName();
                    int idx = displayName.indexOf(" (");
                    envName = idx != -1 ? displayName.substring(0, idx) : displayName;
                    break;
            }
        }
        String cmd = editText.getText() != null ? editText.getText().toString().trim() : "";
        if (cmd.length() == 0) {
            cmd = "command";
        }
        textView.setText(envName + " → " + cmd);
    }

    private static final void showSaveCommandDialog$updateLogoDisplay(Ref.ObjectRef<String> objectRef, ImageView imageView, TextView textView) {
        String str = objectRef.element;
        String str2 = str;
        if (str2 != null && str2.length() != 0 && new File(str).exists()) {
            try {
                imageView.setImageURI(null);
                imageView.setImageURI(Uri.fromFile(new File(str)));
                textView.setText("Custom icon selected");
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        imageView.setImageResource(R.drawable.ic_custom_logo_placeholder);
        textView.setText("Default icon");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSaveCommandDialog$lambda$6(Function1 function1, final Activity activity, final QuickCommand quickCommand, final Ref.ObjectRef objectRef, final ImageView imageView, final TextView textView, View view) {
        if (function1 != null) {
            function1.invoke(new Function1() { // from class: com.termux.app.ui.commands.SaveCommandDialogHelper$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SaveCommandDialogHelper.showSaveCommandDialog$lambda$6$lambda$5(quickCommand, activity, objectRef, imageView, textView, (Uri) obj);
                }
            });
        } else {
            Toast.makeText(activity, "Fitur gallery aktif dari tab Saved Tools", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    public static final Unit showSaveCommandDialog$lambda$6$lambda$5(QuickCommand quickCommand, Activity activity, Ref.ObjectRef objectRef, ImageView imageView, TextView textView, Uri uri) {
        String string;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (quickCommand == null || (string = quickCommand.getId()) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        String CopyUriToToolIcon = INSTANCE.copyUriToToolIcon(activity, uri, string);
        if (CopyUriToToolIcon != null) {
            objectRef.element = CopyUriToToolIcon;
            showSaveCommandDialog$updateLogoDisplay(objectRef, imageView, textView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSaveCommandDialog$lambda$10(final EditText editText, final EditText editText2, final Spinner spinner, final EditText editText3, final CheckBox checkBox, final Activity activity, final QuickCommand quickCommand, final Ref.ObjectRef objectRef, final boolean z, final AlertDialog alertDialog, final Function0 function0, View view) {
        String str;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Editable text = editText.getText();
        String str2 = "";
        String str3 = (text == null || (string5 = text.toString()) == null || (string6 = StringsKt.trim((CharSequence) string5).toString()) == null) ? "" : string6;
        Editable text2 = editText2.getText();
        if (text2 != null && (string3 = text2.toString()) != null && (string4 = StringsKt.trim((CharSequence) string3).toString()) != null) {
            str2 = string4;
        }
        Object selectedItem = spinner.getSelectedItem();
        EnvOption envOption = selectedItem instanceof EnvOption ? (EnvOption) selectedItem : null;
        if (envOption == null) {
            envOption = new EnvOption("ubuntu", "Ubuntu (Proot)");
        }
        final EnvOption envOption2 = envOption;
        Editable text3 = editText3.getText();
        str = "~";
        if (text3 != null && (string = text3.toString()) != null && (string2 = StringsKt.trim((CharSequence) string).toString()) != null) {
            String str4 = string2;
            str = str4.length() != 0 ? str4 : "~";
        }
        final String str5 = str;
        final boolean zIsChecked = checkBox.isChecked();
        if (str3.length() == 0) {
            editText.setError("Command cannot be empty");
            return;
        }
        String strGenerateSmartName = str2;
        if (strGenerateSmartName.length() == 0) {
            strGenerateSmartName = INSTANCE.generateSmartName(str3);
        }
        final String finalCommand = str3;
        final String finalName = strGenerateSmartName;
        new Thread(new Runnable() {
            @Override
            public void run() {
                AppDatabase database = AppDatabase.INSTANCE.getDatabase(activity);
                String currentIcon = (String) objectRef.element;
                if (quickCommand != null) {
                    database.quickCommandDao().updateQuickCommand(new QuickCommand(quickCommand.getId(), finalName, finalCommand, str5, envOption2.getId(), zIsChecked, currentIcon));
                } else {
                    String stringId = UUID.randomUUID().toString();
                    database.quickCommandDao().insertQuickCommand(new QuickCommand(stringId, finalName, finalCommand, str5, envOption2.getId(), zIsChecked, currentIcon));
                }
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        String strStatus = z ? "Updated" : "Saved";
                        Toast.makeText(activity, "✓ " + strStatus + " '" + finalName + "' for " + envOption2.getDisplayName() + '!', Toast.LENGTH_SHORT).show();
                        alertDialog.dismiss();
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
            }
        }).start();
    }

    private final DetectedTerminalState autoDetectFromSession(Context context, TerminalSession session, String prefilledCommand) {
        String string;
        String transcriptText;
        ClipDescription primaryClipDescription;
        ClipData.Item itemAt;
        CharSequence text;
        String string2;
        String string3;
        String str = "";
        if (prefilledCommand == null || (string = StringsKt.trim((CharSequence) prefilledCommand).toString()) == null) {
            string = "";
        }
        if (session == null || (transcriptText = session.getTranscriptText()) == null) {
            transcriptText = "";
        }
        String cwd = session != null ? session.getCwd() : null;
        String str2 = cwd;
        String strReplace$default = (str2 == null || StringsKt.isBlank(str2)) ? "~" : cwd.replace("/data/data/com.termux/files/home", "~");
        String str3 = transcriptText;
        String str4 = "ubuntu";
        if (str3.length() > 0) {
            String[] rawLines = str3.split(java.util.regex.Pattern.quote(String.valueOf((char)10)));
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (String line : rawLines) {
                String trimmed = line.trim();
                if (trimmed.length() > 0) {
                    arrayList3.add(trimmed);
                }
            }
            java.util.Collections.reverse(arrayList3);
            for (String str5 : arrayList3) {
                if (!str5.contains("root@localhost") && !str5.contains("proot-distro login ubuntu")) {
                    String str6 = "debian";
                    if (!str5.contains("debian") && !str5.contains("proot-distro login debian")) {
                        str6 = "archlinux";
                        if (!str5.contains("archlinux") && !str5.contains("proot-distro login archlinux")) {
                            str6 = "alpine";
                            if (!str5.contains("alpine") && !str5.contains("proot-distro login alpine")) {
                                str6 = "fedora";
                                if (str5.contains("fedora") || str5.contains("proot-distro login fedora")) {
                                }
                            }
                        }
                    }
                    str4 = str6;
                    break;
                }
                break;
            }
            java.util.regex.Pattern p1 = java.util.regex.Pattern.compile("root@localhost:(.*?)#\\s*(.*)");
            java.util.regex.Pattern p2 = java.util.regex.Pattern.compile("(?:.*?@.*?:)?(.*?)[$#]\\s*(.*)");
            for (String str7 : arrayList3) {
                java.util.regex.Matcher m1 = p1.matcher(str7);
                if (m1.find()) {
                    String string4 = m1.group(1).trim();
                    String string5 = m1.group(2).trim();
                    if (string4.length() > 0 && Intrinsics.areEqual(strReplace$default, "~")) {
                        strReplace$default = string4;
                    }
                    if (string.length() == 0 && isEligibleCommand(string5)) {
                        string = string5;
                    }
                }
                java.util.regex.Matcher m2 = p2.matcher(str7);
                if (m2.find()) {
                    String string6 = m2.group(1).trim();
                    String string7 = m2.group(2).trim();
                    String str8 = string6;
                    if (str8.length() > 0 && Intrinsics.areEqual(strReplace$default, "~") && !str8.contains(" ")) {
                        strReplace$default = string6;
                    }
                    if (string.length() == 0 && isEligibleCommand(string7)) {
                        string = string7;
                    }
                }
                if (string.length() > 0 && !Intrinsics.areEqual(strReplace$default, "~")) {
                    break;
                }
            }
            if (string.length() == 0) {
                for (String str9 : arrayList3) {
                    if (isEligibleCommand(str9)) {
                        string = str9;
                        break;
                    }
                }
            }
        }
        if (string.length() == 0) {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/plain")) {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null && (text = itemAt.getText()) != null && (string2 = text.toString()) != null && (string3 = StringsKt.trim((CharSequence) string2).toString()) != null) {
                    str = string3;
                }
                String str10 = str;
                if (str10.length() > 0 && !str10.contains("\n") && str.length() < 150) {
                    string = str;
                }
            }
        }
        String str11 = strReplace$default;
        return new DetectedTerminalState(string, str11.length() != 0 ? str11 : "~", str4, generateSmartName(string));
    }

    private final boolean isEligibleCommand(String cmd) {
        if (cmd.length() == 0 || cmd.length() > 250) {
            return false;
        }
        String lowerCase = cmd.toLowerCase(Locale.ROOT);
        return !(lowerCase.startsWith("export ") || lowerCase.startsWith("cd ") || lowerCase.equals("clear") || lowerCase.equals("exec bash") || lowerCase.startsWith("echo ") || lowerCase.startsWith("proot-distro login") || lowerCase.startsWith("==") || lowerCase.startsWith("[*]") || lowerCase.startsWith("[/]") || lowerCase.startsWith("[!]"));
    }

    public final String generateSmartName(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        String trimmed = command.trim();
        if (trimmed.length() == 0) {
            return "";
        }
        String lowerCase = trimmed.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("antigravity")) {
            return "Antigravity CLI";
        }
        if (lowerCase.startsWith("python")) {
            String[] parts = trimmed.split(" ");
            String str = parts.length > 1 ? parts[1] : "";
            if (!str.endsWith(".py")) {
                return "Python App";
            }
            int dotIdx = str.lastIndexOf(".py");
            return "Python (" + (dotIdx != -1 ? str.substring(0, dotIdx) : str) + ')';
        }
        if (lowerCase.startsWith("node") || lowerCase.startsWith("npm") || lowerCase.startsWith("yarn")) {
            String[] parts = trimmed.split(" ");
            String str = parts.length > 1 ? parts[1] : "";
            if (str.length() <= 0) {
                return "Node Project";
            }
            return "Node (" + str + ')';
        }
        if (lowerCase.startsWith("curl") && lowerCase.contains("install.sh")) {
            return "Install Script";
        }
        if (lowerCase.startsWith("code-server") || lowerCase.startsWith("code")) {
            return "VS Code Server";
        }
        if (lowerCase.startsWith("htop")) {
            return "Htop System Monitor";
        }
        if (lowerCase.startsWith("neofetch") || lowerCase.startsWith("fastfetch")) {
            return "System Fetch";
        }
        if (lowerCase.startsWith("ollama")) {
            return "Ollama AI";
        }
        if (lowerCase.startsWith("git ")) {
            return "Git Command";
        }
        if (lowerCase.startsWith("docker ")) {
            return "Docker Tool";
        }
        String[] parts = trimmed.split(" ");
        String string = parts.length > 0 ? parts[0] : trimmed;
        if (string.length() > 0) {
            char c = string.charAt(0);
            return Character.toUpperCase(c) + (string.length() > 1 ? string.substring(1) : "");
        }
        return string;
    }
}
