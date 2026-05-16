package com.xtc.ui.widget.slideitemlistview.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import com.xtc.ui.widget.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class SlideMenuComponent extends ViewGroup {
    private static final String TAG = SlideMenuComponent.class.getSimpleName();
    private static final int VELOCITY_THRESHOLD = 600;
    private static boolean isTouching;
    private static SlideMenuComponent mViewCache;
    private boolean isEnableSlide;
    boolean isExpand;
    private boolean isLeftSlide;
    private boolean isRightSlide;
    private boolean isUnMoved;
    private boolean isUserSlided;
    private ValueAnimator mCloseAnim;
    private View mContentView;
    private ValueAnimator mExpandAnim;
    private PointF mFirstP;
    private PointF mLastP;
    private int mLimit;
    private int mMaxVelocity;
    private int mPointerId;
    private int mRightMenuWidths;
    private int mScaleTouchSlop;
    private int mScreenWidth;
    private VelocityTracker mVelocityTracker;

    public SlideMenuComponent(Context context) {
        this(context, null);
    }

    public SlideMenuComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideMenuComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLastP = new PointF();
        this.isUnMoved = true;
        this.mFirstP = new PointF();
        init(context, attributeSet, i);
    }

    public void setEnableSlide(boolean z) {
        this.isEnableSlide = z;
    }

    public boolean isEnableSlide() {
        return this.isEnableSlide;
    }

    public void setLeftSlide(boolean z) {
        this.isLeftSlide = z;
    }

    public boolean isLeftSlide() {
        return this.isLeftSlide;
    }

    public void setRightSlide(boolean z) {
        this.isRightSlide = z;
    }

    public boolean isRightSlide() {
        return this.isRightSlide;
    }

    public static SlideMenuComponent getViewCache() {
        return mViewCache;
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        this.mScreenWidth = ((WindowManager) Objects.requireNonNull(context.getSystemService("window"))).getDefaultDisplay().getWidth();
        this.mScaleTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mMaxVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.isEnableSlide = true;
        this.isLeftSlide = true;
        this.isRightSlide = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.SlideMenuComponent, i, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == R.styleable.SlideMenuComponent_enableSlide) {
                this.isEnableSlide = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == R.styleable.SlideMenuComponent_rightSlide) {
                this.isLeftSlide = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == R.styleable.SlideMenuComponent_leftSlide) {
                this.isLeftSlide = typedArrayObtainStyledAttributes.getBoolean(index, true);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setClickable(true);
        this.mRightMenuWidths = 0;
        int childCount = getChildCount();
        boolean z = View.MeasureSpec.getMode(i2) != 1073741824;
        int measuredWidth = 0;
        int iMax = 0;
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            childAt.setClickable(true);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (z && marginLayoutParams.height == -1) {
                    z2 = true;
                }
                if (i3 > 0) {
                    this.mRightMenuWidths += childAt.getMeasuredWidth();
                } else {
                    this.mContentView = childAt;
                    measuredWidth = childAt.getMeasuredWidth();
                }
            }
        }
        setMeasuredDimension(getPaddingLeft() + getPaddingRight() + measuredWidth, iMax + getPaddingTop() + getPaddingBottom());
        this.mLimit = this.mScreenWidth / 3;
        if (z2) {
            forceUniformHeight(childCount, i);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    private void forceUniformHeight(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                if (marginLayoutParams.height == -1) {
                    int i4 = marginLayoutParams.width;
                    marginLayoutParams.width = childAt.getMeasuredWidth();
                    measureChildWithMargins(childAt, i2, 0, iMakeMeasureSpec, 0);
                    marginLayoutParams.width = i4;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                if (i5 == 0 || this.isLeftSlide) {
                    childAt.layout(paddingLeft, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft, getPaddingTop() + childAt.getMeasuredHeight());
                    int measuredWidth = childAt.getMeasuredWidth();
                    paddingLeft += measuredWidth;
                } else {
                    childAt.layout(paddingLeft2 - childAt.getMeasuredWidth(), getPaddingTop(), paddingLeft2, getPaddingTop() + childAt.getMeasuredHeight());
                    paddingLeft2 -= childAt.getMeasuredWidth();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.isEnableSlide) {
            acquireVelocityTracker(motionEvent);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.isUserSlided = false;
                this.isUnMoved = true;
                if (isTouching) {
                    return false;
                }
                isTouching = true;
                this.mLastP.set(motionEvent.getRawX(), motionEvent.getRawY());
                this.mFirstP.set(motionEvent.getRawX(), motionEvent.getRawY());
                SlideMenuComponent slideMenuComponent = mViewCache;
                if (slideMenuComponent != null) {
                    if (slideMenuComponent != this) {
                        slideMenuComponent.smoothClose();
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.mPointerId = motionEvent.getPointerId(0);
            } else if (action != 1) {
                if (action == 2) {
                    float rawX = this.mLastP.x - motionEvent.getRawX();
                    if (this.mFirstP.x - motionEvent.getRawX() < (-this.mLimit)) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    } else {
                        if (rawX > 10.0f || getScrollX() > 10) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (Math.abs(rawX) > this.mScaleTouchSlop) {
                            this.isUnMoved = false;
                        }
                        if (this.isLeftSlide && rawX > 0.0f) {
                            if (getScrollX() < 0) {
                                scrollTo(0, 0);
                            } else {
                                scrollBy((int) rawX, 0);
                                this.mLastP.set(motionEvent.getRawX(), motionEvent.getRawY());
                                if (!this.isRightSlide) {
                                    return false;
                                }
                            }
                        } else {
                            this.mLastP.set(motionEvent.getRawX(), motionEvent.getRawY());
                            if (!this.isRightSlide && rawX < 0.0f) {
                                return false;
                            }
                        }
                    }
                } else if (action == 3) {
                    if (Math.abs(motionEvent.getRawX() - this.mFirstP.x) > this.mScaleTouchSlop) {
                        this.isUserSlided = true;
                    }
                    velocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
                    float xVelocity = velocityTracker.getXVelocity(this.mPointerId);
                    float rawX2 = this.mFirstP.x - motionEvent.getRawX();
                    if (Math.abs(xVelocity) > 600.0f) {
                        if (xVelocity < -600.0f) {
                            if (this.isLeftSlide && rawX2 > 0.0f) {
                                smoothExpand();
                            }
                        } else if (this.isLeftSlide && rawX2 > 0.0f) {
                            smoothClose();
                        }
                    } else if (Math.abs(getScrollX()) > this.mLimit) {
                        smoothExpand();
                    } else {
                        smoothClose();
                    }
                    releaseVelocityTracker();
                    isTouching = false;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.isEnableSlide) {
            int action = motionEvent.getAction();
            if (action != 1) {
                if (action == 2 && Math.abs(motionEvent.getRawX() - this.mFirstP.x) > this.mScaleTouchSlop) {
                    return true;
                }
            } else {
                if (Math.abs(motionEvent.getRawX() - this.mFirstP.x) > this.mScaleTouchSlop) {
                    return true;
                }
                float rawX = this.mFirstP.x - motionEvent.getRawX();
                if (this.isLeftSlide && rawX > 0.0f && getScrollX() > this.mScaleTouchSlop && motionEvent.getX() < getWidth() - getScrollX()) {
                    if (this.isUnMoved) {
                        smoothClose();
                    }
                    return true;
                }
                if (this.isRightSlide && rawX < 0.0f && (-getScrollX()) > this.mScaleTouchSlop && motionEvent.getX() > (-getScrollX())) {
                    if (this.isUnMoved) {
                        smoothClose();
                    }
                    return true;
                }
                if (this.isUserSlided) {
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void smoothExpand() {
        mViewCache = this;
        View view = this.mContentView;
        if (view != null) {
            view.setLongClickable(false);
        }
        cancelAnim();
        int[] iArr = new int[2];
        iArr[0] = getScrollX();
        iArr[1] = this.isLeftSlide ? this.mRightMenuWidths : -this.mRightMenuWidths;
        this.mExpandAnim = ValueAnimator.ofInt(iArr);
        this.mExpandAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.slideitemlistview.view.SlideMenuComponent.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SlideMenuComponent.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
            }
        });
        this.mExpandAnim.setInterpolator(new OvershootInterpolator());
        this.mExpandAnim.addListener(new AnimatorListenerAdapter() { // from class: com.xtc.ui.widget.slideitemlistview.view.SlideMenuComponent.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SlideMenuComponent.this.isExpand = true;
            }
        });
        this.mExpandAnim.setDuration(300L).start();
    }

    private void cancelAnim() {
        ValueAnimator valueAnimator = this.mCloseAnim;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mCloseAnim.cancel();
        }
        ValueAnimator valueAnimator2 = this.mExpandAnim;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.mExpandAnim.cancel();
    }

    public void smoothClose() {
        mViewCache = null;
        View view = this.mContentView;
        if (view != null) {
            view.setLongClickable(true);
        }
        cancelAnim();
        this.mCloseAnim = ValueAnimator.ofInt(getScrollX(), 0);
        this.mCloseAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.slideitemlistview.view.SlideMenuComponent.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SlideMenuComponent.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
            }
        });
        this.mCloseAnim.setInterpolator(new AccelerateInterpolator());
        this.mCloseAnim.addListener(new AnimatorListenerAdapter() { // from class: com.xtc.ui.widget.slideitemlistview.view.SlideMenuComponent.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SlideMenuComponent.this.isExpand = false;
            }
        });
        this.mCloseAnim.setDuration(300L).start();
    }

    private void acquireVelocityTracker(MotionEvent motionEvent) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    private void releaseVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        SlideMenuComponent slideMenuComponent = mViewCache;
        if (this == slideMenuComponent) {
            slideMenuComponent.smoothClose();
            mViewCache = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean performLongClick() {
        if (Math.abs(getScrollX()) > this.mScaleTouchSlop) {
            return false;
        }
        return super.performLongClick();
    }

    public void quickClose() {
        if (this == mViewCache) {
            cancelAnim();
            mViewCache.scrollTo(0, 0);
            mViewCache = null;
        }
    }
}
