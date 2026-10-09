package com.termux.app.ui.commands;

import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.termux.R;
import com.termux.app.data.models.QuickCommand;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SavedToolsAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\"#BC\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J \u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0014\u0010\u001f\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\b\u0010!\u001a\u00020\u0012H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/termux/app/ui/commands/SavedToolsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/termux/app/ui/commands/SavedToolsAdapter$SavedToolViewHolder;", "tools", "", "Lcom/termux/app/data/models/QuickCommand;", "onPlayClick", "Lkotlin/Function1;", "", "onMenuAction", "Lkotlin/Function2;", "Lcom/termux/app/ui/commands/SavedToolsAdapter$MenuAction;", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getInitials", "", "name", "showPopupMenu", "context", "Landroid/content/Context;", "anchor", "Landroid/view/View;", "tool", "updateList", "newTools", "getItemCount", "MenuAction", "SavedToolViewHolder", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SavedToolsAdapter extends RecyclerView.Adapter<SavedToolsAdapter.SavedToolViewHolder> {
    private final Function2<QuickCommand, MenuAction, Unit> onMenuAction;
    private final Function1<QuickCommand, Unit> onPlayClick;
    private List<QuickCommand> tools;

    public SavedToolsAdapter(List<QuickCommand> tools, Function1<QuickCommand, Unit> onPlayClick, Function2<QuickCommand, MenuAction, Unit> onMenuAction) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(onPlayClick, "onPlayClick");
        Intrinsics.checkNotNullParameter(onMenuAction, "onMenuAction");
        this.tools = tools;
        this.onPlayClick = onPlayClick;
        this.onMenuAction = onMenuAction;
    }

    public enum MenuAction {
        RUN,
        EDIT,
        TOGGLE_PIN,
        DUPLICATE,
        DELETE
    }

    /* JADX INFO: compiled from: SavedToolsAdapter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/termux/app/ui/commands/SavedToolsAdapter$SavedToolViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "cardToolItem", "Lcom/google/android/material/card/MaterialCardView;", "getCardToolItem", "()Lcom/google/android/material/card/MaterialCardView;", "cardIconContainer", "getCardIconContainer", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "tvInitials", "Landroid/widget/TextView;", "getTvInitials", "()Landroid/widget/TextView;", "tvName", "getTvName", "tvEnvBadge", "getTvEnvBadge", "btnPlay", "Lcom/google/android/material/button/MaterialButton;", "getBtnPlay", "()Lcom/google/android/material/button/MaterialButton;", "btnMenu", "Landroid/widget/ImageButton;", "getBtnMenu", "()Landroid/widget/ImageButton;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SavedToolViewHolder extends RecyclerView.ViewHolder {
        private final ImageButton btnMenu;
        private final MaterialButton btnPlay;
        private final MaterialCardView cardIconContainer;
        private final MaterialCardView cardToolItem;
        private final ImageView ivIcon;
        private final TextView tvEnvBadge;
        private final TextView tvInitials;
        private final TextView tvName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedToolViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.card_tool_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardToolItem = (MaterialCardView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.card_icon_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.cardIconContainer = (MaterialCardView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.iv_tool_card_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivIcon = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.tv_tool_card_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvInitials = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.tv_tool_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvName = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.tv_tool_env_badge);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvEnvBadge = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R.id.btn_play_tool);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.btnPlay = (MaterialButton) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R.id.btn_tool_menu);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.btnMenu = (ImageButton) viewFindViewById8;
        }

        public final MaterialCardView getCardToolItem() {
            return this.cardToolItem;
        }

        public final MaterialCardView getCardIconContainer() {
            return this.cardIconContainer;
        }

        public final ImageView getIvIcon() {
            return this.ivIcon;
        }

        public final TextView getTvInitials() {
            return this.tvInitials;
        }

        public final TextView getTvName() {
            return this.tvName;
        }

        public final TextView getTvEnvBadge() {
            return this.tvEnvBadge;
        }

        public final MaterialButton getBtnPlay() {
            return this.btnPlay;
        }

        public final ImageButton getBtnMenu() {
            return this.btnMenu;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SavedToolViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_saved_tool_card, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new SavedToolViewHolder(viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0170 A[ADDED_TO_REGION, REMOVE] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SavedToolViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        QuickCommand quickCommand = this.tools.get(position);
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNull(context);
        AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(context);

        if (activeTheme.isDark()) {
            holder.getCardToolItem().setCardBackgroundColor(activeTheme.getCardBackground());
            holder.getCardToolItem().setStrokeColor(activeTheme.getCardStroke());
            holder.getTvName().setTextColor(activeTheme.getTextPrimary());
            holder.getBtnMenu().setImageTintList(ColorStateList.valueOf(activeTheme.getTextSecondary()));
            holder.getBtnPlay().setBackgroundTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
        } else {
            holder.getCardToolItem().setCardBackgroundColor(-1);
            holder.getCardToolItem().setStrokeColor(Color.parseColor("#E2E8F0"));
            holder.getTvName().setTextColor(Color.parseColor("#0F172A"));
            holder.getBtnMenu().setImageTintList(ColorStateList.valueOf(Color.parseColor("#374151")));
            holder.getBtnPlay().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0066FF")));
        }

        holder.getTvName().setText(quickCommand.getName());

        String envId = quickCommand.getEnvironmentId();
        if (envId == null) {
            envId = "termux";
        }
        String badgeText;
        if (StringsKt.equals(envId, "termux", true)) {
            badgeText = "Termux";
        } else if (envId.length() > 0) {
            char first = envId.charAt(0);
            String titleFirst = Character.isLowerCase(first) ? CharsKt.titlecase(first, Locale.ROOT) : String.valueOf(first);
            badgeText = titleFirst + envId.substring(1);
        } else {
            badgeText = envId;
        }
        holder.getTvEnvBadge().setText(badgeText);

        String envLower = envId.toLowerCase(Locale.ROOT);
        if (Intrinsics.areEqual(envLower, "ubuntu")) {
            holder.getTvEnvBadge().setTextColor(Color.parseColor("#EA580C"));
        } else if (Intrinsics.areEqual(envLower, "debian")) {
            holder.getTvEnvBadge().setTextColor(Color.parseColor("#D70A53"));
        } else if (Intrinsics.areEqual(envLower, "archlinux")) {
            holder.getTvEnvBadge().setTextColor(Color.parseColor("#1793D1"));
        } else {
            holder.getTvEnvBadge().setTextColor(Color.parseColor("#EA580C"));
        }

        String iconPath = quickCommand.getIconPath();
        if (iconPath != null && iconPath.length() > 0 && new File(iconPath).exists()) {
            holder.getCardIconContainer().setCardBackgroundColor(0);
            holder.getIvIcon().setVisibility(View.VISIBLE);
            holder.getTvInitials().setVisibility(View.GONE);
            holder.getIvIcon().setImageURI(null);
            holder.getIvIcon().setImageURI(Uri.fromFile(new File(iconPath)));
        } else {
            String initials = getInitials(quickCommand.getName());
            int[] palette = new int[]{
                Color.parseColor("#EA580C"),
                Color.parseColor("#2563EB"),
                Color.parseColor("#059669"),
                Color.parseColor("#7C3AED"),
                Color.parseColor("#DC2626"),
                Color.parseColor("#0891B2"),
                Color.parseColor("#1E293B")
            };
            int color = palette[Math.abs(quickCommand.getName().hashCode()) % 7];
            holder.getCardIconContainer().setCardBackgroundColor(color);
            holder.getTvInitials().setText(initials);
            holder.getTvInitials().setVisibility(View.VISIBLE);
            holder.getIvIcon().setVisibility(View.GONE);
        }

        holder.getBtnPlay().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SavedToolsAdapter.this.onPlayClick.invoke(quickCommand);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SavedToolsAdapter.this.onPlayClick.invoke(quickCommand);
            }
        });
        holder.getBtnMenu().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                SavedToolsAdapter.this.showPopupMenu(context, v, quickCommand);
            }
        });
    }

    private final String getInitials(String name) {
        String trimmed = name.trim();
        String[] parts = trimmed.split("[ -_]+");
        ArrayList<String> arrayList = new ArrayList<>();
        for (String part : parts) {
            if (part.length() > 0) {
                arrayList.add(part);
            }
        }
        if (arrayList.size() >= 2) {
            String str = arrayList.get(0).substring(0, 1) + arrayList.get(1).substring(0, 1);
            return str.toUpperCase(Locale.ROOT);
        }
        if (name.length() < 2) {
            return name.toUpperCase(Locale.ROOT);
        }
        return name.substring(0, 2).toUpperCase(Locale.ROOT);
    }

    private final void showPopupMenu(Context context, View anchor, final QuickCommand tool) {
        PopupMenu popupMenu = new PopupMenu(context, anchor);
        String str = tool.isFavorite() ? "📌 Unpin from Home" : "📌 Pin to Home";
        popupMenu.getMenu().add(0, 1, 0, "▶ Run Tool");
        popupMenu.getMenu().add(0, 2, 1, "✏ Edit Tool");
        popupMenu.getMenu().add(0, 3, 2, str);
        popupMenu.getMenu().add(0, 4, 3, "📋 Duplicate");
        popupMenu.getMenu().add(0, 5, 4, "🗑 Delete");
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int itemId = menuItem.getItemId();
                if (itemId == 1) {
                    SavedToolsAdapter.this.onMenuAction.invoke(tool, MenuAction.RUN);
                } else if (itemId == 2) {
                    SavedToolsAdapter.this.onMenuAction.invoke(tool, MenuAction.EDIT);
                } else if (itemId == 3) {
                    SavedToolsAdapter.this.onMenuAction.invoke(tool, MenuAction.TOGGLE_PIN);
                } else if (itemId == 4) {
                    SavedToolsAdapter.this.onMenuAction.invoke(tool, MenuAction.DUPLICATE);
                } else if (itemId == 5) {
                    SavedToolsAdapter.this.onMenuAction.invoke(tool, MenuAction.DELETE);
                }
                return true;
            }
        });
        popupMenu.show();
    }

    public final void updateList(List<QuickCommand> newTools) {
        Intrinsics.checkNotNullParameter(newTools, "newTools");
        this.tools = newTools;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tools.size();
    }
}
