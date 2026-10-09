package com.termux.app.ui.environments;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.termux.R;
import com.termux.app.domain.DistroInfo;
import com.termux.app.domain.EnvironmentManager;
import com.termux.app.ui.theme.AppThemeManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: EnvironmentDialogHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¨\u0006\u000e"}, d2 = {"Lcom/termux/app/ui/environments/EnvironmentDialogHelper;", "", "<init>", "()V", "showDeleteEnvironmentDialog", "", "activity", "Landroid/app/Activity;", "distro", "Lcom/termux/app/domain/DistroInfo;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "onDeleted", "Lkotlin/Function0;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnvironmentDialogHelper {
    public static final EnvironmentDialogHelper INSTANCE = new EnvironmentDialogHelper();

    private EnvironmentDialogHelper() {
    }

    public final void showDeleteEnvironmentDialog(final Activity activity, final DistroInfo distro, final CoroutineScope coroutineScope, final Function0<Unit> onDeleted) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(distro, "distro");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(R.layout.dialog_delete_environment, (ViewGroup) null);
        MaterialCardView materialCardView = (MaterialCardView) viewInflate.findViewById(R.id.dialog_card);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_dialog_message);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.btn_dialog_no);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.btn_dialog_yes);
        textView.setText("Delete Environment");
        textView2.setText("Do you want to delete the " + distro.getName() + " environment?");
        textView3.setText("NO");
        textView4.setText("YES");
        com.termux.app.ui.theme.AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(activity2);
        materialCardView.setCardBackgroundColor(activeTheme.getCardBackground());
        materialCardView.setStrokeColor(activeTheme.getCardStroke());
        textView.setTextColor(activeTheme.getTextPrimary());
        textView2.setTextColor(activeTheme.getTextSecondary());
        textView3.setTextColor(activeTheme.getTextSecondary());
        int dangerColor = activeTheme.isDark() ? Color.parseColor("#F38BA8") : Color.parseColor("#EF4444");
        textView4.setTextColor(dangerColor);
        ImageView ivHeader = viewInflate.findViewById(R.id.iv_dialog_header_icon);
        if (ivHeader != null) {
            ivHeader.setImageTintList(android.content.res.ColorStateList.valueOf(dangerColor));
        }
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(activity2).setView(viewInflate).setCancelable(true).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.environments.EnvironmentDialogHelper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.environments.EnvironmentDialogHelper$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnvironmentDialogHelper.showDeleteEnvironmentDialog$lambda$1(alertDialogCreate, activity, distro, coroutineScope, onDeleted, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDeleteEnvironmentDialog$lambda$1(AlertDialog alertDialog, final Activity activity, final DistroInfo distroInfo, CoroutineScope coroutineScope, final Function0 function0, View view) {
        alertDialog.dismiss();
        Toast.makeText(activity, "Deleting " + distroInfo.getName() + " environment...", Toast.LENGTH_SHORT).show();
        new Thread(new Runnable() {
            @Override
            public void run() {
                final boolean zRemoveDistro = EnvironmentManager.INSTANCE.removeDistro(distroInfo.getId());
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (zRemoveDistro) {
                            Toast.makeText(activity, distroInfo.getName() + " removed successfully", Toast.LENGTH_SHORT).show();
                            if (function0 != null) {
                                function0.invoke();
                            }
                        } else {
                            Toast.makeText(activity, "Failed to remove " + distroInfo.getName(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        }).start();
    }
}
