package com.termux.app.data.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.shared.android.resource.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Environment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/termux/app/data/models/Environment;", "", ResourceUtils.RES_TYPE_ID, "", "name", "type", "icon", "startupCommand", "workingDirectory", "environmentVariables", "isFavorite", "", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getId", "()Ljava/lang/String;", "getName", "getType", "getIcon", "getStartupCommand", "getWorkingDirectory", "getEnvironmentVariables", "()Z", "getCreatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Environment {
    private final long createdAt;
    private final String environmentVariables;
    private final String icon;
    private final String id;
    private final boolean isFavorite;
    private final String name;
    private final String startupCommand;
    private final String type;
    private final String workingDirectory;

    public static /* synthetic */ Environment copy$default(Environment environment, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = environment.id;
        }
        if ((i & 2) != 0) {
            str2 = environment.name;
        }
        if ((i & 4) != 0) {
            str3 = environment.type;
        }
        if ((i & 8) != 0) {
            str4 = environment.icon;
        }
        if ((i & 16) != 0) {
            str5 = environment.startupCommand;
        }
        if ((i & 32) != 0) {
            str6 = environment.workingDirectory;
        }
        if ((i & 64) != 0) {
            str7 = environment.environmentVariables;
        }
        if ((i & 128) != 0) {
            z = environment.isFavorite;
        }
        if ((i & 256) != 0) {
            j = environment.createdAt;
        }
        long j2 = j;
        String str8 = str7;
        boolean z2 = z;
        String str9 = str5;
        String str10 = str6;
        return environment.copy(str, str2, str3, str4, str9, str10, str8, z2, j2);
    }

    
    
    
    
    
    
    
    
    
    public final Environment copy(String id, String name, String type, String icon, String startupCommand, String workingDirectory, String environmentVariables, boolean isFavorite, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(startupCommand, "startupCommand");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        Intrinsics.checkNotNullParameter(environmentVariables, "environmentVariables");
        return new Environment(id, name, type, icon, startupCommand, workingDirectory, environmentVariables, isFavorite, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Environment)) {
            return false;
        }
        Environment environment = (Environment) other;
        return Intrinsics.areEqual(this.id, environment.id) && Intrinsics.areEqual(this.name, environment.name) && Intrinsics.areEqual(this.type, environment.type) && Intrinsics.areEqual(this.icon, environment.icon) && Intrinsics.areEqual(this.startupCommand, environment.startupCommand) && Intrinsics.areEqual(this.workingDirectory, environment.workingDirectory) && Intrinsics.areEqual(this.environmentVariables, environment.environmentVariables) && this.isFavorite == environment.isFavorite && this.createdAt == environment.createdAt;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.startupCommand.hashCode()) * 31) + this.workingDirectory.hashCode()) * 31) + this.environmentVariables.hashCode()) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isFavorite)) * 31) + Environment$$ExternalSyntheticBackport0.m(this.createdAt);
    }

    public String toString() {
        return "Environment(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", icon=" + this.icon + ", startupCommand=" + this.startupCommand + ", workingDirectory=" + this.workingDirectory + ", environmentVariables=" + this.environmentVariables + ", isFavorite=" + this.isFavorite + ", createdAt=" + this.createdAt + ')';
    }

    public Environment(String id, String name, String type, String icon, String startupCommand, String workingDirectory, String environmentVariables, boolean z, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(startupCommand, "startupCommand");
        Intrinsics.checkNotNullParameter(workingDirectory, "workingDirectory");
        Intrinsics.checkNotNullParameter(environmentVariables, "environmentVariables");
        this.id = id;
        this.name = name;
        this.type = type;
        this.icon = icon;
        this.startupCommand = startupCommand;
        this.workingDirectory = workingDirectory;
        this.environmentVariables = environmentVariables;
        this.isFavorite = z;
        this.createdAt = j;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getStartupCommand() {
        return this.startupCommand;
    }

    public /* synthetic */ Environment(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? "~" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? false : z, (i & 256) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getWorkingDirectory() {
        return this.workingDirectory;
    }

    public final String getEnvironmentVariables() {
        return this.environmentVariables;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
