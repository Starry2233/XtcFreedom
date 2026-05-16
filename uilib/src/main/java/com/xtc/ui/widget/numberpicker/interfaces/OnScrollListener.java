package com.xtc.ui.widget.numberpicker.interfaces;

import com.xtc.ui.widget.numberpicker.view.NumberPickerView;

/* JADX INFO: loaded from: classes2.dex */
public interface OnScrollListener {
    public static final int SCROLL_STATE_FLING = 2;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

    void onScrollStateChange(NumberPickerView numberPickerView, int i);
}
