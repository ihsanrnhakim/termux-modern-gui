package com.termux.app.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.termux.R;
import com.termux.app.domain.DistroInfo;
import com.termux.app.ui.theme.AppThemeManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstalledEnvAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B=\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/termux/app/ui/home/InstalledEnvAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/termux/app/ui/home/InstalledEnvAdapter$InstalledEnvViewHolder;", "distros", "", "Lcom/termux/app/domain/DistroInfo;", "onPlayClick", "Lkotlin/Function1;", "", "onDeleteLongClick", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "InstalledEnvViewHolder", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InstalledEnvAdapter extends RecyclerView.Adapter<InstalledEnvAdapter.InstalledEnvViewHolder> {
    private final List<DistroInfo> distros;
    private final Function1<DistroInfo, Unit> onDeleteLongClick;
    private final Function1<DistroInfo, Unit> onPlayClick;

    /* JADX WARN: Multi-variable type inference failed */
    public InstalledEnvAdapter(List<DistroInfo> distros, Function1<DistroInfo, Unit> onPlayClick, Function1<DistroInfo, Unit> onDeleteLongClick) {
        Intrinsics.checkNotNullParameter(distros, "distros");
        Intrinsics.checkNotNullParameter(onPlayClick, "onPlayClick");
        Intrinsics.checkNotNullParameter(onDeleteLongClick, "onDeleteLongClick");
        this.distros = distros;
        this.onPlayClick = onPlayClick;
        this.onDeleteLongClick = onDeleteLongClick;
    }

    /* JADX INFO: compiled from: InstalledEnvAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/termux/app/ui/home/InstalledEnvAdapter$InstalledEnvViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "ivLogo", "Landroid/widget/ImageView;", "getIvLogo", "()Landroid/widget/ImageView;", "tvName", "Landroid/widget/TextView;", "getTvName", "()Landroid/widget/TextView;", "btnPlay", "Lcom/google/android/material/button/MaterialButton;", "getBtnPlay", "()Lcom/google/android/material/button/MaterialButton;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InstalledEnvViewHolder extends RecyclerView.ViewHolder {
        private final MaterialButton btnPlay;
        private final ImageView ivLogo;
        private final TextView tvName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InstalledEnvViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.iv_env_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivLogo = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tv_env_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvName = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.btn_play_env);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.btnPlay = (MaterialButton) viewFindViewById3;
        }

        public final ImageView getIvLogo() {
            return this.ivLogo;
        }

        public final TextView getTvName() {
            return this.tvName;
        }

        public final MaterialButton getBtnPlay() {
            return this.btnPlay;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public InstalledEnvViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_installed_env_card, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new InstalledEnvViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(InstalledEnvViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AppThemeManager appThemeManager = AppThemeManager.INSTANCE;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        appThemeManager.applyToCard(itemView);
        final DistroInfo distroInfo = this.distros.get(position);
        holder.getIvLogo().setImageResource(distroInfo.getLogoResId());
        holder.getTvName().setText(distroInfo.getName() + " Linux");
        holder.getBtnPlay().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                InstalledEnvAdapter.this.onPlayClick.invoke(distroInfo);
            }
        });
        holder.getBtnPlay().setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                InstalledEnvAdapter.this.onDeleteLongClick.invoke(distroInfo);
                return true;
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                InstalledEnvAdapter.this.onPlayClick.invoke(distroInfo);
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                InstalledEnvAdapter.this.onDeleteLongClick.invoke(distroInfo);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(InstalledEnvAdapter installedEnvAdapter, DistroInfo distroInfo, View view) {
        installedEnvAdapter.onPlayClick.invoke(distroInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$1(InstalledEnvAdapter installedEnvAdapter, DistroInfo distroInfo, View view) {
        installedEnvAdapter.onDeleteLongClick.invoke(distroInfo);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$2(InstalledEnvAdapter installedEnvAdapter, DistroInfo distroInfo, View view) {
        installedEnvAdapter.onPlayClick.invoke(distroInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$3(InstalledEnvAdapter installedEnvAdapter, DistroInfo distroInfo, View view) {
        installedEnvAdapter.onDeleteLongClick.invoke(distroInfo);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.distros.size();
    }
}
