package com.xtc.ui.widget.toggleswitch;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.UiCommonUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SwitchButton extends View implements Checkable {
    private final int ANIMATE_STATE_DRAGGING;
    private final int ANIMATE_STATE_NONE;
    private final int ANIMATE_STATE_PENDING_DRAG;
    private final int ANIMATE_STATE_PENDING_RESET;
    private final int ANIMATE_STATE_PENDING_SETTLE;
    private final int ANIMATE_STATE_SWITCH;
    private ViewState afterState;
    private int animateState;
    private Animator.AnimatorListener animatorListener;
    private ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
    private final ArgbEvaluator argbEvaluator;
    private int background;
    private ViewState beforeState;
    private int borderWidth;
    private float bottom;
    private float buttonBottomMargin;
    private float buttonMaxX;
    private float buttonMinX;
    private float buttonRadius;
    private float buttonTopMargin;
    private float centerX;
    private float centerY;
    private int checkedColor;
    private Paint circlePaint;
    private boolean enableAnimationEffect;
    private boolean enableShadowEffect;
    private float height;
    private boolean isChecked;
    private boolean isTouchingDown;
    private boolean isUiInitialize;
    private float left;
    private int mDefaultHeight;
    private int mDefaultWidth;
    private OnToggleListener mOnToggleListener;
    private OnCheckedChangeListener onCheckedChangeListener;
    private Runnable postPendingDrag;
    private RectF rect;
    private float right;
    private Paint roundPaint;
    private int shadowColor;
    private int shadowOffset;
    private int shadowRadius;
    private float top;
    private long touchDownTime;
    private int uncheckColor;
    private ValueAnimator valueAnimator;
    private float viewRadius;
    private ViewState viewState;
    private float width;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(SwitchButton switchButton, boolean z);
    }

    public interface OnToggleListener {
        void onToggle(SwitchButton switchButton);
    }

    private static class ViewState {
        int checkStateColor;
        float circleX;
        float radius;

        ViewState() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void copy(ViewState viewState) {
            this.circleX = viewState.circleX;
            this.checkStateColor = viewState.checkStateColor;
            this.radius = viewState.radius;
        }
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.onCheckedChangeListener = onCheckedChangeListener;
    }

    @Deprecated
    public void setOnToggleListener(OnToggleListener onToggleListener) {
        this.mOnToggleListener = onToggleListener;
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ANIMATE_STATE_NONE = 0;
        this.ANIMATE_STATE_PENDING_DRAG = 1;
        this.ANIMATE_STATE_DRAGGING = 2;
        this.ANIMATE_STATE_PENDING_RESET = 3;
        this.ANIMATE_STATE_PENDING_SETTLE = 4;
        this.ANIMATE_STATE_SWITCH = 5;
        this.rect = new RectF();
        this.animateState = 0;
        this.argbEvaluator = new ArgbEvaluator();
        this.isTouchingDown = false;
        this.isUiInitialize = false;
        this.postPendingDrag = new Runnable() { // from class: com.xtc.ui.widget.toggleswitch.SwitchButton.1
            @Override // java.lang.Runnable
            public void run() {
                if (SwitchButton.this.isAnimating()) {
                    return;
                }
                SwitchButton.this.pendingDragState();
            }
        };
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.toggleswitch.SwitchButton.2
            /* JADX WARN: Removed duplicated region for block: B:16:0x00a2  */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onAnimationUpdate(android.animation.ValueAnimator r6) {
                /*
                    Method dump skipped, instruction units count: 296
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.toggleswitch.SwitchButton.AnonymousClass2.onAnimationUpdate(android.animation.ValueAnimator):void");
            }
        };
        this.animatorListener = new Animator.AnimatorListener() { // from class: com.xtc.ui.widget.toggleswitch.SwitchButton.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                int i2 = SwitchButton.this.animateState;
                if (i2 != 0) {
                    if (i2 == 1) {
                        SwitchButton.this.animateState = 2;
                        SwitchButton.this.viewState.radius = SwitchButton.this.viewRadius;
                        SwitchButton.this.postInvalidate();
                        return;
                    }
                    if (i2 != 2) {
                        if (i2 == 3) {
                            SwitchButton.this.animateState = 0;
                            SwitchButton.this.postInvalidate();
                        } else if (i2 == 4) {
                            SwitchButton.this.animateState = 0;
                            SwitchButton.this.postInvalidate();
                        } else {
                            if (i2 != 5) {
                                return;
                            }
                            SwitchButton.this.animateState = 0;
                            SwitchButton.this.postInvalidate();
                        }
                    }
                }
            }
        };
        init(context, attributeSet);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(0, 0, 0, 0);
    }

    private void init(Context context, AttributeSet attributeSet) {
        Resources resources = context.getResources();
        this.mDefaultWidth = (int) resources.getDimension(R.dimen.item_click_scale_switch_width);
        this.mDefaultHeight = (int) resources.getDimension(R.dimen.item_click_scale_switch_height);
        this.buttonBottomMargin = (int) resources.getDimension(R.dimen.item_click_scale_switch_margin);
        this.buttonTopMargin = (int) resources.getDimension(R.dimen.item_click_scale_switch_margin);
        TypedArray typedArrayObtainStyledAttributes = attributeSet != null ? context.obtainStyledAttributes(attributeSet, R.styleable.SwitchButton) : null;
        this.enableShadowEffect = optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_enable_shadow_effect, false);
        this.shadowRadius = optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_shadow_radius, UiCommonUtil.dp2Px(getContext(), 2.5f));
        this.shadowOffset = optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_shadow_offset, UiCommonUtil.dp2Px(getContext(), 1.5f));
        this.shadowColor = optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_shadow_color, -16777216);
        this.uncheckColor = optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_uncheck_color, UiCommonUtil.getColor(getContext(), R.color.color_9ca0a9));
        this.checkedColor = optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_checked_color, UiCommonUtil.getColor(getContext(), R.color.color_00de71));
        this.background = optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_background_color, UiCommonUtil.getColor(getContext(), R.color.color_9ca0a9));
        this.borderWidth = optPixelSize(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_border_width, UiCommonUtil.dp2Px(getContext(), 0.0f));
        int iOptColor = optColor(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_circle_button_color, UiCommonUtil.getColor(getContext(), R.color.color_ffffff));
        int iOptInt = optInt(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_animation_duration, 300);
        this.enableAnimationEffect = optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_enable_animation_effect, false);
        this.isChecked = optBoolean(typedArrayObtainStyledAttributes, R.styleable.SwitchButton_enable_checked, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.roundPaint = new Paint(1);
        this.circlePaint = new Paint(1);
        this.circlePaint.setColor(iOptColor);
        if (this.enableShadowEffect) {
            this.circlePaint.setShadowLayer(this.shadowRadius, 0.0f, this.shadowOffset, this.shadowColor);
        }
        this.viewState = new ViewState();
        this.beforeState = new ViewState();
        this.afterState = new ViewState();
        this.valueAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.valueAnimator.setDuration(iOptInt);
        this.valueAnimator.setRepeatCount(0);
        this.valueAnimator.addUpdateListener(this.animatorUpdateListener);
        this.valueAnimator.addListener(this.animatorListener);
        super.setClickable(true);
        setPadding(0, 0, 0, 0);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(this.mDefaultWidth, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.mDefaultHeight, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.enableShadowEffect) {
            this.shadowRadius = 0;
            this.shadowOffset = 0;
        }
        float fMax = Math.max(this.shadowRadius + this.shadowOffset, this.borderWidth);
        this.mDefaultHeight = i2;
        this.mDefaultWidth = i;
        float f = i2;
        float f2 = 2.0f * fMax;
        this.height = f - f2;
        float f3 = i;
        this.width = f3 - f2;
        this.viewRadius = this.height * 0.5f;
        float f4 = this.viewRadius;
        this.buttonRadius = ((f4 - f2) - this.buttonBottomMargin) - this.buttonTopMargin;
        this.left = fMax;
        this.top = fMax;
        this.right = f3 - fMax;
        this.bottom = f - fMax;
        float f5 = this.left;
        float f6 = this.right;
        this.centerX = (f5 + f6) * 0.5f;
        this.centerY = (this.top + this.bottom) * 0.5f;
        this.buttonMinX = f5 + f4;
        this.buttonMaxX = f6 - f4;
        if (isChecked()) {
            setCheckedViewState(this.viewState);
        } else {
            setUncheckViewState(this.viewState);
        }
        this.isUiInitialize = true;
        postInvalidate();
    }

    private void setUncheckViewState(ViewState viewState) {
        viewState.radius = 0.0f;
        viewState.checkStateColor = this.uncheckColor;
        viewState.circleX = this.buttonMinX;
        OnCheckedChangeListener onCheckedChangeListener = this.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, false);
        }
    }

    private void setCheckedViewState(ViewState viewState) {
        viewState.radius = this.viewRadius;
        viewState.checkStateColor = this.checkedColor;
        viewState.circleX = this.buttonMaxX;
        OnCheckedChangeListener onCheckedChangeListener = this.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, true);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.roundPaint.setStyle(Paint.Style.FILL);
        this.roundPaint.setColor(this.viewState.checkStateColor);
        this.roundPaint.setStrokeWidth(this.borderWidth);
        drawRoundRect(canvas, this.left, this.top, this.right, this.bottom, this.viewRadius, this.roundPaint);
        drawCircleButton(canvas, this.viewState.circleX, this.centerY);
    }

    private void drawRoundRect(Canvas canvas, float f, float f2, float f3, float f4, float f5, Paint paint) {
        if (Build.VERSION.SDK_INT >= 21) {
            canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
        } else {
            this.rect.set(f, f2, f3, f4);
            canvas.drawRoundRect(this.rect, f5, f5, paint);
        }
    }

    private void drawCircleButton(Canvas canvas, float f, float f2) {
        canvas.drawCircle(f, f2, this.buttonRadius, this.circlePaint);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z == isChecked()) {
            return;
        }
        toggle(this.enableAnimationEffect);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.isChecked;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        toggle(true);
        OnToggleListener onToggleListener = this.mOnToggleListener;
        if (onToggleListener != null) {
            onToggleListener.onToggle(this);
        }
    }

    private void toggle(boolean z) {
        if (isEnabled()) {
            boolean z2 = this.isChecked;
            if (!this.isUiInitialize) {
                this.isChecked = !z2;
                return;
            }
            if (this.valueAnimator.isRunning()) {
                this.valueAnimator.cancel();
            }
            if (!this.enableAnimationEffect || !z) {
                this.isChecked = !z2;
                if (this.isChecked) {
                    setCheckedViewState(this.viewState);
                } else {
                    setUncheckViewState(this.viewState);
                }
                postInvalidate();
                return;
            }
            this.animateState = 5;
            this.beforeState.copy(this.viewState);
            this.isChecked = !z2;
            if (this.isChecked) {
                setCheckedViewState(this.afterState);
            } else {
                setUncheckViewState(this.afterState);
            }
            this.valueAnimator.start();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.isTouchingDown = true;
            this.touchDownTime = System.currentTimeMillis();
            removeCallbacks(this.postPendingDrag);
            postDelayed(this.postPendingDrag, 100L);
        } else if (actionMasked == 1) {
            this.isTouchingDown = false;
            removeCallbacks(this.postPendingDrag);
            if (System.currentTimeMillis() - this.touchDownTime <= 300) {
                toggle();
            } else if (isDragState()) {
                boolean z = Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / ((float) getWidth()))) > 0.5f;
                if (z == isChecked()) {
                    pendingCancelDragState();
                } else {
                    this.isChecked = z;
                    pendingSettleState();
                    OnToggleListener onToggleListener = this.mOnToggleListener;
                    if (onToggleListener != null) {
                        onToggleListener.onToggle(this);
                    }
                }
            } else if (isPendingDragState()) {
                pendingCancelDragState();
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX();
            if (isPendingDragState()) {
                float fMax = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                ViewState viewState = this.viewState;
                float f = this.buttonMinX;
                viewState.circleX = f + ((this.buttonMaxX - f) * fMax);
            } else if (isDragState()) {
                float fMax2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                ViewState viewState2 = this.viewState;
                float f2 = this.buttonMinX;
                viewState2.circleX = f2 + ((this.buttonMaxX - f2) * fMax2);
                viewState2.checkStateColor = ((Integer) this.argbEvaluator.evaluate(fMax2, Integer.valueOf(this.uncheckColor), Integer.valueOf(this.checkedColor))).intValue();
                postInvalidate();
            }
        } else if (actionMasked == 3) {
            this.isTouchingDown = false;
            removeCallbacks(this.postPendingDrag);
            if (isPendingDragState() || isDragState()) {
                pendingCancelDragState();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAnimating() {
        return this.animateState != 0;
    }

    private boolean isPendingDragState() {
        int i = this.animateState;
        return i == 1 || i == 3;
    }

    private boolean isDragState() {
        return this.animateState == 2;
    }

    @Deprecated
    public void setEnableShadowEffect(boolean z) {
        if (this.enableShadowEffect == z) {
            return;
        }
        this.enableShadowEffect = z;
        if (this.enableShadowEffect) {
            this.circlePaint.setShadowLayer(this.shadowRadius, 0.0f, this.shadowOffset, this.shadowColor);
        } else {
            this.circlePaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    @Deprecated
    public void setEnableAnimationEffect(boolean z) {
        this.enableAnimationEffect = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pendingDragState() {
        if (!isAnimating() && this.isTouchingDown) {
            if (this.valueAnimator.isRunning()) {
                this.valueAnimator.cancel();
            }
            this.animateState = 1;
            this.beforeState.copy(this.viewState);
            this.afterState.copy(this.viewState);
            if (isChecked()) {
                ViewState viewState = this.afterState;
                viewState.checkStateColor = this.checkedColor;
                viewState.circleX = this.buttonMaxX;
            } else {
                ViewState viewState2 = this.afterState;
                viewState2.checkStateColor = this.uncheckColor;
                viewState2.circleX = this.buttonMinX;
                viewState2.radius = this.viewRadius;
            }
            this.valueAnimator.start();
        }
    }

    private void pendingCancelDragState() {
        if (isDragState() || isPendingDragState()) {
            if (this.valueAnimator.isRunning()) {
                this.valueAnimator.cancel();
            }
            this.animateState = 3;
            this.beforeState.copy(this.viewState);
            if (isChecked()) {
                setCheckedViewState(this.afterState);
            } else {
                setUncheckViewState(this.afterState);
            }
            this.valueAnimator.start();
        }
    }

    private void pendingSettleState() {
        if (this.valueAnimator.isRunning()) {
            this.valueAnimator.cancel();
        }
        this.animateState = 4;
        this.beforeState.copy(this.viewState);
        if (isChecked()) {
            setCheckedViewState(this.afterState);
        } else {
            setUncheckViewState(this.afterState);
        }
        this.valueAnimator.start();
    }

    private int optInt(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getInt(i, i2);
    }

    private int optPixelSize(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getDimensionPixelOffset(i, i2);
    }

    private int optColor(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getColor(i, i2);
    }

    private boolean optBoolean(TypedArray typedArray, int i, boolean z) {
        return typedArray == null ? z : typedArray.getBoolean(i, z);
    }
}
