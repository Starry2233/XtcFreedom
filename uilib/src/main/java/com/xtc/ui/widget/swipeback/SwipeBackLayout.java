package com.xtc.ui.widget.swipeback;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.xtc.log.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeBackLayout extends FrameLayout {
    private static final String TAG = "SwipeBackLayout";
    private float downX;
    private ISlideStateListener iSlideStateListener;
    private boolean isFinish;
    private boolean isSliding;
    private float lastX;
    private int leftSlideWidth;
    private Scroller scroller;
    private int touchSlop;
    private View view;
    private int viewWidth;

    public SwipeBackLayout(Context context) {
        this(context, null);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isSliding = false;
        this.isFinish = false;
        this.leftSlideWidth = 50;
        this.scroller = new Scroller(context);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void setSlideStateListener(ISlideStateListener iSlideStateListener) {
        this.iSlideStateListener = iSlideStateListener;
    }

    public void setLeftSlideWidth(int i) {
        LogUtil.d(TAG, "setLeftSlideWidth leftSlideWidth = " + i);
        this.leftSlideWidth = i;
    }

    public void setContentView(View view) {
        this.view = (View) view.getParent();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.viewWidth = getWidth();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        LogUtil.d(TAG, "onInterceptTouchEvent action = " + action + "---isSliding = " + this.isSliding);
        if (this.view == null) {
            return false;
        }
        if (action == 0) {
            this.downX = motionEvent.getRawX();
            float f = this.downX;
            this.lastX = f;
            this.isSliding = false;
            if (f < this.leftSlideWidth) {
                this.isSliding = true;
            }
        }
        return this.isSliding;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "onTouchEvent action = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = "---isSliding = "
            r1.append(r2)
            boolean r2 = r3.isSliding
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "SwipeBackLayout"
            com.xtc.log.LogUtil.d(r2, r1)
            android.view.View r1 = r3.view
            if (r1 != 0) goto L2c
            r4 = 0
            return r4
        L2c:
            r1 = 1
            if (r0 == r1) goto L3e
            r2 = 2
            if (r0 == r2) goto L36
            r4 = 3
            if (r0 == r4) goto L3e
            goto L45
        L36:
            boolean r0 = r3.isSliding
            if (r0 == 0) goto L45
            r3.dealMove(r4)
            goto L45
        L3e:
            boolean r4 = r3.isSliding
            if (r4 == 0) goto L45
            r3.dealUp()
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.swipeback.SwipeBackLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void dealMove(MotionEvent motionEvent) {
        if (this.view == null) {
            return;
        }
        float rawX = motionEvent.getRawX();
        float f = this.lastX - rawX;
        int scrollX = this.view.getScrollX();
        this.lastX = rawX;
        LogUtil.d(TAG, "dealMove scrollX = " + scrollX + "---diffX = " + f + "---isSliding = " + this.isSliding);
        if (scrollX > 0 || scrollX < (-this.viewWidth) || !this.isSliding) {
            return;
        }
        this.view.scrollBy(Math.round(f), 0);
    }

    private void dealUp() {
        View view = this.view;
        if (view == null) {
            return;
        }
        if (view.getScrollX() <= (-this.viewWidth) / 2) {
            this.isFinish = true;
            scrollRight();
        } else {
            scrollOrigin();
            this.isFinish = false;
        }
    }

    private void scrollRight() {
        View view;
        if (this.scroller == null || (view = this.view) == null) {
            return;
        }
        int scrollX = this.viewWidth + view.getScrollX();
        if (Build.VERSION.SDK_INT < 30) {
            scrollX--;
        }
        this.scroller.startScroll(this.view.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    private void scrollOrigin() {
        View view;
        if (this.scroller == null || (view = this.view) == null) {
            return;
        }
        int scrollX = view.getScrollX();
        this.scroller.startScroll(this.view.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        View view;
        Scroller scroller = this.scroller;
        if (scroller == null || !scroller.computeScrollOffset() || (view = this.view) == null) {
            return;
        }
        view.scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
        postInvalidate();
        if (this.scroller.isFinished()) {
            if (this.isFinish) {
                dealSlideExit();
            } else {
                dealSlideBack();
            }
        }
    }

    private void dealSlideExit() {
        ISlideStateListener iSlideStateListener = this.iSlideStateListener;
        if (iSlideStateListener != null) {
            iSlideStateListener.onSlideExit();
        }
    }

    private void dealSlideBack() {
        ISlideStateListener iSlideStateListener = this.iSlideStateListener;
        if (iSlideStateListener != null) {
            iSlideStateListener.onSlideBack();
        }
    }
}
