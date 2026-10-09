package com.termux.app.ui.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.data.AppDatabase;
import com.termux.app.data.models.QuickCommand;
import com.termux.app.domain.DistroInfo;
import com.termux.app.domain.EnvironmentManager;
import com.termux.app.ui.commands.SaveCommandDialogHelper;
import com.termux.app.ui.commands.SavedToolsAdapter;
import com.termux.app.ui.environments.EnvironmentDialogHelper;
import com.termux.app.ui.home.HomeFragment;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.shared.termux.TermuxConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HomeFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001c\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/termux/app/ui/home/HomeFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "tvEnvCount", "Landroid/widget/TextView;", "layoutEmptyEnv", "Landroid/view/View;", "rvInstalledEnvs", "Landroidx/recyclerview/widget/RecyclerView;", "rvSavedTools", "layoutSavedToolsHeader", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "loadDashboard", "handleToolAction", "tool", "Lcom/termux/app/data/models/QuickCommand;", "action", "Lcom/termux/app/ui/commands/SavedToolsAdapter$MenuAction;", "runCommandInTerminal", "command", "", "environmentId", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeFragment extends Fragment {
    private View layoutEmptyEnv;
    private View layoutSavedToolsHeader;
    private RecyclerView rvInstalledEnvs;
    private RecyclerView rvSavedTools;
    private TextView tvEnvCount;

    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SavedToolsAdapter.MenuAction.values().length];
            try {
                iArr[SavedToolsAdapter.MenuAction.RUN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SavedToolsAdapter.MenuAction.EDIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SavedToolsAdapter.MenuAction.TOGGLE_PIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SavedToolsAdapter.MenuAction.DUPLICATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SavedToolsAdapter.MenuAction.DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_home, container, false);
        this.tvEnvCount = (TextView) viewInflate.findViewById(R.id.tv_env_count);
        this.layoutEmptyEnv = viewInflate.findViewById(R.id.layout_empty_env);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_installed_envs);
        this.rvInstalledEnvs = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInstalledEnvs");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(R.id.rv_saved_tools);
        this.rvSavedTools = recyclerView3;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSavedTools");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.layoutSavedToolsHeader = viewInflate.findViewById(R.id.layout_saved_tools_header);
        View viewFindViewById = viewInflate.findViewById(R.id.btn_go_to_distros);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    BottomNavigationView bottomNavigationView = (BottomNavigationView) HomeFragment.this.requireActivity().findViewById(R.id.bottom_navigation);
                    if (bottomNavigationView != null) {
                        bottomNavigationView.setSelectedItemId(R.id.nav_environments);
                    }
                }
            });
        }
        View viewFindViewById2 = viewInflate.findViewById(R.id.btn_scan_refresh);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    HomeFragment.this.loadDashboard();
                }
            });
        }
        View viewFindViewById3 = viewInflate.findViewById(R.id.btn_view_all_tools);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    BottomNavigationView bottomNavigationView = (BottomNavigationView) HomeFragment.this.requireActivity().findViewById(R.id.bottom_navigation);
                    if (bottomNavigationView != null) {
                        bottomNavigationView.setSelectedItemId(R.id.nav_save_tools);
                    }
                }
            });
        }
        View viewFindViewById4 = viewInflate.findViewById(R.id.btn_run_update);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    HomeFragment.this.runCommandInTerminal("pkg update && pkg upgrade -y", null);
                }
            });
        }
        View viewFindViewById5 = viewInflate.findViewById(R.id.btn_run_storage);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    HomeFragment.this.runCommandInTerminal("termux-setup-storage", null);
                }
            });
        }
        View viewFindViewById6 = viewInflate.findViewById(R.id.btn_run_sysinfo);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    HomeFragment.this.runCommandInTerminal("clear && echo '=== System Information ===' && uname -a && echo '' && echo '=== Storage Info ===' && df -h", null);
                }
            });
        }
        loadDashboard();
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(HomeFragment homeFragment, View view) {
        BottomNavigationView bottomNavigationView = (BottomNavigationView) homeFragment.requireActivity().findViewById(R.id.bottom_navigation);
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_environments);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(HomeFragment homeFragment, View view) {
        homeFragment.loadDashboard();
        int size = EnvironmentManager.INSTANCE.detectInstalledDistros().size();
        Toast.makeText(homeFragment.requireContext(), "Scan complete: " + size + " installed environment(s) found", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(HomeFragment homeFragment, View view) {
        BottomNavigationView bottomNavigationView = (BottomNavigationView) homeFragment.requireActivity().findViewById(R.id.bottom_navigation);
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_save_tools);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AppThemeManager.INSTANCE.applyToFragment(this, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            AppThemeManager.INSTANCE.applyToFragment(this, view);
        }
        loadDashboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDashboard() {
        List<DistroInfo> listDetectInstalledDistros = EnvironmentManager.INSTANCE.detectInstalledDistros();
        TextView textView = this.tvEnvCount;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEnvCount");
            textView = null;
        }
        textView.setText(listDetectInstalledDistros.size() + " Environments");
        if (listDetectInstalledDistros.isEmpty()) {
            View view = this.layoutEmptyEnv;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutEmptyEnv");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView = this.rvInstalledEnvs;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInstalledEnvs");
                recyclerView = null;
            }
            recyclerView.setVisibility(8);
        } else {
            View view2 = this.layoutEmptyEnv;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutEmptyEnv");
                view2 = null;
            }
            view2.setVisibility(8);
            RecyclerView recyclerView2 = this.rvInstalledEnvs;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInstalledEnvs");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(0);
            RecyclerView recyclerView3 = this.rvInstalledEnvs;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInstalledEnvs");
                recyclerView3 = null;
            }
            recyclerView3.setAdapter(new InstalledEnvAdapter(listDetectInstalledDistros, new Function1<DistroInfo, Unit>() {
                @Override
                public final Unit invoke(DistroInfo distro) {
                    Intrinsics.checkNotNullParameter(distro, "distro");
                    HomeFragment.this.runCommandInTerminal(EnvironmentManager.INSTANCE.getLoginScript(distro.getId()), distro.getId());
                    return Unit.INSTANCE;
                }
            }, new Function1<DistroInfo, Unit>() {
                @Override
                public final Unit invoke(DistroInfo distro) {
                    Intrinsics.checkNotNullParameter(distro, "distro");
                    EnvironmentDialogHelper environmentDialogHelper = EnvironmentDialogHelper.INSTANCE;
                    FragmentActivity fragmentActivityRequireActivity = HomeFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    LifecycleOwner viewLifecycleOwner = HomeFragment.this.getViewLifecycleOwner();
                    Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    environmentDialogHelper.showDeleteEnvironmentDialog(fragmentActivityRequireActivity, distro, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), new Function0<Unit>() {
                        @Override
                        public final Unit invoke() {
                            HomeFragment.this.loadDashboard();
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            }));
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    AppDatabase.Companion companion = AppDatabase.INSTANCE;
                    Context context = HomeFragment.this.getContext();
                    if (context == null) return;
                    List<QuickCommand> all = companion.getDatabase(context).quickCommandDao().getAllQuickCommandsSync();
                    final ArrayList<QuickCommand> pinned = new ArrayList<>();
                    for (QuickCommand cmd : all) {
                        if (cmd.isFavorite()) {
                            pinned.add(cmd);
                        }
                    }
                    FragmentActivity activity = HomeFragment.this.getActivity();
                    if (activity != null) {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (pinned.isEmpty()) {
                                    if (HomeFragment.this.layoutSavedToolsHeader != null) {
                                        HomeFragment.this.layoutSavedToolsHeader.setVisibility(View.GONE);
                                    }
                                    if (HomeFragment.this.rvSavedTools != null) {
                                        HomeFragment.this.rvSavedTools.setVisibility(View.GONE);
                                    }
                                } else {
                                    if (HomeFragment.this.layoutSavedToolsHeader != null) {
                                        HomeFragment.this.layoutSavedToolsHeader.setVisibility(View.VISIBLE);
                                    }
                                    if (HomeFragment.this.rvSavedTools != null) {
                                        HomeFragment.this.rvSavedTools.setVisibility(View.VISIBLE);
                                        HomeFragment.this.rvSavedTools.setAdapter(new SavedToolsAdapter(
                                            pinned,
                                            new Function1<QuickCommand, Unit>() {
                                                @Override
                                                public Unit invoke(QuickCommand cmd) {
                                                    HomeFragment.this.runCommandInTerminal(EnvironmentManager.INSTANCE.getToolExecutionScript(cmd.getEnvironmentId(), cmd.getCommand(), cmd.getWorkingDirectory()), cmd.getEnvironmentId());
                                                    return Unit.INSTANCE;
                                                }
                                            },
                                            new Function2<QuickCommand, SavedToolsAdapter.MenuAction, Unit>() {
                                                @Override
                                                public Unit invoke(QuickCommand cmd, SavedToolsAdapter.MenuAction action) {
                                                    HomeFragment.this.handleToolAction(cmd, action);
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        ));
                                    }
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
    public static final Unit loadDashboard$lambda$7(HomeFragment homeFragment, DistroInfo distro) {
        Intrinsics.checkNotNullParameter(distro, "distro");
        homeFragment.runCommandInTerminal(EnvironmentManager.INSTANCE.getLoginScript(distro.getId()), distro.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadDashboard$lambda$9(final HomeFragment homeFragment, DistroInfo distro) {
        Intrinsics.checkNotNullParameter(distro, "distro");
        EnvironmentDialogHelper environmentDialogHelper = EnvironmentDialogHelper.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = homeFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        LifecycleOwner viewLifecycleOwner = homeFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        environmentDialogHelper.showDeleteEnvironmentDialog(fragmentActivityRequireActivity, distro, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), new Function0<Unit>() {
            @Override
            public final Unit invoke() {
                homeFragment.loadDashboard();
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleToolAction(QuickCommand tool, SavedToolsAdapter.MenuAction action) {
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            runCommandInTerminal(EnvironmentManager.INSTANCE.getToolExecutionScript(tool.getEnvironmentId(), tool.getCommand(), tool.getWorkingDirectory()), tool.getEnvironmentId());
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (i == 2) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            SaveCommandDialogHelper.showSaveCommandDialog$default(fragmentActivityRequireActivity, null, null, tool, null, new Function0<Unit>() {
                @Override
                public final Unit invoke() {
                    HomeFragment.this.loadDashboard();
                    return Unit.INSTANCE;
                }
            }, 22, null);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        if (i == 3) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        AppDatabase.Companion companion = AppDatabase.INSTANCE;
                        Context context = HomeFragment.this.getContext();
                        if (context == null) return;
                        AppDatabase database = companion.getDatabase(context);
                        final QuickCommand updated = new QuickCommand(tool.getId(), tool.getName(), tool.getCommand(), tool.getWorkingDirectory(), tool.getEnvironmentId(), tool.getIconUri(), !tool.isFavorite(), tool.getCreatedAt());
                        database.quickCommandDao().updateQuickCommand(updated);
                        FragmentActivity activity = HomeFragment.this.getActivity();
                        if (activity != null) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(HomeFragment.this.requireContext(), updated.isFavorite() ? "Pinned to Home" : "Unpinned", Toast.LENGTH_SHORT).show();
                                    HomeFragment.this.loadDashboard();
                                }
                            });
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        } else if (i == 4) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        AppDatabase.Companion companion = AppDatabase.INSTANCE;
                        Context context = HomeFragment.this.getContext();
                        if (context == null) return;
                        AppDatabase database = companion.getDatabase(context);
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        QuickCommand duplicated = new QuickCommand(string, tool.getName() + " (Copy)", tool.getCommand(), tool.getWorkingDirectory(), tool.getEnvironmentId(), tool.getIconUri(), false, System.currentTimeMillis());
                        database.quickCommandDao().insertQuickCommand(duplicated);
                        FragmentActivity activity = HomeFragment.this.getActivity();
                        if (activity != null) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(HomeFragment.this.requireContext(), "Tool duplicated", Toast.LENGTH_SHORT).show();
                                    HomeFragment.this.loadDashboard();
                                }
                            });
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        AppDatabase.Companion companion = AppDatabase.INSTANCE;
                        Context context = HomeFragment.this.getContext();
                        if (context == null) return;
                        companion.getDatabase(context).quickCommandDao().deleteQuickCommand(tool);
                        FragmentActivity activity = HomeFragment.this.getActivity();
                        if (activity != null) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(HomeFragment.this.requireContext(), "Tool deleted", Toast.LENGTH_SHORT).show();
                                    HomeFragment.this.loadDashboard();
                                }
                            });
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void runCommandInTerminal$default(HomeFragment homeFragment, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        homeFragment.runCommandInTerminal(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runCommandInTerminal(String command, String environmentId) {
        Intent intent = new Intent(requireContext(), (Class<?>) TermuxActivity.class);
        intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, command);
        if (environmentId != null && !StringsKt.isBlank(environmentId) && !Intrinsics.areEqual(environmentId, TermuxConstants.TERMUX_GITHUB_ORGANIZATION_NAME)) {
            intent.putExtra(TermuxActivity.EXTRA_ENVIRONMENT_ID, environmentId);
        }
        startActivity(intent);
    }
}
