package com.termux.app.ui.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.R;
import com.termux.app.ui.WorkspaceActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: SplashActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/termux/app/ui/splash/SplashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "handler", "Landroid/os/Handler;", "hasProceeded", "", "proceedRunnable", "Ljava/lang/Runnable;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "proceedToWorkspaceImmediately", "proceedToWorkspace", "onDestroy", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SplashActivity extends AppCompatActivity {
    private boolean hasProceeded;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable proceedRunnable = new Runnable() {
        @Override
        public final void run() {
            SplashActivity.this.proceedToWorkspace();
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SplashPreferences.isLoadingScreenEnabled(this)) {
            proceedToWorkspaceImmediately();
            return;
        }
        setContentView(R.layout.activity_splash);
        View viewFindViewById = findViewById(R.id.layout_splash_root);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SplashActivity.this.proceedToWorkspace();
                }
            });
        }
        this.handler.postDelayed(this.proceedRunnable, 1500L);
    }

    private final void proceedToWorkspaceImmediately() {
        if (this.hasProceeded) {
            return;
        }
        this.hasProceeded = true;
        Intent intent = new Intent(this, (Class<?>) WorkspaceActivity.class);
        intent.setFlags(335544320);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        startActivity(intent);
        finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void proceedToWorkspace() {
        if (this.hasProceeded || isFinishing() || isDestroyed()) {
            return;
        }
        this.hasProceeded = true;
        this.handler.removeCallbacks(this.proceedRunnable);
        Intent intent = new Intent(this, (Class<?>) WorkspaceActivity.class);
        intent.setFlags(335544320);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        startActivity(intent);
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacks(this.proceedRunnable);
    }
}
