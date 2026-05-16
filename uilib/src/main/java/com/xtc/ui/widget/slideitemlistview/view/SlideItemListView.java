package com.xtc.ui.widget.slideitemlistview.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.Scroller;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.slideitemlistview.interfaces.RemoveListener;

/* JADX INFO: loaded from: classes2.dex */
public class SlideItemListView extends ListView {
    private static final int SNAP_VELOCITY = 600;
    private static final String TAG = "SlideItemListView";
    private int downX;
    private int downY;
    private boolean isLeftScroll;
    private boolean isSlide;
    private View itemView;
    private RemoveListener removeListener;
    private boolean result;
    private int screenWidth;
    private Scroller scroller;
    private int slidePosition;
    private String tag;
    private int touchSlop;
    private VelocityTracker velocityTracker;

    public SlideItemListView(Context context) {
        this(context, null);
    }

    public SlideItemListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideItemListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isSlide = false;
        this.isLeftScroll = false;
        this.result = false;
        this.tag = null;
        this.screenWidth = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
        this.scroller = new Scroller(context);
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public void setRemoveListener(RemoveListener removeListener) {
        this.removeListener = removeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            addVelocityTracker(motionEvent);
            if (!this.scroller.isFinished()) {
                return super.dispatchTouchEvent(motionEvent);
            }
            this.downX = (int) motionEvent.getX();
            this.downY = (int) motionEvent.getY();
            this.slidePosition = pointToPosition(this.downX, this.downY);
            if (this.slidePosition == -1) {
                return super.dispatchTouchEvent(motionEvent);
            }
        } else if (action == 1) {
            recycleVelocityTracker();
        } else if (action == 2) {
            judgeIsSlide(motionEvent);
        } else if (action == 3) {
            LogUtil.d(TAG, "MotionEvent.ACTION_CANCEL");
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void judgeIsSlide(MotionEvent motionEvent) {
        this.itemView = getChildAt(this.slidePosition - getFirstVisiblePosition());
        View view = this.itemView;
        if (view != null && (view.getTag() instanceof String)) {
            this.tag = (String) this.itemView.getTag();
            String str = this.tag;
            if (str != null && str.equals("headerView") && this.tag.equals("headerView")) {
                return;
            }
        }
        if (Math.abs(getScrollVelocity()) > 600 || (this.downX - motionEvent.getX() > this.touchSlop && Math.abs(motionEvent.getY() - this.downY) < this.touchSlop)) {
            this.isSlide = true;
        }
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.isSlide && this.slidePosition != -1) {
            addVelocityTracker(motionEvent);
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            if (action == 1) {
                int scrollVelocity = getScrollVelocity();
                if (scrollVelocity > 600) {
                    scrollRight();
                } else if (scrollVelocity < -600) {
                    scrollLeft();
                } else {
                    scrollByDistanceX();
                }
                recycleVelocityTracker();
                this.isSlide = false;
            } else if (action == 2) {
                int i = this.downX - x;
                this.downX = x;
                if (Math.abs(i) > this.touchSlop) {
                    this.result = true;
                    motionEvent.setAction(3);
                }
                this.itemView.scrollBy(i, 0);
            }
            LogUtil.d(TAG, "result-->>" + this.result);
        }
        return super.onTouchEvent(motionEvent);
    }

    private void scrollRight() {
        this.isLeftScroll = false;
        int scrollX = this.screenWidth + this.itemView.getScrollX();
        this.scroller.startScroll(this.itemView.getScrollX(), 0, -scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    private void scrollLeft() {
        this.isLeftScroll = true;
        int scrollX = this.screenWidth - this.itemView.getScrollX();
        this.scroller.startScroll(this.itemView.getScrollX(), 0, scrollX, 0, Math.abs(scrollX));
        postInvalidate();
    }

    private void scrollByDistanceX() {
        if (this.itemView.getScrollX() >= this.screenWidth / 3) {
            scrollLeft();
        } else if (this.itemView.getScrollX() <= (-this.screenWidth) / 3) {
            scrollRight();
        } else {
            this.itemView.scrollTo(0, 0);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            this.itemView.scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            postInvalidate();
            if (this.scroller.isFinished()) {
                RemoveListener removeListener = this.removeListener;
                if (removeListener != null && this.isLeftScroll) {
                    removeListener.removeItem(this.slidePosition);
                }
                this.isLeftScroll = false;
                this.itemView.scrollTo(0, 0);
            }
        }
    }

    private void addVelocityTracker(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private int getScrollVelocity() {
        this.velocityTracker.computeCurrentVelocity(1000);
        return (int) this.velocityTracker.getXVelocity();
    }
}
