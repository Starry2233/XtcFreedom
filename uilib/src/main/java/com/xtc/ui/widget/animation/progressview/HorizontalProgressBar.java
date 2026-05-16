package com.xtc.ui.widget.animation.progressview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalProgressBar extends BaseProgressBar {
    public HorizontalProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), measureHeight(i2));
        this.mRealWidth = (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) (getPaddingTop() + getPaddingBottom() + Math.max(Math.max(this.mReachedProgressBarHeight, this.mUnReachedProgressBarHeight), Math.abs(this.mPaint.descent() - this.mPaint.ascent())));
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0079 A[Catch: all -> 0x00ff, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x005a, B:7:0x0063, B:12:0x0075, B:14:0x0079, B:18:0x0088, B:19:0x00a0, B:21:0x00a4, B:23:0x00b3, B:25:0x00b7, B:30:0x00fa, B:27:0x00dc, B:29:0x00e0, B:8:0x0069, B:10:0x0070), top: B:36:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088 A[Catch: all -> 0x00ff, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x005a, B:7:0x0063, B:12:0x0075, B:14:0x0079, B:18:0x0088, B:19:0x00a0, B:21:0x00a4, B:23:0x00b3, B:25:0x00b7, B:30:0x00fa, B:27:0x00dc, B:29:0x00e0, B:8:0x0069, B:10:0x0070), top: B:36:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4 A[Catch: all -> 0x00ff, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x005a, B:7:0x0063, B:12:0x0075, B:14:0x0079, B:18:0x0088, B:19:0x00a0, B:21:0x00a4, B:23:0x00b3, B:25:0x00b7, B:30:0x00fa, B:27:0x00dc, B:29:0x00e0, B:8:0x0069, B:10:0x0070), top: B:36:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    @Override // android.widget.ProgressBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected synchronized void onDraw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.animation.progressview.HorizontalProgressBar.onDraw(android.graphics.Canvas):void");
    }
}
