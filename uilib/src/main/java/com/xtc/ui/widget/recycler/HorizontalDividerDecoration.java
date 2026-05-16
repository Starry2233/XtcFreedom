package com.xtc.ui.widget.recycler;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalDividerDecoration extends DividerDecoration {
    public HorizontalDividerDecoration(Context context) {
        super(context, 1);
    }

    public HorizontalDividerDecoration(Context context, int i) {
        super(context, 1, i);
    }

    public HorizontalDividerDecoration(Context context, Drawable drawable) {
        super(context, 1, drawable);
    }

    @Override // com.xtc.ui.widget.recycler.DividerDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        if (i == recyclerView.getAdapter().getItemCount() - 1) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(0, 0, 0, this.mDivider.getIntrinsicHeight());
        }
    }
}
