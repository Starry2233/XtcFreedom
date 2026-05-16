package com.xtc.ui.widget.refreshview.difviewhandler;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler;
import com.xtc.ui.widget.refreshview.interfaces.OnScrollBottomListener;
import com.xtc.ui.widget.refreshview.interfaces.OnScrollCallBackListener;
import com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class ListViewHandler implements LoadMoreHandler {
    private static final String TAG = "ListViewHandler";
    private static int mDirection;
    private View mFooter;
    private ListView mListView;

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void refreshDirection(int i) {
        LogUtil.w(TAG, "-------------------------------------------------- direction = " + i);
        mDirection = i;
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public boolean handleSetAdapter(View view, PtlmUIHandler.ILoadMoreView iLoadMoreView, View.OnClickListener onClickListener) {
        final ListView listView = (ListView) view;
        this.mListView = listView;
        if (iLoadMoreView == null) {
            return false;
        }
        final Context applicationContext = listView.getContext().getApplicationContext();
        iLoadMoreView.init(new PtlmUIHandler.FootViewAdder() { // from class: com.xtc.ui.widget.refreshview.difviewhandler.ListViewHandler.1
            @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.FootViewAdder
            public View addFootView(int i) {
                View viewInflate = LayoutInflater.from(applicationContext).inflate(i, (ViewGroup) listView, false);
                ListViewHandler.this.mFooter = viewInflate;
                return addFootView(viewInflate);
            }

            @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.FootViewAdder
            public View addFootView(View view2) {
                listView.addFooterView(view2);
                return view2;
            }
        }, onClickListener);
        return true;
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void setOnScrollBottomListener(View view, OnScrollBottomListener onScrollBottomListener) {
        ListView listView = (ListView) view;
        listView.setOnScrollListener(new ListViewOnScrollListener(onScrollBottomListener));
        listView.setOnItemSelectedListener(new ListViewOnItemSelectedListener(onScrollBottomListener));
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void setOnScrollBottomCallBackListener(View view, OnScrollBottomListener onScrollBottomListener, OnScrollCallBackListener onScrollCallBackListener) {
        ListView listView = (ListView) view;
        listView.setOnScrollListener(new ListViewOnScrollListener(onScrollBottomListener, onScrollCallBackListener));
        listView.setOnItemSelectedListener(new ListViewOnItemSelectedListener(onScrollBottomListener));
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void removeFooter() {
        View view;
        if (this.mListView.getFooterViewsCount() <= 0 || (view = this.mFooter) == null) {
            return;
        }
        this.mListView.removeFooterView(view);
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void addFooter() {
        View view;
        if (this.mListView.getFooterViewsCount() > 0 || (view = this.mFooter) == null) {
            return;
        }
        this.mListView.addFooterView(view);
    }

    private class ListViewOnItemSelectedListener implements AdapterView.OnItemSelectedListener {
        private OnScrollBottomListener onScrollBottomListener;

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        public ListViewOnItemSelectedListener(OnScrollBottomListener onScrollBottomListener) {
            this.onScrollBottomListener = onScrollBottomListener;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (adapterView.getLastVisiblePosition() + 1 == adapterView.getCount()) {
                LogUtil.w(ListViewHandler.TAG, "---------------------------------------------------onItemSelected");
                if (this.onScrollBottomListener == null || ListViewHandler.mDirection != 2) {
                    return;
                }
                this.onScrollBottomListener.onScorllBootom();
            }
        }
    }

    private static class ListViewOnScrollListener implements AbsListView.OnScrollListener {
        private OnScrollBottomListener onScrollBottomListener;
        private OnScrollCallBackListener onScrollCallBackListener;

        public ListViewOnScrollListener(OnScrollBottomListener onScrollBottomListener) {
            this.onScrollBottomListener = onScrollBottomListener;
        }

        public ListViewOnScrollListener(OnScrollBottomListener onScrollBottomListener, OnScrollCallBackListener onScrollCallBackListener) {
            this.onScrollBottomListener = onScrollBottomListener;
            this.onScrollCallBackListener = onScrollCallBackListener;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 0 && absListView.getLastVisiblePosition() + 1 == absListView.getCount() && this.onScrollBottomListener != null && ListViewHandler.mDirection == 2) {
                this.onScrollBottomListener.onScorllBootom();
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
