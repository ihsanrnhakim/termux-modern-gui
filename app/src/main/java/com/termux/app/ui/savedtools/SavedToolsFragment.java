package com.termux.app.ui.savedtools;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.data.AppDatabase;
import com.termux.app.data.models.QuickCommand;
import com.termux.app.domain.EnvironmentManager;
import com.termux.app.ui.commands.SaveCommandDialogHelper;
import com.termux.app.ui.commands.SavedToolsAdapter;
import com.termux.app.ui.theme.AppThemeManager;
import com.termux.shared.termux.TermuxConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SavedToolsFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u001c\u0010&\u001a\u00020\u001d2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001d0!H\u0002J\b\u0010(\u001a\u00020\u001dH\u0002J\b\u0010)\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020\u001dH\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u0012H\u0002J\u0018\u0010-\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001d\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u00140\u00140$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/termux/app/ui/savedtools/SavedToolsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "rvSavedToolsList", "Landroidx/recyclerview/widget/RecyclerView;", "layoutEmptyTools", "Landroid/view/View;", "tvSubtitle", "Landroid/widget/TextView;", "etSearchTools", "Landroid/widget/EditText;", "btnClearSearch", "Landroid/widget/ImageView;", "adapter", "Lcom/termux/app/ui/commands/SavedToolsAdapter;", "allTools", "", "Lcom/termux/app/data/models/QuickCommand;", "currentSearchQuery", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "pendingIconCallback", "Lkotlin/Function1;", "Landroid/net/Uri;", "pickImageLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "launchGalleryPicker", "callback", "openAddToolDialog", "loadTools", "filterAndApplyTools", "runTool", "tool", "handleToolAction", "action", "Lcom/termux/app/ui/commands/SavedToolsAdapter$MenuAction;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SavedToolsFragment extends Fragment {
    private SavedToolsAdapter adapter;
    private ImageView btnClearSearch;
    private EditText etSearchTools;
    private View layoutEmptyTools;
    private Function1<? super Uri, Unit> pendingIconCallback;
    private final ActivityResultLauncher<String> pickImageLauncher;
    private RecyclerView rvSavedToolsList;
    private TextView tvSubtitle;
    private List<QuickCommand> allTools = CollectionsKt.emptyList();
    private String currentSearchQuery = "";

    /* JADX INFO: compiled from: SavedToolsFragment.kt */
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

    public SavedToolsFragment() {
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.GetContent(), new ActivityResultCallback<Uri>() {
            @Override
            public final void onActivityResult(Uri obj) {
                SavedToolsFragment.pickImageLauncher$lambda$4(SavedToolsFragment.this, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.pickImageLauncher = activityResultLauncherRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_saved_tools, container, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_saved_tools_list);
        this.rvSavedToolsList = recyclerView;
        EditText editText = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSavedToolsList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.layoutEmptyTools = viewInflate.findViewById(R.id.layout_empty_tools);
        this.tvSubtitle = (TextView) viewInflate.findViewById(R.id.tv_saved_tools_subtitle);
        this.etSearchTools = (EditText) viewInflate.findViewById(R.id.et_search_tools);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.btn_clear_search);
        this.btnClearSearch = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClearSearch");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EditText editText = SavedToolsFragment.this.etSearchTools;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSearchTools");
                    editText = null;
                }
                editText.setText("");
            }
        });
        EditText editText2 = this.etSearchTools;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchTools");
        } else {
            editText = editText2;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.termux.app.ui.savedtools.SavedToolsFragment.onCreateView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String string;
                String string2;
                SavedToolsFragment savedToolsFragment = SavedToolsFragment.this;
                if (s == null || (string2 = s.toString()) == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                savedToolsFragment.currentSearchQuery = string;
                ImageView imageView2 = SavedToolsFragment.this.btnClearSearch;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClearSearch");
                    imageView2 = null;
                }
                imageView2.setVisibility(SavedToolsFragment.this.currentSearchQuery.length() > 0 ? 0 : 8);
                SavedToolsFragment.this.filterAndApplyTools();
            }
        });
        View viewFindViewById = viewInflate.findViewById(R.id.btn_add_tool);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SavedToolsFragment.this.openAddToolDialog();
                }
            });
        }
        View viewFindViewById2 = viewInflate.findViewById(R.id.btn_create_first_tool);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SavedToolsFragment.this.openAddToolDialog();
                }
            });
        }
        loadTools();
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(SavedToolsFragment savedToolsFragment, View view) {
        EditText editText = savedToolsFragment.etSearchTools;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearchTools");
            editText = null;
        }
        editText.setText("");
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
        loadTools();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickImageLauncher$lambda$4(SavedToolsFragment savedToolsFragment, Uri uri) {
        Function1<? super Uri, Unit> function1;
        if (uri == null || (function1 = savedToolsFragment.pendingIconCallback) == null) {
            return;
        }
        function1.invoke(uri);
    }

    private final void launchGalleryPicker(Function1<? super Uri, Unit> callback) {
        this.pendingIconCallback = callback;
        try {
            this.pickImageLauncher.launch("image/*");
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Could not open gallery: " + e.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void openAddToolDialog() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SaveCommandDialogHelper.showSaveCommandDialog$default(fragmentActivityRequireActivity, null, null, null, new Function1<Function1<? super Uri, Unit>, Unit>() {
            @Override
            public final Unit invoke(Function1<? super Uri, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                SavedToolsFragment.this.launchGalleryPicker(callback);
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() {
            @Override
            public final Unit invoke() {
                SavedToolsFragment.this.loadTools();
                return Unit.INSTANCE;
            }
        }, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openAddToolDialog$lambda$5(SavedToolsFragment savedToolsFragment, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        savedToolsFragment.launchGalleryPicker(callback);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openAddToolDialog$lambda$6(SavedToolsFragment savedToolsFragment) {
        savedToolsFragment.loadTools();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadTools() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    AppDatabase.Companion companion = AppDatabase.INSTANCE;
                    Context context = SavedToolsFragment.this.getContext();
                    if (context == null) return;
                    final List<QuickCommand> allQuickCommandsSync = companion.getDatabase(context).quickCommandDao().getAllQuickCommandsSync();
                    FragmentActivity activity = SavedToolsFragment.this.getActivity();
                    if (activity != null) {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                SavedToolsFragment.this.allTools = allQuickCommandsSync;
                                SavedToolsFragment.this.filterAndApplyTools();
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
    public final void filterAndApplyTools() {
        ArrayList<QuickCommand> arrayList;
        String lowerCase = this.currentSearchQuery.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        RecyclerView recyclerView = null;
        if (str.length() == 0) {
            arrayList = new ArrayList<>(this.allTools);
        } else {
            List<QuickCommand> list = this.allTools;
            ArrayList<QuickCommand> arrayList2 = new ArrayList<>();
            for (QuickCommand quickCommand : list) {
                String lowerCase2 = quickCommand.getName().toLowerCase(Locale.ROOT);
                String lowerCase3 = quickCommand.getCommand().toLowerCase(Locale.ROOT);
                String environmentId = quickCommand.getEnvironmentId();
                String lowerCase4 = environmentId != null ? environmentId.toLowerCase(Locale.ROOT) : "";
                if (lowerCase2.contains(str) || lowerCase3.contains(str) || lowerCase4.contains(str)) {
                    arrayList2.add(quickCommand);
                }
            }
            arrayList = arrayList2;
        }
        if (this.allTools.isEmpty()) {
            View view = this.layoutEmptyTools;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutEmptyTools");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView2 = this.rvSavedToolsList;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSavedToolsList");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            TextView textView = this.tvSubtitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSubtitle");
                textView = null;
            }
            textView.setText("0 tools saved");
        } else {
            View view2 = this.layoutEmptyTools;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutEmptyTools");
                view2 = null;
            }
            view2.setVisibility(8);
            RecyclerView recyclerView3 = this.rvSavedToolsList;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSavedToolsList");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(0);
            TextView textView2 = this.tvSubtitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSubtitle");
                textView2 = null;
            }
            textView2.setText("Quick launches & installed tools");
        }
        SavedToolsAdapter savedToolsAdapter = this.adapter;
        if (savedToolsAdapter != null) {
            if (savedToolsAdapter != null) {
                savedToolsAdapter.updateList(arrayList);
            }
        } else {
            this.adapter = new SavedToolsAdapter(arrayList, new Function1<QuickCommand, Unit>() {
                @Override
                public final Unit invoke(QuickCommand tool) {
                    Intrinsics.checkNotNullParameter(tool, "tool");
                    SavedToolsFragment.this.runTool(tool);
                    return Unit.INSTANCE;
                }
            }, new Function2<QuickCommand, SavedToolsAdapter.MenuAction, Unit>() {
                @Override
                public final Unit invoke(QuickCommand tool, SavedToolsAdapter.MenuAction action) {
                    Intrinsics.checkNotNullParameter(tool, "tool");
                    Intrinsics.checkNotNullParameter(action, "action");
                    SavedToolsFragment.this.handleToolAction(tool, action);
                    return Unit.INSTANCE;
                }
            });
            RecyclerView recyclerView4 = this.rvSavedToolsList;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSavedToolsList");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setAdapter(this.adapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit filterAndApplyTools$lambda$8(SavedToolsFragment savedToolsFragment, QuickCommand tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        savedToolsFragment.runTool(tool);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit filterAndApplyTools$lambda$9(SavedToolsFragment savedToolsFragment, QuickCommand tool, SavedToolsAdapter.MenuAction action) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(action, "action");
        savedToolsFragment.handleToolAction(tool, action);
        return Unit.INSTANCE;
    }

    private final void runTool(QuickCommand tool) {
        String toolExecutionScript = EnvironmentManager.INSTANCE.getToolExecutionScript(tool.getEnvironmentId(), tool.getCommand(), tool.getWorkingDirectory());
        Intent intent = new Intent(requireContext(), (Class<?>) TermuxActivity.class);
        intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, toolExecutionScript);
        String environmentId = tool.getEnvironmentId();
        if (environmentId != null && !StringsKt.isBlank(environmentId) && !Intrinsics.areEqual(tool.getEnvironmentId(), TermuxConstants.TERMUX_GITHUB_ORGANIZATION_NAME)) {
            intent.putExtra(TermuxActivity.EXTRA_ENVIRONMENT_ID, tool.getEnvironmentId());
        }
        startActivity(intent);
    }

    private final void handleToolAction(QuickCommand tool, SavedToolsAdapter.MenuAction action) {
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            runTool(tool);
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (i == 2) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            SaveCommandDialogHelper.showSaveCommandDialog$default(fragmentActivityRequireActivity, null, null, tool, new Function1<Function1<? super Uri, Unit>, Unit>() {
                @Override
                public final Unit invoke(Function1<? super Uri, Unit> callback) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    SavedToolsFragment.this.launchGalleryPicker(callback);
                    return Unit.INSTANCE;
                }
            }, new Function0<Unit>() {
                @Override
                public final Unit invoke() {
                    SavedToolsFragment.this.loadTools();
                    return Unit.INSTANCE;
                }
            }, 6, null);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        if (i == 3) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        AppDatabase.Companion companion = AppDatabase.INSTANCE;
                        Context context = SavedToolsFragment.this.getContext();
                        if (context == null) return;
                        AppDatabase database = companion.getDatabase(context);
                        final QuickCommand updated = new QuickCommand(tool.getId(), tool.getName(), tool.getCommand(), tool.getWorkingDirectory(), tool.getEnvironmentId(), tool.getIconUri(), !tool.isFavorite(), tool.getCreatedAt());
                        database.quickCommandDao().updateQuickCommand(updated);
                        FragmentActivity activity = SavedToolsFragment.this.getActivity();
                        if (activity != null) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(SavedToolsFragment.this.requireContext(), updated.isFavorite() ? "Pinned to Home" : "Unpinned", Toast.LENGTH_SHORT).show();
                                    SavedToolsFragment.this.loadTools();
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
                        Context context = SavedToolsFragment.this.getContext();
                        if (context == null) return;
                        AppDatabase database = companion.getDatabase(context);
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        QuickCommand duplicated = new QuickCommand(string, tool.getName() + " (Copy)", tool.getCommand(), tool.getWorkingDirectory(), tool.getEnvironmentId(), tool.getIconUri(), false, System.currentTimeMillis());
                        database.quickCommandDao().insertQuickCommand(duplicated);
                        FragmentActivity activity = SavedToolsFragment.this.getActivity();
                        if (activity != null) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(SavedToolsFragment.this.requireContext(), "Tool duplicated", Toast.LENGTH_SHORT).show();
                                    SavedToolsFragment.this.loadTools();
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
                        Context context = SavedToolsFragment.this.getContext();
                        if (context == null) return;
                        companion.getDatabase(context).quickCommandDao().deleteQuickCommand(tool);
                        FragmentActivity activity = SavedToolsFragment.this.getActivity();
                        if (activity != null) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(SavedToolsFragment.this.requireContext(), "Tool deleted", Toast.LENGTH_SHORT).show();
                                    SavedToolsFragment.this.loadTools();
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
}
