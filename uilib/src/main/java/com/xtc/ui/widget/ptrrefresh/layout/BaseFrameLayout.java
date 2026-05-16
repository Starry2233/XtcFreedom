package com.xtc.ui.widget.ptrrefresh.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandler;
import com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandlerHolder;
import com.xtc.ui.widget.ptrrefresh.header.UIRefreshHandlerHook;
import com.xtc.ui.widget.ptrrefresh.header.checker.RefreshChecker;
import com.xtc.ui.widget.ptrrefresh.indicator.Indicator;

/* JADX INFO: loaded from: classes2.dex */
public class BaseFrameLayout extends ViewGroup {
    private static final byte FLAG_AUTO_REFRESH_AT_ONCE = 1;
    private static final byte FLAG_AUTO_REFRESH_BUT_LATER = 2;
    private static final byte FLAG_ENABLE_NEXT_PTR_AT_ONCE = 4;
    private static final byte FLAG_PIN_CONTENT = 8;
    private static final byte MASK_AUTO_REFRESH = 3;
    public static final byte PTR_STATUS_COMPLETE = 4;
    public static final byte PTR_STATUS_INIT = 1;
    public static final byte PTR_STATUS_LOADING = 3;
    public static final byte PTR_STATUS_PREPARE = 2;
    private static final String TAG = "BaseFrameLayout";
    private Runnable mCompleteRunnable;
    private int mContainerId;
    private View mContent;
    private boolean mDisableWhenHorizontalMove;
    private int mDurationToClose;
    private int mDurationToCloseHeader;
    private int mFlag;
    private boolean mHasSendCancelEvent;
    private View mHeader;
    private int mHeaderHeight;
    private int mHeaderId;
    private Indicator mIndicator;
    private boolean mIsSuccess;
    private boolean mKeepHeaderWhenRefresh;
    private MotionEvent mLastMoveEvent;
    private int mLoadingMinTime;
    private long mLoadingStartTime;
    private int mPagingTouchSlop;
    private boolean mPreventForHorizontal;
    private boolean mPullRefreshEnable;
    private boolean mPullToRefresh;
    private RefreshChecker mRefreshChecker;
    private UIRefreshHandlerHook mRefreshCompleteHook;
    private ScrollChecker mScrollChecker;
    private byte mStatus;
    private UIRefreshHandlerHolder mUIHandlerHolder;
    private Runnable mWaitRunnable;

    protected void onPositionChange(boolean z, byte b, Indicator indicator) {
    }

    public BaseFrameLayout(Context context) {
        this(context, null);
    }

    public BaseFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHeaderId = 0;
        this.mContainerId = 0;
        this.mLoadingMinTime = 500;
        this.mLoadingStartTime = 0L;
        this.mDurationToClose = 200;
        this.mDurationToCloseHeader = 800;
        this.mPullToRefresh = false;
        this.mPullRefreshEnable = false;
        this.mKeepHeaderWhenRefresh = true;
        this.mStatus = (byte) 1;
        this.mFlag = 0;
        this.mHasSendCancelEvent = false;
        this.mPreventForHorizontal = false;
        this.mDisableWhenHorizontalMove = false;
        this.mCompleteRunnable = new Runnable() { // from class: com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout.2
            @Override // java.lang.Runnable
            public void run() {
                BaseFrameLayout.this.performRefreshComplete();
            }
        };
        this.mIsSuccess = false;
        this.mWaitRunnable = new Runnable() { // from class: com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout.3
            @Override // java.lang.Runnable
            public void run() {
                BaseFrameLayout.this.tryScrollBackToTopAfterComplete();
            }
        };
        this.mIndicator = new Indicator();
        this.mScrollChecker = new ScrollChecker();
        this.mUIHandlerHolder = UIRefreshHandlerHolder.create();
        this.mPagingTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BaseFrameLayout, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.mHeaderId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.BaseFrameLayout_base_header, this.mHeaderId);
            this.mContainerId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.BaseFrameLayout_base_content, this.mContainerId);
            this.mIndicator.setResistance(typedArrayObtainStyledAttributes.getFloat(R.styleable.BaseFrameLayout_base_resistance, this.mIndicator.getResistance()));
            this.mDurationToClose = typedArrayObtainStyledAttributes.getInt(R.styleable.BaseFrameLayout_base_duration_to_close, this.mDurationToClose);
            this.mDurationToCloseHeader = typedArrayObtainStyledAttributes.getInt(R.styleable.BaseFrameLayout_base_duration_to_close_header, this.mDurationToCloseHeader);
            this.mIndicator.setRatioOfHeaderHeightToRefresh(typedArrayObtainStyledAttributes.getFloat(R.styleable.BaseFrameLayout_base_ratio_of_header_height_to_refresh, this.mIndicator.getRatioOfHeaderToHeightRefresh()));
            this.mPullToRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BaseFrameLayout_base_pull_to_fresh, this.mPullToRefresh);
            this.mKeepHeaderWhenRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BaseFrameLayout_base_keep_header_when_refresh, this.mKeepHeaderWhenRefresh);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        int childCount = getChildCount();
        if (childCount > 2) {
            throw new IllegalStateException("BaseFrameLayout must host 2 elements");
        }
        if (childCount == 2) {
            int i = this.mHeaderId;
            if (i != 0 && this.mHeader == null) {
                this.mHeader = findViewById(i);
            }
            int i2 = this.mContainerId;
            if (i2 != 0 && this.mContent == null) {
                this.mContent = findViewById(i2);
            }
            if (this.mContent == null || this.mHeader == null) {
                View childAt = getChildAt(0);
                View childAt2 = getChildAt(1);
                if (childAt instanceof UIRefreshHandler) {
                    this.mHeader = childAt;
                    this.mContent = childAt2;
                } else if (childAt2 instanceof UIRefreshHandler) {
                    this.mHeader = childAt2;
                    this.mContent = childAt;
                } else if (this.mContent == null && this.mHeader == null) {
                    this.mHeader = childAt;
                    this.mContent = childAt2;
                } else {
                    View view = this.mHeader;
                    if (view == null) {
                        if (this.mContent == childAt) {
                            childAt = childAt2;
                        }
                        this.mHeader = childAt;
                    } else {
                        if (view == childAt) {
                            childAt = childAt2;
                        }
                        this.mContent = childAt;
                    }
                }
            }
        } else if (childCount == 1) {
            this.mContent = getChildAt(0);
        } else {
            TextView textView = new TextView(getContext());
            textView.setClickable(true);
            textView.setTextColor(-39424);
            textView.setGravity(17);
            textView.setTextSize(20.0f);
            textView.setText("The content view in BaseFrameLayout is empty.");
            this.mContent = textView;
            addView(this.mContent);
        }
        View view2 = this.mHeader;
        if (view2 != null) {
            view2.bringToFront();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.mHeader;
        if (view != null) {
            measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mHeader.getLayoutParams();
            this.mHeaderHeight = this.mHeader.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            this.mIndicator.setHeaderHeight(this.mHeaderHeight);
        }
        View view2 = this.mContent;
        if (view2 != null) {
            measureContentView(view2, i, i2);
        }
    }

    private void measureContentView(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutChildren();
    }

    private void layoutChildren() {
        int currentPosY = this.mIndicator.getCurrentPosY();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        View view = this.mHeader;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i = marginLayoutParams.leftMargin + paddingLeft;
            int i2 = ((marginLayoutParams.topMargin + paddingTop) + currentPosY) - this.mHeaderHeight;
            this.mHeader.layout(i, i2, this.mHeader.getMeasuredWidth() + i, this.mHeader.getMeasuredHeight() + i2);
        }
        if (this.mContent != null) {
            if (isPinContent()) {
                currentPosY = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mContent.getLayoutParams();
            int i3 = paddingLeft + marginLayoutParams2.leftMargin;
            int i4 = paddingTop + marginLayoutParams2.topMargin + currentPosY;
            this.mContent.layout(i3, i4, this.mContent.getMeasuredWidth() + i3, this.mContent.getMeasuredHeight() + i4);
        }
    }

    public boolean dispatchTouchEventSupper(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r0 != 3) goto L51;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void movePos(float f) {
        if (f >= 0.0f || !this.mIndicator.isInStartPosition()) {
            int currentPosY = this.mIndicator.getCurrentPosY() + ((int) f);
            if (this.mIndicator.willOverTop(currentPosY)) {
                currentPosY = 0;
            }
            this.mIndicator.setCurrentPos(currentPosY);
            updatePos(currentPosY - this.mIndicator.getLastPosY());
        }
    }

    private void updatePos(int i) {
        if (i == 0) {
            return;
        }
        boolean zIsUnderTouch = this.mIndicator.isUnderTouch();
        if (zIsUnderTouch && !this.mHasSendCancelEvent && this.mIndicator.hasMovedAfterPressedDown()) {
            this.mHasSendCancelEvent = true;
            sendCancelEvent();
        }
        if ((this.mIndicator.hasJustLeftStartPosition() && this.mStatus == 1) || (this.mIndicator.goDownCrossFinishPosition() && this.mStatus == 4 && isEnabledNextPtrAtOnce())) {
            LogUtil.d(TAG, "mStatus = PTR_STATUS_PREPARE");
            this.mStatus = (byte) 2;
            this.mUIHandlerHolder.onUIRefreshPrepare(this);
        }
        if (this.mIndicator.hasJustBackToStartPosition()) {
            tryToNotifyReset();
            if (zIsUnderTouch) {
                sendDownEvent();
            }
        }
        if (this.mStatus == 2) {
            if (zIsUnderTouch && isAutoRefresh() && this.mPullToRefresh && this.mIndicator.crossRefreshLineFromTopToBottom()) {
                LogUtil.d(TAG, "reach fresh height and perform Refresh");
                tryToPerformRefresh();
            }
            if (performAutoRefreshButLater() && this.mIndicator.hasJustReachedHeaderHeightFromTopToBottom()) {
                LogUtil.d(TAG, "reach header height and perform Refresh");
                tryToPerformRefresh();
            }
        }
        this.mHeader.offsetTopAndBottom(i);
        if (!isPinContent()) {
            this.mContent.offsetTopAndBottom(i);
        }
        invalidate();
        onPositionChange(zIsUnderTouch, this.mStatus, this.mIndicator);
        if (this.mUIHandlerHolder.hasHandler()) {
            this.mUIHandlerHolder.onUIPositionChange(this, zIsUnderTouch, this.mStatus, this.mIndicator);
        }
    }

    public int getHeaderHeight() {
        return this.mHeaderHeight;
    }

    public void onTouchRelease(boolean z) {
        LogUtil.d(TAG, "onTouchRelease stayForLoading = " + z);
        tryToPerformRefresh();
        byte b = this.mStatus;
        if (b != 3) {
            if (b == 4) {
                tryScrollBackToTopAbortRefresh();
                return;
            } else {
                tryScrollBackToTopAbortRefresh();
                return;
            }
        }
        if (this.mKeepHeaderWhenRefresh) {
            if (!this.mIndicator.isOverOffsetToKeepHeaderWhileLoading() || z) {
                return;
            }
            this.mScrollChecker.tryToScrollTo(this.mIndicator.getOffsetToKeepHeaderWhileLoading(), this.mDurationToClose);
            return;
        }
        tryScrollBackToTopWhileLoading();
    }

    public void setRefreshCompleteHook(UIRefreshHandlerHook uIRefreshHandlerHook) {
        this.mRefreshCompleteHook = uIRefreshHandlerHook;
        uIRefreshHandlerHook.setResumeAction(new Runnable() { // from class: com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout.1
            @Override // java.lang.Runnable
            public void run() {
                BaseFrameLayout.this.notifyUIRefreshComplete(true);
            }
        });
    }

    private void tryScrollBackToTop() {
        if (this.mIndicator.isUnderTouch()) {
            return;
        }
        this.mScrollChecker.tryToScrollTo(0, this.mDurationToCloseHeader);
    }

    private void tryScrollBackToTopWhileLoading() {
        tryScrollBackToTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryScrollBackToTopAfterComplete() {
        tryScrollBackToTop();
    }

    private void tryScrollBackToTopAbortRefresh() {
        tryScrollBackToTop();
    }

    private void tryToPerformRefresh() {
        if (this.mStatus != 2) {
            return;
        }
        if ((this.mIndicator.isOverOffsetToKeepHeaderWhileLoading() && isAutoRefresh()) || this.mIndicator.isOverOffsetToRefresh()) {
            LogUtil.d(TAG, "mStatus = PTR_STATUS_LOADING");
            this.mStatus = (byte) 3;
            performRefresh();
        }
    }

    private void performRefresh() {
        this.mLoadingStartTime = System.currentTimeMillis();
        if (this.mUIHandlerHolder.hasHandler()) {
            this.mUIHandlerHolder.onUIRefreshBegin(this);
        }
        RefreshChecker refreshChecker = this.mRefreshChecker;
        if (refreshChecker != null) {
            refreshChecker.onRefreshBegin(this);
        }
    }

    private void tryToNotifyReset() {
        byte b = this.mStatus;
        if ((b == 4 || b == 2) && this.mIndicator.isInStartPosition()) {
            if (this.mUIHandlerHolder.hasHandler()) {
                this.mUIHandlerHolder.onUIReset(this);
            }
            LogUtil.d(TAG, "mStatus = PTR_STATUS_INIT");
            this.mStatus = (byte) 1;
            clearFlag();
        }
    }

    protected void onPtrScrollAbort() {
        if (this.mIndicator.hasLeftStartPosition() && isAutoRefresh()) {
            LogUtil.d(TAG, "onTouchRelease after scroll abort");
            onTouchRelease(true);
        }
    }

    protected void onPtrScrollFinish() {
        if (this.mIndicator.hasLeftStartPosition() && isAutoRefresh()) {
            LogUtil.d(TAG, "onTouchRelease after scroll finish");
            onTouchRelease(true);
        }
    }

    public boolean isRefreshing() {
        return this.mStatus == 3;
    }

    public final void refreshComplete() {
        UIRefreshHandlerHook uIRefreshHandlerHook = this.mRefreshCompleteHook;
        if (uIRefreshHandlerHook != null) {
            uIRefreshHandlerHook.reset();
        }
        long jCurrentTimeMillis = ((long) this.mLoadingMinTime) - (System.currentTimeMillis() - this.mLoadingStartTime);
        if (jCurrentTimeMillis <= 0) {
            performRefreshComplete();
        } else {
            postDelayed(this.mCompleteRunnable, jCurrentTimeMillis);
        }
    }

    public final void refreshComplete(boolean z) {
        this.mIsSuccess = z;
        UIRefreshHandlerHook uIRefreshHandlerHook = this.mRefreshCompleteHook;
        if (uIRefreshHandlerHook != null) {
            uIRefreshHandlerHook.reset();
        }
        performRefreshComplete(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performRefreshComplete() {
        this.mStatus = (byte) 4;
        LogUtil.d(TAG, "mStatus = PTR_STATUS_COMPLETE");
        if (this.mScrollChecker.mIsRunning && isAutoRefresh()) {
            return;
        }
        notifyUIRefreshComplete(false);
    }

    private void performRefreshComplete(boolean z) {
        this.mStatus = (byte) 4;
        LogUtil.d(TAG, "mStatus = PTR_STATUS_COMPLETE");
        if (this.mScrollChecker.mIsRunning && isAutoRefresh()) {
            return;
        }
        notifyUIRefreshComplete(false, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUIRefreshComplete(boolean z) {
        UIRefreshHandlerHook uIRefreshHandlerHook;
        if (this.mIndicator.hasLeftStartPosition() && !z && (uIRefreshHandlerHook = this.mRefreshCompleteHook) != null) {
            uIRefreshHandlerHook.takeOver();
            return;
        }
        if (this.mUIHandlerHolder.hasHandler()) {
            this.mUIHandlerHolder.onUIRefreshComplete(this, false);
        }
        this.mIndicator.onUIRefreshComplete();
        tryScrollBackToTopAfterComplete();
        tryToNotifyReset();
    }

    private void notifyUIRefreshComplete(boolean z, boolean z2) {
        UIRefreshHandlerHook uIRefreshHandlerHook;
        if (this.mIndicator.hasLeftStartPosition() && !z && (uIRefreshHandlerHook = this.mRefreshCompleteHook) != null) {
            uIRefreshHandlerHook.takeOver();
            return;
        }
        if (this.mUIHandlerHolder.hasHandler()) {
            this.mUIHandlerHolder.onUIRefreshComplete(this, z2);
        }
        if (z2) {
            postDelayed(this.mWaitRunnable, 700L);
        } else {
            tryScrollBackToTopAfterComplete();
        }
        this.mIndicator.onUIRefreshComplete();
        tryToNotifyReset();
    }

    public void autoRefresh() {
        autoRefresh(true, this.mDurationToCloseHeader);
    }

    public void autoRefresh(boolean z) {
        autoRefresh(z, this.mDurationToCloseHeader);
    }

    private void clearFlag() {
        this.mFlag &= -4;
    }

    public void autoRefresh(boolean z, int i) {
        if (this.mStatus != 1) {
            return;
        }
        this.mFlag |= z ? 1 : 2;
        this.mStatus = (byte) 2;
        if (this.mUIHandlerHolder.hasHandler()) {
            this.mUIHandlerHolder.onUIRefreshPrepare(this);
        }
        this.mScrollChecker.tryToScrollTo(this.mIndicator.getOffsetToRefresh(), i);
        if (z) {
            this.mStatus = (byte) 3;
            performRefresh();
        }
    }

    public boolean isAutoRefresh() {
        return (this.mFlag & 3) > 0;
    }

    private boolean performAutoRefreshButLater() {
        return (this.mFlag & 3) == 2;
    }

    public void setEnabledNextPtrAtOnce(boolean z) {
        if (z) {
            this.mFlag |= 4;
        } else {
            this.mFlag &= -5;
        }
    }

    public boolean isEnabledNextPtrAtOnce() {
        return (this.mFlag & 4) > 0;
    }

    public void setPinContent(boolean z) {
        if (z) {
            this.mFlag |= 8;
        } else {
            this.mFlag &= -9;
        }
    }

    public boolean isPinContent() {
        return (this.mFlag & 8) > 0;
    }

    public void disableWhenHorizontalMove(boolean z) {
        this.mDisableWhenHorizontalMove = z;
    }

    public void setLoadingMinTime(int i) {
        this.mLoadingMinTime = i;
    }

    public View getContentView() {
        return this.mContent;
    }

    public void setCheckRefHelper(RefreshChecker refreshChecker) {
        this.mRefreshChecker = refreshChecker;
    }

    public void addUIRefreshHandler(UIRefreshHandler uIRefreshHandler) {
        UIRefreshHandlerHolder.addHandler(this.mUIHandlerHolder, uIRefreshHandler);
    }

    public void removePtrUIHandler(UIRefreshHandler uIRefreshHandler) {
        this.mUIHandlerHolder = UIRefreshHandlerHolder.removeHandler(this.mUIHandlerHolder, uIRefreshHandler);
    }

    public void setPtrIndicator(Indicator indicator) {
        Indicator indicator2 = this.mIndicator;
        if (indicator2 != null && indicator2 != indicator) {
            indicator.convertFrom(indicator2);
        }
        this.mIndicator = indicator;
    }

    public float getResistance() {
        return this.mIndicator.getResistance();
    }

    public void setResistance(float f) {
        this.mIndicator.setResistance(f);
    }

    public float getDurationToClose() {
        return this.mDurationToClose;
    }

    public void setDurationToClose(int i) {
        this.mDurationToClose = i;
    }

    public long getDurationToCloseHeader() {
        return this.mDurationToCloseHeader;
    }

    public void setDurationToCloseHeader(int i) {
        this.mDurationToCloseHeader = i;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        this.mIndicator.setRatioOfHeaderHeightToRefresh(f);
    }

    public int getOffsetToRefresh() {
        return this.mIndicator.getOffsetToRefresh();
    }

    public void setOffsetToRefresh(int i) {
        this.mIndicator.setOffsetToRefresh(i);
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.mIndicator.getRatioOfHeaderToHeightRefresh();
    }

    public void setOffsetToKeepHeaderWhileLoading(int i) {
        this.mIndicator.setOffsetToKeepHeaderWhileLoading(i);
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        return this.mIndicator.getOffsetToKeepHeaderWhileLoading();
    }

    public boolean isKeepHeaderWhenRefresh() {
        return this.mKeepHeaderWhenRefresh;
    }

    public void setKeepHeaderWhenRefresh(boolean z) {
        this.mKeepHeaderWhenRefresh = z;
    }

    public boolean isPullToRefresh() {
        return this.mPullToRefresh;
    }

    public void setPullToRefreshEnable(boolean z) {
        this.mPullRefreshEnable = z;
    }

    public View getHeaderView() {
        return this.mHeader;
    }

    public void setHeaderView(View view) {
        View view2 = this.mHeader;
        if (view2 != null && view != null && view2 != view) {
            removeView(view2);
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new LayoutParams(-1, -2));
        }
        this.mHeader = view;
        addView(view);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    private void sendCancelEvent() {
        MotionEvent motionEvent = this.mLastMoveEvent;
        if (motionEvent == null) {
            return;
        }
        dispatchTouchEventSupper(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime() + ((long) ViewConfiguration.getLongPressTimeout()), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    private void sendDownEvent() {
        MotionEvent motionEvent = this.mLastMoveEvent;
        dispatchTouchEventSupper(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    public void abortedRefresh() {
        Runnable runnable = this.mCompleteRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.mWaitRunnable;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        ScrollChecker scrollChecker = this.mScrollChecker;
        if (scrollChecker != null) {
            scrollChecker.abortIfWorking();
            this.mScrollChecker.forceFinished();
        }
        UIRefreshHandlerHolder uIRefreshHandlerHolder = this.mUIHandlerHolder;
        if (uIRefreshHandlerHolder == null || !uIRefreshHandlerHolder.hasHandler()) {
            return;
        }
        this.mUIHandlerHolder.onUIReset(this);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    class ScrollChecker implements Runnable {
        private boolean mIsRunning = false;
        private int mLastFlingY;
        private Scroller mScroller;
        private int mStart;

        public ScrollChecker() {
            this.mScroller = new Scroller(BaseFrameLayout.this.getContext());
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = !this.mScroller.computeScrollOffset() || this.mScroller.isFinished();
            int currY = this.mScroller.getCurrY();
            int i = currY - this.mLastFlingY;
            if (!z) {
                this.mLastFlingY = currY;
                BaseFrameLayout.this.movePos(i);
                BaseFrameLayout.this.post(this);
                return;
            }
            finish();
        }

        private void finish() {
            reset();
            BaseFrameLayout.this.onPtrScrollFinish();
        }

        private void reset() {
            this.mIsRunning = false;
            this.mLastFlingY = 0;
            BaseFrameLayout.this.removeCallbacks(this);
        }

        public void abortIfWorking() {
            if (this.mIsRunning) {
                forceFinished();
                BaseFrameLayout.this.onPtrScrollAbort();
                reset();
            }
        }

        public void tryToScrollTo(int i, int i2) {
            if (BaseFrameLayout.this.mIndicator.isAlreadyHere(i)) {
                return;
            }
            this.mStart = BaseFrameLayout.this.mIndicator.getCurrentPosY();
            int i3 = i - this.mStart;
            BaseFrameLayout.this.removeCallbacks(this);
            forceFinished();
            this.mScroller.startScroll(0, 0, 0, i3, i2);
            this.mLastFlingY = 0;
            this.mIsRunning = true;
            BaseFrameLayout.this.post(this);
        }

        public void forceFinished() {
            Scroller scroller = this.mScroller;
            if (scroller == null || scroller.isFinished()) {
                return;
            }
            this.mScroller.forceFinished(true);
        }
    }
}
