package com.xtc.ui.widget.scalablecontainer;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.SpringAnimationUtils;
import com.xtc.ui.widget.util.ViewUtils;
import com.xtc.wear.widget.scrollable.WearableScrollView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppScrollView extends WearableScrollView {
    public static final float DEFAULT_TOUCH_DRAG_MOVE_RATIO = 1.5f;
    private static final int DRAG_SIDE_END = 2;
    private static final int DRAG_SIDE_START = 1;
    public static final int OVER_SCROLLING_STATE = 1;
    public static final int OVER_SCROLL_FLING_CHECKING = 3;
    public static final int OVER_SCROLL_FLING_ING = 4;
    public static final int OVER_SCROLL_STATE_BACKING = 2;
    public static final int OVER_SCROLL_STATE_IDLE = 0;
    public static final float RESET_SCALE = 1.0f;
    public static final float START_SCALE = 0.8f;
    private static final String TAG = "AppScrollView";
    public static final int TYPE_DRAG_OVER_BACK = 1;
    public static final int TYPE_FLING_BACK = 0;
    private SpringAnimation anim;
    private List<View> animScaleViews;
    private DynamicAnimation.OnAnimationEndListener animationEndListener;
    float dy;
    private boolean enableEnd;
    private boolean enableStart;
    private int flingOverScrollState;
    private float flingVelocityY;
    private boolean isAnimScale;
    private long lastTrackTime;
    private int lastY;
    private int overScrollState;
    private int startDragSide;
    private int startPointId;

    public AppScrollView(Context context) {
        this(context, null);
    }

    public AppScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.overScrollState = 0;
        this.flingOverScrollState = 0;
        this.enableStart = true;
        this.enableEnd = true;
        this.dy = 0.0f;
        this.animationEndListener = new DynamicAnimation.OnAnimationEndListener() { // from class: com.xtc.ui.widget.scalablecontainer.AppScrollView.2
            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                AppScrollView.this.overScrollState = 0;
                AppScrollView.this.flingOverScrollState = 0;
            }
        };
        setOverScrollMode(2);
        setEdgeOverScrollEnabled(true);
        this.isAnimScale = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AppScrollView, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.isAnimScale = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppScrollView_asv_anim_scale, true);
            setEnableStart(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppNestedScrollView_ansv_enable_start, true));
            setEnableEnd(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppNestedScrollView_ansv_enable_end, true));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (this.isAnimScale) {
            View childAt = getChildAt(0);
            if (childAt instanceof ViewGroup) {
                setAnimScaleViews(collectChildren((ViewGroup) childAt));
            }
        }
    }

    public void setAnimScale(boolean z) {
        this.isAnimScale = z;
    }

    public boolean isEnableStart() {
        return this.enableStart;
    }

    public void setEnableStart(boolean z) {
        this.enableStart = z;
        updateEdgeOverScrollDirection();
    }

    public boolean isEnableEnd() {
        return this.enableEnd;
    }

    public void setEnableEnd(boolean z) {
        this.enableEnd = z;
        updateEdgeOverScrollDirection();
    }

    private void updateEdgeOverScrollDirection() {
        int i = this.enableStart ? 1 : 0;
        if (this.enableEnd) {
            i |= 2;
        }
        setEdgeOverScrollDirection(i);
    }

    public void setAnimScaleViews(List<View> list) {
        this.animScaleViews = list;
        post(new Runnable() { // from class: com.xtc.ui.widget.scalablecontainer.AppScrollView.1
            @Override // java.lang.Runnable
            public void run() {
                AppScrollView.this.scaleVerticalChildView();
            }
        });
    }

    private boolean hasChild() {
        return getChildCount() != 0;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.isAnimScale || this.animScaleViews == null) {
            return;
        }
        scaleVerticalChildView();
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        doScrollChanged(i2);
    }

    private void doScrollChanged(int i) {
        if (hasChild()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.lastTrackTime;
            int scrollY = getScrollY();
            if (scrollY != this.lastY && j > 0) {
                this.flingVelocityY = ((scrollY - r4) * 1000.0f) / j;
                this.lastY = scrollY;
                this.lastTrackTime = jCurrentTimeMillis;
            }
            if (this.flingOverScrollState == 3) {
                float translationY = getChildAt(0).getTranslationY();
                boolean zIsInAbsoluteStart = ViewUtils.isInAbsoluteStart(this, 1);
                boolean zIsInAbsoluteEnd = ViewUtils.isInAbsoluteEnd(this, 1);
                if ((zIsInAbsoluteStart && this.enableStart && this.flingVelocityY < 0.0f) || (zIsInAbsoluteEnd && this.enableEnd && this.flingVelocityY > 0.0f)) {
                    this.flingOverScrollState = 4;
                    float f = ((-this.flingVelocityY) * 1.0f) / 2.0f;
                    createAnimIfNeed(0);
                    this.anim.setStartVelocity(f);
                    this.anim.animateToFinalPosition(0.0f);
                } else if ((zIsInAbsoluteStart || zIsInAbsoluteEnd) && translationY != 0.0f) {
                    this.flingOverScrollState = 4;
                    createAnimIfNeed(0);
                    this.anim.animateToFinalPosition(0.0f);
                }
            }
            if (!this.isAnimScale || this.animScaleViews == null) {
                return;
            }
            scaleVerticalChildView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scaleVerticalChildView() {
        int scrollY = getScrollY();
        int measuredHeight = getMeasuredHeight();
        for (View view : this.animScaleViews) {
            if (view.getVisibility() == 0) {
                int top = view.getTop();
                int bottom = view.getBottom();
                int height = view.getHeight();
                int width = view.getWidth();
                int i = scrollY + measuredHeight;
                if (bottom >= scrollY && top <= i) {
                    int i2 = (bottom <= i || top >= i) ? height : i - top;
                    if (height != 0) {
                        float f = ((i2 * 0.19999999f) / height) + 0.8f;
                        if (Float.isNaN(f)) {
                            f = 0.8f;
                        }
                        view.setPivotX(width / 2.0f);
                        view.setPivotY(0.0f);
                        view.setScaleX(f);
                        view.setScaleY(f);
                    }
                }
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.dy = motionEvent.getY();
        }
        if (getScrollY() == 0 && !canScrollVertically(1)) {
            float fAbs = Math.abs(motionEvent.getY() - this.dy);
            if (motionEvent.getAction() == 2 && fAbs > 20.0f) {
                Log.d(TAG, "onInterceptTouchEvent: 拦截 move 事件，diffY=" + fAbs);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    @Override // com.xtc.wear.widget.scrollable.WearableScrollView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.scalablecontainer.AppScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    private void finishOverScroll() {
        this.overScrollState = 2;
        createAnimIfNeed(1);
        this.anim.setStartVelocity(0.0f).animateToFinalPosition(0.0f);
    }

    private void createAnimIfNeed(int i) {
        if (this.anim == null) {
            View childAt = getChildAt(0);
            this.anim = new SpringAnimation(childAt, (FloatPropertyCompat<View>) SpringAnimationUtils.FLOAT_PROPERTY_TRANSLATION_Y).setSpring(new SpringForce().setDampingRatio(1.0f).setStiffness(115.0f));
            this.anim.addEndListener(this.animationEndListener);
        }
        SpringForce spring = this.anim.getSpring();
        if (i == 0) {
            spring.setStiffness(115.0f);
        }
        if (i == 1) {
            spring.setStiffness(200.0f);
        }
    }

    private List<View> collectChildren(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            arrayList.add(viewGroup.getChildAt(i));
        }
        return arrayList;
    }
}
