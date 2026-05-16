package com.xtc.ui.widget.refreshview.difviewhandler;

import android.os.Build;
import android.view.View;
import android.widget.AbsListView;
import com.xtc.ui.widget.refreshview.PtrFrameLayout;
import com.xtc.ui.widget.refreshview.interfaces.PtrHandler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PtrDefaultHandler implements PtrHandler {
    @Override // com.xtc.ui.widget.refreshview.interfaces.PtrHandler
    public boolean checkCanDoRefresh(PtrFrameLayout ptrFrameLayout, View view, View view2) {
        return checkContentCanBePulledDown(ptrFrameLayout, view, view2);
    }

    private boolean checkContentCanBePulledDown(PtrFrameLayout ptrFrameLayout, View view, View view2) {
        return !canChildScrollUp(view);
    }

    private boolean canChildScrollUp(View view) {
        if (Build.VERSION.SDK_INT < 14) {
            if (!(view instanceof AbsListView)) {
                return view.getScrollY() > 0;
            }
            AbsListView absListView = (AbsListView) view;
            return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
        }
        return view.canScrollVertically(-1);
    }
}
