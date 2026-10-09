package com.termux.app.ui.terminal;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: TerminalDistroWatermarkDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/termux/app/ui/terminal/TerminalDistroWatermarkDialog;", "", "<init>", "()V", "show", "", "context", "Landroid/content/Context;", "onDismiss", "Lkotlin/Function0;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TerminalDistroWatermarkDialog {
    public static final TerminalDistroWatermarkDialog INSTANCE = new TerminalDistroWatermarkDialog();

    private TerminalDistroWatermarkDialog() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void show$default(TerminalDistroWatermarkDialog terminalDistroWatermarkDialog, Context context, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        terminalDistroWatermarkDialog.show(context, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.String] */
    public final void show(final Context context, final Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_terminal_watermark, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        final AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(context);
        viewInflate.setBackgroundColor(activeTheme.getWindowBackground());
        AppThemeManager appThemeManager = AppThemeManager.INSTANCE;
        Intrinsics.checkNotNull(viewInflate);
        appThemeManager.applyToCard(viewInflate);
        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(R.id.switch_enable_watermark);
        final MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.btn_opacity_subtle);
        final MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.btn_opacity_medium);
        final MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.btn_opacity_bold);
        final MaterialButton materialButton4 = (MaterialButton) viewInflate.findViewById(R.id.btn_tint_styling);
        final MaterialButton materialButton5 = (MaterialButton) viewInflate.findViewById(R.id.btn_tint_foreground);
        final MaterialButton materialButton6 = (MaterialButton) viewInflate.findViewById(R.id.btn_tint_original);
        final MaterialCardView materialCardView = (MaterialCardView) viewInflate.findViewById(R.id.card_mode_auto);
        final MaterialCardView materialCardView2 = (MaterialCardView) viewInflate.findViewById(R.id.card_mode_ubuntu);
        final TextView textView = (TextView) viewInflate.findViewById(R.id.tv_check_auto);
        final TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_check_ubuntu);
        final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_dialog_distro_preview);
        MaterialButton materialButton7 = (MaterialButton) viewInflate.findViewById(R.id.btn_close_watermark_dialog);
        materialButton7.setBackgroundTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
        switchCompat.setChecked(TerminalWatermarkManager.INSTANCE.isWatermarkEnabled(context));
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                TerminalDistroWatermarkDialog.show$lambda$1(context, compoundButton, z);
            }
        });
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = TerminalWatermarkManager.INSTANCE.getWatermarkOpacity(context);
        show$updateOpacityButtons(activeTheme, materialButton, materialButton2, materialButton3, floatRef.element);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$2(floatRef, context, activeTheme, materialButton, materialButton2, materialButton3, view);
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$3(floatRef, context, activeTheme, materialButton, materialButton2, materialButton3, view);
            }
        });
        materialButton3.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$4(floatRef, context, activeTheme, materialButton, materialButton2, materialButton3, view);
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = TerminalWatermarkManager.INSTANCE.getWatermarkTintMode(context);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = TerminalWatermarkManager.INSTANCE.getOverrideDistro(context);
        show$updateTintModeButtons(activeTheme, materialButton4, materialButton5, materialButton6, objectRef2, imageView, (String) objectRef.element);
        materialButton4.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$5(objectRef, context, activeTheme, materialButton4, materialButton5, materialButton6, objectRef2, imageView, view);
            }
        });
        materialButton5.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$6(objectRef, context, activeTheme, materialButton4, materialButton5, materialButton6, objectRef2, imageView, view);
            }
        });
        materialButton6.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$7(objectRef, context, activeTheme, materialButton4, materialButton5, materialButton6, objectRef2, imageView, view);
            }
        });
        show$updateModeCards(textView, textView2, materialCardView, activeTheme, materialCardView2, objectRef, imageView, (String) objectRef2.element);
        materialCardView.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$8(objectRef2, context, textView, textView2, materialCardView, activeTheme, materialCardView2, objectRef, imageView, view);
            }
        });
        materialCardView2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TerminalDistroWatermarkDialog.show$lambda$9(objectRef2, context, textView, textView2, materialCardView, activeTheme, materialCardView2, objectRef, imageView, view);
            }
        });
        materialButton7.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.termux.app.ui.terminal.TerminalDistroWatermarkDialog$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                onDismiss.invoke();
            }
        });
        bottomSheetDialog.show();
    }

    private static final void show$notifyWatermarkChanged(Context context) {
        TermuxActivity termuxActivity = context instanceof TermuxActivity ? (TermuxActivity) context : null;
        if (termuxActivity != null) {
            termuxActivity.updateTerminalWatermark();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(Context context, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        TerminalWatermarkManager.INSTANCE.setWatermarkEnabled(context, z);
        show$notifyWatermarkChanged(context);
    }

    private static final void show$updateOpacityButtons(AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, float f) {
        int primaryAccent = appUiTheme.getPrimaryAccent();
        int color = Color.parseColor(appUiTheme.isDark() ? "#33FFFFFF" : "#E2E8F0");
        materialButton.setStrokeColor(ColorStateList.valueOf(Math.abs(f - 0.08f) < 0.02f ? primaryAccent : color));
        materialButton2.setStrokeColor(ColorStateList.valueOf(Math.abs(f - 0.14f) < 0.02f ? primaryAccent : color));
        if (Math.abs(f - 0.22f) >= 0.02f) {
            primaryAccent = color;
        }
        materialButton3.setStrokeColor(ColorStateList.valueOf(primaryAccent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$2(Ref.FloatRef floatRef, Context context, AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, View view) {
        floatRef.element = 0.08f;
        TerminalWatermarkManager.INSTANCE.setWatermarkOpacity(context, floatRef.element);
        show$updateOpacityButtons(appUiTheme, materialButton, materialButton2, materialButton3, floatRef.element);
        show$notifyWatermarkChanged(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$3(Ref.FloatRef floatRef, Context context, AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, View view) {
        floatRef.element = 0.14f;
        TerminalWatermarkManager.INSTANCE.setWatermarkOpacity(context, floatRef.element);
        show$updateOpacityButtons(appUiTheme, materialButton, materialButton2, materialButton3, floatRef.element);
        show$notifyWatermarkChanged(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$4(Ref.FloatRef floatRef, Context context, AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, View view) {
        floatRef.element = 0.22f;
        TerminalWatermarkManager.INSTANCE.setWatermarkOpacity(context, floatRef.element);
        show$updateOpacityButtons(appUiTheme, materialButton, materialButton2, materialButton3, floatRef.element);
        show$notifyWatermarkChanged(context);
    }

    private static final void show$updatePreviewIcon(ImageView imageView, AppUiTheme appUiTheme, String str, String str2) {
        boolean zAreEqual = Intrinsics.areEqual(str2, TerminalWatermarkManager.TINT_MODE_ORIGINAL);
        if (str.length() == 0 || Intrinsics.areEqual(str, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
            str = "ubuntu";
        }
        imageView.setImageResource(TerminalWatermarkManager.INSTANCE.getDistroDrawableRes(str, zAreEqual));
        if (Intrinsics.areEqual(str2, TerminalWatermarkManager.TINT_MODE_ORIGINAL)) {
            imageView.setImageTintList(null);
        } else if (Intrinsics.areEqual(str2, TerminalWatermarkManager.TINT_MODE_FOREGROUND)) {
            imageView.setImageTintList(ColorStateList.valueOf(appUiTheme.getTextPrimary()));
        } else {
            imageView.setImageTintList(ColorStateList.valueOf(appUiTheme.getPrimaryAccent()));
        }
    }

    private static final void show$updateTintModeButtons(AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, Ref.ObjectRef<String> objectRef, ImageView imageView, String str) {
        int primaryAccent = appUiTheme.getPrimaryAccent();
        int color = Color.parseColor(appUiTheme.isDark() ? "#33FFFFFF" : "#E2E8F0");
        materialButton.setStrokeColor(ColorStateList.valueOf(Intrinsics.areEqual(str, TerminalWatermarkManager.TINT_MODE_STYLING) ? primaryAccent : color));
        materialButton2.setStrokeColor(ColorStateList.valueOf(Intrinsics.areEqual(str, TerminalWatermarkManager.TINT_MODE_FOREGROUND) ? primaryAccent : color));
        if (!Intrinsics.areEqual(str, TerminalWatermarkManager.TINT_MODE_ORIGINAL)) {
            primaryAccent = color;
        }
        materialButton3.setStrokeColor(ColorStateList.valueOf(primaryAccent));
        show$updatePreviewIcon(imageView, appUiTheme, objectRef.element, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void show$lambda$5(Ref.ObjectRef objectRef, Context context, AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, Ref.ObjectRef objectRef2, ImageView imageView, View view) {
        objectRef.element = TerminalWatermarkManager.TINT_MODE_STYLING;
        TerminalWatermarkManager.INSTANCE.setWatermarkTintMode(context, (String) objectRef.element);
        show$updateTintModeButtons(appUiTheme, materialButton, materialButton2, materialButton3, objectRef2, imageView, (String) objectRef.element);
        show$notifyWatermarkChanged(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void show$lambda$6(Ref.ObjectRef objectRef, Context context, AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, Ref.ObjectRef objectRef2, ImageView imageView, View view) {
        objectRef.element = TerminalWatermarkManager.TINT_MODE_FOREGROUND;
        TerminalWatermarkManager.INSTANCE.setWatermarkTintMode(context, (String) objectRef.element);
        show$updateTintModeButtons(appUiTheme, materialButton, materialButton2, materialButton3, objectRef2, imageView, (String) objectRef.element);
        show$notifyWatermarkChanged(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void show$lambda$7(Ref.ObjectRef objectRef, Context context, AppUiTheme appUiTheme, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, Ref.ObjectRef objectRef2, ImageView imageView, View view) {
        objectRef.element = TerminalWatermarkManager.TINT_MODE_ORIGINAL;
        TerminalWatermarkManager.INSTANCE.setWatermarkTintMode(context, (String) objectRef.element);
        show$updateTintModeButtons(appUiTheme, materialButton, materialButton2, materialButton3, objectRef2, imageView, (String) objectRef.element);
        show$notifyWatermarkChanged(context);
    }

    private static final void show$updateModeCards(TextView textView, TextView textView2, MaterialCardView materialCardView, AppUiTheme appUiTheme, MaterialCardView materialCardView2, Ref.ObjectRef<String> objectRef, ImageView imageView, String str) {
        if (str.length() == 0 || Intrinsics.areEqual(str, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            materialCardView.setStrokeColor(appUiTheme.getPrimaryAccent());
            materialCardView2.setStrokeColor(appUiTheme.isDark() ? Color.parseColor("#22FFFFFF") : Color.parseColor("#E2E8F0"));
        } else {
            textView.setVisibility(8);
            textView2.setVisibility(0);
            materialCardView.setStrokeColor(appUiTheme.isDark() ? Color.parseColor("#22FFFFFF") : Color.parseColor("#E2E8F0"));
            materialCardView2.setStrokeColor(appUiTheme.getPrimaryAccent());
        }
        show$updatePreviewIcon(imageView, appUiTheme, str, objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$8(Ref.ObjectRef objectRef, Context context, TextView textView, TextView textView2, MaterialCardView materialCardView, AppUiTheme appUiTheme, MaterialCardView materialCardView2, Ref.ObjectRef objectRef2, ImageView imageView, View view) {
        objectRef.element = "";
        TerminalWatermarkManager.INSTANCE.setOverrideDistro(context, "");
        show$updateModeCards(textView, textView2, materialCardView, appUiTheme, materialCardView2, objectRef2, imageView, "");
        show$notifyWatermarkChanged(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$9(Ref.ObjectRef objectRef, Context context, TextView textView, TextView textView2, MaterialCardView materialCardView, AppUiTheme appUiTheme, MaterialCardView materialCardView2, Ref.ObjectRef objectRef2, ImageView imageView, View view) {
        objectRef.element = "ubuntu";
        TerminalWatermarkManager.INSTANCE.setOverrideDistro(context, "ubuntu");
        show$updateModeCards(textView, textView2, materialCardView, appUiTheme, materialCardView2, objectRef2, imageView, "ubuntu");
        show$notifyWatermarkChanged(context);
    }
}
