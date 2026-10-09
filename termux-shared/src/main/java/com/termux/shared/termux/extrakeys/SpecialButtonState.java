package com.termux.shared.termux.extrakeys;

import android.content.res.ColorStateList;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

/** The {@link Class} that maintains a state of a {@link SpecialButton} */
public class SpecialButtonState {

    /** If special button has been created for the {@link ExtraKeysView}. */
    boolean isCreated = false;
    /** If special button is active. */
    boolean isActive = false;
    /** If special button is locked due to long hold on it and should not be deactivated if its
     * state is read. */
    boolean isLocked = false;
    /** Timestamp of last tap for double-tap detection. */
    long lastTapTime = 0;

    List<MaterialButton> buttons = new ArrayList<>();

    ExtraKeysView mExtraKeysView;

    /**
     * Initialize a {@link SpecialButtonState} to maintain state of a {@link SpecialButton}.
     *
     * @param extraKeysView The {@link ExtraKeysView} instance in which the {@link SpecialButton}
     *                      is to be registered.
     */
    public SpecialButtonState(ExtraKeysView extraKeysView) {
        mExtraKeysView = extraKeysView;
    }

    /** Set {@link #isCreated}. */
    public void setIsCreated(boolean value) {
        isCreated = value;
    }

    /** Set {@link #isActive}. */
    public void setIsActive(boolean value) {
        isActive = value;
        updateButtonVisuals();
    }

    /** Set {@link #isLocked}. */
    public void setIsLocked(boolean value) {
        isLocked = value;
        updateButtonVisuals();
    }

    public void updateButtonVisuals() {
        for (MaterialButton button : buttons) {
            float density = button.getContext().getResources().getDisplayMetrics().density;
            if (isLocked) {
                button.setTextColor(android.graphics.Color.WHITE);
                button.setBackgroundTintList(ColorStateList.valueOf(android.graphics.Color.parseColor("#0891B2")));
                button.setStrokeColor(ColorStateList.valueOf(android.graphics.Color.parseColor("#22D3EE")));
                button.setStrokeWidth(Math.max(1, (int) (1.8f * density)));
            } else if (isActive) {
                button.setTextColor(mExtraKeysView.getButtonActiveTextColor());
                button.setBackgroundTintList(ColorStateList.valueOf(mExtraKeysView.getButtonActiveBackgroundColor()));
                button.setStrokeColor(ColorStateList.valueOf(mExtraKeysView.getButtonActiveStrokeColor()));
                button.setStrokeWidth(Math.max(1, (int) (0.8f * density)));
            } else {
                button.setTextColor(mExtraKeysView.getButtonTextColor());
                button.setBackgroundTintList(ColorStateList.valueOf(mExtraKeysView.getButtonBackgroundColor()));
                button.setStrokeColor(ColorStateList.valueOf(mExtraKeysView.getButtonStrokeColor()));
                button.setStrokeWidth(Math.max(1, (int) (0.8f * density)));
            }
        }
    }

}
