package com.xtc.ui.widget.drawable;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.UiCommonUtil;

/* JADX INFO: loaded from: classes2.dex */
public class GradientSolidDrawable {
    private Context mContext;
    private GradientDrawable mGradientDrawable = new GradientDrawable();

    public GradientSolidDrawable(Context context) {
        this.mContext = context;
        this.mGradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        int iDp2Px = UiCommonUtil.dp2Px(context, 20.0f);
        int color = UiCommonUtil.getColor(context, R.color.color_55dd7b);
        int color2 = UiCommonUtil.getColor(context, R.color.color_0ab158);
        int iDp2Px2 = UiCommonUtil.dp2Px(context, 150.0f);
        int iDp2Px3 = UiCommonUtil.dp2Px(context, 40.0f);
        this.mGradientDrawable.setColors(new int[]{color, color2});
        this.mGradientDrawable.setShape(0);
        this.mGradientDrawable.setCornerRadius(iDp2Px);
        this.mGradientDrawable.setSize(iDp2Px2, iDp2Px3);
    }

    public GradientDrawable getGradientDrawable() {
        return this.mGradientDrawable;
    }

    public GradientDrawable addOrientation(GradientDrawable.Orientation orientation) {
        this.mGradientDrawable.setOrientation(orientation);
        return this.mGradientDrawable;
    }

    public GradientDrawable addRadii(float f) {
        return addRadii(f, true);
    }

    public GradientDrawable addRadii(float f, boolean z) {
        if (z) {
            f = UiCommonUtil.dp2Px(this.mContext, f);
        }
        this.mGradientDrawable.setCornerRadius(f);
        return this.mGradientDrawable;
    }

    public GradientDrawable addRadii(float f, float f2) {
        return addRadii(f, f2, true);
    }

    public GradientDrawable addRadii(float f, float f2, boolean z) {
        if (z) {
            f = UiCommonUtil.dp2Px(this.mContext, f);
            f2 = UiCommonUtil.dp2Px(this.mContext, f2);
        }
        this.mGradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f2, f2, f, f});
        return this.mGradientDrawable;
    }

    public GradientDrawable addRadius(float[] fArr) {
        return addRadius(fArr, true);
    }

    public GradientDrawable addRadius(float[] fArr, boolean z) {
        if (z) {
            fArr = UiCommonUtil.dp2Px(this.mContext, fArr);
        }
        this.mGradientDrawable.setCornerRadii(fArr);
        return this.mGradientDrawable;
    }

    public GradientDrawable addColorId(int i, int i2) {
        return addColor(UiCommonUtil.getColor(this.mContext, i), UiCommonUtil.getColor(this.mContext, i2));
    }

    public GradientDrawable addColor(int i, int i2) {
        this.mGradientDrawable.setColors(new int[]{i, i2});
        return this.mGradientDrawable;
    }

    public GradientDrawable addColorId(int i) {
        return addColor(UiCommonUtil.getColor(this.mContext, i));
    }

    public GradientDrawable addColor(int i) {
        this.mGradientDrawable.setColor(i);
        return this.mGradientDrawable;
    }

    public GradientDrawable addColorId(int[] iArr) {
        return addColor(UiCommonUtil.getColorArray(this.mContext, iArr));
    }

    public GradientDrawable addColor(int[] iArr) {
        return addColor(iArr[0], iArr.length >= 2 ? iArr[1] : iArr[0]);
    }

    public GradientDrawable addSize(int i, int i2) {
        return addSize(i, i2, true);
    }

    public GradientDrawable addSize(int i, int i2, boolean z) {
        if (z) {
            i = UiCommonUtil.dp2Px(this.mContext, i);
            i2 = UiCommonUtil.dp2Px(this.mContext, i2);
        }
        this.mGradientDrawable.setSize(i, i2);
        return this.mGradientDrawable;
    }

    public GradientDrawable addShape(int i) {
        this.mGradientDrawable.setShape(0);
        return this.mGradientDrawable;
    }

    public GradientDrawable addStroke(int i, int i2) {
        return addStroke(i, i2, true);
    }

    public GradientDrawable addStroke(int i, int i2, boolean z) {
        if (z) {
            i = UiCommonUtil.dp2Px(this.mContext, i);
        }
        this.mGradientDrawable.setStroke(i, UiCommonUtil.getColor(this.mContext, i2));
        return this.mGradientDrawable;
    }
}
