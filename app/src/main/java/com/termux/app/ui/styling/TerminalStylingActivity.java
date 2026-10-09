package com.termux.app.ui.styling;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.termux.R;
import com.termux.app.ui.styling.TerminalStylingActivity;
import com.termux.shared.termux.settings.preferences.TermuxAppSharedPreferences;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class TerminalStylingActivity extends AppCompatActivity {
    private MaterialCardView cardPreview;
    private final ActivityResultLauncher<Intent> importFontLauncher;
    private RecyclerView rvFonts;
    private RecyclerView rvThemes;
    private TextView tvFontSizeDisplay;
    private TextView tvPreviewText;
    private TerminalTheme selectedTheme = TerminalTheme.INSTANCE.getALL_THEMES().get(0);
    private TerminalFont selectedFont = TerminalFont.INSTANCE.getALL_FONTS().get(0);
    private int fontSizeSp = 14;
    private final ArrayList<TerminalFont> fontList = new ArrayList<>(TerminalFont.INSTANCE.getALL_FONTS());

    public TerminalStylingActivity() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public final void onActivityResult(ActivityResult obj) {
                TerminalStylingActivity.importFontLauncher$lambda$0(TerminalStylingActivity.this, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.importFontLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void importFontLauncher$lambda$0(TerminalStylingActivity terminalStylingActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            Uri data2 = data != null ? data.getData() : null;
            if (data2 != null) {
                terminalStylingActivity.handleImportedFont(data2);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terminal_styling);
        ((MaterialToolbar) findViewById(R.id.toolbar_styling)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TerminalStylingActivity.this.finish();
            }
        });
        this.cardPreview = (MaterialCardView) findViewById(R.id.card_terminal_preview);
        this.tvPreviewText = (TextView) findViewById(R.id.tv_terminal_preview_text);
        this.tvFontSizeDisplay = (TextView) findViewById(R.id.tv_font_size_display);
        try {
            TermuxAppSharedPreferences termuxAppSharedPreferencesBuild = TermuxAppSharedPreferences.build(this);
            int fontSize = termuxAppSharedPreferencesBuild != null ? termuxAppSharedPreferencesBuild.getFontSize() : 0;
            if (fontSize > 0) {
                this.fontSizeSp = RangesKt.coerceIn((int) (fontSize / getResources().getDisplayMetrics().density), 8, 26);
            }
        } catch (Exception unused) {
            this.fontSizeSp = 14;
        }
        try {
            com.termux.app.ui.theme.AppUiTheme activeTheme = com.termux.app.ui.theme.AppThemeManager.INSTANCE.getActiveTheme(this);
            for (TerminalTheme theme : TerminalTheme.INSTANCE.getALL_THEMES()) {
                if (theme.getId().equalsIgnoreCase(activeTheme.getId())) {
                    this.selectedTheme = theme;
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv_themes);
        this.rvThemes = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThemes");
            recyclerView = null;
        }
        TerminalStylingActivity terminalStylingActivity = this;
        recyclerView.setLayoutManager(new LinearLayoutManager(terminalStylingActivity));
        RecyclerView recyclerView3 = this.rvThemes;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThemes");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(new ThemesAdapter());
        RecyclerView recyclerView4 = (RecyclerView) findViewById(R.id.rv_fonts);
        this.rvFonts = recyclerView4;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFonts");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(terminalStylingActivity));
        RecyclerView recyclerView5 = this.rvFonts;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFonts");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.setAdapter(new FontsAdapter());
        findViewById(R.id.btn_font_size_minus).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TerminalStylingActivity.this.fontSizeSp = Math.max(8, TerminalStylingActivity.this.fontSizeSp - 1);
                TerminalStylingActivity.this.updatePreview();
            }
        });
        findViewById(R.id.btn_font_size_plus).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TerminalStylingActivity.this.fontSizeSp = Math.min(26, TerminalStylingActivity.this.fontSizeSp + 1);
                TerminalStylingActivity.this.updatePreview();
            }
        });
        findViewById(R.id.btn_import_font).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TerminalStylingActivity.onCreate$lambda$5(TerminalStylingActivity.this, view);
            }
        });
        ((MaterialButton) findViewById(R.id.btn_apply_styling)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TerminalStylingActivity.this.applyStyling();
            }
        });
        updatePreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(TerminalStylingActivity terminalStylingActivity, View view) {
        int i = terminalStylingActivity.fontSizeSp;
        if (i > 8) {
            terminalStylingActivity.fontSizeSp = i - 1;
            terminalStylingActivity.updatePreview();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(TerminalStylingActivity terminalStylingActivity, View view) {
        int i = terminalStylingActivity.fontSizeSp;
        if (i < 26) {
            terminalStylingActivity.fontSizeSp = i + 1;
            terminalStylingActivity.updatePreview();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(TerminalStylingActivity terminalStylingActivity, View view) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        intent.addCategory("android.intent.category.OPENABLE");
        terminalStylingActivity.importFontLauncher.launch(Intent.createChooser(intent, "Select Font (.ttf or .otf)"));
    }

    private final void handleImportedFont(Uri uri) {
        try {
            File file = new File(getFilesDir(), "custom_fonts");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "custom_font_" + System.currentTimeMillis() + ".ttf");
            try (InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri)) {
                if (inputStreamOpenInputStream != null) {
                    try (FileOutputStream fileOutputStream = new FileOutputStream(file2)) {
                        byte[] buffer = new byte[8192];
                        int len;
                        while ((len = inputStreamOpenInputStream.read(buffer)) != -1) {
                            fileOutputStream.write(buffer, 0, len);
                        }
                    }
                }
            }
            RecyclerView recyclerView = null;
            if (!file2.exists() || file2.length() <= 0) {
                return;
            }
            String str = "custom_" + System.currentTimeMillis();
            StringBuilder sb = new StringBuilder("Custom Font (");
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb.append(StringsKt.take(name, 16));
            sb.append(')');
            TerminalFont terminalFont = new TerminalFont(str, sb.toString(), null, true, file2, 4, null);
            this.fontList.add(0, terminalFont);
            this.selectedFont = terminalFont;
            RecyclerView recyclerView2 = this.rvFonts;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvFonts");
            } else {
                recyclerView = recyclerView2;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            updatePreview();
            Toast.makeText(this, "Custom font loaded successfully!", 0).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to import font: " + e.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePreview() {
        try {
            MaterialCardView materialCardView = this.cardPreview;
            TextView textView = null;
            if (materialCardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardPreview");
                materialCardView = null;
            }
            materialCardView.setCardBackgroundColor(Color.parseColor(this.selectedTheme.getBackground()));
            TextView textView2 = this.tvPreviewText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPreviewText");
                textView2 = null;
            }
            textView2.setTextColor(Color.parseColor(this.selectedTheme.getForeground()));
            TextView textView3 = this.tvPreviewText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPreviewText");
                textView3 = null;
            }
            textView3.setTypeface(this.selectedFont.getTypeface(this));
            TextView textView4 = this.tvPreviewText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPreviewText");
                textView4 = null;
            }
            textView4.setTextSize(2, this.fontSizeSp);
            TextView textView5 = this.tvFontSizeDisplay;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFontSizeDisplay");
            } else {
                textView = textView5;
            }
            textView.setText(this.fontSizeSp + " sp");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyStyling() {
        TerminalStylingActivity terminalStylingActivity = this;
        boolean zApplyTheme = TerminalTheme.INSTANCE.applyTheme(terminalStylingActivity, this.selectedTheme);
        boolean zApplyFont = this.selectedFont.applyFont(terminalStylingActivity);
        try {
            int iApplyDimension = (int) TypedValue.applyDimension(2, this.fontSizeSp, getResources().getDisplayMetrics());
            TermuxAppSharedPreferences termuxAppSharedPreferencesBuild = TermuxAppSharedPreferences.build(this);
            if (termuxAppSharedPreferencesBuild != null) {
                termuxAppSharedPreferencesBuild.setFontSize(iApplyDimension);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (zApplyTheme && zApplyFont) {
            com.termux.app.ui.theme.AppThemeManager.INSTANCE.setActiveTheme(terminalStylingActivity, this.selectedTheme.getId());
            Intent reloadIntent = new Intent(com.termux.shared.termux.TermuxConstants.TERMUX_APP.TERMUX_ACTIVITY.ACTION_RELOAD_STYLE);
            reloadIntent.putExtra(com.termux.shared.termux.TermuxConstants.TERMUX_APP.TERMUX_ACTIVITY.EXTRA_RECREATE_ACTIVITY, false);
            terminalStylingActivity.sendBroadcast(reloadIntent);
            Toast.makeText(terminalStylingActivity, "✓ Styling applied! Theme: " + this.selectedTheme.getName() + ", Font: " + this.selectedFont.getName(), 1).show();
            finish();
            return;
        }
        Toast.makeText(terminalStylingActivity, "Failed to apply full styling.", 0).show();
    }

    public class ThemesAdapter extends RecyclerView.Adapter<TerminalStylingActivity.ThemesAdapter.ThemeViewHolder> {

        public final class ThemeViewHolder extends RecyclerView.ViewHolder {
            private final MaterialCardView card;
            private final View dot1;
            private final View dot2;
            private final View dot3;
            private final View dot4;
            final /* synthetic */ ThemesAdapter this$0;
            private final TextView tvName;
            private final TextView tvSelected;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ThemeViewHolder(ThemesAdapter themesAdapter, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0 = themesAdapter;
                View viewFindViewById = view.findViewById(R.id.card_theme_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.card = (MaterialCardView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R.id.tv_theme_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvName = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(R.id.tv_theme_selected);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvSelected = (TextView) viewFindViewById3;
                View viewFindViewById4 = view.findViewById(R.id.dot_color_1);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.dot1 = viewFindViewById4;
                View viewFindViewById5 = view.findViewById(R.id.dot_color_2);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.dot2 = viewFindViewById5;
                View viewFindViewById6 = view.findViewById(R.id.dot_color_3);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.dot3 = viewFindViewById6;
                View viewFindViewById7 = view.findViewById(R.id.dot_color_4);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                this.dot4 = viewFindViewById7;
            }

            public final MaterialCardView getCard() {
                return this.card;
            }

            public final TextView getTvName() {
                return this.tvName;
            }

            public final TextView getTvSelected() {
                return this.tvSelected;
            }

            public final View getDot1() {
                return this.dot1;
            }

            public final View getDot2() {
                return this.dot2;
            }

            public final View getDot3() {
                return this.dot3;
            }

            public final View getDot4() {
                return this.dot4;
            }
        }

        public ThemesAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ThemeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_theme_card, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ThemeViewHolder(this, viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ThemeViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final TerminalTheme terminalTheme = TerminalTheme.INSTANCE.getALL_THEMES().get(position);
            holder.getTvName().setText(terminalTheme.getName());
            try {
                if (terminalTheme.getPreviewColors().size() >= 4) {
                    holder.getDot1().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(terminalTheme.getPreviewColors().get(0))));
                    holder.getDot2().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(terminalTheme.getPreviewColors().get(1))));
                    holder.getDot3().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(terminalTheme.getPreviewColors().get(2))));
                    holder.getDot4().setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(terminalTheme.getPreviewColors().get(3))));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            boolean zAreEqual = Intrinsics.areEqual(terminalTheme.getId(), TerminalStylingActivity.this.selectedTheme.getId());
            holder.getTvSelected().setVisibility(zAreEqual ? 0 : 8);
            holder.getCard().setStrokeColor(Color.parseColor(zAreEqual ? "#2979FF" : "#22FFFFFF"));
            holder.getCard().setStrokeWidth(zAreEqual ? 3 : 1);
            MaterialCardView card = holder.getCard();
            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    TerminalStylingActivity.this.selectedTheme = terminalTheme;
                    ThemesAdapter.this.notifyDataSetChanged();
                    TerminalStylingActivity.this.updatePreview();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return TerminalTheme.INSTANCE.getALL_THEMES().size();
        }
    }

    public class FontsAdapter extends RecyclerView.Adapter<TerminalStylingActivity.FontsAdapter.FontViewHolder> {

        public final class FontViewHolder extends RecyclerView.ViewHolder {
            private final MaterialCardView card;
            final /* synthetic */ FontsAdapter this$0;
            private final TextView tvName;
            private final TextView tvSelected;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FontViewHolder(FontsAdapter fontsAdapter, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0 = fontsAdapter;
                View viewFindViewById = view.findViewById(R.id.card_font_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.card = (MaterialCardView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R.id.tv_font_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvName = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(R.id.tv_font_selected);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvSelected = (TextView) viewFindViewById3;
            }

            public final MaterialCardView getCard() {
                return this.card;
            }

            public final TextView getTvName() {
                return this.tvName;
            }

            public final TextView getTvSelected() {
                return this.tvSelected;
            }
        }

        public FontsAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public FontViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_font_card, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new FontViewHolder(this, viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(FontViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final TerminalFont terminalFont = (TerminalFont) TerminalStylingActivity.this.fontList.get(position);
            holder.getTvName().setText(terminalFont.getName());
            holder.getTvName().setTypeface(terminalFont.getTypeface(TerminalStylingActivity.this));
            boolean zAreEqual = Intrinsics.areEqual(terminalFont.getId(), TerminalStylingActivity.this.selectedFont.getId());
            holder.getTvSelected().setVisibility(zAreEqual ? 0 : 8);
            holder.getCard().setStrokeColor(Color.parseColor(zAreEqual ? "#2979FF" : "#22FFFFFF"));
            holder.getCard().setStrokeWidth(zAreEqual ? 3 : 1);
            MaterialCardView card = holder.getCard();
            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    TerminalStylingActivity.this.selectedFont = terminalFont;
                    FontsAdapter.this.notifyDataSetChanged();
                    TerminalStylingActivity.this.updatePreview();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return TerminalStylingActivity.this.fontList.size();
        }
    }
}
