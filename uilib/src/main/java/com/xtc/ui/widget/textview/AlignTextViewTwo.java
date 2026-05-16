package com.xtc.ui.widget.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class AlignTextViewTwo extends TextView {
    private float marginLeft;
    private float marginRight;
    private final String namespace;
    private float paddingLeft;
    private float paddingRight;
    private Paint paint1;
    private String text;
    private int textColor;
    private float textShowWidth;
    private float textSize;

    public AlignTextViewTwo(Context context) {
        this(context, null);
    }

    public AlignTextViewTwo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlignTextViewTwo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.namespace = "http://www.xtc.com/";
        this.paint1 = new Paint();
        setTextIsSelectable(false);
        this.text = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "text");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AlignTextViewTwo);
        this.textShowWidth = typedArrayObtainStyledAttributes.getInt(R.styleable.AlignTextViewTwo_tv_maxWidth, 320);
        this.textSize = typedArrayObtainStyledAttributes.getInt(R.styleable.AlignTextViewTwo_tv_textSize, 33);
        this.textColor = typedArrayObtainStyledAttributes.getInt(R.styleable.AlignTextViewTwo_tv_textColor, -1);
        typedArrayObtainStyledAttributes.recycle();
        this.paint1.setTextSize(this.textSize);
        this.paint1.setColor(this.textColor);
        this.paint1.setAntiAlias(true);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        float f;
        this.text = getText().toString();
        if (TextUtils.isEmpty(this.text)) {
            return;
        }
        this.text = this.text.replaceAll("\\p{So}+", "☒");
        char[] charArray = this.text.toCharArray();
        int i2 = 0;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < charArray.length; i3++) {
            float fMeasureText = this.paint1.measureText(charArray, i3, 1);
            if (charArray[i3] == '\n') {
                i2++;
                f2 = 0.0f;
            } else {
                if (this.textShowWidth - f2 < fMeasureText) {
                    i = i2 + 1;
                    f = 0.0f;
                } else {
                    i = i2;
                    f = f2;
                }
                canvas.drawText(charArray, i3, 1, f, (i + 1) * this.textSize, this.paint1);
                f2 = f + fMeasureText;
                i2 = i;
            }
        }
        int i4 = i2 + 1;
        canvas.drawText("", 0.0f, (i4 * this.textSize) + 5.0f, this.paint1);
        setHeight((i4 * ((int) this.textSize)) + 10);
    }
}
