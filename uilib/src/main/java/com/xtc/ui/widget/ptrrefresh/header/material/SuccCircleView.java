package com.xtc.ui.widget.ptrrefresh.header.material;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class SuccCircleView extends View {
    private static final float HOOK_LEFT_LENGTH = 5.0f;
    private static final float HOOK_OFFSET_X = 1.25f;
    private static final float HOOK_OFFSET_Y = 3.0f;
    private static final float HOOK_RIGHT_LENGTH = 8.0f;
    private static final int INIT_ARC_SIZE = 60;
    private static final int MAX_RADIUS = 10;
    private static final float MAX_STROKE_WIDTH = 2.0f;
    private static final int MIN_RADIUS = 9;
    private static final float MIN_STROKE_WIDTH = 1.5f;
    private float mArcSize;
    private float mDensity;
    private int mHeight;
    private float mHookLeftLen;
    private float mHookOffsetX;
    private float mHookOffsetY;
    private Path mHookPath;
    private float mHookRightLen;
    private boolean mIsNeedDrawArc;
    private boolean mIsNeedDrawHook;
    private ValueAnimator mLoadingAnim;
    private int mNormalColor;
    private Paint mPaint;
    private float mRadius;
    private RectF mRectF;
    private int mRefreshColor;
    private float mRotateAngle;
    private float mStrokeWidth;
    private int mWidth;

    public SuccCircleView(Context context) {
        super(context);
        initView(context);
    }

    public SuccCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public SuccCircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    private void initView(Context context) {
        this.mArcSize = 0.0f;
        this.mRotateAngle = 0.0f;
        this.mNormalColor = 855638015;
        this.mRefreshColor = -1;
        this.mRectF = new RectF();
        this.mPaint = new Paint();
        this.mHookPath = new Path();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mDensity = getResources().getDisplayMetrics().density;
        float f = this.mDensity;
        this.mRadius = 10.0f * f;
        this.mStrokeWidth = 2.0f * f;
        this.mHookOffsetX = HOOK_OFFSET_X * f;
        this.mHookOffsetY = HOOK_OFFSET_Y * f;
        this.mHookLeftLen = HOOK_LEFT_LENGTH * f;
        this.mHookRightLen = f * HOOK_RIGHT_LENGTH;
    }

    public void resetCircle() {
        cancelAnim();
        this.mIsNeedDrawHook = false;
        this.mIsNeedDrawArc = false;
        float f = this.mDensity;
        this.mRadius = 10.0f * f;
        this.mStrokeWidth = f * 2.0f;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mWidth = i3 - i;
        this.mHeight = i4 - i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i = this.mWidth / 2;
        int i2 = this.mHeight / 2;
        canvas.save();
        this.mPaint.setColor(this.mNormalColor);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        float f = i;
        float f2 = i2;
        canvas.drawCircle(f, f2, this.mRadius, this.mPaint);
        canvas.restore();
        if (this.mIsNeedDrawArc) {
            canvas.save();
            canvas.rotate(this.mRotateAngle, f, f2);
            this.mPaint.setColor(this.mRefreshColor);
            RectF rectF = this.mRectF;
            float f3 = this.mRadius;
            rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
            canvas.drawArc(this.mRectF, -90.0f, this.mArcSize, false, this.mPaint);
            canvas.restore();
        }
        if (this.mIsNeedDrawHook) {
            canvas.save();
            this.mPaint.setColor(this.mRefreshColor);
            canvas.translate(-this.mHookOffsetX, this.mHookOffsetY);
            canvas.drawPath(this.mHookPath, this.mPaint);
            canvas.restore();
        }
    }

    public void startLoadingAnim() {
        cancelAnim();
        this.mArcSize = 60.0f;
        this.mLoadingAnim = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.mLoadingAnim.setDuration(1000L);
        this.mLoadingAnim.setInterpolator(new LinearInterpolator());
        this.mLoadingAnim.setRepeatMode(1);
        this.mLoadingAnim.setRepeatCount(-1);
        this.mLoadingAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.ptrrefresh.header.material.SuccCircleView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SuccCircleView.this.mRotateAngle = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                SuccCircleView.this.invalidate();
            }
        });
        this.mLoadingAnim.start();
    }

    public void cancelAnim() {
        ValueAnimator valueAnimator = this.mLoadingAnim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mLoadingAnim = null;
        }
    }

    public ValueAnimator createCircleAnim() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(320);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.ptrrefresh.header.material.SuccCircleView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                SuccCircleView succCircleView = SuccCircleView.this;
                succCircleView.mRadius = (succCircleView.mDensity * 10.0f) - ((1.0f * fFloatValue) * SuccCircleView.this.mDensity);
                SuccCircleView succCircleView2 = SuccCircleView.this;
                succCircleView2.mStrokeWidth = (succCircleView2.mDensity * 2.0f) - ((0.5f * fFloatValue) * SuccCircleView.this.mDensity);
                SuccCircleView.this.mArcSize = (fFloatValue * 300.0f) + 60.0f;
                SuccCircleView.this.invalidate();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xtc.ui.widget.ptrrefresh.header.material.SuccCircleView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SuccCircleView.this.mIsNeedDrawArc = true;
            }
        });
        return valueAnimatorOfFloat;
    }

    public ValueAnimator createHookAnim() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200);
        valueAnimatorOfFloat.setStartDelay(280);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.ptrrefresh.header.material.SuccCircleView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SuccCircleView.this.updateHooKPath(((Float) valueAnimator.getAnimatedValue()).floatValue());
                SuccCircleView.this.invalidate();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xtc.ui.widget.ptrrefresh.header.material.SuccCircleView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SuccCircleView.this.mIsNeedDrawHook = true;
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHooKPath(float f) {
        float fSin = (float) Math.sin(0.7853981633974483d);
        float fCos = (float) Math.cos(0.7853981633974483d);
        float f2 = this.mWidth / 2.0f;
        float f3 = this.mHeight / 2.0f;
        float f4 = this.mHookLeftLen;
        float f5 = f2 - (fCos * f4);
        float f6 = f3 - (fSin * f4);
        float f7 = (f4 + this.mHookRightLen) * f;
        this.mHookPath.reset();
        this.mHookPath.moveTo(f5, f6);
        float f8 = this.mHookLeftLen;
        if (f7 <= f8) {
            this.mHookPath.lineTo(f5 + (fCos * f7), f6 + (fSin * f7));
        } else {
            this.mHookPath.lineTo(f2, f3);
            this.mHookPath.lineTo((fCos * (f7 - f8)) + f2, f3 - (fSin * (f7 - f8)));
        }
    }

    public void setIsNeedDrawHook(boolean z) {
        this.mIsNeedDrawHook = z;
    }

    public void setIsNeedDrawArc(boolean z) {
        this.mIsNeedDrawArc = z;
    }

    public void setRadius(int i) {
        this.mRadius = i;
        invalidate();
    }

    public void setRefreshColor(int i) {
        this.mRefreshColor = i;
        invalidate();
    }

    public void setNormalColor(int i) {
        this.mNormalColor = i;
        invalidate();
    }

    public void setArcSize(float f) {
        if (this.mArcSize == f) {
            return;
        }
        this.mArcSize = f;
        invalidate();
    }
}
