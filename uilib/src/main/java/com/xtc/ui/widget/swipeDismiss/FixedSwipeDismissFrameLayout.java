package com.xtc.ui.widget.swipeDismiss;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FixedSwipeDismissFrameLayout extends SwipeDismissLayout {
    final ArrayList<Callback> mCallbacks;

    public static abstract class Callback {
        public void onDismissed(FixedSwipeDismissFrameLayout fixedSwipeDismissFrameLayout) {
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

    public FixedSwipeDismissFrameLayout(Context context) {
        this(context, null, 0);
    }

    public FixedSwipeDismissFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FixedSwipeDismissFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCallbacks = new ArrayList<>();
        setOnDismissedListener(new MyOnDismissedListener());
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

    private final class MyOnDismissedListener implements SwipeDismissLayout.OnDismissedListener {
        MyOnDismissedListener() {
        }

        @Override // com.xtc.ui.widget.swipeDismiss.SwipeDismissLayout.OnDismissedListener
        public void onDismissed(SwipeDismissLayout swipeDismissLayout) {
            for (int size = FixedSwipeDismissFrameLayout.this.mCallbacks.size() - 1; size >= 0; size--) {
                FixedSwipeDismissFrameLayout.this.mCallbacks.get(size).onDismissed(FixedSwipeDismissFrameLayout.this);
            }
        }
    }
}
