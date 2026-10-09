package com.termux.app.ui.environments;

import android.content.res.ColorStateList;
import android.graphics.Color;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DistroAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015BA\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/termux/app/ui/environments/DistroAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/termux/app/ui/environments/DistroAdapter$DistroViewHolder;", "distros", "", "Lcom/termux/app/domain/DistroInfo;", "onActionClick", "Lkotlin/Function1;", "", "onActionLongClick", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "DistroViewHolder", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DistroAdapter extends RecyclerView.Adapter<DistroAdapter.DistroViewHolder> {
    private final List<DistroInfo> distros;
    private final Function1<DistroInfo, Unit> onActionClick;
    private final Function1<DistroInfo, Unit> onActionLongClick;

    public /* synthetic */ DistroAdapter(List list, Function1 function1, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, function1, (i & 4) != 0 ? null : function12);
    }

    public DistroAdapter(List<DistroInfo> distros, Function1<DistroInfo, Unit> onActionClick, Function1<DistroInfo, Unit> function1) {
        Intrinsics.checkNotNullParameter(distros, "distros");
        Intrinsics.checkNotNullParameter(onActionClick, "onActionClick");
        this.distros = distros;
        this.onActionClick = onActionClick;
        this.onActionLongClick = function1;
    }

    /* JADX INFO: compiled from: DistroAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/termux/app/ui/environments/DistroAdapter$DistroViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "tvName", "Landroid/widget/TextView;", "getTvName", "()Landroid/widget/TextView;", "tvDesc", "getTvDesc", "tvStatus", "getTvStatus", "tvStorage", "getTvStorage", "btnAction", "Lcom/google/android/material/button/MaterialButton;", "getBtnAction", "()Lcom/google/android/material/button/MaterialButton;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DistroViewHolder extends RecyclerView.ViewHolder {
        private final MaterialButton btnAction;
        private final ImageView ivIcon;
        private final TextView tvDesc;
        private final TextView tvName;
        private final TextView tvStatus;
        private final TextView tvStorage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DistroViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvName = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tv_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvDesc = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.tv_status_badge);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvStatus = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.tv_storage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvStorage = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.btn_action);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.btnAction = (MaterialButton) viewFindViewById6;
        }

        public final ImageView getIvIcon() {
            return this.ivIcon;
        }

        public final TextView getTvName() {
            return this.tvName;
        }

        public final TextView getTvDesc() {
            return this.tvDesc;
        }

        public final TextView getTvStatus() {
            return this.tvStatus;
        }

        public final TextView getTvStorage() {
            return this.tvStorage;
        }

        public final MaterialButton getBtnAction() {
            return this.btnAction;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DistroViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_environment_card, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new DistroViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(DistroViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AppThemeManager appThemeManager = AppThemeManager.INSTANCE;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        appThemeManager.applyToCard(itemView);
        final DistroInfo distroInfo = this.distros.get(position);
        holder.getIvIcon().setImageResource(distroInfo.getLogoResId());
        holder.getTvName().setText(distroInfo.getName());
        holder.getTvDesc().setText(distroInfo.getDescription());
        holder.getTvStorage().setText("Required Storage: " + distroInfo.getStorageEstimate());
        if (distroInfo.isInstalled()) {
            holder.getTvStatus().setText("✓ INSTALLED");
            holder.getTvStatus().setTextColor(Color.parseColor("#4CAF50"));
            holder.getTvStatus().setBackgroundColor(Color.parseColor("#224CAF50"));
            holder.getBtnAction().setText("▶ OPEN");
            holder.getBtnAction().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00C853")));
            holder.getBtnAction().setTextColor(-1);
        } else {
            holder.getTvStatus().setText("AVAILABLE");
            holder.getTvStatus().setTextColor(Color.parseColor("#2196F3"));
            holder.getTvStatus().setBackgroundColor(Color.parseColor("#222196F3"));
            holder.getBtnAction().setText("INSTALL");
            holder.getBtnAction().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#2563EB")));
            holder.getBtnAction().setTextColor(-1);
        }
        holder.getBtnAction().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DistroAdapter.this.onActionClick.invoke(distroInfo);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DistroAdapter.this.onActionClick.invoke(distroInfo);
            }
        });
        if (distroInfo.isInstalled() && this.onActionLongClick != null) {
            holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    DistroAdapter.this.onActionLongClick.invoke(distroInfo);
                    return true;
                }
            });
            holder.getBtnAction().setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    DistroAdapter.this.onActionLongClick.invoke(distroInfo);
                    return true;
                }
            });
        } else {
            holder.itemView.setOnLongClickListener(null);
            holder.getBtnAction().setOnLongClickListener(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.distros.size();
    }
}
