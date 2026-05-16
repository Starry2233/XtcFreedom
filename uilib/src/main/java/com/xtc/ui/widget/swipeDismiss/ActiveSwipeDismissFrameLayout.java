package com.xtc.ui.widget.swipeDismiss;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ActiveSwipeDismissFrameLayout extends SwipeDismissLayout {
    private static final float DEFAULT_INTERPOLATION_FACTOR = 1.5f;
    private static final float TRANSLATION_MIN_ALPHA = 0.5f;
    final int mAnimationTime;
    final ArrayList<Callback> mCallbacks;
    final DecelerateInterpolator mCancelInterpolator;
    final DecelerateInterpolator mCompleteDismissGestureInterpolator;
    final AccelerateInterpolator mDismissInterpolator;
    private final SwipeDismissLayout.OnDismissedListener mOnDismissedListener;
    private final SwipeDismissLayout.OnPreSwipeListener mOnPreSwipeListener;
    private final SwipeDismissLayout.OnSwipeProgressChangedListener mOnSwipeProgressListener;
    boolean mStarted;

    public static abstract class Callback {
        public void onDismissed(ActiveSwipeDismissFrameLayout activeSwipeDismissFrameLayout) {
        }

        boolean onPreSwipeStart(ActiveSwipeDismissFrameLayout activeSwipeDismissFrameLayout, float f, float f2) {
            return true;
        }

        public void onSwipeCanceled(ActiveSwipeDismissFrameLayout activeSwipeDismissFrameLayout) {
        }

        public void onSwipeStarted(ActiveSwipeDismissFrameLayout activeSwipeDismissFrameLayout) {
        }
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout, android.view.View
    public /* bridge */ /* synthetic */ boolean canScrollHorizontally(int i) {
        return super.canScrollHorizontally(i);
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout
    public /* bridge */ /* synthetic */ float getDismissMinDragWidthRatio() {
        return super.getDismissMinDragWidthRatio();
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout
    public /* bridge */ /* synthetic */ boolean isSwipeable() {
        return super.isSwipeable();
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout, android.view.ViewGroup, android.view.ViewParent
    public /* bridge */ /* synthetic */ void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout
    public /* bridge */ /* synthetic */ void setDismissMinDragWidthRatio(float f) {
        super.setDismissMinDragWidthRatio(f);
    }

    @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout
    public /* bridge */ /* synthetic */ void setSwipeable(boolean z) {
        super.setSwipeable(z);
    }

    public ActiveSwipeDismissFrameLayout(Context context) {
        this(context, null, 0);
    }

    public ActiveSwipeDismissFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActiveSwipeDismissFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOnPreSwipeListener = new MyOnPreSwipeListener();
        this.mOnDismissedListener = new MyOnDismissedListener();
        this.mOnSwipeProgressListener = new MyOnSwipeProgressChangedListener();
        this.mCallbacks = new ArrayList<>();
        setOnPreSwipeListener(this.mOnPreSwipeListener);
        setOnDismissedListener(this.mOnDismissedListener);
        setOnSwipeProgressChangedListener(this.mOnSwipeProgressListener);
        this.mAnimationTime = getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.mCancelInterpolator = new DecelerateInterpolator(1.5f);
        this.mDismissInterpolator = new AccelerateInterpolator(1.5f);
        this.mCompleteDismissGestureInterpolator = new DecelerateInterpolator(1.5f);
    }

    public void addCallback(Callback callback) {
        if (callback == null) {
            throw new NullPointerException("addCallback called with null callback");
        }
        this.mCallbacks.add(callback);
    }

    public void removeCallback(Callback callback) {
        if (callback == null) {
            throw new NullPointerException("removeCallback called with null callback");
        }
        if (!this.mCallbacks.remove(callback)) {
            throw new IllegalStateException("removeCallback called with nonexistent callback");
        }
    }

    void resetTranslationAndAlpha() {
        animate().cancel();
        setTranslationX(0.0f);
        setAlpha(1.0f);
        this.mStarted = false;
    }

    private final class MyOnPreSwipeListener implements SwipeDismissLayout.OnPreSwipeListener {
        MyOnPreSwipeListener() {
        }

        @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout.OnPreSwipeListener
        public boolean onPreSwipe(SwipeDismissLayout swipeDismissLayout, float f, float f2) {
            Iterator<Callback> it = ActiveSwipeDismissFrameLayout.this.mCallbacks.iterator();
            while (it.hasNext()) {
                if (!it.next().onPreSwipeStart(ActiveSwipeDismissFrameLayout.this, f, f2)) {
                    return false;
                }
            }
            return true;
        }
    }

    private final class MyOnDismissedListener implements SwipeDismissLayout.OnDismissedListener {
        MyOnDismissedListener() {
        }

        @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout.OnDismissedListener
        public void onDismissed(SwipeDismissLayout swipeDismissLayout) {
            if (Build.VERSION.SDK_INT >= 22) {
                ActiveSwipeDismissFrameLayout.this.animate().translationX(ActiveSwipeDismissFrameLayout.this.getWidth()).alpha(0.0f).setDuration(ActiveSwipeDismissFrameLayout.this.mAnimationTime).setInterpolator(ActiveSwipeDismissFrameLayout.this.mStarted ? ActiveSwipeDismissFrameLayout.this.mCompleteDismissGestureInterpolator : ActiveSwipeDismissFrameLayout.this.mDismissInterpolator).withEndAction(new Runnable() { // from class: com.xtc.ui.widget.swipeDismiss.ActiveSwipeDismissFrameLayout.MyOnDismissedListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (int size = ActiveSwipeDismissFrameLayout.this.mCallbacks.size() - 1; size >= 0; size--) {
                            ActiveSwipeDismissFrameLayout.this.mCallbacks.get(size).onDismissed(ActiveSwipeDismissFrameLayout.this);
                        }
                        ActiveSwipeDismissFrameLayout.this.resetTranslationAndAlpha();
                    }
                });
            }
        }
    }

    private final class MyOnSwipeProgressChangedListener implements SwipeDismissLayout.OnSwipeProgressChangedListener {
        MyOnSwipeProgressChangedListener() {
        }

        @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout.OnSwipeProgressChangedListener
        public void onSwipeProgressChanged(SwipeDismissLayout swipeDismissLayout, float f, float f2) {
            ActiveSwipeDismissFrameLayout.this.setTranslationX(f2);
            ActiveSwipeDismissFrameLayout.this.setAlpha(1.0f - (f * 0.5f));
            if (ActiveSwipeDismissFrameLayout.this.mStarted) {
                return;
            }
            for (int size = ActiveSwipeDismissFrameLayout.this.mCallbacks.size() - 1; size >= 0; size--) {
                ActiveSwipeDismissFrameLayout.this.mCallbacks.get(size).onSwipeStarted(ActiveSwipeDismissFrameLayout.this);
            }
            ActiveSwipeDismissFrameLayout.this.mStarted = true;
        }

        @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout.OnSwipeProgressChangedListener
        public void onSwipeCanceled(SwipeDismissLayout swipeDismissLayout) {
            ActiveSwipeDismissFrameLayout activeSwipeDismissFrameLayout = ActiveSwipeDismissFrameLayout.this;
            activeSwipeDismissFrameLayout.mStarted = false;
            activeSwipeDismissFrameLayout.animate().translationX(0.0f).alpha(1.0f).setDuration(ActiveSwipeDismissFrameLayout.this.mAnimationTime).setInterpolator(ActiveSwipeDismissFrameLayout.this.mCancelInterpolator).withEndAction(new Runnable() { // from class: com.xtc.ui.widget.swipeDismiss.ActiveSwipeDismissFrameLayout.MyOnSwipeProgressChangedListener.1
                @Override // java.lang.Runnable
                public void run() {
                    for (int size = ActiveSwipeDismissFrameLayout.this.mCallbacks.size() - 1; size >= 0; size--) {
                        ActiveSwipeDismissFrameLayout.this.mCallbacks.get(size).onSwipeCanceled(ActiveSwipeDismissFrameLayout.this);
                    }
                    ActiveSwipeDismissFrameLayout.this.resetTranslationAndAlpha();
                }
            });
        }
    }
}
