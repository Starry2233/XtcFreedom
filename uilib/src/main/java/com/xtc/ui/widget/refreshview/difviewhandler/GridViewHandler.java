package com.xtc.ui.widget.refreshview.difviewhandler;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler;
import com.xtc.ui.widget.refreshview.interfaces.OnScrollBottomListener;
import com.xtc.ui.widget.refreshview.interfaces.OnScrollCallBackListener;
import com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class GridViewHandler implements LoadMoreHandler {
    private int direction = 0;
    private View mFooter;
    private GridViewWithHeaderAndFooter mGridView;

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void refreshDirection(int i) {
        this.direction = i;
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public boolean handleSetAdapter(View view, PtlmUIHandler.ILoadMoreView iLoadMoreView, View.OnClickListener onClickListener) {
        this.mGridView = (GridViewWithHeaderAndFooter) view;
        ListAdapter adapter = this.mGridView.getAdapter();
        if (iLoadMoreView == null) {
            return false;
        }
        final Context applicationContext = this.mGridView.getContext().getApplicationContext();
        iLoadMoreView.init(new PtlmUIHandler.FootViewAdder() { // from class: com.xtc.ui.widget.refreshview.difviewhandler.GridViewHandler.1
            @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.FootViewAdder
            public View addFootView(int i) {
                View viewInflate = LayoutInflater.from(applicationContext).inflate(i, (ViewGroup) GridViewHandler.this.mGridView, false);
                GridViewHandler.this.mFooter = viewInflate;
                return addFootView(viewInflate);
            }

            @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.FootViewAdder
            public View addFootView(View view2) {
                GridViewHandler.this.mGridView.addFooterView(view2);
                return view2;
            }
        }, onClickListener);
        if (adapter == null) {
            return true;
        }
        this.mGridView.setAdapter(adapter);
        return true;
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void addFooter() {
        View view;
        if (this.mGridView.getFooterViewCount() > 0 || (view = this.mFooter) == null) {
            return;
        }
        this.mGridView.addFooterView(view);
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void removeFooter() {
        View view;
        if (this.mGridView.getFooterViewCount() <= 0 || (view = this.mFooter) == null) {
            return;
        }
        this.mGridView.removeFooterView(view);
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void setOnScrollBottomListener(View view, OnScrollBottomListener onScrollBottomListener) {
        GridViewWithHeaderAndFooter gridViewWithHeaderAndFooter = (GridViewWithHeaderAndFooter) view;
        gridViewWithHeaderAndFooter.setOnScrollListener(new GridViewOnScrollListener(onScrollBottomListener));
        gridViewWithHeaderAndFooter.setOnItemSelectedListener(new GridViewOnItemSelectedListener(onScrollBottomListener));
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void setOnScrollBottomCallBackListener(View view, OnScrollBottomListener onScrollBottomListener, OnScrollCallBackListener onScrollCallBackListener) {
        GridViewWithHeaderAndFooter gridViewWithHeaderAndFooter = (GridViewWithHeaderAndFooter) view;
        gridViewWithHeaderAndFooter.setOnScrollListener(new GridViewOnScrollListener(onScrollBottomListener, onScrollCallBackListener));
        gridViewWithHeaderAndFooter.setOnItemSelectedListener(new GridViewOnItemSelectedListener(onScrollBottomListener));
    }

    private class GridViewOnItemSelectedListener implements AdapterView.OnItemSelectedListener {
        private OnScrollBottomListener onScrollBottomListener;

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        public GridViewOnItemSelectedListener(OnScrollBottomListener onScrollBottomListener) {
            this.onScrollBottomListener = onScrollBottomListener;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            OnScrollBottomListener onScrollBottomListener;
            if (adapterView.getLastVisiblePosition() + 1 != adapterView.getCount() || (onScrollBottomListener = this.onScrollBottomListener) == null) {
                return;
            }
            onScrollBottomListener.onScorllBootom();
        }
    }

    private static class GridViewOnScrollListener implements AbsListView.OnScrollListener {
        private OnScrollBottomListener onScrollBottomListener;
        private OnScrollCallBackListener onScrollCallBackListener;

        public GridViewOnScrollListener(OnScrollBottomListener onScrollBottomListener) {
            this.onScrollBottomListener = onScrollBottomListener;
        }

        public GridViewOnScrollListener(OnScrollBottomListener onScrollBottomListener, OnScrollCallBackListener onScrollCallBackListener) {
            this.onScrollBottomListener = onScrollBottomListener;
            this.onScrollCallBackListener = onScrollCallBackListener;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            OnScrollBottomListener onScrollBottomListener;
            if (i == 0 && absListView.getLastVisiblePosition() + 1 == absListView.getCount() && (onScrollBottomListener = this.onScrollBottomListener) != null) {
                onScrollBottomListener.onScorllBootom();
            }
            OnScrollCallBackListener onScrollCallBackListener = this.onScrollCallBackListener;
            if (onScrollCallBackListener != null) {
                onScrollCallBackListener.onScrollStateChanged(absListView, i);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            OnScrollCallBackListener onScrollCallBackListener = this.onScrollCallBackListener;
            if (onScrollCallBackListener != null) {
                onScrollCallBackListener.onScroll(absListView, i, i2, i3);
            }
        }
    }
}
