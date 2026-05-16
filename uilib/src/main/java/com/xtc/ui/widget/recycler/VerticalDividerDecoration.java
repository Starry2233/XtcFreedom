package com.xtc.ui.widget.recycler;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalDividerDecoration extends DividerDecoration {
    public VerticalDividerDecoration(Context context) {
        super(context, 0);
    }

    public VerticalDividerDecoration(Context context, int i) {
        super(context, 0, i);
    }

    public VerticalDividerDecoration(Context context, Drawable drawable) {
        super(context, 0, drawable);
    }

    @Override // com.xtc.ui.widget.recycler.DividerDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        if (i == recyclerView.getAdapter().getItemCount() - 1) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(0, 0, this.mDivider.getIntrinsicHeight(), 0);
        }
    }
}
