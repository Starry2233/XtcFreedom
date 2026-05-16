package com.xtc.ui.widget.ptrrefresh.footer;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface LoadMoreView {
    void init(FootViewAdder footViewAdder, View.OnClickListener onClickListener);

    void showFail(Exception exc);

    void showLoading();

    void showNoMore();

    void showNormal();
}
