package com.xtc.ui.widget.readremind;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class ReadRemindView extends TextView {
    private static final String TAG = "ReadRemindView";
    private final int CIRCLE_NO_CONTENT;
    private final int RECTANGLE_NUMBER_TEN;
    private final int RECTANGLE_NUMBER_UNIT;
    private final int RECTANGLE_STRING;
    private int backgroundColor;
    private Context context;
    private int heightExactly;
    private int mCircleRadius;
    private int mHeight;
    private Paint mPaintCircle;
    private Paint mPaintRec;
    private int mTextColor;
    private int mTextSize;
    private String mTextString;
    private int mTextViewPaddingLeft;
    private int mTextViewPaddingTop;
    private RectF rectF;
    private int type;

    public ReadRemindView(Context context) {
        this(context, null);
    }

    public ReadRemindView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ReadRemindView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.CIRCLE_NO_CONTENT = 1;
        this.RECTANGLE_NUMBER_UNIT = 2;
        this.RECTANGLE_NUMBER_TEN = 3;
        this.RECTANGLE_STRING = 4;
        this.mTextViewPaddingTop = 4;
        this.mTextViewPaddingLeft = 5;
        this.context = context;
        initAttr(attributeSet);
        initView();
        initData();
    }

    private void initAttr(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, R.styleable.ReadRemindView);
        this.backgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ReadRemindView_remindBackground, Color.parseColor("#ff4444"));
        this.mCircleRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ReadRemindView_remindCircleRadius, dip2Px(4.0f));
        this.mTextSize = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ReadRemindView_remindTextSize, 14);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ReadRemindView_remindTextColor, Color.parseColor("#ffffff"));
        setTextSize(this.mTextSize);
        setTextColor(this.mTextColor);
        setGravity(17);
    }

    private void initView() {
        dealType();
    }

    private void initData() {
        this.mPaintRec = new Paint();
        this.mPaintRec.setColor(this.backgroundColor);
        this.mPaintRec.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaintRec.setAntiAlias(true);
        this.mPaintCircle = new Paint();
        this.mPaintCircle.setColor(this.backgroundColor);
        this.mPaintCircle.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaintCircle.setAntiAlias(true);
    }

    private void dealType() {
        this.mTextString = (String) getText();
        LogUtil.i(TAG, "dealType =" + this.mTextString);
        if (TextUtils.isEmpty(this.mTextString)) {
            LogUtil.i(TAG, "text is null or ");
            this.type = 1;
            return;
        }
        this.mHeight = ((int) getTextViewHeight()) + dip2Px(5.0f);
        if (isDigit(this.mTextString)) {
            if (Integer.valueOf(this.mTextString).intValue() >= 10) {
                this.type = 3;
            }
            if (Integer.valueOf(this.mTextString).intValue() >= 10 || Integer.valueOf(this.mTextString).intValue() < 0) {
                return;
            }
            this.type = 2;
            return;
        }
        this.type = 4;
    }

    public void setReadRemindText(int i) {
        this.mTextString = i + "";
        if (i > 99) {
            setText("99+");
        } else {
            setText("" + i);
        }
        if (i >= 10) {
            this.type = 3;
        }
        if (i < 10 && i >= 0) {
            this.type = 2;
        }
        this.mHeight = ((int) getTextViewHeight()) + dip2Px(this.mTextViewPaddingTop);
        invalidate();
    }

    public void setReadRemindText(String str) {
        this.mTextString = str;
        if (str == null) {
            return;
        }
        setText(str);
        if (isDigit(str)) {
            setReadRemindText(Integer.valueOf(str).intValue());
            return;
        }
        this.type = 4;
        this.mHeight = ((int) getTextViewHeight()) + dip2Px(this.mTextViewPaddingTop);
        invalidate();
    }

    private int dip2Px(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private float getTextViewHeight() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return fontMetrics.descent - fontMetrics.ascent;
    }

    private float getTextViewWidth() {
        return getPaint().measureText((String) getText());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMakeMeasureSpec3;
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            this.mHeight = View.MeasureSpec.getSize(i2);
            this.heightExactly = this.mHeight;
        }
        int i3 = this.type;
        if (i3 == 1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mCircleRadius * 2, 1073741824);
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.mCircleRadius * 2, 1073741824);
        } else if (i3 == 2) {
            int i4 = this.heightExactly;
            if (i4 != 0) {
                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            } else {
                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
            }
            iMakeMeasureSpec2 = iMakeMeasureSpec3;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
        } else if (i3 == 3 || i3 == 4) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.mHeight + (dip2Px(this.mTextViewPaddingLeft) * 2), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mCircleRadius * 2, 1073741824);
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.mCircleRadius * 2, 1073741824);
        }
        super.onMeasure(iMakeMeasureSpec2, iMakeMeasureSpec);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i = this.type;
        if (i == 1) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mCircleRadius, this.mPaintCircle);
        } else if (i == 2) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mHeight / 2, this.mPaintCircle);
        } else if (i == 3 || i == 4) {
            this.rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            RectF rectF = this.rectF;
            int i2 = this.mHeight;
            canvas.drawRoundRect(rectF, i2 / 2, i2 / 2, this.mPaintRec);
        } else {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mCircleRadius, this.mPaintCircle);
        }
        setGravity(17);
        super.onDraw(canvas);
    }

    private boolean isDigit(String str) {
        if (isEmptyOrNullOrBlank(str)) {
            return false;
        }
        return isMatch("[0-9]*", str);
    }

    private boolean isEmptyOrNullOrBlank(String str) {
        return str == null || "".equals(str.trim());
    }

    private boolean isMatch(String str, String str2) {
        return Pattern.compile(str).matcher(str2).matches();
    }
}
