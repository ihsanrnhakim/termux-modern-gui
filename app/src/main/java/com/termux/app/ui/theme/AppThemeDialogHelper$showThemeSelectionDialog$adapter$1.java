package com.termux.app.ui.theme;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.termux.R;
import com.termux.app.ui.styling.TerminalTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class AppThemeDialogHelper$showThemeSelectionDialog$adapter$1 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ BottomSheetDialog $bottomSheet;
    final /* synthetic */ Function1<AppUiTheme, Unit> $onThemeChanged;

    AppThemeDialogHelper$showThemeSelectionDialog$adapter$1(AppCompatActivity appCompatActivity, Function1<AppUiTheme, Unit> function1, BottomSheetDialog bottomSheetDialog) {
        this.$activity = appCompatActivity;
        this.$onThemeChanged = function1;
        this.$bottomSheet = bottomSheetDialog;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_theme_dialog_choice, parent, false);
        return new RecyclerView.ViewHolder(viewInflate) { // from class: com.termux.app.ui.theme.AppThemeDialogHelper$showThemeSelectionDialog$adapter$1$onCreateViewHolder$1
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AppUiTheme theme = AppUiTheme.Companion.getALL_THEMES().get(position);
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");

        MaterialCardView cardThemeChoice = itemView.findViewById(R.id.card_theme_choice);
        ImageView ivThemeIcon = itemView.findViewById(R.id.iv_theme_icon);
        TextView tvThemeName = itemView.findViewById(R.id.tv_theme_name);
        TextView tvThemeTag = itemView.findViewById(R.id.tv_theme_tag);
        TextView tvThemeDesc = itemView.findViewById(R.id.tv_theme_desc);
        View swatchBg = itemView.findViewById(R.id.swatch_bg);
        View swatchCard = itemView.findViewById(R.id.swatch_card);
        View swatchAccent = itemView.findViewById(R.id.swatch_accent);
        View indicatorCircle = itemView.findViewById(R.id.indicator_inactive_circle);
        TextView tvCheckIcon = itemView.findViewById(R.id.tv_theme_check_icon);

        tvThemeName.setText(theme.getName());
        tvThemeTag.setText(theme.getTag());
        tvThemeTag.setTextColor(theme.getPrimaryAccent());
        tvThemeDesc.setText(theme.getDesc());

        int iconRes;
        switch (theme.getId()) {
            case "cyberpunk_neon":
                iconRes = R.drawable.ic_settings_wake_lock;
                break;
            case "emerald_forest":
                iconRes = R.drawable.ic_theme_emerald;
                break;
            case "light_crystal":
                iconRes = R.drawable.ic_theme_sun;
                break;
            case "dark_obsidian":
                iconRes = R.drawable.ic_theme_moon;
                break;
            case "sunset_amber":
            default:
                iconRes = R.drawable.ic_settings_theme;
                break;
        }

        if (ivThemeIcon != null) {
            ivThemeIcon.setImageResource(iconRes);
            ivThemeIcon.setImageTintList(ColorStateList.valueOf(theme.getPrimaryAccent()));
        }

        if (theme.getPreviewColors().size() >= 3) {
            swatchBg.setBackgroundTintList(ColorStateList.valueOf(((Number) theme.getPreviewColors().get(0)).intValue()));
            swatchCard.setBackgroundTintList(ColorStateList.valueOf(((Number) theme.getPreviewColors().get(1)).intValue()));
            swatchAccent.setBackgroundTintList(ColorStateList.valueOf(((Number) theme.getPreviewColors().get(2)).intValue()));
        }

        boolean isActive = Intrinsics.areEqual(theme.getId(), AppThemeManager.INSTANCE.getActiveTheme(this.$activity).getId());
        if (isActive) {
            cardThemeChoice.setStrokeColor(theme.getPrimaryAccent());
            cardThemeChoice.setStrokeWidth(3);
            int semiTransparent = Color.argb(30, Color.red(theme.getPrimaryAccent()), Color.green(theme.getPrimaryAccent()), Color.blue(theme.getPrimaryAccent()));
            cardThemeChoice.setCardBackgroundColor(semiTransparent);
            indicatorCircle.setVisibility(View.GONE);
            tvCheckIcon.setVisibility(View.VISIBLE);
            tvCheckIcon.setBackgroundTintList(ColorStateList.valueOf(theme.getPrimaryAccent()));
        } else {
            cardThemeChoice.setStrokeColor(Color.parseColor("#22FFFFFF"));
            cardThemeChoice.setStrokeWidth(1);
            cardThemeChoice.setCardBackgroundColor(Color.parseColor("#1A1B24"));
            indicatorCircle.setVisibility(View.VISIBLE);
            tvCheckIcon.setVisibility(View.GONE);
        }

        cardThemeChoice.setOnClickListener(v -> AppThemeDialogHelper$showThemeSelectionDialog$adapter$1.onBindViewHolder$lambda$0(this.$activity, theme, this.$onThemeChanged, this.$bottomSheet, v));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(AppCompatActivity appCompatActivity, AppUiTheme appUiTheme, Function1 function1, BottomSheetDialog bottomSheetDialog, View view) {
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        AppThemeManager.INSTANCE.setActiveTheme(appCompatActivity2, appUiTheme.getId());
        AppThemeManager.INSTANCE.applyToActivity(appCompatActivity);
        TerminalTheme.INSTANCE.syncWithAppTheme(appCompatActivity2, appUiTheme.getId());
        try {
            android.content.Intent reloadIntent = new android.content.Intent(com.termux.shared.termux.TermuxConstants.TERMUX_APP.TERMUX_ACTIVITY.ACTION_RELOAD_STYLE);
            reloadIntent.putExtra(com.termux.shared.termux.TermuxConstants.TERMUX_APP.TERMUX_ACTIVITY.EXTRA_RECREATE_ACTIVITY, false);
            appCompatActivity2.sendBroadcast(reloadIntent);
        } catch (Exception e) {
            e.printStackTrace();
        }
        function1.invoke(appUiTheme);
        Toast.makeText(appCompatActivity2, "✓ Tema " + appUiTheme.getName() + " diterapkan", 0).show();
        bottomSheetDialog.dismiss();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return AppUiTheme.Companion.getALL_THEMES().size();
    }
}
