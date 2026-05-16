package com.xtc.ui.widget.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.UiConstants;
import com.xtc.ui.widget.util.UiBgUtil;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleFlatIconButton extends LinearLayout {
    private static final String TAG = "DoubleFlatIconButton";
    private boolean backgroundUpdated;
    private final ImageView ivLeft;
    private final ImageView ivRight;
    private int[] leftBgColorIdArray;
    private final int margin;
    private int[] rightBgColorIdArray;

    public DoubleFlatIconButton(Context context) {
        this(context, null);
    }

    public DoubleFlatIconButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DoubleFlatIconButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.backgroundUpdated = false;
        setGravity(16);
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.layout_double_flat_icon_button, (ViewGroup) this, true);
        this.ivLeft = (ImageView) findViewById(R.id.btn_left);
        this.ivRight = (ImageView) findViewById(R.id.btn_right);
        this.margin = (int) getContext().getResources().getDimension(R.dimen.double_flat_btn_margin);
        int[] iArr = UiConstants.Color.GRAY2;
        int[] iArr2 = UiConstants.Color.GREED;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DoubleFlatButton);
        if (typedArrayObtainStyledAttributes != null) {
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.DoubleFlatButton_leftBgColorArray, 4);
            if (i2 == 0) {
                this.leftBgColorIdArray = UiConstants.Color.RED;
            } else if (i2 == 1) {
                this.leftBgColorIdArray = UiConstants.Color.GREED;
            } else if (i2 == 2) {
                this.leftBgColorIdArray = UiConstants.Color.WHITE;
            } else if (i2 == 3) {
                this.leftBgColorIdArray = UiConstants.Color.YELLOW;
            } else {
                this.leftBgColorIdArray = UiConstants.Color.GRAY;
            }
            int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.DoubleFlatButton_rightBgColorArray, 1);
            if (i3 == 0) {
                this.rightBgColorIdArray = UiConstants.Color.RED;
            } else if (i3 == 2) {
                this.rightBgColorIdArray = UiConstants.Color.WHITE;
            } else if (i3 == 3) {
                this.rightBgColorIdArray = UiConstants.Color.YELLOW;
            } else if (i3 != 4) {
                this.rightBgColorIdArray = UiConstants.Color.GREED;
            } else {
                this.rightBgColorIdArray = UiConstants.Color.GRAY;
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            LogUtil.e(TAG, "TypedArray = null !");
            this.leftBgColorIdArray = iArr;
            this.rightBgColorIdArray = iArr2;
        }
        setClickable(false);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || !this.backgroundUpdated) {
            int[] iArrComputeOneButtonSize = computeOneButtonSize();
            int i5 = iArrComputeOneButtonSize[0];
            int i6 = iArrComputeOneButtonSize[1];
            int dimension = (int) getResources().getDimension(R.dimen.double_flat_btn_small_radii);
            int i7 = i6 / 2;
            ImageView imageView = this.ivLeft;
            Context context = getContext();
            int[] iArr = this.leftBgColorIdArray;
            if (iArr == null) {
                iArr = UiConstants.Color.GRAY2;
            }
            imageView.setBackground(UiBgUtil.getGradientRoundRectStateDrawable(context, i5, i6, i7, dimension, iArr));
            ImageView imageView2 = this.ivRight;
            Context context2 = getContext();
            int[] iArr2 = this.rightBgColorIdArray;
            if (iArr2 == null) {
                iArr2 = UiConstants.Color.GREED;
            }
            imageView2.setBackground(UiBgUtil.getGradientRoundRectStateDrawable(context2, i5, i6, dimension, i7, iArr2));
            this.backgroundUpdated = true;
        }
    }

    public void setEntireSize(int i, int i2) {
        LogUtil.i(TAG, "setEntireSize widthPx --> " + i + " , heightPx = " + i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        setLayoutParams(layoutParams);
        LogUtil.d(TAG, "set one root LayoutParams done !");
        invalidBackground();
    }

    public void setLeftBgColorIdArray(int[] iArr) {
        this.leftBgColorIdArray = iArr;
        invalidBackground();
    }

    public void setRightBgColorIdArray(int[] iArr) {
        this.rightBgColorIdArray = iArr;
        invalidBackground();
    }

    private void invalidBackground() {
        this.backgroundUpdated = false;
        requestLayout();
        invalidate();
    }

    public ImageView getLeftButton() {
        return this.ivLeft;
    }

    public ImageView getRightButton() {
        return this.ivRight;
    }

    @Override // android.view.View
    @Deprecated
    public void setOnClickListener(View.OnClickListener onClickListener) {
        LogUtil.w(TAG, "setOnClickListener 空实现 , 请 不要使用 此方法 !!!");
    }

    private int[] computeOneButtonSize() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i = layoutParams.width;
        return new int[]{((i > 0 ? i : getWidth()) - this.margin) / 2, i > 0 ? layoutParams.height : getHeight()};
    }
}
