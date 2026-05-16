package com.xtc.ui.widget.ptrrefresh.header.checker;

import android.os.Build;
import androidx.core.view.ViewCompat;
import android.view.View;
import android.widget.AbsListView;
import com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DefaultRefreshChecker implements RefreshChecker {
    public static boolean canChildScrollUp(View view) {
        if (Build.VERSION.SDK_INT < 14) {
            if (!(view instanceof AbsListView)) {
                return ViewCompat.canScrollVertically(view, -1) || view.getScrollY() > 0;
            }
            AbsListView absListView = (AbsListView) view;
            return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
        }
        return view.canScrollVertically(-1);
    }

    public static boolean checkContentCanBePulledDown(BaseFrameLayout baseFrameLayout, View view, View view2) {
        return !canChildScrollUp(view);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.header.checker.RefreshChecker
    public boolean checkCanDoRefresh(BaseFrameLayout baseFrameLayout, View view, View view2) {
        return checkContentCanBePulledDown(baseFrameLayout, view, view2);
    }
}
