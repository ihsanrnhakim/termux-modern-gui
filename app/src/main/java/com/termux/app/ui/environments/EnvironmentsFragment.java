package com.termux.app.ui.environments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxInstaller;
import com.termux.app.domain.DistroInfo;
import com.termux.app.domain.EnvironmentManager;
import com.termux.app.ui.theme.AppThemeManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentsFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/termux/app/ui/environments/EnvironmentsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "rvDistros", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "loadDistros", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnvironmentsFragment extends Fragment {
    private RecyclerView rvDistros;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_environments, container, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_distros);
        this.rvDistros = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDistros");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        View viewFindViewById = viewInflate.findViewById(R.id.btn_refresh_distros);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    EnvironmentsFragment.this.loadDistros();
                    Toast.makeText(EnvironmentsFragment.this.requireContext(), "Distro list refreshed", Toast.LENGTH_SHORT).show();
                }
            });
        }
        loadDistros();
        return viewInflate;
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
        loadDistros();
    }

    private final void loadDistros() {
        List<DistroInfo> allDistroStatuses = EnvironmentManager.INSTANCE.getAllDistroStatuses();
        RecyclerView recyclerView = this.rvDistros;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDistros");
            recyclerView = null;
        }
        recyclerView.setAdapter(new DistroAdapter(allDistroStatuses, new Function1<DistroInfo, Unit>() {
            @Override
            public final Unit invoke(DistroInfo distro) {
                String installScript;
                Intrinsics.checkNotNullParameter(distro, "distro");
                if (distro.isInstalled()) {
                    installScript = EnvironmentManager.INSTANCE.getLoginScript(distro.getId());
                } else {
                    TermuxInstaller.extractDistroSupportBundle(EnvironmentsFragment.this.requireContext());
                    installScript = EnvironmentManager.INSTANCE.getInstallScript(distro.getId());
                }
                Intent intent = new Intent(EnvironmentsFragment.this.requireContext(), (Class<?>) TermuxActivity.class);
                intent.putExtra(TermuxActivity.EXTRA_CUSTOM_COMMAND, installScript);
                intent.putExtra(TermuxActivity.EXTRA_ENVIRONMENT_ID, distro.getId());
                EnvironmentsFragment.this.startActivity(intent);
                return Unit.INSTANCE;
            }
        }, new Function1<DistroInfo, Unit>() {
            @Override
            public final Unit invoke(DistroInfo distro) {
                Intrinsics.checkNotNullParameter(distro, "distro");
                EnvironmentDialogHelper environmentDialogHelper = EnvironmentDialogHelper.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = EnvironmentsFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                LifecycleOwner viewLifecycleOwner = EnvironmentsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                environmentDialogHelper.showDeleteEnvironmentDialog(fragmentActivityRequireActivity, distro, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), new Function0<Unit>() {
                    @Override
                    public final Unit invoke() {
                        EnvironmentsFragment.this.loadDistros();
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }));
    }
}
