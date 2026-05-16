package com.xtc.ui.widget.button;

import android.content.Context;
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
import com.xtc.ui.widget.UiConstants;
import com.xtc.ui.widget.util.UiBgUtil;
import com.xtc.ui.widget.util.UiCommonUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LongSolidButton extends LinearLayout {
    private static final String TAG = "LongSolidButton";
    private boolean backgroundUpdated;
    private int[] bgColorIdArray;
    private final View loadingHolder;
    private final View marginView;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private final TextView f6tv;

    public LongSolidButton(Context context) {
        this(context, null);
    }

    public LongSolidButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LongSolidButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.backgroundUpdated = false;
        int dimension = (int) context.getResources().getDimension(R.dimen.normal_btn_loading_margin);
        setPadding(dimension, 0, dimension, 0);
        setGravity(17);
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.layout_solid_btn, (ViewGroup) this, true);
        this.loadingHolder = findViewById(R.id.loading_long_solid_btn);
        this.f6tv = (TextView) findViewById(R.id.tv_long_solid_btn);
        this.marginView = findViewById(R.id.margin_long_solid_btn);
        int[] iArr = UiConstants.Color.GREED;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LongSolidButton);
        if (typedArrayObtainStyledAttributes != null) {
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.LongSolidButton_bgColorArray, 1);
            if (i2 == 0) {
                this.bgColorIdArray = UiConstants.Color.RED;
            } else if (i2 == 2) {
                this.bgColorIdArray = UiConstants.Color.WHITE;
            } else if (i2 == 3) {
                this.bgColorIdArray = UiConstants.Color.YELLOW;
            } else if (i2 != 4) {
                this.bgColorIdArray = UiConstants.Color.GREED;
            } else {
                this.bgColorIdArray = UiConstants.Color.GRAY;
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            LogUtil.e(TAG, "TypedArray = null !");
            this.bgColorIdArray = iArr;
        }
        setClickable(true);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || !this.backgroundUpdated) {
            Context context = getContext();
            int width = getWidth();
            int height = getHeight();
            int[] iArr = this.bgColorIdArray;
            if (iArr == null) {
                iArr = UiConstants.Color.GREED;
            }
            setBackground(UiBgUtil.getGradientRoundRectStateDrawable(context, width, height, iArr));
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

    public void setBgColorIdArray(int[] iArr) {
        this.bgColorIdArray = iArr;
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
        return this.f6tv;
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
            UiCommonUtil.showView(this.f6tv);
        } else {
            UiCommonUtil.hideView(this.f6tv);
        }
        if (z && z2) {
            UiCommonUtil.showView(this.marginView);
        } else {
            UiCommonUtil.hideView(this.marginView);
        }
    }
}
