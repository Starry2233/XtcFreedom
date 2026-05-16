package com.xtc.ui.widget.textview;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlignTextView extends TextView {
    private static final String TAG = "AlignTextView";
    private Align align;
    private boolean firstCalc;
    private float lineSpacingAdd;
    private float lineSpacingMultiplier;
    private List<String> lines;
    private int maxLines;
    private int originalHeight;
    private int originalLineCount;
    private int originalPaddingBottom;
    private boolean setPaddingFromMe;
    private List<Integer> tailLines;
    private float textHeight;
    private float textLineSpaceExtra;
    private int width;

    public enum Align {
        ALIGN_LEFT,
        ALIGN_CENTER,
        ALIGN_RIGHT
    }

    public AlignTextView(Context context) {
        super(context);
        this.textLineSpaceExtra = 0.0f;
        this.lines = new ArrayList();
        this.tailLines = new ArrayList();
        this.align = Align.ALIGN_LEFT;
        this.firstCalc = true;
        this.lineSpacingMultiplier = 1.0f;
        this.lineSpacingAdd = 0.0f;
        this.originalHeight = 0;
        this.originalLineCount = 0;
        this.originalPaddingBottom = 0;
        this.setPaddingFromMe = false;
        setTextIsSelectable(false);
    }

    public AlignTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textLineSpaceExtra = 0.0f;
        this.lines = new ArrayList();
        this.tailLines = new ArrayList();
        this.align = Align.ALIGN_LEFT;
        this.firstCalc = true;
        this.lineSpacingMultiplier = 1.0f;
        this.lineSpacingAdd = 0.0f;
        this.originalHeight = 0;
        this.originalLineCount = 0;
        this.originalPaddingBottom = 0;
        this.setPaddingFromMe = false;
        setTextIsSelectable(false);
        this.lineSpacingMultiplier = attributeSet.getAttributeFloatValue("http://schemas.android.com/apk/res/android", "lineSpacingMultiplier", 1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.lineSpacingExtra});
        this.lineSpacingAdd = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.originalPaddingBottom = getPaddingBottom();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.xtc.ui.widget.R.styleable.AlignTextView);
        this.maxLines = typedArrayObtainStyledAttributes2.getInt(com.xtc.ui.widget.R.styleable.AlignTextView_maxLines, 0);
        int i = typedArrayObtainStyledAttributes2.getInt(com.xtc.ui.widget.R.styleable.AlignTextView_align, 0);
        if (i == 1) {
            this.align = Align.ALIGN_CENTER;
        } else if (i == 2) {
            this.align = Align.ALIGN_RIGHT;
        } else {
            this.align = Align.ALIGN_LEFT;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LogUtil.d(TAG, "onLayout--->>");
        LogUtil.d(TAG, "clear 之前:" + this.lines.size());
        super.onLayout(z, i, i2, i3, i4);
        if (this.firstCalc) {
            calc();
        }
    }

    private void calc() {
        this.width = getMeasuredWidth();
        String string = getText().toString();
        TextPaint paint = getPaint();
        this.lines.clear();
        this.tailLines.clear();
        LogUtil.d(TAG, "clear 之后:" + this.lines.size());
        for (String str : string.split("\\n")) {
            calc(paint, str);
        }
        measureTextViewHeight(string, paint.getTextSize(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        this.textHeight = (this.originalHeight * 1.0f) / this.originalLineCount;
        float f = this.textHeight;
        this.textLineSpaceExtra = ((this.lineSpacingMultiplier - 1.0f) * f) + this.lineSpacingAdd;
        int size = (int) ((this.textLineSpaceExtra + f) * (this.lines.size() - this.originalLineCount));
        this.setPaddingFromMe = true;
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), this.originalPaddingBottom + size);
        this.firstCalc = false;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        LogUtil.d(TAG, "ondraw:" + this.lines.size());
        if (this.firstCalc) {
            calc();
        }
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.drawableState = getDrawableState();
        this.width = getMeasuredWidth();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float textSize = getTextSize() - (((fontMetrics.bottom - fontMetrics.descent) + fontMetrics.ascent) - fontMetrics.top);
        float f = 2.0f;
        if ((getGravity() & 4096) == 0) {
            textSize += (this.textHeight - textSize) / 2.0f;
        }
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        this.width = (this.width - paddingLeft) - getPaddingRight();
        int size = this.lines.size();
        if (this.maxLines != 0) {
            int size2 = this.lines.size();
            int i = this.maxLines;
            if (size2 > i) {
                size = i;
            }
        }
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            float f2 = i3;
            float f3 = (this.textHeight * f2) + textSize;
            String str = this.lines.get(i3);
            float f4 = paddingLeft;
            float fMeasureText = this.width - paint.measureText(str);
            str.length();
            if (this.tailLines.contains(Integer.valueOf(i3))) {
                if (this.align == Align.ALIGN_CENTER) {
                    fMeasureText /= f;
                } else if (this.align == Align.ALIGN_RIGHT) {
                }
                f4 += fMeasureText;
            }
            float f5 = 0.0f;
            int i4 = 0;
            while (i4 < str.length()) {
                int i5 = i4 + 1;
                canvas.drawText(str.substring(i4, i5), paint.measureText(str.substring(i2, i4)) + (i4 * f5) + f4, paddingTop + f3 + (this.textLineSpaceExtra * f2), paint);
                i4 = i5;
                i2 = 0;
                f5 = 0.0f;
            }
            i3++;
            f = 2.0f;
            i2 = 0;
        }
    }

    public void setAlign(Align align) {
        this.align = align;
        invalidate();
    }

    private void calc(Paint paint, String str) {
        String strReplaceAll = str.replaceAll("\\p{So}+", "☒");
        if (strReplaceAll.length() == 0) {
            this.lines.add("\n");
            return;
        }
        int iMeasureText = (int) (this.width / paint.measureText("中"));
        int i = 0;
        StringBuilder sb = new StringBuilder(strReplaceAll.substring(0, Math.min(iMeasureText, strReplaceAll.length())));
        int i2 = iMeasureText;
        while (true) {
            if (i2 >= strReplaceAll.length()) {
                break;
            }
            int i3 = i2 + 1;
            if (paint.measureText(strReplaceAll.substring(i, i3)) > this.width) {
                this.lines.add(sb.toString());
                sb = new StringBuilder();
                if (strReplaceAll.length() - i2 > iMeasureText) {
                    int i4 = i2 + iMeasureText;
                    if (!TextUtils.isEmpty(strReplaceAll.substring(i2, i4))) {
                        sb.append(strReplaceAll.substring(i2, i4));
                        i3 = i2;
                    } else {
                        this.lines.add(strReplaceAll.substring(i2));
                    }
                    i = i2;
                    i2 = (i3 + iMeasureText) - 1;
                } else {
                    this.lines.add(strReplaceAll.substring(i2));
                    break;
                }
            } else {
                sb.append(strReplaceAll.charAt(i2));
            }
            i2++;
        }
        if (sb.length() > 0) {
            this.lines.add(sb.toString());
        }
        this.tailLines.add(Integer.valueOf(this.lines.size() - 1));
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.firstCalc = true;
        LogUtil.d(TAG, charSequence.toString());
        super.setText(charSequence, bufferType);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        if (!this.setPaddingFromMe) {
            this.originalPaddingBottom = i4;
        }
        this.setPaddingFromMe = false;
        super.setPadding(i, i2, i3, i4);
    }

    private void measureTextViewHeight(String str, float f, int i) {
        TextView textView = new TextView(getContext());
        if (this.maxLines != 0) {
            textView.setMaxLines(2);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        textView.setText(str);
        textView.setTextSize(0, f);
        textView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.originalLineCount = textView.getLineCount();
        this.originalHeight = textView.getMeasuredHeight();
    }
}
