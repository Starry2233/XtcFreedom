package com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.ptrrefresh.content.SpecGridView;
import com.xtc.ui.widget.ptrrefresh.footer.FootViewAdder;
import com.xtc.ui.widget.ptrrefresh.footer.LoadMoreView;

/* JADX INFO: loaded from: classes2.dex */
public class GridViewLoadMoreHelper extends LoadMoreHelper {
    private static final String TAG = "GridViewLoadMoreHelper";
    private View mFooter;
    private SpecGridView mGridView;
    private AdapterView.OnItemSelectedListener mOnItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.GridViewLoadMoreHelper.2
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (adapterView.getLastVisiblePosition() + 1 == adapterView.getCount()) {
                GridViewLoadMoreHelper.this.onScrollBottom();
            }
        }
    };
    private AbsListView.OnScrollListener mOnScrollListener = new AbsListView.OnScrollListener() { // from class: com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.GridViewLoadMoreHelper.3
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 0 && absListView.getLastVisiblePosition() + 1 == absListView.getCount()) {
                GridViewLoadMoreHelper.this.onScrollBottom();
            }
            if (GridViewLoadMoreHelper.this.mOnCallbackScrollListener != null) {
                GridViewLoadMoreHelper.this.mOnCallbackScrollListener.onScrollStateChanged(absListView, i);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            if (GridViewLoadMoreHelper.this.mOnCallbackScrollListener != null) {
                GridViewLoadMoreHelper.this.mOnCallbackScrollListener.onScroll(absListView, i, i2, i3);
            }
        }
    };
    protected View.OnClickListener mOnClickLoadMoreListener = new View.OnClickListener() { // from class: com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.GridViewLoadMoreHelper.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GridViewLoadMoreHelper.this.OnClickLoadMore();
        }
    };

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.LoadMoreHelper
    public void attachToView(View view, LoadMoreView loadMoreView) {
        if (view == null && loadMoreView != null) {
            LogUtil.e(TAG, "contentView = null or loadMoreView = null");
            return;
        }
        this.mGridView = (SpecGridView) view;
        ListAdapter adapter = this.mGridView.getAdapter();
        final Context applicationContext = this.mGridView.getContext().getApplicationContext();
        loadMoreView.init(new FootViewAdder() { // from class: com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.GridViewLoadMoreHelper.1
            @Override // com.xtc.ui.widget.ptrrefresh.footer.FootViewAdder
            public View addFootView(int i) {
                View viewInflate = LayoutInflater.from(applicationContext).inflate(i, (ViewGroup) GridViewLoadMoreHelper.this.mGridView, false);
                GridViewLoadMoreHelper.this.mFooter = viewInflate;
                return addFootView(viewInflate);
            }

            @Override // com.xtc.ui.widget.ptrrefresh.footer.FootViewAdder
            public View addFootView(View view2) {
                GridViewLoadMoreHelper.this.mGridView.addFooterView(view2);
                return view2;
            }
        }, this.mOnClickLoadMoreListener);
        if (adapter != null) {
            this.mGridView.setAdapter(adapter);
        }
        this.mGridView.setOnScrollListener(this.mOnScrollListener);
        this.mGridView.setOnItemSelectedListener(this.mOnItemSelectedListener);
        setLoadMoreView(loadMoreView);
        setLoadMoreEnable(true);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.LoadMoreHelper
    public void addFooter() {
        SpecGridView specGridView;
        if (this.mFooter == null || (specGridView = this.mGridView) == null || specGridView.getFooterViewCount() > 0) {
            return;
        }
        this.mGridView.addFooterView(this.mFooter);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreHelper.LoadMoreHelper
    public void removeFooter() {
        SpecGridView specGridView;
        if (this.mFooter == null || (specGridView = this.mGridView) == null || specGridView.getFooterViewCount() <= 0) {
            return;
        }
        this.mGridView.removeFooterView(this.mFooter);
    }
}
