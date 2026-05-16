package com.xtc.ui.widget.textview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xtc.log.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class FixedSizeTextView extends TextView {
    private static final String NAME_SPACE_ANDROID = "http://schemas.android.com/apk/res/android";
    private static final String NAME_TEXT_SIZE = "textSize";
    private static final String TAG = "FixedSizeTextView";
    private static final String UNIT_TYPE_SP = "sp";

    public FixedSizeTextView(Context context) {
        this(context, null);
    }

    public FixedSizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FixedSizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        resetTextSize(attributeSet);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (i == 2) {
            i = 1;
        }
        super.setTextSize(i, f);
    }

    private void resetTextSize(AttributeSet attributeSet) {
        String textSizeValue = getTextSizeValue(attributeSet);
        float valueIfSpUnit = textSizeValue != null ? getValueIfSpUnit(textSizeValue) : 15.0f;
        if (valueIfSpUnit < 0.0f) {
            return;
        }
        setTextSize(valueIfSpUnit);
    }

    private String getTextSizeValue(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return null;
        }
        return attributeSet.getAttributeValue(NAME_SPACE_ANDROID, NAME_TEXT_SIZE);
    }

    private float getValueIfSpUnit(String str) {
        if (str.startsWith("@")) {
            try {
                str = getResources().getString(Integer.parseInt(str.substring(1, str.length())));
            } catch (Exception e) {
                LogUtil.e(TAG, "getValueIfSpUnit error", e);
            }
        }
        return realGetValueIfSpUnit(str);
    }

    private float realGetValueIfSpUnit(String str) {
        int length = str.length();
        int i = length - 2;
        if (i <= 0 || !"sp".equalsIgnoreCase(str.substring(i, length))) {
            return -1.0f;
        }
        try {
            return Float.parseFloat(str.substring(0, i));
        } catch (Exception e) {
            LogUtil.e(TAG, "getNumberBySpUnit error", e);
            return -1.0f;
        }
    }
}
