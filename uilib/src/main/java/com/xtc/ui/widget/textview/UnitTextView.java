package com.xtc.ui.widget.textview;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.appcompat.widget.AppCompatTextView;
import android.util.AttributeSet;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class UnitTextView extends AppCompatTextView {
    private int fontUnit;

    public UnitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fontUnit = 1;
        init(context, attributeSet);
    }

    public UnitTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fontUnit = 1;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.UnitTextView, 0, 0);
            try {
                setTextSize(typedArrayObtainStyledAttributes.getInt(R.styleable.UnitTextView_font_unit_type, this.fontUnit), typedArrayObtainStyledAttributes.getFloat(R.styleable.UnitTextView_font_unit_size, getTextSize()));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public void setFontUnit(int i) {
        this.fontUnit = i;
    }
}
