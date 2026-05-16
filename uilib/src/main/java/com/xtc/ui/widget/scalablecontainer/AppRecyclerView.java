package com.xtc.ui.widget.scalablecontainer;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.SystemClock;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.recyclerview.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.ViewUtils;
import com.xtc.wear.widget.scrollable.WearableRecyclerView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class AppRecyclerView extends WearableRecyclerView {
    public static final long FLING_CALCULATE_INTERVAL = 30;
    public static final float OVER_TRANSLATION_RATIO = 2.0f;
    private static final FloatPropertyCompat<AppRecyclerView> PROPERTY_OVER_TRANSLATION_Y = new FloatPropertyCompat<AppRecyclerView>("overTranslationY") { // from class: com.xtc.ui.widget.scalablecontainer.AppRecyclerView.1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(AppRecyclerView appRecyclerView) {
            return appRecyclerView.getOverTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(AppRecyclerView appRecyclerView, float f) {
            appRecyclerView.setOverTranslationY((int) f);
        }
    };
    private static final String TAG = "AppRecyclerView";
    private Set<View> animChildren;
    private SpringAnimation animation;
    private boolean enableEnd;
    private boolean enableStart;
    private int flingVelocityY;
    private boolean forbidEdgeDrag;
    private boolean isAvailable;
    private long lastScrollTime;
    private int lastScrollY;
    private int maxVelocityY;
    private float overTranslationY;
    private int scrollState;
    private int startPointId;
    private int totalScrollY;

    public AppRecyclerView(Context context) {
        this(context, null);
    }

    public AppRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.enableStart = true;
        this.enableEnd = true;
        this.isAvailable = Build.VERSION.SDK_INT >= 27;
        setSupportOverScroll(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AppRecyclerView, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            setForbidEdgeDrag(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppRecyclerView_arv_forbid_edge_drag, false));
            setEnableStart(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppRecyclerView_arv_enable_start, true));
            setEnableEnd(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppRecyclerView_arv_enable_end, true));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.animChildren = new HashSet();
        this.animation = new SpringAnimation(this, PROPERTY_OVER_TRANSLATION_Y).setSpring(new SpringForce().setDampingRatio(1.0f).setStiffness(150.0f));
        this.maxVelocityY = ViewConfiguration.get(context).getScaledMaximumFlingVelocity() / 2;
    }

    public float getOverTranslationY() {
        return this.overTranslationY;
    }

    public void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public void setForbidEdgeDrag(boolean z) {
        this.forbidEdgeDrag = z;
        setSupportOverScroll(!z);
    }

    public void setEnableStart(boolean z) {
        this.enableStart = z;
        updateEdgeOverScrollDirection();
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

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        if (!this.isAvailable || !getIsScrollFromTouch()) {
            super.onScrolled(i, i2);
            return;
        }
        this.totalScrollY += i2;
        boolean zIsInAbsoluteStart = ViewUtils.isInAbsoluteStart(this, 1);
        boolean zIsInAbsoluteEnd = ViewUtils.isInAbsoluteEnd(this, 1);
        if (!zIsInAbsoluteStart && !zIsInAbsoluteEnd && isOverTranslationNeedReset()) {
            stopAnim();
            setOverTranslationY(0.0f);
            this.flingVelocityY = 0;
            this.lastScrollY = this.totalScrollY;
            this.lastScrollTime = SystemClock.elapsedRealtime();
            return;
        }
        int i3 = this.totalScrollY - this.lastScrollY;
        if (Math.abs(i3) < 30) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.lastScrollTime;
        if (j <= 0) {
            return;
        }
        this.flingVelocityY = (int) (((long) (i3 * 1000)) / j);
        this.lastScrollY = this.totalScrollY;
        this.lastScrollTime = jElapsedRealtime;
    }

    private boolean isOverTranslationNeedReset() {
        return Math.abs(this.overTranslationY) > 30.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00bf  */
    @Override // com.xtc.wear.widget.scrollable.WearableRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.scalablecontainer.AppRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    private void stopAnim() {
        if (this.animation.isRunning()) {
            this.animation.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverTranslationY(float f) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.animChildren.add(getChildAt(i));
        }
        Iterator<View> it = this.animChildren.iterator();
        while (it.hasNext()) {
            it.next().setTranslationY(f);
        }
        this.overTranslationY = f;
        if (f == 0.0f) {
            this.animChildren.clear();
        }
    }

    private void finishOverScroll() {
        this.animation.animateToFinalPosition(0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        if (!this.isAvailable || !getIsScrollFromTouch() || this.forbidEdgeDrag) {
            super.onScrollStateChanged(i);
            return;
        }
        if (this.scrollState != 2 || i != 0 || isOverTranslationNeedReset()) {
            this.scrollState = i;
            return;
        }
        this.scrollState = i;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            boolean z = true;
            boolean z2 = ViewUtils.isInAbsoluteStart(this, 1) && this.enableStart;
            boolean z3 = ViewUtils.isInAbsoluteEnd(this, 1) && this.enableEnd;
            if ((!z2 || this.flingVelocityY >= 0) && (!z3 || this.flingVelocityY <= 0)) {
                z = false;
            }
            if (z) {
                float fMin = Math.min(Math.abs(this.flingVelocityY), this.maxVelocityY);
                if (fMin < 0.0f) {
                    return;
                }
                if (this.flingVelocityY >= 0) {
                    fMin = -fMin;
                }
                this.animation.setStartVelocity(fMin).animateToFinalPosition(0.0f);
            }
        }
    }
}
