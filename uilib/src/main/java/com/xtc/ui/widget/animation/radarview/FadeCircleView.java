package com.xtc.ui.widget.animation.radarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
class FadeCircleView extends View {
    private int centerX;
    private int centerY;
    private Context context;
    private Paint mPaint;

    private void initData() {
    }

    public FadeCircleView(Context context) {
        this(context, null);
    }

    public FadeCircleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FadeCircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        initView();
        initData();
    }

    private void initView() {
        this.mPaint = new Paint();
        this.mPaint.setColor(Color.parseColor("#ffffffff"));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.centerX = i / 2;
        this.centerY = i2 / 2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.centerX, this.centerY, getResources().getDimension(R.dimen.dp_33), this.mPaint);
    }
}
