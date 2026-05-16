package com.xtc.ui.widget.animation.indicator;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
// obfuscated fastjson ref was: import com.alibaba.fastjson.a.j;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.UiCommonUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LoadingAnim {
    private Context mContext;

    public LoadingAnim(Context context) {
        this.mContext = context;
    }

    public AnimationDrawable createAnim() {
        return createAnim(R.color.color_ffffff);
    }

    public AnimationDrawable createAnim(int i) {
        return createAnim(i, 0.9f, 100);
    }

    public AnimationDrawable createAnim(int i, float f, int i2) {
        int color = UiCommonUtil.getColor(this.mContext, i);
        int iRed = Color.red(color);
        int iGreen = Color.green(color);
        int iBlue = Color.blue(color);
        int iArgb = Color.argb(64, iRed, iGreen, iBlue);
        int iArgb2 = Color.argb(102, iRed, iGreen, iBlue);
        int iArgb3 = Color.argb(128, iRed, iGreen, iBlue);
        int iArgb4 = Color.argb(153, iRed, iGreen, iBlue);
        int iArgb5 = Color.argb(217, iRed, iGreen, iBlue);
        int iArgb6 = Color.argb(255, iRed, iGreen, iBlue);
        int[] iArr = {iArgb3, iArgb4, iArgb5, iArgb6, iArgb, iArgb2};
        int[] iArr2 = {iArgb2, iArgb3, iArgb4, iArgb5, iArgb6, iArgb};
        int[] iArr3 = {iArgb, iArgb2, iArgb3, iArgb4, iArgb5, iArgb6};
        int[] iArr4 = {iArgb6, iArgb, iArgb2, iArgb3, iArgb4, iArgb5};
        int[] iArr5 = {iArgb5, iArgb6, iArgb, iArgb2, iArgb3, iArgb4};
        int[] iArr6 = {iArgb4, iArgb5, iArgb6, iArgb, iArgb2, iArgb3};
        AnimationDrawable animationDrawable = new AnimationDrawable();
        setAnimationDrawableFrame(iArr, animationDrawable, f, i2);
        setAnimationDrawableFrame(iArr2, animationDrawable, f, i2);
        setAnimationDrawableFrame(iArr3, animationDrawable, f, i2);
        setAnimationDrawableFrame(iArr4, animationDrawable, f, i2);
        setAnimationDrawableFrame(iArr5, animationDrawable, f, i2);
        setAnimationDrawableFrame(iArr6, animationDrawable, f, i2);
        animationDrawable.setOneShot(false);
        return animationDrawable;
    }

    private void setAnimationDrawableFrame(int[] iArr, AnimationDrawable animationDrawable, float f, int i) {
        animationDrawable.addFrame(new BallSpinFadeAnimation(this.mContext, iArr, f), i);
    }
}
