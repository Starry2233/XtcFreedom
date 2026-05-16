package com.xtc.ui.widget.indicator;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class OSHeadViewIndicator extends View {
    private static final String TAG = "OSHeadViewIndicator";
    private final int defaultColor;
    private final int defaultWidth;
    private final int gapWidth;
    private final int itemHeight;
    private int mCount;
    private int mIndex;
    private final Paint paint;
    private final RectF rectF;

    /* JADX INFO: renamed from: rx, reason: collision with root package name */
    private final float f7rx;
    private final float ry;
    private final int selectWidth;
    private final int top;

    public OSHeadViewIndicator(Context context, int i, int i2) {
        this(context, null);
        updateIndicator(i, i2);
    }

    public OSHeadViewIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet);
        updateIndicator(i, i2);
    }

    public OSHeadViewIndicator(Context context) {
        this(context, null);
    }

    public OSHeadViewIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OSHeadViewIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = getResources();
        setLayoutParams(new ViewGroup.LayoutParams(-1, resources.getDimensionPixelSize(R.dimen.dp_9)));
        this.paint = new Paint(1);
        this.selectWidth = resources.getDimensionPixelSize(R.dimen.dp_9);
        this.defaultWidth = resources.getDimensionPixelSize(R.dimen.dp_6);
        this.gapWidth = resources.getDimensionPixelSize(R.dimen.dp_4);
        this.top = resources.getDimensionPixelSize(R.dimen.dp_4);
        this.itemHeight = resources.getDimensionPixelSize(R.dimen.dp_4);
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dp_2);
        this.ry = dimensionPixelSize;
        this.f7rx = dimensionPixelSize;
        this.defaultColor = resources.getColor(R.color.color_66ffffff);
        this.rectF = new RectF();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mCount < 1) {
            return;
        }
        float width = (getWidth() - (((this.mCount - 1) * (this.gapWidth + this.defaultWidth)) + this.selectWidth)) / 2.0f;
        int i = 0;
        while (i < this.mCount) {
            boolean z = i == this.mIndex;
            this.paint.setColor(z ? -1 : this.defaultColor);
            int i2 = z ? this.selectWidth : this.defaultWidth;
            this.rectF.set(width, this.top, i2 + width, r6 + this.itemHeight);
            canvas.drawRoundRect(this.rectF, this.f7rx, this.ry, this.paint);
            width += i2 + this.gapWidth;
            i++;
        }
    }

    public void updateIndicator(int i, int i2) {
        this.mIndex = i;
        this.mCount = i2;
        invalidate();
    }
}
