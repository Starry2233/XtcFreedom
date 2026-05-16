package com.xtc.ui.widget.dialog;

import android.content.Context;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class ScrollableDoubleFlatBtnWithTitleDialog extends DoubleFlatBtnWithTitleDialog {
    private static final String TAG = "ScrollableDoubleFlatBtnWithTitleDialog";

    public ScrollableDoubleFlatBtnWithTitleDialog(Context context, boolean z) {
        this(context, z ? R.style.dialog_default_style_forbidSwipe : R.style.dialog_default_style);
    }

    public ScrollableDoubleFlatBtnWithTitleDialog(Context context, int i) {
        super(context, i, R.layout.layout_scrollable_double_flat_button_with_title_dialog);
    }
}
