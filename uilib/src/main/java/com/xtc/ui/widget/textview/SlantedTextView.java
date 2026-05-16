package com.xtc.ui.widget.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class SlantedTextView extends View {
    private static final String TAG = "SlantedTextView";
    int DEFAULT_SLANTED_DEGREES;
    private int mMode;
    private Paint mPaint;
    private int mSlantedBackgroundColor;
    private float mSlantedLength;
    private String mSlantedText;
    private int mTextColor;
    private TextPaint mTextPaint;
    private float mTextSize;
    int slantedDegrees;

    interface SlantedMode {
        public static final int MODE_LEFT = 0;
        public static final int MODE_LEFT_BOTTOM = 2;
        public static final int MODE_LEFT_BOTTOM_TRIANGLE = 6;
        public static final int MODE_LEFT_TRIANGLE = 4;
        public static final int MODE_RIGHT = 1;
        public static final int MODE_RIGHT_BOTTOM = 3;
        public static final int MODE_RIGHT_BOTTOM_TRIANGLE = 7;
        public static final int MODE_RIGHT_TRIANGLE = 5;
    }

    public SlantedTextView(Context context) {
        this(context, null);
    }

    public SlantedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public SlantedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMode = 0;
        this.DEFAULT_SLANTED_DEGREES = 45;
        this.mSlantedLength = 40.0f;
        this.mSlantedBackgroundColor = 0;
        this.mTextSize = 16.0f;
        this.mTextColor = -1;
        this.mSlantedText = "";
        init(attributeSet);
    }

    public SlantedTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMode = 0;
        this.DEFAULT_SLANTED_DEGREES = 45;
        this.mSlantedLength = 40.0f;
        this.mSlantedBackgroundColor = 0;
        this.mTextSize = 16.0f;
        this.mTextColor = -1;
        this.mSlantedText = "";
        init(attributeSet);
    }

    public void init(AttributeSet attributeSet) {
        initAttrs(attributeSet);
        initPaints();
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.SlantedTextView);
        this.mTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.SlantedTextView_slantedTextSize, this.mTextSize);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SlantedTextView_slantedTextColor, this.mTextColor);
        this.mSlantedLength = typedArrayObtainStyledAttributes.getDimension(R.styleable.SlantedTextView_slantedLength, this.mSlantedLength);
        this.mSlantedBackgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SlantedTextView_slantedBackgroundColor, this.mSlantedBackgroundColor);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SlantedTextView_slantedText)) {
            this.mSlantedText = typedArrayObtainStyledAttributes.getString(R.styleable.SlantedTextView_slantedText);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SlantedTextView_slantedMode)) {
            this.mMode = typedArrayObtainStyledAttributes.getInt(R.styleable.SlantedTextView_slantedMode, 0);
        }
        this.slantedDegrees = typedArrayObtainStyledAttributes.getInteger(R.styleable.SlantedTextView_slantedDegree, this.DEFAULT_SLANTED_DEGREES);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initPaints() {
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.mPaint.setAntiAlias(true);
        this.mPaint.setColor(this.mSlantedBackgroundColor);
        this.mTextPaint = new TextPaint(1);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize(this.mTextSize);
        this.mTextPaint.setColor(this.mTextColor);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        drawBackground(canvas);
        drawText(canvas);
    }

    private void drawBackground(Canvas canvas) {
        Path path = new Path();
        int width = getWidth();
        int height = getHeight();
        switch (this.mMode) {
            case 0:
                path = getModeLeftPath(path, width, height);
                break;
            case 1:
                path = getModeRightPath(path, width, height);
                break;
            case 2:
                path = getModeLeftBottomPath(path, width, height);
                break;
            case 3:
                path = getModeRightBottomPath(path, width, height);
                break;
            case 4:
                path = getModeLeftTrianglePath(path, width, height);
                break;
            case 5:
                path = getModeRightTrianglePath(path, width, height);
                break;
            case 6:
                path = getModeLeftBottomTrianglePath(path, width, height);
                break;
            case 7:
                path = getModeRightBottomTrianglePath(path, width, height);
                break;
            default:
                Log.d(TAG, "mode is error!");
                break;
        }
        path.close();
        canvas.drawPath(path, this.mPaint);
        canvas.save();
    }

    private Path getModeLeftPath(Path path, int i, int i2) {
        float f = i;
        path.moveTo(f, 0.0f);
        float f2 = i2;
        path.lineTo(0.0f, f2);
        path.lineTo(0.0f, f2 - this.mSlantedLength);
        path.lineTo(f - this.mSlantedLength, 0.0f);
        return path;
    }

    private Path getModeRightPath(Path path, int i, int i2) {
        float f = i;
        float f2 = f - this.mSlantedLength;
        if (Build.VERSION.SDK_INT >= 21) {
            float f3 = f2 * 2.0f;
            path.addArc(f - f3, 0.0f, f, f3, 0.0f, -90.0f);
        } else {
            float f4 = f2 * 2.0f;
            path.addArc(new RectF(f - f4, 0.0f, f, f4), 0.0f, -90.0f);
        }
        Path path2 = new Path();
        path2.moveTo(this.mSlantedLength, 0.0f);
        path2.lineTo(0.0f, 0.0f);
        float f5 = i2;
        path2.lineTo(f, f5);
        path2.lineTo(f, f5 - this.mSlantedLength);
        path.op(path2, Path.Op.UNION);
        return path;
    }

    private Path getModeLeftBottomPath(Path path, int i, int i2) {
        float f = i;
        float f2 = i2;
        path.lineTo(f, f2);
        path.lineTo(f - this.mSlantedLength, f2);
        path.lineTo(0.0f, this.mSlantedLength);
        return path;
    }

    private Path getModeRightBottomPath(Path path, int i, int i2) {
        float f = i2;
        path.moveTo(0.0f, f);
        path.lineTo(this.mSlantedLength, f);
        float f2 = i;
        path.lineTo(f2, this.mSlantedLength);
        path.lineTo(f2, 0.0f);
        return path;
    }

    private Path getModeLeftTrianglePath(Path path, int i, int i2) {
        path.lineTo(0.0f, i2);
        path.lineTo(i, 0.0f);
        return path;
    }

    private Path getModeRightTrianglePath(Path path, int i, int i2) {
        float f = i;
        path.lineTo(f, 0.0f);
        path.lineTo(f, i2);
        return path;
    }

    private Path getModeLeftBottomTrianglePath(Path path, int i, int i2) {
        float f = i2;
        path.lineTo(i, f);
        path.lineTo(0.0f, f);
        return path;
    }

    private Path getModeRightBottomTrianglePath(Path path, int i, int i2) {
        float f = i2;
        path.moveTo(0.0f, f);
        float f2 = i;
        path.lineTo(f2, f);
        path.lineTo(f2, 0.0f);
        return path;
    }

    private void drawText(Canvas canvas) {
        LogUtil.i(TAG, "drawText: canvas.width = " + canvas.getWidth() + ", canvas.height = " + canvas.getHeight() + ", slantedLength = " + this.mSlantedLength);
        float[] fArrCalculateXY = calculateXY((int) (((float) canvas.getWidth()) - (this.mSlantedLength / 2.0f)), (int) (((float) canvas.getHeight()) - (this.mSlantedLength / 2.0f)));
        float f = fArrCalculateXY[0];
        float f2 = fArrCalculateXY[1];
        canvas.rotate(fArrCalculateXY[4], fArrCalculateXY[2], fArrCalculateXY[3]);
        canvas.drawText(this.mSlantedText, f, f2, this.mTextPaint);
    }

    private float[] calculateXY(int i, int i2) {
        float[] fArr = new float[5];
        int i3 = (int) (this.mSlantedLength / 2.0f);
        switch (this.mMode) {
            case 0:
            case 4:
                RectF rectF = new RectF(new Rect(0, 0, i, i2));
                TextPaint textPaint = this.mTextPaint;
                String str = this.mSlantedText;
                rectF.right = textPaint.measureText(str, 0, str.length());
                rectF.bottom = this.mTextPaint.descent() - this.mTextPaint.ascent();
                rectF.left += (r1.width() - rectF.right) / 2.0f;
                rectF.top += (r1.height() - rectF.bottom) / 2.0f;
                fArr[0] = rectF.left;
                fArr[1] = rectF.top - this.mTextPaint.ascent();
                fArr[2] = i / 2;
                fArr[3] = i2 / 2;
                fArr[4] = -this.slantedDegrees;
                return fArr;
            case 1:
            case 5:
                RectF rectF2 = new RectF(new Rect(i3, 0, i + i3, i2));
                TextPaint textPaint2 = this.mTextPaint;
                String str2 = this.mSlantedText;
                rectF2.right = textPaint2.measureText(str2, 0, str2.length());
                rectF2.bottom = this.mTextPaint.descent() - this.mTextPaint.ascent();
                rectF2.left += (r3.width() - rectF2.right) / 2.0f;
                rectF2.top += (r3.height() - rectF2.bottom) / 2.0f;
                fArr[0] = rectF2.left;
                fArr[1] = (rectF2.top - this.mTextPaint.ascent()) + 3.0f;
                fArr[2] = (i / 2) + i3;
                fArr[3] = i2 / 2;
                fArr[4] = this.slantedDegrees;
                return fArr;
            case 2:
            case 6:
                RectF rectF3 = new RectF(new Rect(0, i3, i, i2 + i3));
                TextPaint textPaint3 = this.mTextPaint;
                String str3 = this.mSlantedText;
                rectF3.right = textPaint3.measureText(str3, 0, str3.length());
                rectF3.bottom = this.mTextPaint.descent() - this.mTextPaint.ascent();
                rectF3.left += (r3.width() - rectF3.right) / 2.0f;
                rectF3.top += (r3.height() - rectF3.bottom) / 2.0f;
                fArr[0] = rectF3.left;
                fArr[1] = rectF3.top - this.mTextPaint.ascent();
                fArr[2] = i / 2;
                fArr[3] = (i2 / 2) + i3;
                fArr[4] = this.slantedDegrees;
                return fArr;
            case 3:
            case 7:
                RectF rectF4 = new RectF(new Rect(i3, i3, i + i3, i2 + i3));
                TextPaint textPaint4 = this.mTextPaint;
                String str4 = this.mSlantedText;
                rectF4.right = textPaint4.measureText(str4, 0, str4.length());
                rectF4.bottom = this.mTextPaint.descent() - this.mTextPaint.ascent();
                rectF4.left += (r3.width() - rectF4.right) / 2.0f;
                rectF4.top += (r3.height() - rectF4.bottom) / 2.0f;
                fArr[0] = rectF4.left;
                fArr[1] = rectF4.top - this.mTextPaint.ascent();
                fArr[2] = (i / 2) + i3;
                fArr[3] = (i2 / 2) + i3;
                fArr[4] = -this.slantedDegrees;
                return fArr;
            default:
                Log.d(TAG, "mode is error!");
                return fArr;
        }
    }

    public SlantedTextView setText(String str) {
        this.mSlantedText = str;
        postInvalidate();
        return this;
    }

    public SlantedTextView setText(int i) {
        String string = getResources().getString(i);
        if (!TextUtils.isEmpty(string)) {
            setText(string);
        }
        return this;
    }

    public String getText() {
        return this.mSlantedText;
    }

    public SlantedTextView setSlantedBackgroundColor(int i) {
        this.mSlantedBackgroundColor = i;
        this.mPaint.setColor(this.mSlantedBackgroundColor);
        postInvalidate();
        return this;
    }

    public SlantedTextView setTextColor(int i) {
        this.mTextColor = i;
        this.mTextPaint.setColor(this.mTextColor);
        postInvalidate();
        return this;
    }

    public SlantedTextView setTextSize(int i) {
        this.mTextSize = i;
        this.mTextPaint.setTextSize(this.mTextSize);
        postInvalidate();
        return this;
    }

    public SlantedTextView setSlantedLength(int i) {
        this.mSlantedLength = i;
        postInvalidate();
        return this;
    }

    public SlantedTextView setMode(int i) {
        int i2 = this.mMode;
        if (i2 > 7 || i2 < 0) {
            throw new IllegalArgumentException(i + "is illegal argument ,please use right value");
        }
        this.mMode = i;
        postInvalidate();
        return this;
    }

    public int getMode() {
        return this.mMode;
    }
}
