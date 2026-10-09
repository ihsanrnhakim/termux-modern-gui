package com.termux.app.data.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.shared.android.resource.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickCommand.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/termux/app/data/models/QuickCommand;", "", ResourceUtils.RES_TYPE_ID, "", "name", "command", "workingDirectory", "environmentId", "isFavorite", "", "iconPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getCommand", "getWorkingDirectory", "getEnvironmentId", "()Z", "getIconPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuickCommand {
    private final String command;
    private final String environmentId;
    private final String iconPath;
    private final String id;
    private final boolean isFavorite;
    private final String name;
    private final String workingDirectory;

    public static /* synthetic */ QuickCommand copy$default(QuickCommand quickCommand, String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quickCommand.id;
        }
        if ((i & 2) != 0) {
            str2 = quickCommand.name;
        }
        if ((i & 4) != 0) {
            str3 = quickCommand.command;
        }
        if ((i & 8) != 0) {
            str4 = quickCommand.workingDirectory;
        }
        if ((i & 16) != 0) {
            str5 = quickCommand.environmentId;
        }
        if ((i & 32) != 0) {
            z = quickCommand.isFavorite;
        }
        if ((i & 64) != 0) {
            str6 = quickCommand.iconPath;
        }
        boolean z2 = z;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return quickCommand.copy(str, str2, str9, str4, str8, z2, str7);
    }

    
    
    
    
    
    
    
    public final QuickCommand copy(String id, String name, String command, String workingDirectory, String environmentId, boolean isFavorite, String iconPath) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        return new QuickCommand(id, name, command, workingDirectory, environmentId, isFavorite, iconPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickCommand)) {
            return false;
        }
        QuickCommand quickCommand = (QuickCommand) other;
        return Intrinsics.areEqual(this.id, quickCommand.id) && Intrinsics.areEqual(this.name, quickCommand.name) && Intrinsics.areEqual(this.command, quickCommand.command) && Intrinsics.areEqual(this.workingDirectory, quickCommand.workingDirectory) && Intrinsics.areEqual(this.environmentId, quickCommand.environmentId) && this.isFavorite == quickCommand.isFavorite && Intrinsics.areEqual(this.iconPath, quickCommand.iconPath);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.command.hashCode()) * 31) + this.workingDirectory.hashCode()) * 31;
        String str = this.environmentId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isFavorite)) * 31;
        String str2 = this.iconPath;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "QuickCommand(id=" + this.id + ", name=" + this.name + ", command=" + this.command + ", workingDirectory=" + this.workingDirectory + ", environmentId=" + this.environmentId + ", isFavorite=" + this.isFavorite + ", iconPath=" + this.iconPath + ')';
    }

    public QuickCommand(String id, String name, String command, String workingDirectory, String str, String iconPath, boolean z, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        this.id = id;
        this.name = name;
        this.command = command;
        this.workingDirectory = workingDirectory;
        this.environmentId = str;
        this.isFavorite = z;
        this.iconPath = iconPath;
    }

    public QuickCommand(String id, String name, String command, String workingDirectory, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        this.id = id;
        this.name = name;
        this.command = command;
        this.workingDirectory = workingDirectory;
        this.environmentId = str;
        this.isFavorite = z;
        this.iconPath = str2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCommand() {
        return this.command;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ QuickCommand(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? "~" : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str6);
    }

    public final String getWorkingDirectory() {
        return this.workingDirectory;
    }

    public final String getEnvironmentId() {
        return this.environmentId;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final String getIconUri() {
        return this.iconPath;
    }

    public final String getIconPath() {
        return this.iconPath;
    }

    public final long getCreatedAt() {
        return 0L;
    }
}
