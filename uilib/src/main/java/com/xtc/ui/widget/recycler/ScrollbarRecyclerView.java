package com.xtc.ui.widget.recycler;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.animation.PathInterpolator;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class ScrollbarRecyclerView extends RecyclerView {
    private static final int BOTTOM = -1;
    private static final int CENTER = 0;
    private static final float COEFFICIENT = 0.4f;
    private static int DEFAULT_ALPHA_BG = 102;
    private static int DEFAULT_ALPHA_THUMB = 255;
    private static final int MAX_ANIM_SCROLL = 4;
    private static final int START_DISMISS = 12;
    private static final String TAG = "ScrollbarRecyclerView";
    private static final int TOP = 1;
    private ValueAnimator alphaAnimator;
    private int alphaBg;
    private int alphaThumb;
    private boolean barVisible;
    private int bgColor;
    private float bgPadding;
    private Paint bgPaint;
    private float defaultThumbHeight;
    private int directionFlag;
    private boolean isActionUp;
    private Handler mainHandler;
    private float rightMargin;
    private float rvHeight;
    private float rvScrollY;
    private int rvWidth;
    private float scrollbarHeight;
    private float scrollbarWidth;
    private int thumbColor;
    private float thumbHeight;
    private float thumbHeightMinus;
    private Paint thumbPaint;
    private float thumbTopOffset;
    private float topMargin;

    public ScrollbarRecyclerView(Context context) {
        this(context, null);
    }

    public ScrollbarRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollbarRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.alphaBg = DEFAULT_ALPHA_BG;
        this.alphaThumb = DEFAULT_ALPHA_THUMB;
        this.mainHandler = new Handler(Looper.getMainLooper()) { // from class: com.xtc.ui.widget.recycler.ScrollbarRecyclerView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 12) {
                    return;
                }
                ScrollbarRecyclerView.this.alphaAnimator.start();
            }
        };
        this.barVisible = true;
        Resources resources = context.getResources();
        this.scrollbarWidth = resources.getDimension(R.dimen.scrollbarRv_default_bg_width);
        this.scrollbarHeight = resources.getDimension(R.dimen.scrollbarRv_default_bg_height);
        this.topMargin = resources.getDimension(R.dimen.scrollbarRv_default_bg_margin_top);
        this.rightMargin = resources.getDimension(R.dimen.scrollbarRv_default_bg_margin_right);
        this.bgPadding = resources.getDimension(R.dimen.scrollbarRv_default_bg_padding);
        this.defaultThumbHeight = resources.getDimension(R.dimen.scrollbarRv_default_thumb_height);
        this.bgColor = resources.getColor(R.color.color_ffffff);
        int color = resources.getColor(R.color.color_ffffff);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ScrollbarRecyclerView);
        if (typedArrayObtainStyledAttributes != null) {
            this.thumbColor = typedArrayObtainStyledAttributes.getInt(R.styleable.ScrollbarRecyclerView_thumbColor, color);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.thumbColor = color;
        }
        this.thumbHeight = this.defaultThumbHeight;
        this.directionFlag = 1;
        initAlphaAnimator();
        setVerticalScrollBarEnabled(false);
        initPaint();
        setOnScrollListener();
        LogUtil.i(TAG, "init completed --->");
    }

    private void initAlphaAnimator() {
        this.alphaAnimator = new ValueAnimator();
        this.alphaAnimator.setDuration(720L);
        this.alphaAnimator.setFloatValues(0.0f, 1.0f);
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.6f, 0.0f);
        path.lineTo(1.0f, 1.0f);
        if (Build.VERSION.SDK_INT >= 21) {
            this.alphaAnimator.setInterpolator(new PathInterpolator(path));
        }
        this.alphaAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.recycler.ScrollbarRecyclerView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (fFloatValue > 0.0f) {
                    ScrollbarRecyclerView.this.alphaBg = (int) (ScrollbarRecyclerView.DEFAULT_ALPHA_BG - (ScrollbarRecyclerView.DEFAULT_ALPHA_BG * fFloatValue));
                    ScrollbarRecyclerView.this.alphaThumb = (int) (ScrollbarRecyclerView.DEFAULT_ALPHA_THUMB - (fFloatValue * ScrollbarRecyclerView.DEFAULT_ALPHA_THUMB));
                    ScrollbarRecyclerView.this.invalidate();
                }
            }
        });
    }

    private void initPaint() {
        this.bgPaint = new Paint();
        this.bgPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.bgPaint.setAntiAlias(true);
        this.bgPaint.setColor(this.bgColor);
        this.thumbPaint = new Paint();
        this.thumbPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.thumbPaint.setAntiAlias(true);
        this.thumbPaint.setColor(this.thumbColor);
    }

    private void setOnScrollListener() {
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xtc.ui.widget.recycler.ScrollbarRecyclerView.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    ScrollbarRecyclerView.this.stopScrolling();
                }
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                ScrollbarRecyclerView.this.rvScrollY += i2;
                if (i2 != 0) {
                    ScrollbarRecyclerView.this.resetThumbUi();
                }
                super.onScrolled(recyclerView, i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopScrolling() {
        int iComputeVerticalScrollOffset = computeVerticalScrollOffset();
        int iComputeVerticalScrollExtent = computeVerticalScrollExtent();
        int iComputeVerticalScrollRange = computeVerticalScrollRange();
        if (iComputeVerticalScrollOffset == 0) {
            this.rvScrollY = 0.0f;
        } else if (iComputeVerticalScrollExtent + iComputeVerticalScrollOffset >= iComputeVerticalScrollRange) {
            this.rvHeight = this.rvScrollY;
        }
        if (this.isActionUp) {
            startDismiss(true);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        startDismiss(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.barVisible) {
            drawCustomBars(canvas);
        }
    }

    public void setScrollbarVisible(boolean z) {
        LogUtil.i(TAG, "setScrollbarVisible = " + z);
        this.barVisible = z;
    }

    private void drawCustomBars(Canvas canvas) {
        if (this.rvWidth == 0) {
            this.rvWidth = getWidth();
        }
        if (this.rvHeight == 0.0f) {
            this.rvHeight = computeVerticalScrollRange() - computeVerticalScrollExtent();
        }
        if (this.rvHeight <= 0.0f) {
            return;
        }
        this.bgPaint.setAlpha(this.alphaBg);
        float f = this.rvWidth - this.rightMargin;
        float f2 = this.scrollbarWidth;
        float f3 = f - f2;
        float f4 = this.topMargin;
        float f5 = f2 / 2.0f;
        canvas.drawRoundRect(new RectF(f3, f4, f, this.scrollbarHeight + f4), f5, f5, this.bgPaint);
        float f6 = this.scrollbarHeight - this.defaultThumbHeight;
        float f7 = this.bgPadding;
        float f8 = f6 - (2.0f * f7);
        float f9 = f4 + f7;
        float f10 = ((this.rvScrollY / this.rvHeight) * f8) + f9;
        float f11 = f8 + f9;
        if (f10 <= f9) {
            this.directionFlag = 1;
        } else if (f10 >= f11) {
            this.directionFlag = -1;
            f9 = f11;
        } else {
            f9 = f10;
        }
        float f12 = f9 + this.thumbTopOffset;
        this.thumbHeight = this.defaultThumbHeight - this.thumbHeightMinus;
        this.thumbPaint.setAlpha(this.alphaThumb);
        float f13 = this.bgPadding;
        float f14 = f5 - f13;
        canvas.drawRoundRect(new RectF(f3 + f13, f12, f - f13, this.thumbHeight + f12), f14, f14, this.thumbPaint);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        LogUtil.i(TAG, "scrollToPosition = " + i);
        super.scrollToPosition(i);
        RecyclerView.Adapter adapter = getAdapter();
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (adapter == null || layoutManager == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        if (layoutManager instanceof GridLayoutManager) {
            int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
            int i2 = itemCount % spanCount;
            itemCount /= spanCount;
            if (i2 != 0) {
                itemCount++;
            }
            i /= spanCount;
        } else if (!(layoutManager instanceof LinearLayoutManager)) {
            LogUtil.w(TAG, "这个 LayoutManager 不处理 --> " + layoutManager);
            i = 0;
            itemCount = 0;
        }
        if (itemCount == 0) {
            return;
        }
        this.rvScrollY = (computeVerticalScrollRange() / itemCount) * i;
        startDismiss(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            if (r0 == 0) goto L16
            r1 = 1
            if (r0 == r1) goto L10
            r2 = 2
            if (r0 == r2) goto L19
            r2 = 3
            if (r0 == r2) goto L10
            goto L1c
        L10:
            r3.isActionUp = r1
            r3.resetThumbUi()
            goto L1c
        L16:
            r0 = 0
            r3.isActionUp = r0
        L19:
            r3.changeThumbUi()
        L1c:
            boolean r4 = super.onTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.recycler.ScrollbarRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void changeThumbUi() {
        this.alphaAnimator.cancel();
        this.alphaBg = DEFAULT_ALPHA_BG;
        this.alphaThumb = DEFAULT_ALPHA_THUMB;
        if (this.directionFlag == 1) {
            float f = this.thumbHeightMinus;
            if (f < 4.0f) {
                this.thumbHeightMinus = f + COEFFICIENT;
                return;
            }
        }
        if (this.directionFlag == -1) {
            float f2 = this.thumbHeightMinus;
            if (f2 < 4.0f) {
                this.thumbHeightMinus = f2 + COEFFICIENT;
                this.thumbTopOffset += COEFFICIENT;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetThumbUi() {
        this.directionFlag = 0;
        this.thumbHeightMinus = 0.0f;
        this.thumbTopOffset = 0.0f;
    }

    private void startDismiss(boolean z) {
        this.mainHandler.removeMessages(12);
        if (this.alphaAnimator.isRunning()) {
            LogUtil.d(TAG, "前一个 动画进行中 , return !");
        } else if (z) {
            this.mainHandler.sendEmptyMessageDelayed(12, 1000L);
        } else {
            this.mainHandler.sendEmptyMessage(12);
        }
    }

    public void setThumbColor(int i) {
        if (this.thumbColor == i) {
            return;
        }
        this.thumbColor = i;
        this.thumbPaint.setColor(this.thumbColor);
    }

    public int getThumbColor() {
        return this.thumbColor;
    }
}
