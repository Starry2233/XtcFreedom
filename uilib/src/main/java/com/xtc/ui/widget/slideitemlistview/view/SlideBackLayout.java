package com.xtc.ui.widget.slideitemlistview.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.xtc.log.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SlideBackLayout extends FrameLayout {
    private Activity activity;
    private boolean canSlide;
    private ViewGroup contentView;
    private float downX;
    private ISlideStateListener iSlideStateListener;
    private boolean isFinish;
    private boolean isSliding;
    private float lastX;
    private Scroller scroller;
    private int touchSlop;
    private int viewWidth;

    public interface ISlideStateListener {
        void onScrollLeft();

        void onScrollRight();

        void onSlideExit();
    }

    public SlideBackLayout(Context context) {
        this(context, null);
    }

    public SlideBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideBackLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.canSlide = true;
        this.isSliding = false;
        this.isFinish = false;
        this.scroller = new Scroller(getContext());
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void setSlideStateListener(ISlideStateListener iSlideStateListener) {
        this.iSlideStateListener = iSlideStateListener;
    }

    public void attachToActivity(Activity activity) {
        this.activity = activity;
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup2.setBackgroundColor(0);
        viewGroup.removeView(viewGroup2);
        viewGroup.addView(this);
        addView(viewGroup2);
        this.contentView = viewGroup2;
    }

    public void setCanSlide(boolean z) {
        LogUtil.d("setCanSlide canSlide = " + z);
        this.canSlide = z;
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
        LogUtil.d("onInterceptTouchEvent action = " + action + "---isSliding = " + this.isSliding + "---canSlide = " + this.canSlide);
        if (action == 0) {
            this.downX = motionEvent.getRawX();
            this.lastX = this.downX;
            this.isSliding = false;
        } else if (action == 2) {
            dealIntercept(motionEvent);
        }
        return this.isSliding;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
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
            r1 = 1
            if (r0 == r1) goto L1c
            r2 = 2
            if (r0 == r2) goto L10
            r4 = 3
            if (r0 == r4) goto L1c
            goto L1f
        L10:
            boolean r0 = r3.isSliding
            if (r0 == 0) goto L18
            r3.dealMove(r4)
            goto L1f
        L18:
            r3.dealIntercept(r4)
            goto L1f
        L1c:
            r3.dealUp()
        L1f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.slideitemlistview.view.SlideBackLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void dealIntercept(MotionEvent motionEvent) {
        if (motionEvent.getRawX() - this.downX <= this.touchSlop || !this.canSlide) {
            return;
        }
        this.isSliding = true;
    }

    private void convertToTranslucent() {
        try {
            Class.forName("android.app.Activity").getMethod("convertToTranslucent", Class.forName("android.app.Activity$TranslucentConversionListener"), Class.forName("android.app.ActivityOptions")).invoke(this.activity, null, null);
        } catch (Exception e) {
            LogUtil.e("convertToTranslucent " + e.toString());
        }
    }

    private void convertFromTranslucent() {
        try {
            Class.forName("android.app.Activity").getMethod("convertFromTranslucent", new Class[0]).invoke(this.activity, new Object[0]);
        } catch (Exception e) {
            LogUtil.e("convertFromTranslucent " + e.toString());
        }
    }

    private void dealMove(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float f = rawX - this.downX;
        float f2 = this.lastX - rawX;
        this.lastX = rawX;
        LogUtil.d("dealMove diffX = " + f2 + "---isSliding = " + this.isSliding);
        if (f < 0.0f || f > this.viewWidth || !this.isSliding) {
            return;
        }
        this.contentView.scrollBy(Math.round(f2), 0);
    }

    private void dealUp() {
        if (Math.abs(this.contentView.getScrollX()) > this.viewWidth / 3) {
            this.isFinish = true;
            scrollRight();
        } else {
            this.isFinish = false;
            scrollOrigin();
        }
        LogUtil.d("dealUp isFinish = " + this.isFinish);
    }

    private void scrollRight() {
        ISlideStateListener iSlideStateListener = this.iSlideStateListener;
        if (iSlideStateListener != null) {
            iSlideStateListener.onScrollRight();
        }
        int scrollX = this.viewWidth + this.contentView.getScrollX();
        this.scroller.startScroll(this.contentView.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    private void scrollOrigin() {
        ISlideStateListener iSlideStateListener = this.iSlideStateListener;
        if (iSlideStateListener != null) {
            iSlideStateListener.onScrollLeft();
        }
        int i = -this.contentView.getScrollX();
        this.scroller.startScroll(this.contentView.getScrollX(), 0, i, 0, Math.abs(i));
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            LogUtil.d("computeScroll");
            this.contentView.scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            postInvalidate();
            if (this.scroller.isFinished() && this.isFinish) {
                dealSlideExit();
                this.activity.finish();
            }
        }
    }

    private void dealSlideExit() {
        ISlideStateListener iSlideStateListener = this.iSlideStateListener;
        if (iSlideStateListener != null) {
            iSlideStateListener.onSlideExit();
        }
    }
}
