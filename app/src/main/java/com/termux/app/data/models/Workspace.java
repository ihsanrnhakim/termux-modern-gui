package com.termux.app.data.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.shared.android.resource.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Workspace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/termux/app/data/models/Workspace;", "", ResourceUtils.RES_TYPE_ID, "", "name", "environmentId", "workingDirectory", "startupCommand", "autoRun", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getEnvironmentId", "getWorkingDirectory", "getStartupCommand", "getAutoRun", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Workspace {
    private final boolean autoRun;
    private final String environmentId;
    private final String id;
    private final String name;
    private final String startupCommand;
    private final String workingDirectory;

    public static /* synthetic */ Workspace copy$default(Workspace workspace, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workspace.id;
        }
        if ((i & 2) != 0) {
            str2 = workspace.name;
        }
        if ((i & 4) != 0) {
            str3 = workspace.environmentId;
        }
        if ((i & 8) != 0) {
            str4 = workspace.workingDirectory;
        }
        if ((i & 16) != 0) {
            str5 = workspace.startupCommand;
        }
        if ((i & 32) != 0) {
            z = workspace.autoRun;
        }
        String str6 = str5;
        boolean z2 = z;
        return workspace.copy(str, str2, str3, str4, str6, z2);
    }

    
    
    
    
    
    
    public final Workspace copy(String id, String name, String environmentId, String workingDirectory, String startupCommand, boolean autoRun) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(environmentId, "environmentId");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        Intrinsics.checkNotNullParameter(startupCommand, "startupCommand");
        return new Workspace(id, name, environmentId, workingDirectory, startupCommand, autoRun);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Workspace)) {
            return false;
        }
        Workspace workspace = (Workspace) other;
        return Intrinsics.areEqual(this.id, workspace.id) && Intrinsics.areEqual(this.name, workspace.name) && Intrinsics.areEqual(this.environmentId, workspace.environmentId) && Intrinsics.areEqual(this.workingDirectory, workspace.workingDirectory) && Intrinsics.areEqual(this.startupCommand, workspace.startupCommand) && this.autoRun == workspace.autoRun;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.environmentId.hashCode()) * 31) + this.workingDirectory.hashCode()) * 31) + this.startupCommand.hashCode()) * 31) + Environment$$ExternalSyntheticBackport0.m(this.autoRun);
    }

    public String toString() {
        return "Workspace(id=" + this.id + ", name=" + this.name + ", environmentId=" + this.environmentId + ", workingDirectory=" + this.workingDirectory + ", startupCommand=" + this.startupCommand + ", autoRun=" + this.autoRun + ')';
    }

    public Workspace(String id, String name, String environmentId, String workingDirectory, String startupCommand, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(environmentId, "environmentId");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        Intrinsics.checkNotNullParameter(startupCommand, "startupCommand");
        this.id = id;
        this.name = name;
        this.environmentId = environmentId;
        this.workingDirectory = workingDirectory;
        this.startupCommand = startupCommand;
        this.autoRun = z;
    }

    public /* synthetic */ Workspace(String str, String str2, String str3, String str4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? true : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getEnvironmentId() {
        return this.environmentId;
    }

    public final String getWorkingDirectory() {
        return this.workingDirectory;
    }

    public final String getStartupCommand() {
        return this.startupCommand;
    }

    public final boolean getAutoRun() {
        return this.autoRun;
    }
}
