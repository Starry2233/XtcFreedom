package com.xtc.ui.widget.animation.progressview;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.content.ContextCompat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class VideoLoadingProgressBar extends View {
    private ValueAnimator animator;
    private int direction;
    private int insideColor;
    private int maxProgress;
    private int outsideColor;
    private float outsideRadius;
    private Paint paint;
    private float progress;
    private String progressText;
    private int progressTextColor;
    private float progressTextSize;
    private float progressWidth;
    private Rect rect;

    enum DirectionEnum {
        LEFT(0, 180.0f),
        TOP(1, 270.0f),
        RIGHT(2, 0.0f),
        BOTTOM(3, 90.0f);

        private final float degree;
        private final int direction;

        DirectionEnum(int i, float f) {
            this.direction = i;
            this.degree = f;
        }

        public int getDirection() {
            return this.direction;
        }

        public float getDegree() {
            return this.degree;
        }

        public boolean equalsDescription(int i) {
            return this.direction == i;
        }

        public static DirectionEnum getDirection(int i) {
            for (DirectionEnum directionEnum : values()) {
                if (directionEnum.equalsDescription(i)) {
                    return directionEnum;
                }
            }
            return RIGHT;
        }

        public static float getDegree(int i) {
            DirectionEnum direction = getDirection(i);
            if (direction == null) {
                return 0.0f;
            }
            return direction.getDegree();
        }
    }

    public VideoLoadingProgressBar(Context context) {
        this(context, null);
    }

    public VideoLoadingProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoLoadingProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.VideoLoadingProgressBar, i, 0);
        this.outsideColor = typedArrayObtainStyledAttributes.getColor(R.styleable.VideoLoadingProgressBar_outside_color, ContextCompat.getColor(getContext(), R.color.color_FFFFFF));
        this.outsideRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.VideoLoadingProgressBar_outside_radius, dp2px(getContext(), 60.0f));
        this.insideColor = typedArrayObtainStyledAttributes.getColor(R.styleable.VideoLoadingProgressBar_inside_color, ContextCompat.getColor(getContext(), R.color.color_999999));
        this.progressTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.VideoLoadingProgressBar_progress_text_color, ContextCompat.getColor(getContext(), R.color.color_FFFFFF));
        this.progressTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.VideoLoadingProgressBar_progress_text_size, dp2px(getContext(), 14.0f));
        this.progressWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.VideoLoadingProgressBar_progress_width, dp2px(getContext(), 10.0f));
        this.progress = typedArrayObtainStyledAttributes.getFloat(R.styleable.VideoLoadingProgressBar_progress, 50.0f);
        this.maxProgress = typedArrayObtainStyledAttributes.getInt(R.styleable.VideoLoadingProgressBar_max_progress, 100);
        this.direction = typedArrayObtainStyledAttributes.getInt(R.styleable.VideoLoadingProgressBar_direction, 3);
        typedArrayObtainStyledAttributes.recycle();
        this.paint = new Paint();
    }

    private static float dp2px(Context context, float dp) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        this.paint.setColor(this.insideColor);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.progressWidth);
        this.paint.setAntiAlias(true);
        float f = width;
        canvas.drawCircle(f, f, this.outsideRadius, this.paint);
        this.paint.setColor(this.outsideColor);
        float f2 = this.outsideRadius;
        canvas.drawArc(new RectF(f - f2, f - f2, f + f2, f + f2), DirectionEnum.getDegree(this.direction), (this.progress / this.maxProgress) * 360.0f, false, this.paint);
        startRotateAnim();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            size = (int) ((this.outsideRadius * 2.0f) + this.progressWidth);
        }
        int size2 = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            size2 = (int) ((this.outsideRadius * 2.0f) + this.progressWidth);
        }
        setMeasuredDimension(size, size2);
    }

    private String getProgressText() {
        return ((int) ((this.progress / this.maxProgress) * 100.0f)) + "%";
    }

    public int getOutsideColor() {
        return this.outsideColor;
    }

    public void setOutsideColor(int i) {
        this.outsideColor = i;
    }

    public float getOutsideRadius() {
        return this.outsideRadius;
    }

    public void setOutsideRadius(float f) {
        this.outsideRadius = f;
    }

    public int getInsideColor() {
        return this.insideColor;
    }

    public void setInsideColor(int i) {
        this.insideColor = i;
    }

    public int getProgressTextColor() {
        return this.progressTextColor;
    }

    public void setProgressTextColor(int i) {
        this.progressTextColor = i;
    }

    public float getProgressTextSize() {
        return this.progressTextSize;
    }

    public void setProgressTextSize(float f) {
        this.progressTextSize = f;
    }

    public float getProgressWidth() {
        return this.progressWidth;
    }

    public void setProgressWidth(float f) {
        this.progressWidth = f;
    }

    public synchronized int getMaxProgress() {
        return this.maxProgress;
    }

    public synchronized void setMaxProgress(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("maxProgress should not be less than 0");
        }
        this.maxProgress = i;
    }

    public synchronized float getProgress() {
        return this.progress;
    }

    public synchronized void setProgress(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("progress should not be less than 0");
        }
        this.progress = i;
        postInvalidate();
    }

    private void startAnim(float f) {
        this.animator = ObjectAnimator.ofFloat(0.0f, f);
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xtc.ui.widget.animation.progressview.VideoLoadingProgressBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                VideoLoadingProgressBar.this.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                VideoLoadingProgressBar.this.postInvalidate();
            }
        });
        this.animator.setStartDelay(500L);
        this.animator.setDuration(Constants.DEFAULT_INIT_DELAY_TIME);
        this.animator.setInterpolator(new LinearInterpolator());
        this.animator.start();
    }

    private void startRotateAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.start();
    }
}
