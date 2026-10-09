package com.termux.app.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.termux.R;
import com.termux.app.TermuxActivity;
import com.termux.app.TermuxInstaller;
import com.termux.app.TermuxService;
import com.termux.app.ui.environments.EnvironmentsFragment;
import com.termux.app.ui.home.HomeFragment;
import com.termux.app.ui.savedtools.SavedToolsFragment;
import com.termux.app.ui.sessions.SessionsDialogHelper;
import com.termux.app.ui.settings.SettingsFragment;
import com.termux.app.ui.theme.AppThemeManager;

public final class WorkspaceActivity extends AppCompatActivity implements ServiceConnection {
    private BottomNavigationView bottomNav;
    private TermuxService termuxService;
    private boolean isServiceBound;
    private boolean pendingOpenTerminalDialog;

    @Override
    public void onServiceConnected(ComponentName name, IBinder service) {
        if (service instanceof TermuxService.LocalBinder) {
            this.termuxService = ((TermuxService.LocalBinder) service).service;
            if (this.pendingOpenTerminalDialog) {
                this.pendingOpenTerminalDialog = false;
                SessionsDialogHelper.INSTANCE.showSessionsManagerDialog(this, this.termuxService);
            }
        }
    }

    @Override
    public void onServiceDisconnected(ComponentName name) {
        this.termuxService = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workspace);
        AppThemeManager.INSTANCE.applyToActivity(this);

        new Thread(new Runnable() {
            @Override
            public void run() {
                TermuxInstaller.extractDistroSupportBundle(WorkspaceActivity.this.getApplicationContext());
            }
        }).start();

        Intent serviceIntent = new Intent(this, TermuxService.class);
        startService(serviceIntent);
        this.isServiceBound = bindService(serviceIntent, this, Context.BIND_AUTO_CREATE);

        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigation);
        this.bottomNav = bottomNavigationView;
        if (bottomNavigationView != null) {
            bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
                @Override
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    boolean handled = WorkspaceActivity.onNavigationItemSelected(WorkspaceActivity.this, menuItem);
                    bottomNavigationView.postInvalidate();
                    return handled;
                }
            });
        }
        View viewFindViewById = findViewById(R.id.btn_center_terminal);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    WorkspaceActivity.this.launchTerminal();
                }
            });
        }
        if (savedInstanceState == null && this.bottomNav != null) {
            this.bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }

    private static boolean onNavigationItemSelected(WorkspaceActivity workspaceActivity, MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.nav_home) {
            return workspaceActivity.loadFragment(new HomeFragment());
        }
        if (itemId == R.id.nav_environments) {
            return workspaceActivity.loadFragment(new EnvironmentsFragment());
        }
        if (itemId == R.id.nav_terminal) {
            workspaceActivity.launchTerminal();
            return false;
        }
        if (itemId == R.id.nav_save_tools) {
            return workspaceActivity.loadFragment(new SavedToolsFragment());
        }
        if (itemId == R.id.nav_settings) {
            return workspaceActivity.loadFragment(new SettingsFragment());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchTerminal() {
        if (this.termuxService != null) {
            SessionsDialogHelper.INSTANCE.showSessionsManagerDialog(this, this.termuxService);
        } else {
            this.pendingOpenTerminalDialog = true;
            Intent serviceIntent = new Intent(this, TermuxService.class);
            startService(serviceIntent);
            this.isServiceBound = bindService(serviceIntent, this, Context.BIND_AUTO_CREATE);
        }
    }

    private final boolean loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment, fragment).commit();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        AppThemeManager.INSTANCE.applyToActivity(this);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (this.isServiceBound) {
            try {
                unbindService(this);
            } catch (Exception ignored) {
            }
            this.isServiceBound = false;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.bottomNav != null && this.bottomNav.getSelectedItemId() != R.id.nav_home) {
            this.bottomNav.setSelectedItemId(R.id.nav_home);
            return;
        }
        super.onBackPressed();
    }
}
