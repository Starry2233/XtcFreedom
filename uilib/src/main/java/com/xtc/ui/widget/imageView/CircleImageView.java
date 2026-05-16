package com.xtc.ui.widget.imageView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.xtc.ui.widget.R;
import com.xtc.utils.ui.e;

/* JADX INFO: loaded from: classes2.dex */
public class CircleImageView extends ImageView {
    private static final String TAG = "CircleImageView";
    private static final Xfermode sXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    private boolean mHasStroke;
    private Bitmap mMaskBitmap;
    private Paint mPaint;
    private int mStrokeColor;
    private float mStrokeWidth;

    public CircleImageView(Context context) {
        this(context, null);
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        this.mPaint = new Paint();
        TypedArray typedArrayObtainStyledAttributes = attributeSet == null ? null : getContext().obtainStyledAttributes(attributeSet, R.styleable.CircleImageView);
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.mHasStroke = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CircleImageView_civHasStroke, true);
        this.mStrokeColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civStrokeColor, -1);
        this.mStrokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.CircleImageView_civStrokeWidth, e.b(getContext(), 1.5f));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            super.onDraw(canvas);
        } else {
            drawBySelf(canvas);
        }
    }

    private void drawBySelf(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawToCanvas(canvas, getSrcBmp(drawable));
        }
        canvas.restoreToCount(iSaveLayer);
    }

    private void drawToCanvas(Canvas canvas, Bitmap bitmap) {
        this.mPaint.setXfermode(null);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.mPaint);
    }

    private Bitmap getSrcBmp(Drawable drawable) {
        Bitmap bitmapCreateEmptyBmp = createEmptyBmp();
        Canvas canvas = new Canvas(bitmapCreateEmptyBmp);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        drawable.setBounds(0, 0, getWidth(), getHeight());
        drawable.draw(canvas);
        Bitmap bitmap = this.mMaskBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            this.mMaskBitmap = createMaskBitmap();
        }
        this.mPaint.reset();
        this.mPaint.setFilterBitmap(false);
        this.mPaint.setXfermode(sXfermode);
        canvas.drawBitmap(this.mMaskBitmap, 0.0f, 0.0f, this.mPaint);
        if (this.mHasStroke) {
            this.mPaint.setXfermode(null);
            this.mPaint.setColor(this.mStrokeColor);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(this.mStrokeWidth);
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            canvas.drawCircle(width, height, (width > height ? height : width) - (this.mStrokeWidth / 2.0f), this.mPaint);
        }
        return bitmapCreateEmptyBmp;
    }

    public Bitmap createMaskBitmap() {
        Bitmap bitmapCreateEmptyBmp = createEmptyBmp();
        Canvas canvas = new Canvas(bitmapCreateEmptyBmp);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        canvas.drawCircle(width, height, width > height ? height : width, paint);
        return bitmapCreateEmptyBmp;
    }

    private Bitmap createEmptyBmp() {
        return Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_4444);
    }

    public void setHasStroke(boolean z) {
        if (this.mHasStroke == z) {
            return;
        }
        this.mHasStroke = z;
        invalidate();
    }

    public void setStrokeWidth(float f) {
        if (this.mStrokeWidth == f) {
            return;
        }
        this.mStrokeWidth = f;
        invalidate();
    }

    public void setStrokeColor(int i) {
        if (this.mStrokeColor == i) {
            return;
        }
        this.mStrokeColor = i;
        invalidate();
    }

    public boolean isHasStroke() {
        return this.mHasStroke;
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public int getStrokeColor() {
        return this.mStrokeColor;
    }
}
