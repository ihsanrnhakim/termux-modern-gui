package com.termux.app.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.termux.R;

public class CurvedBottomNavigationView extends BottomNavigationView {
    private final Path mPath = new Path();
    private final Paint mPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mDotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private float mCradleRadius;
    private float mCornerRadius;
    private float mCradleDepth;
    private float mDotRadius;

    public CurvedBottomNavigationView(@NonNull Context context) {
        super(context);
        init();
    }

    public CurvedBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public CurvedBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        float density = getResources().getDisplayMetrics().density;
        mCradleRadius = 26f * density;
        mCornerRadius = 14f * density;
        mCradleDepth = 18f * density;
        mDotRadius = 2.5f * density;

        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(0xFF1E1E2E);

        mStrokePaint.setStyle(Paint.Style.STROKE);
        mStrokePaint.setStrokeWidth(1.2f * density);
        mStrokePaint.setColor(0xFF313244);

        mDotPaint.setStyle(Paint.Style.FILL);
        mDotPaint.setColor(0xFF2979FF);

        super.setBackgroundColor(Color.TRANSPARENT);
    }

    @Override
    public void setBackgroundColor(int color) {
        mPaint.setColor(color);
        super.setBackgroundColor(Color.TRANSPARENT);
        invalidate();
    }

    @Override
    public void setItemIconTintList(@Nullable ColorStateList tint) {
        super.setItemIconTintList(tint);
        if (tint != null) {
            int accent = tint.getColorForState(new int[]{android.R.attr.state_checked}, 0xFF2979FF);
            mDotPaint.setColor(accent);
            invalidate();
        }
    }

    @Override
    public void setSelectedItemId(int itemId) {
        super.setSelectedItemId(itemId);
        postInvalidate();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        buildPath(w, h);
    }

    private void buildPath(int w, int h) {
        mPath.reset();
        float cx = w / 2f;
        float startX = cx - (mCradleRadius + mCornerRadius);
        float endX = cx + mCradleRadius + mCornerRadius;

        mPath.moveTo(0, 0);
        mPath.lineTo(startX, 0);

        // Cubic Bezier curve down into cradle
        mPath.cubicTo(
            startX + mCornerRadius * 0.55f, 0,
            cx - mCradleRadius, mCradleDepth * 0.15f,
            cx - mCradleRadius * 0.72f, mCradleDepth * 0.85f
        );

        // Cubic Bezier curve around the cradle bottom
        mPath.cubicTo(
            cx - mCradleRadius * 0.36f, mCradleDepth,
            cx + mCradleRadius * 0.36f, mCradleDepth,
            cx + mCradleRadius * 0.72f, mCradleDepth * 0.85f
        );

        // Cubic Bezier curve up out of cradle
        mPath.cubicTo(
            cx + mCradleRadius, mCradleDepth * 0.15f,
            endX - mCornerRadius * 0.55f, 0,
            endX, 0
        );

        mPath.lineTo(w, 0);
        mPath.lineTo(w, h);
        mPath.lineTo(0, h);
        mPath.close();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawPath(mPath, mPaint);
        canvas.drawPath(mPath, mStrokePaint);
        super.onDraw(canvas);
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        drawActiveDot(canvas);
    }

    private void drawActiveDot(Canvas canvas) {
        int selectedId = getSelectedItemId();
        if (selectedId == R.id.nav_terminal || selectedId == 0) {
            return;
        }

        ViewGroup menuView = null;
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            if (child instanceof ViewGroup) {
                menuView = (ViewGroup) child;
                break;
            }
        }

        if (menuView != null) {
            for (int i = 0; i < menuView.getChildCount(); i++) {
                View itemView = menuView.getChildAt(i);
                if (itemView.getId() == selectedId) {
                    float dotX = itemView.getX() + (itemView.getWidth() / 2f);
                    float dotY = getHeight() - (5f * getResources().getDisplayMetrics().density);
                    canvas.drawCircle(dotX, dotY, mDotRadius, mDotPaint);
                    break;
                }
            }
        }
    }
}
