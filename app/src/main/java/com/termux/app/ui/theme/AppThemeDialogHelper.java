package com.termux.app.ui.theme;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.termux.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class AppThemeDialogHelper {
    public static final AppThemeDialogHelper INSTANCE = new AppThemeDialogHelper();

    private AppThemeDialogHelper() {
    }

    public final void showThemeSelectionDialog(AppCompatActivity activity, Function1<AppUiTheme, Unit> onThemeChanged) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onThemeChanged, "onThemeChanged");
        AppCompatActivity appCompatActivity = activity;
        View viewInflate = LayoutInflater.from(appCompatActivity).inflate(R.layout.dialog_theme_selector, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_dialog_themes);
        recyclerView.setLayoutManager(new LinearLayoutManager(appCompatActivity));
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(appCompatActivity);
        bottomSheetDialog.setContentView(viewInflate);
        Window window = bottomSheetDialog.getWindow();
        if (window != null && (viewFindViewById = window.findViewById(com.google.android.material.R.id.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundResource(android.R.color.transparent);
        }
        View viewFindViewById2 = viewInflate.findViewById(R.id.btn_close_dialog);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.theme.AppThemeDialogHelper$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bottomSheetDialog.dismiss();
                }
            });
        }
        recyclerView.setAdapter(new AppThemeDialogHelper$showThemeSelectionDialog$adapter$1(activity, onThemeChanged, bottomSheetDialog));
        bottomSheetDialog.show();
    }
}
