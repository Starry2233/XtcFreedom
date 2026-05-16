package com.xtc.ui.widget.ptrrefresh.header.checker;

import android.view.View;
import com.xtc.ui.widget.ptrrefresh.layout.BaseFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public interface RefreshChecker {
    boolean checkCanDoRefresh(BaseFrameLayout baseFrameLayout, View view, View view2);

    void onRefreshBegin(BaseFrameLayout baseFrameLayout);
}
