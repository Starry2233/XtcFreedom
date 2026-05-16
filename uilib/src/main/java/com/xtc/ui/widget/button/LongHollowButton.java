package com.xtc.ui.widget.button;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.UiBgUtil;
import com.xtc.ui.widget.util.UiCommonUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LongHollowButton extends LinearLayout {
    private static final String TAG = "LongHollowButton";
    private boolean backgroundUpdated;
    private final View loadingHolder;
    private final View marginView;
    private int pressColor;
    private int strokeColor;
    private float strokeWidth;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private final TextView f5tv;

    public LongHollowButton(Context context) {
        this(context, null);
    }

    public LongHollowButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LongHollowButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.backgroundUpdated = false;
        int dimension = (int) context.getResources().getDimension(R.dimen.normal_btn_loading_margin);
        setPadding(dimension, 0, dimension, 0);
        setGravity(17);
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.layout_hollow_btn, (ViewGroup) this, true);
        this.loadingHolder = findViewById(R.id.loading_long_hollow_btn);
        this.f5tv = (TextView) findViewById(R.id.tv_long_hollow_btn);
        this.marginView = findViewById(R.id.margin_long_hollow_btn);
        Resources resources = getResources();
        int color = resources.getColor(R.color.color_55dd7b);
        float dimension2 = resources.getDimension(R.dimen.long_btn_stroke_width);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LongHollowButton);
        if (typedArrayObtainStyledAttributes != null) {
            this.strokeColor = typedArrayObtainStyledAttributes.getInt(R.styleable.LongHollowButton_strokeColor, color);
            this.strokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.LongHollowButton_strokeWidth, dimension2);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            LogUtil.e(TAG, "TypedArray = null !");
            this.strokeColor = color;
            this.strokeWidth = dimension2;
        }
        this.pressColor = R.color.mask_for_hollow;
        setClickable(true);
        LogUtil.d(TAG, "init , strokeColor = " + this.strokeColor + " , strokeWidth = " + this.strokeWidth);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || !this.backgroundUpdated) {
            setBackground(UiBgUtil.getHollowRoundRectStateDrawable(getContext(), getWidth(), getHeight(), this.strokeColor, (int) this.strokeWidth, this.pressColor));
            this.backgroundUpdated = true;
        }
    }

    public void setButtonSize(int i, int i2) {
        LogUtil.d(TAG, "setButtonSize widthPx = " + i + " , heightPx = " + i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        setLayoutParams(layoutParams);
        invalidBackground();
    }

    public void setPressBackground(int i) {
        this.pressColor = i;
        invalidBackground();
    }

    public void setStrokeWidth(float f) {
        LogUtil.d(TAG, "setStrokeWidth = " + f);
        this.strokeWidth = f;
        invalidBackground();
    }

    public void setStrokeColor(int i) {
        LogUtil.d(TAG, "setStrokeColor = " + i);
        this.strokeColor = i;
        invalidBackground();
    }

    private void invalidBackground() {
        this.backgroundUpdated = false;
        requestLayout();
        invalidate();
    }

    public View getLoadingHolder() {
        return this.loadingHolder;
    }

    public TextView getTv() {
        return this.f5tv;
    }

    public AnimationDrawable getDefaultSizeLoadingAnim(Context context) {
        return UiBgUtil.getLoadingAnimForBtn(context, 17.0f);
    }

    public void setMarginPx(float f) {
        ViewGroup.LayoutParams layoutParams = this.marginView.getLayoutParams();
        int i = layoutParams.width;
        layoutParams.width = (int) f;
        LogUtil.d(TAG, "setMarginPx src = " + i + " , new = " + f);
    }

    public void setViewVisible(boolean z, boolean z2) {
        LogUtil.d(TAG, "setViewVisible , loading = " + z + " , tv = " + z2);
        if (z) {
            UiCommonUtil.showView(this.loadingHolder);
        } else {
            UiCommonUtil.hideView(this.loadingHolder);
        }
        if (z2) {
            UiCommonUtil.showView(this.f5tv);
        } else {
            UiCommonUtil.hideView(this.f5tv);
        }
        if (z && z2) {
            UiCommonUtil.showView(this.marginView);
        } else {
            UiCommonUtil.hideView(this.marginView);
        }
    }
}
