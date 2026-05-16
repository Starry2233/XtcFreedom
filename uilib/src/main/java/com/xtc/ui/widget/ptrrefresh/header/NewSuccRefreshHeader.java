package com.xtc.ui.widget.ptrrefresh.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.ptrrefresh.header.material.SuccCircleView;
import com.xtc.ui.widget.ptrrefresh.indicator.Indicator;
import com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class NewSuccRefreshHeader extends FrameLayout implements UIRefreshHandler {
    private static final int ARC_END_Y = 55;
    private static final int ARC_START_Y = 25;
    private static final String TAG = "NewSuccRefreshHeader";
    private static final int VIEW_TRANS_X = 31;
    private float mEndArcY;
    private boolean mIsRefreshSuccess;
    private int mNormalColor;
    private int mRefreshColor;
    private float mStartArcY;
    private AnimatorSet mSuccAnimSet;
    private SuccCircleView mSuccCircleView;
    private TextView mSuccTv;
    private int mTextColor;
    private float mViewTransX;

    public NewSuccRefreshHeader(Context context) {
        super(context);
        this.mIsRefreshSuccess = false;
        initView();
    }

    public NewSuccRefreshHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsRefreshSuccess = false;
        initView();
    }

    public NewSuccRefreshHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsRefreshSuccess = false;
        initView();
    }

    private void initView() {
        this.mTextColor = -1;
        this.mNormalColor = 855638015;
        this.mRefreshColor = -1;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.new_succ_refresh_header, this);
        float f = getResources().getDisplayMetrics().density;
        this.mStartArcY = 25.0f * f;
        this.mEndArcY = 55.0f * f;
        this.mViewTransX = f * 31.0f;
        this.mSuccTv = (TextView) viewInflate.findViewById(R.id.succ_text_view);
        this.mSuccCircleView = (SuccCircleView) viewInflate.findViewById(R.id.succ_circle_view);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandler
    public void onUIReset(BaseFrameLayout baseFrameLayout) {
        cancelAnim();
        resetUI();
    }

    private void resetUI() {
        this.mSuccCircleView.setArcSize(0.0f);
        this.mSuccTv.setTranslationX(0.0f);
        this.mSuccCircleView.setTranslationX(0.0f);
        this.mSuccCircleView.resetCircle();
        this.mSuccTv.setVisibility(8);
        this.mSuccCircleView.setVisibility(8);
        setColors(this.mRefreshColor, this.mNormalColor, this.mTextColor);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandler
    public void onUIRefreshPrepare(BaseFrameLayout baseFrameLayout) {
        LogUtil.d(TAG, "onUIRefreshPrepare");
        this.mSuccTv.setVisibility(8);
        this.mSuccCircleView.setVisibility(0);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandler
    public void onUIRefreshComplete(BaseFrameLayout baseFrameLayout, boolean z) {
        LogUtil.d(TAG, "onUIRefreshComplete isSuccess = " + z);
        this.mIsRefreshSuccess = z;
        if (!this.mIsRefreshSuccess || isSuccAnimRunning()) {
            return;
        }
        this.mSuccCircleView.setVisibility(0);
        startSuccRefreshAnim();
    }

    @Override // com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandler
    public void onUIRefreshBegin(BaseFrameLayout baseFrameLayout) {
        LogUtil.d(TAG, "onUIRefreshBegin");
    }

    @Override // com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandler
    public void onUIPositionChange(BaseFrameLayout baseFrameLayout, boolean z, byte b, Indicator indicator) {
        indicator.getHeaderHeight();
        int currentPosY = indicator.getCurrentPosY();
        if (!z || b != 2) {
            if (z || b != 3) {
                return;
            }
            this.mSuccCircleView.startLoadingAnim();
            return;
        }
        float f = currentPosY;
        float f2 = this.mStartArcY;
        if (f < f2) {
            this.mSuccCircleView.setIsNeedDrawArc(false);
            this.mSuccCircleView.setIsNeedDrawHook(false);
            return;
        }
        float f3 = this.mEndArcY;
        if (f < f3) {
            this.mSuccCircleView.setIsNeedDrawArc(true);
            this.mSuccCircleView.setIsNeedDrawHook(false);
            this.mSuccCircleView.setArcSize(((f - f2) * 360.0f) / (f3 - f2));
            return;
        }
        if (f3 < f) {
            this.mSuccCircleView.setIsNeedDrawArc(true);
            this.mSuccCircleView.setIsNeedDrawHook(false);
            this.mSuccCircleView.setArcSize(360.0f);
        }
    }

    private void startSuccRefreshAnim() {
        cancelAnim();
        ValueAnimator valueAnimatorCreateCircleAnim = this.mSuccCircleView.createCircleAnim();
        ValueAnimator valueAnimatorCreateHookAnim = this.mSuccCircleView.createHookAnim();
        ValueAnimator valueAnimatorCreateTransAnim = createTransAnim();
        ObjectAnimator objectAnimatorCreateRefreshAlphaAnim = createRefreshAlphaAnim();
        this.mSuccAnimSet = new AnimatorSet();
        this.mSuccAnimSet.playTogether(valueAnimatorCreateCircleAnim, valueAnimatorCreateHookAnim, valueAnimatorCreateTransAnim, objectAnimatorCreateRefreshAlphaAnim);
        this.mSuccAnimSet.start();
    }

    private boolean isSuccAnimRunning() {
        AnimatorSet animatorSet = this.mSuccAnimSet;
        return animatorSet != null && animatorSet.isRunning();
    }

    public void cancelAnim() {
        this.mSuccCircleView.cancelAnim();
        AnimatorSet animatorSet = this.mSuccAnimSet;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.mSuccAnimSet = null;
        }
    }

    private ValueAnimator createTransAnim() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(320);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.ptrrefresh.header.NewSuccRefreshHeader.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = (-NewSuccRefreshHeader.this.mViewTransX) * ((Float) valueAnimator.getAnimatedValue()).floatValue();
                NewSuccRefreshHeader.this.mSuccTv.setTranslationX(fFloatValue);
                NewSuccRefreshHeader.this.mSuccCircleView.setTranslationX(fFloatValue);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ObjectAnimator createRefreshAlphaAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mSuccTv, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200);
        objectAnimatorOfFloat.setStartDelay(360);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xtc.ui.widget.ptrrefresh.header.NewSuccRefreshHeader.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                NewSuccRefreshHeader.this.mSuccTv.setVisibility(0);
            }
        });
        return objectAnimatorOfFloat;
    }

    public void setColors(int i, int i2, int i3) {
        this.mTextColor = i3;
        this.mNormalColor = i2;
        this.mRefreshColor = i;
        this.mSuccTv.setTextColor(i3);
        this.mSuccCircleView.setRefreshColor(i);
        this.mSuccCircleView.setNormalColor(i2);
    }
}
