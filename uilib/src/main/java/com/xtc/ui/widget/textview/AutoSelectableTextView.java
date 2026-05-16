package com.xtc.ui.widget.textview;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xtc.ui.widget.util.TypedValueCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class AutoSelectableTextView extends AppCompatTextView {
    private static final int MIN_SELECTION_LENGTH = 1;
    private boolean isAdjustingSelection;
    private int lastSelEnd;
    private int lastSelStart;

    public AutoSelectableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lastSelStart = -1;
        this.lastSelEnd = -1;
        TypedValueCompat.init(context);
        init();
    }

    private void init() {
        ensureSpannableBuffer();
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i, int i2) {
        if (ensureMinimumSelection(i, i2)) {
            return;
        }
        super.onSelectionChanged(i, i2);
        updateLastSelection(i, i2);
    }

    private boolean ensureMinimumSelection(int i, int i2) {
        int iClamp;
        int iMin;
        int iMax;
        if (this.isAdjustingSelection) {
            return false;
        }
        CharSequence text = getText();
        int length = text != null ? text.length() : 0;
        if (length == 0 || (iClamp = clamp(i, length)) != clamp(i2, length)) {
            return false;
        }
        Spannable spannableEnsureSpannableBuffer = ensureSpannableBuffer();
        if (this.lastSelEnd == iClamp && this.lastSelStart < iClamp) {
            iMax = Math.max(0, iClamp - 1);
        } else {
            if ((this.lastSelStart == iClamp && this.lastSelEnd > iClamp) || iClamp <= 0) {
                iMin = Math.min(length, iClamp + 1);
                this.isAdjustingSelection = true;
                Selection.setSelection(spannableEnsureSpannableBuffer, iClamp, iMin);
                this.isAdjustingSelection = false;
                return true;
            }
            iMax = iClamp - 1;
        }
        int i3 = iMax;
        iMin = iClamp;
        iClamp = i3;
        this.isAdjustingSelection = true;
        Selection.setSelection(spannableEnsureSpannableBuffer, iClamp, iMin);
        this.isAdjustingSelection = false;
        return true;
    }

    private Spannable ensureSpannableBuffer() {
        CharSequence text = getText();
        if (text instanceof Spannable) {
            return (Spannable) text;
        }
        setText(text == null ? new SpannableString("") : new SpannableString(text), TextView.BufferType.SPANNABLE);
        return (Spannable) getText();
    }

    private void updateLastSelection(int i, int i2) {
        this.lastSelStart = i;
        this.lastSelEnd = i2;
    }

    private int clamp(int i, int i2) {
        return Math.max(0, Math.min(i, i2));
    }

    public void forceShowSelectionHandles() {
        try {
            setTextIsSelectable(true);
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            if (obj == null) {
                return;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("mSelectionModifierCursorController");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                return;
            }
            Method declaredMethod = obj2.getClass().getDeclaredMethod("show", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj2, new Object[0]);
        } catch (Exception unused) {
        }
    }
}
