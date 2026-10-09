package com.termux.app.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.app.data.models.Environment$$ExternalSyntheticBackport0;
import com.termux.shared.android.resource.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018¨\u0006&"}, d2 = {"Lcom/termux/app/domain/DistroInfo;", "", ResourceUtils.RES_TYPE_ID, "", "name", "description", "storageEstimate", "logoResId", "", "installCommand", "loginCommand", "isInstalled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getStorageEstimate", "getLogoResId", "()I", "getInstallCommand", "getLoginCommand", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DistroInfo {
    private final String description;
    private final String id;
    private final String installCommand;
    private final boolean isInstalled;
    private final String loginCommand;
    private final int logoResId;
    private final String name;
    private final String storageEstimate;

    public static /* synthetic */ DistroInfo copy$default(DistroInfo distroInfo, String str, String str2, String str3, String str4, int i, String str5, String str6, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = distroInfo.id;
        }
        if ((i2 & 2) != 0) {
            str2 = distroInfo.name;
        }
        if ((i2 & 4) != 0) {
            str3 = distroInfo.description;
        }
        if ((i2 & 8) != 0) {
            str4 = distroInfo.storageEstimate;
        }
        if ((i2 & 16) != 0) {
            i = distroInfo.logoResId;
        }
        if ((i2 & 32) != 0) {
            str5 = distroInfo.installCommand;
        }
        if ((i2 & 64) != 0) {
            str6 = distroInfo.loginCommand;
        }
        if ((i2 & 128) != 0) {
            z = distroInfo.isInstalled;
        }
        String str7 = str6;
        boolean z2 = z;
        int i3 = i;
        String str8 = str5;
        return distroInfo.copy(str, str2, str3, str4, i3, str8, str7, z2);
    }

    
    
    
    
    
    
    
    
    public final DistroInfo copy(String id, String name, String description, String storageEstimate, int logoResId, String installCommand, String loginCommand, boolean isInstalled) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(storageEstimate, "storageEstimate");
        Intrinsics.checkNotNullParameter(installCommand, "installCommand");
        Intrinsics.checkNotNullParameter(loginCommand, "loginCommand");
        return new DistroInfo(id, name, description, storageEstimate, logoResId, installCommand, loginCommand, isInstalled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DistroInfo)) {
            return false;
        }
        DistroInfo distroInfo = (DistroInfo) other;
        return Intrinsics.areEqual(this.id, distroInfo.id) && Intrinsics.areEqual(this.name, distroInfo.name) && Intrinsics.areEqual(this.description, distroInfo.description) && Intrinsics.areEqual(this.storageEstimate, distroInfo.storageEstimate) && this.logoResId == distroInfo.logoResId && Intrinsics.areEqual(this.installCommand, distroInfo.installCommand) && Intrinsics.areEqual(this.loginCommand, distroInfo.loginCommand) && this.isInstalled == distroInfo.isInstalled;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.storageEstimate.hashCode()) * 31) + this.logoResId) * 31) + this.installCommand.hashCode()) * 31) + this.loginCommand.hashCode()) * 31) + Environment$$ExternalSyntheticBackport0.m(this.isInstalled);
    }

    public String toString() {
        return "DistroInfo(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", storageEstimate=" + this.storageEstimate + ", logoResId=" + this.logoResId + ", installCommand=" + this.installCommand + ", loginCommand=" + this.loginCommand + ", isInstalled=" + this.isInstalled + ')';
    }

    public DistroInfo(String id, String name, String description, String storageEstimate, int i, String installCommand, String loginCommand, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(storageEstimate, "storageEstimate");
        Intrinsics.checkNotNullParameter(installCommand, "installCommand");
        Intrinsics.checkNotNullParameter(loginCommand, "loginCommand");
        this.id = id;
        this.name = name;
        this.description = description;
        this.storageEstimate = storageEstimate;
        this.logoResId = i;
        this.installCommand = installCommand;
        this.loginCommand = loginCommand;
        this.isInstalled = z;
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

    public final String getInstallCommand() {
        return this.installCommand;
    }

    public final String getLoginCommand() {
        return this.loginCommand;
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }
}
