package com.xtc.ui.widget.refreshview.interfaces;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface PtlmUIHandler {

    public interface FootViewAdder {
        View addFootView(int i);

        View addFootView(View view);
    }

    public interface ILoadMoreView {
        void hideView();

        void init(FootViewAdder footViewAdder, View.OnClickListener onClickListener);

        void setFooterVisibility(boolean z);

        void showFail(Exception exc);

        void showLoading();

        void showNoMore();

        void showNormal();

        void showView();
    }

    ILoadMoreView madeLoadMoreView();
}
