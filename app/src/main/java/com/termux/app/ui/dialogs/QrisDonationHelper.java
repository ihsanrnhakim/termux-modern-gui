package com.termux.app.ui.dialogs;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.termux.R;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import com.termux.shared.interact.ShareUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrisDonationHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/termux/app/ui/dialogs/QrisDonationHelper;", "", "<init>", "()V", "SOURCE_STORAGE_PATH", "", "SAWERIA_URL", "show", "", "activity", "Landroid/app/Activity;", "openSaweria", "context", "Landroid/content/Context;", "saveToGallery", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QrisDonationHelper {
    public static final QrisDonationHelper INSTANCE = new QrisDonationHelper();
    public static final String SAWERIA_URL = "https://saweria.co/irnhakim";
    private static final String SOURCE_STORAGE_PATH = "/sdcard/Pictures/Telegram/DonasiQRIS.jpg";

    private QrisDonationHelper() {
    }

    @JvmStatic
    public static final void show(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(R.layout.dialog_qris_donation, (ViewGroup) null);
        MaterialCardView materialCardView = (MaterialCardView) viewInflate.findViewById(R.id.card_qris_dialog);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_qris_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_qris_subtitle);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_qris_hint);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_qris_header_icon);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.iv_qris_image);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.btn_close_qris);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.btn_save_qris);
        MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.btn_open_saweria);
        AppUiTheme activeTheme = AppThemeManager.INSTANCE.getActiveTheme(activity2);
        if (activeTheme.isDark()) {
            materialCardView.setCardBackgroundColor(Color.parseColor("#161A22"));
            materialCardView.setStrokeColor(Color.parseColor("#22FFFFFF"));
            textView.setTextColor(-1);
            textView2.setTextColor(Color.parseColor("#888888"));
            textView3.setTextColor(Color.parseColor("#9E9E9E"));
            materialButton2.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        } else {
            materialCardView.setCardBackgroundColor(-1);
            materialCardView.setStrokeColor(Color.parseColor("#22000000"));
            textView.setTextColor(Color.parseColor("#1A1D24"));
            textView2.setTextColor(Color.parseColor("#666666"));
            textView3.setTextColor(Color.parseColor("#666666"));
            materialButton2.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#33000000")));
        }
        imageView.setImageTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
        imageView.setBackgroundTintList(ColorStateList.valueOf(ColorUtils.setAlphaComponent(activeTheme.getPrimaryAccent(), 35)));
        materialButton.setBackgroundTintList(ColorStateList.valueOf(activeTheme.getPrimaryAccent()));
        File file = new File(SOURCE_STORAGE_PATH);
        if (file.exists() && file.canRead()) {
            imageView2.setImageURI(Uri.fromFile(file));
        } else {
            imageView2.setImageResource(R.drawable.donasi_qris);
        }
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(activity2).setView(viewInflate).setCancelable(true).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.dialogs.QrisDonationHelper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                alertDialogCreate.dismiss();
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.dialogs.QrisDonationHelper$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrisDonationHelper.show$lambda$1(activity, view);
            }
        });
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.dialogs.QrisDonationHelper$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrisDonationHelper.show$lambda$2(activity, view);
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.ui.dialogs.QrisDonationHelper$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QrisDonationHelper.show$lambda$3(alertDialogCreate, activity, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(Activity activity, View view) {
        saveToGallery(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$2(Activity activity, View view) {
        saveToGallery(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$3(AlertDialog alertDialog, Activity activity, View view) {
        alertDialog.dismiss();
        openSaweria(activity);
    }

    @JvmStatic
    public static final void openSaweria(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShareUtils.openUrl(context, SAWERIA_URL);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0 A[Catch: Exception -> 0x0116, TryCatch #5 {Exception -> 0x0116, blocks: (B:3:0x000a, B:6:0x002a, B:8:0x0064, B:10:0x006a, B:14:0x0082, B:24:0x0090, B:25:0x0093, B:26:0x0094, B:38:0x00f0, B:40:0x00fc, B:29:0x00a5, B:31:0x00b8, B:32:0x00bb, B:36:0x00db, B:50:0x0112, B:51:0x0115, B:48:0x0110, B:11:0x006c, B:13:0x007c, B:19:0x0089, B:20:0x008c, B:33:0x00c7, B:35:0x00d8, B:45:0x010b, B:46:0x010e, B:22:0x008e), top: B:65:0x000a, inners: #0, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fc A[Catch: Exception -> 0x0116, TRY_LEAVE, TryCatch #5 {Exception -> 0x0116, blocks: (B:3:0x000a, B:6:0x002a, B:8:0x0064, B:10:0x006a, B:14:0x0082, B:24:0x0090, B:25:0x0093, B:26:0x0094, B:38:0x00f0, B:40:0x00fc, B:29:0x00a5, B:31:0x00b8, B:32:0x00bb, B:36:0x00db, B:50:0x0112, B:51:0x0115, B:48:0x0110, B:11:0x006c, B:13:0x007c, B:19:0x0089, B:20:0x008c, B:33:0x00c7, B:35:0x00d8, B:45:0x010b, B:46:0x010e, B:22:0x008e), top: B:65:0x000a, inners: #0, #6, #7, #8 }] */
    @kotlin.jvm.JvmStatic
    public static final boolean saveToGallery(android.content.Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean success = false;
        try {
            String fileName = "DonasiQRIS_" + System.currentTimeMillis() + ".jpg";
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                android.content.ContentValues values = new android.content.ContentValues();
                values.put("_display_name", fileName);
                values.put("mime_type", "image/jpeg");
                values.put("relative_path", android.os.Environment.DIRECTORY_PICTURES + "/TermuxGUI");
                values.put("is_pending", 1);

                android.content.ContentResolver resolver = context.getContentResolver();
                android.net.Uri uri = resolver.insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                if (uri != null) {
                    java.io.OutputStream out = resolver.openOutputStream(uri);
                    if (out != null) {
                        try (java.io.InputStream in = saveToGallery$openSourceStream(context)) {
                            org.apache.commons.io.IOUtils.copy(in, out);
                        } finally {
                            out.close();
                        }
                    }
                    values.clear();
                    values.put("is_pending", 0);
                    resolver.update(uri, values, null, null);
                    success = true;
                }
            } else {
                java.io.File dir = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), "TermuxGUI");
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                java.io.File destFile = new java.io.File(dir, fileName);
                try (java.io.FileOutputStream out = new java.io.FileOutputStream(destFile);
                     java.io.InputStream in = saveToGallery$openSourceStream(context)) {
                    org.apache.commons.io.IOUtils.copy(in, out);
                }
                android.media.MediaScannerConnection.scanFile(context, new String[]{destFile.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
                success = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            success = false;
        }

        if (success) {
            android.widget.Toast.makeText(context, "\u2705 QRIS image saved to Gallery! (Pictures/TermuxGUI)", 1).show();
        } else {
            android.widget.Toast.makeText(context, "Failed to save QRIS image to Gallery.", 0).show();
        }
        return success;
    }

    private static final InputStream saveToGallery$openSourceStream(Context context) {
        File file = new File(SOURCE_STORAGE_PATH);
        if (file.exists() && file.canRead()) {
            try {
                return new FileInputStream(file);
            } catch (Exception ignored) {}
        }
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.drawable.donasi_qris);
        Intrinsics.checkNotNull(inputStreamOpenRawResource);
        return inputStreamOpenRawResource;
    }
}
