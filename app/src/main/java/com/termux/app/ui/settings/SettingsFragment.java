package com.termux.app.ui.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxService;
import com.termux.app.activities.SettingsActivity;
import com.termux.app.ui.backup.BackupManager;
import com.termux.app.ui.dialogs.QrisDonationHelper;
import com.termux.app.ui.splash.SplashPreferences;
import com.termux.app.ui.styling.TerminalStylingActivity;
import com.termux.app.ui.terminal.TerminalDistroWatermarkDialog;
import com.termux.app.ui.terminal.TerminalWatermarkManager;
import com.termux.app.ui.theme.AppThemeDialogHelper;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.app.ui.theme.AppUiTheme;
import com.termux.shared.termux.TermuxConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SettingsFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u0015\u001a\u00020\rH\u0002J\b\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¨\u0006\u001a"}, d2 = {"Lcom/termux/app/ui/settings/SettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "updateLoadingScreenLabel", "updateThemeLabel", "theme", "Lcom/termux/app/ui/theme/AppUiTheme;", "updateWatermarkLabel", "handleCreateBackup", "handleRestoreBackup", "confirmAndRestore", "backupFile", "Ljava/io/File;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SettingsFragment extends Fragment {
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View viewInflate = inflater.inflate(R.layout.fragment_settings, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.card_app_theme);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    FragmentActivity fragmentActivityRequireActivity = SettingsFragment.this.requireActivity();
                    AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
                    if (appCompatActivity == null) {
                        return;
                    }
                    AppThemeDialogHelper.INSTANCE.showThemeSelectionDialog(appCompatActivity, new Function1<AppUiTheme, Unit>() {
                        @Override
                        public final Unit invoke(AppUiTheme theme) {
                            Intrinsics.checkNotNullParameter(theme, "theme");
                            SettingsFragment.this.updateThemeLabel(viewInflate, theme);
                            AppThemeManager.INSTANCE.applyToFragment(SettingsFragment.this, viewInflate);
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
        }
        View viewFindViewById2 = viewInflate.findViewById(R.id.card_termux_preferences);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SettingsFragment.this.startActivity(new Intent(SettingsFragment.this.requireContext(), (Class<?>) SettingsActivity.class));
                }
            });
        }
        View viewFindViewById3 = viewInflate.findViewById(R.id.card_terminal_styling);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SettingsFragment.this.startActivity(new Intent(SettingsFragment.this.requireContext(), (Class<?>) TerminalStylingActivity.class));
                }
            });
        }
        View viewFindViewById4 = viewInflate.findViewById(R.id.card_terminal_watermark);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    TerminalDistroWatermarkDialog terminalDistroWatermarkDialog = TerminalDistroWatermarkDialog.INSTANCE;
                    Context contextRequireContext = SettingsFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    terminalDistroWatermarkDialog.show(contextRequireContext, new Function0<Unit>() {
                        @Override
                        public final Unit invoke() {
                            SettingsFragment.this.updateWatermarkLabel(viewInflate);
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
        }
        View viewFindViewById5 = viewInflate.findViewById(R.id.card_loading_screen_toggle);
        final SwitchMaterial switchMaterial = (SwitchMaterial) viewInflate.findViewById(R.id.switch_loading_screen);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsLoadingScreenEnabled = SplashPreferences.isLoadingScreenEnabled(contextRequireContext);
        if (switchMaterial != null) {
            switchMaterial.setChecked(zIsLoadingScreenEnabled);
        }
        Intrinsics.checkNotNull(viewInflate);
        updateLoadingScreenLabel(viewInflate);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    boolean zIsChecked = switchMaterial != null ? switchMaterial.isChecked() : false;
                    boolean z = !zIsChecked;
                    Context context = SettingsFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                    SplashPreferences.setLoadingScreenEnabled(context, z);
                    if (switchMaterial != null) {
                        switchMaterial.setChecked(z);
                    }
                    SettingsFragment.this.updateLoadingScreenLabel(viewInflate);
                    Toast.makeText(SettingsFragment.this.requireContext(), !zIsChecked ? "Loading screen diaktifkan" : "Loading screen dinonaktifkan", Toast.LENGTH_SHORT).show();
                }
            });
        }
        View viewFindViewById6 = viewInflate.findViewById(R.id.card_storage_access);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Intent intent = new Intent(SettingsFragment.this.requireContext(), (Class<?>) TermuxActivity.class);
                    intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, "termux-setup-storage");
                    SettingsFragment.this.startActivity(intent);
                }
            });
        }
        View viewFindViewById7 = viewInflate.findViewById(R.id.card_wake_lock);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Intent intent = new Intent(SettingsFragment.this.requireContext(), (Class<?>) TermuxService.class);
                    intent.setAction(TermuxConstants.TERMUX_APP.TERMUX_SERVICE.ACTION_WAKE_LOCK);
                    if (Build.VERSION.SDK_INT >= 26) {
                        SettingsFragment.this.requireContext().startForegroundService(intent);
                    } else {
                        SettingsFragment.this.requireContext().startService(intent);
                    }
                    Toast.makeText(SettingsFragment.this.requireContext(), "Wake Lock acquired (Termux GUI will stay awake)", Toast.LENGTH_SHORT).show();
                }
            });
        }
        View viewFindViewById8 = viewInflate.findViewById(R.id.card_fix_mirrors);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Intent intent = new Intent(SettingsFragment.this.requireContext(), (Class<?>) TermuxActivity.class);
                    intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, "sed -i 's|deb .*|deb https://packages.termux.dev/apt/termux-main stable main|g' $PREFIX/etc/apt/sources.list 2>/dev/null; apt update && echo '[✓] Mirror verified & package list updated.'");
                    SettingsFragment.this.startActivity(intent);
                }
            });
        }
        View viewFindViewById9 = viewInflate.findViewById(R.id.card_create_backup);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SettingsFragment.this.handleCreateBackup();
                }
            });
        }
        View viewFindViewById10 = viewInflate.findViewById(R.id.card_restore_backup);
        if (viewFindViewById10 != null) {
            viewFindViewById10.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SettingsFragment.this.handleRestoreBackup();
                }
            });
        }
        View viewFindViewById11 = viewInflate.findViewById(R.id.card_full_system_backup);
        if (viewFindViewById11 != null) {
            viewFindViewById11.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Intent intent = new Intent(SettingsFragment.this.requireContext(), (Class<?>) TermuxActivity.class);
                    intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, "mkdir -p /sdcard/TermuxGUI_Backup && echo 'Creating full rootfs backup...' && tar -czvf /sdcard/TermuxGUI_Backup/rootfs_backup_$(date +%Y%m%d_%H%M%S).tar.gz -C /data/data/com.termux/files ./home ./usr && echo -e '\\n[✓] Full rootfs backup completed successfully in /sdcard/TermuxGUI_Backup/'");
                    SettingsFragment.this.startActivity(intent);
                }
            });
        }
        View viewFindViewById12 = viewInflate.findViewById(R.id.card_donate_saweria);
        if (viewFindViewById12 != null) {
            viewFindViewById12.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Context context = SettingsFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                    QrisDonationHelper.openSaweria(context);
                }
            });
        }
        View viewFindViewById13 = viewInflate.findViewById(R.id.card_donate_qris);
        if (viewFindViewById13 != null) {
            viewFindViewById13.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    FragmentActivity fragmentActivityRequireActivity = SettingsFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    QrisDonationHelper.show(fragmentActivityRequireActivity);
                }
            });
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_app_version);
        if (textView != null) {
            textView.setText("v1.2.1 • 16KB ELF Aligned (Android 15+ Ready)");
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_app_details);
        if (textView2 != null) {
            String property = System.getProperty("os.arch");
            if (property == null) {
                property = "aarch64";
            }
            textView2.setText("Package: " + requireContext().getPackageName() + "\nAndroid OS: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\nArchitecture: " + property + " (16KB Page Aligned)\nFiles Dir: " + requireContext().getFilesDir().getAbsolutePath());
        }
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(final SettingsFragment settingsFragment, final View view, View view2) {
        FragmentActivity fragmentActivityRequireActivity = settingsFragment.requireActivity();
        AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        AppThemeDialogHelper.INSTANCE.showThemeSelectionDialog(appCompatActivity, new Function1<AppUiTheme, Unit>() {
            @Override
            public final Unit invoke(AppUiTheme theme) {
                return SettingsFragment.onCreateView$lambda$1$lambda$0(settingsFragment, view, theme);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1$lambda$0(SettingsFragment settingsFragment, View view, AppUiTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNull(view);
        settingsFragment.updateThemeLabel(view, theme);
        AppThemeManager.INSTANCE.applyToFragment(settingsFragment, view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(SettingsFragment settingsFragment, View view) {
        settingsFragment.startActivity(new Intent(settingsFragment.requireContext(), (Class<?>) SettingsActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(SettingsFragment settingsFragment, View view) {
        settingsFragment.startActivity(new Intent(settingsFragment.requireContext(), (Class<?>) TerminalStylingActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(final SettingsFragment settingsFragment, final View view, View view2) {
        TerminalDistroWatermarkDialog terminalDistroWatermarkDialog = TerminalDistroWatermarkDialog.INSTANCE;
        Context contextRequireContext = settingsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        terminalDistroWatermarkDialog.show(contextRequireContext, new Function0<Unit>() {
            @Override
            public final Unit invoke() {
                return SettingsFragment.onCreateView$lambda$5$lambda$4(settingsFragment, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$4(SettingsFragment settingsFragment, View view) {
        Intrinsics.checkNotNull(view);
        settingsFragment.updateWatermarkLabel(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$6(SwitchMaterial switchMaterial, SettingsFragment settingsFragment, View view, View view2) {
        boolean zIsChecked = switchMaterial != null ? switchMaterial.isChecked() : false;
        boolean z = !zIsChecked;
        Context contextRequireContext = settingsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        SplashPreferences.setLoadingScreenEnabled(contextRequireContext, z);
        if (switchMaterial != null) {
            switchMaterial.setChecked(z);
        }
        Intrinsics.checkNotNull(view);
        settingsFragment.updateLoadingScreenLabel(view);
        Toast.makeText(settingsFragment.requireContext(), !zIsChecked ? "Loading screen diaktifkan" : "Loading screen dinonaktifkan", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$8(SettingsFragment settingsFragment, View view) {
        Intent intent = new Intent(settingsFragment.requireContext(), (Class<?>) TermuxActivity.class);
        intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, "termux-setup-storage");
        settingsFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$10(SettingsFragment settingsFragment, View view) {
        Intent intent = new Intent(settingsFragment.requireContext(), (Class<?>) TermuxService.class);
        intent.setAction(TermuxConstants.TERMUX_APP.TERMUX_SERVICE.ACTION_WAKE_LOCK);
        if (Build.VERSION.SDK_INT >= 26) {
            settingsFragment.requireContext().startForegroundService(intent);
        } else {
            settingsFragment.requireContext().startService(intent);
        }
        Toast.makeText(settingsFragment.requireContext(), "Wake Lock acquired (Termux GUI will stay awake)", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$12(SettingsFragment settingsFragment, View view) {
        Intent intent = new Intent(settingsFragment.requireContext(), (Class<?>) TermuxActivity.class);
        intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, "sed -i 's|deb .*|deb https://packages.termux.dev/apt/termux-main stable main|g' $PREFIX/etc/apt/sources.list 2>/dev/null; apt update && echo '[✓] Mirror verified & package list updated.'");
        settingsFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$16(SettingsFragment settingsFragment, View view) {
        Intent intent = new Intent(settingsFragment.requireContext(), (Class<?>) TermuxActivity.class);
        intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, "mkdir -p /sdcard/TermuxGUI_Backup && echo 'Creating full rootfs backup...' && tar -czvf /sdcard/TermuxGUI_Backup/rootfs_backup_$(date +%Y%m%d_%H%M%S).tar.gz -C /data/data/com.termux/files ./home ./usr && echo -e '\\n[✓] Full rootfs backup completed successfully in /sdcard/TermuxGUI_Backup/'");
        settingsFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$17(SettingsFragment settingsFragment, View view) {
        Context contextRequireContext = settingsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        QrisDonationHelper.openSaweria(contextRequireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$18(SettingsFragment settingsFragment, View view) {
        FragmentActivity fragmentActivityRequireActivity = settingsFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        QrisDonationHelper.show(fragmentActivityRequireActivity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AppThemeManager appThemeManager = AppThemeManager.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        updateThemeLabel(view, appThemeManager.getActiveTheme(contextRequireContext));
        updateWatermarkLabel(view);
        updateLoadingScreenLabel(view);
        AppThemeManager.INSTANCE.applyToFragment(this, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            AppThemeManager appThemeManager = AppThemeManager.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            updateThemeLabel(view, appThemeManager.getActiveTheme(contextRequireContext));
            updateWatermarkLabel(view);
            updateLoadingScreenLabel(view);
            AppThemeManager.INSTANCE.applyToFragment(this, view);
        }
    }

    private final void updateLoadingScreenLabel(View view) {
        TextView textView;
        SwitchMaterial switchMaterial = (SwitchMaterial) view.findViewById(R.id.switch_loading_screen);
        if (switchMaterial == null || (textView = (TextView) view.findViewById(R.id.tv_loading_screen_status)) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsLoadingScreenEnabled = SplashPreferences.isLoadingScreenEnabled(contextRequireContext);
        switchMaterial.setChecked(zIsLoadingScreenEnabled);
        textView.setText(zIsLoadingScreenEnabled ? "Aktif" : "Nonaktif");
    }

    private final void updateThemeLabel(View view, AppUiTheme theme) {
        TextView textView = (TextView) view.findViewById(R.id.tv_current_app_theme);
        if (textView != null) {
            textView.setText("Aktif: " + theme.getName() + " (" + theme.getTag() + ')');
        }
        if (textView != null) {
            textView.setTextColor(theme.getPrimaryAccent());
        }
    }

    private final void updateWatermarkLabel(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_terminal_watermark_status);
        if (textView == null) {
            return;
        }
        TerminalWatermarkManager terminalWatermarkManager = TerminalWatermarkManager.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsWatermarkEnabled = terminalWatermarkManager.isWatermarkEnabled(contextRequireContext);
        TerminalWatermarkManager terminalWatermarkManager2 = TerminalWatermarkManager.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String overrideDistro = terminalWatermarkManager2.getOverrideDistro(contextRequireContext2);
        if (!zIsWatermarkEnabled) {
            textView.setText("Nonaktif");
            return;
        }
        String str = overrideDistro;
        if (str.length() > 0 && !Intrinsics.areEqual(overrideDistro, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
            StringBuilder sb = new StringBuilder("Aktif (Terkunci: ");
            if (str.length() > 0) {
                StringBuilder sb2 = new StringBuilder();
                String strValueOf = String.valueOf(overrideDistro.charAt(0));
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                sb2.append((Object) upperCase);
                String strSubstring = overrideDistro.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                overrideDistro = sb2.toString();
            }
            sb.append(overrideDistro);
            sb.append(')');
            textView.setText(sb.toString());
            return;
        }
        textView.setText("Aktif (Otomatis: Ubuntu/Debian/Arch & Adaptif Tema)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCreateBackup() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    BackupManager backupManager = BackupManager.INSTANCE;
                    Context context = SettingsFragment.this.getContext();
                    if (context == null) return;
                    final BackupManager.BackupResult result = backupManager.createBackup(context);
                    FragmentActivity activity = SettingsFragment.this.getActivity();
                    if (activity != null) {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (!result.getSuccess() || result.getFile() == null) {
                                    new AlertDialog.Builder(SettingsFragment.this.requireContext()).setTitle("Backup Failed").setMessage(result.getMessage()).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                                } else {
                                    long length = result.getFile().length() / 1024;
                                    new AlertDialog.Builder(SettingsFragment.this.requireContext()).setTitle("✓ Backup Created").setMessage("Backup successfully created!\n\n📁 File: " + result.getFile().getName() + "\n📦 Location: /sdcard/TermuxGUI_Backup/\n📊 Size: " + length + " KB\n🛠 Saved Tools: " + result.getToolsCount() + "\n🎨 Configs: Colors, Fonts & Shell scripts included.").setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRestoreBackup() {
        final List<File> listListAvailableBackups = BackupManager.INSTANCE.listAvailableBackups();
        if (listListAvailableBackups.isEmpty()) {
            new AlertDialog.Builder(requireContext()).setTitle("No Backups Found").setMessage("No .zip backup files found in /sdcard/TermuxGUI_Backup/.\n\nYou can create a backup first using 'Create Backup (.zip)'.").setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (File file : listListAvailableBackups) {
            arrayList.add(file.getName() + "\n(" + new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date(file.lastModified())) + " • " + (file.length() / 1024) + " KB)");
        }
        String[] strArr = arrayList.toArray(new String[0]);
        final int[] selectedIndex = new int[]{0};
        new AlertDialog.Builder(requireContext()).setTitle("Select Backup to Restore").setSingleChoiceItems(strArr, 0, new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                selectedIndex[0] = i;
            }
        }).setPositiveButton("Restore", new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsFragment.this.confirmAndRestore(listListAvailableBackups.get(selectedIndex[0]));
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    private final void confirmAndRestore(final File backupFile) {
        new AlertDialog.Builder(requireContext()).setTitle("Confirm Restore").setMessage("Restore data from " + backupFile.getName() + "?\n\nThis will restore saved tools and terminal configuration files (.termux/colors.properties, fonts, and scripts).").setPositiveButton("Restore Now", new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            BackupManager backupManager = BackupManager.INSTANCE;
                            Context context = SettingsFragment.this.getContext();
                            if (context == null) return;
                            final BackupManager.RestoreResult restoreResult = backupManager.restoreBackup(context, backupFile);
                            FragmentActivity activity = SettingsFragment.this.getActivity();
                            if (activity != null) {
                                activity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        if (restoreResult.getSuccess()) {
                                            new AlertDialog.Builder(SettingsFragment.this.requireContext()).setTitle("✓ Restore Successful").setMessage("Data restored successfully!\n\n🛠 Restored Tools: " + restoreResult.getToolsCount() + "\n\nRestart app to see updated settings.").setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                                        } else {
                                            new AlertDialog.Builder(SettingsFragment.this.requireContext()).setTitle("Restore Failed").setMessage(restoreResult.getMessage()).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                                        }
                                    }
                                });
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }
}
