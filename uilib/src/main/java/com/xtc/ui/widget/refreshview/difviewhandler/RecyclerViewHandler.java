package com.xtc.ui.widget.refreshview.difviewhandler;

import android.content.Context;
import android.os.Build;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler;
import com.xtc.ui.widget.refreshview.interfaces.OnScrollBottomListener;
import com.xtc.ui.widget.refreshview.interfaces.OnScrollCallBackListener;
import com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerViewHandler implements LoadMoreHandler {
    private int direction = 0;
    private View mFooter;
    private RecyclerAdapterWithHF mRecyclerAdapter;

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void setOnScrollBottomCallBackListener(View view, OnScrollBottomListener onScrollBottomListener, OnScrollCallBackListener onScrollCallBackListener) {
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void refreshDirection(int i) {
        this.direction = i;
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public boolean handleSetAdapter(View view, PtlmUIHandler.ILoadMoreView iLoadMoreView, View.OnClickListener onClickListener) {
        final RecyclerView recyclerView = (RecyclerView) view;
        this.mRecyclerAdapter = (RecyclerAdapterWithHF) recyclerView.getAdapter();
        if (iLoadMoreView == null) {
            return false;
        }
        final Context applicationContext = recyclerView.getContext().getApplicationContext();
        iLoadMoreView.init(new PtlmUIHandler.FootViewAdder() { // from class: com.xtc.ui.widget.refreshview.difviewhandler.RecyclerViewHandler.1
            @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.FootViewAdder
            public View addFootView(int i) {
                View viewInflate = LayoutInflater.from(applicationContext).inflate(i, (ViewGroup) recyclerView, false);
                RecyclerViewHandler.this.mFooter = viewInflate;
                return addFootView(viewInflate);
            }

            @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.FootViewAdder
            public View addFootView(View view2) {
                RecyclerViewHandler.this.mRecyclerAdapter.addFooter(view2);
                return view2;
            }
        }, onClickListener);
        return true;
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void addFooter() {
        View view;
        if (this.mRecyclerAdapter.getFootSize() > 0 || (view = this.mFooter) == null) {
            return;
        }
        this.mRecyclerAdapter.addFooter(view);
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void removeFooter() {
        View view;
        if (this.mRecyclerAdapter.getFootSize() <= 0 || (view = this.mFooter) == null) {
            return;
        }
        this.mRecyclerAdapter.removeFooter(view);
    }

    @Override // com.xtc.ui.widget.refreshview.interfaces.LoadMoreHandler
    public void setOnScrollBottomListener(View view, OnScrollBottomListener onScrollBottomListener) {
        ((RecyclerView) view).addOnScrollListener(new RecyclerViewOnScrollListener(onScrollBottomListener));
    }

    private static boolean canRecyclerViewScrollBottom(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            LogUtil.d("test", "canRecyclerViewScrollUp findFirstCompletelyVisibleItemPosition = " + iFindFirstCompletelyVisibleItemPosition);
            View childAt = recyclerView.getChildAt(0);
            if (childAt == null) {
                return false;
            }
            if (iFindFirstCompletelyVisibleItemPosition == 0) {
                if (childAt.getHeight() == 0) {
                    return false;
                }
            } else {
                int decoratedTop = linearLayoutManager.getDecoratedTop(childAt);
                LogUtil.d("test", "canRecyclerViewScrollUp firstVisibleViewTop = " + decoratedTop);
                if (decoratedTop == 0) {
                    return false;
                }
            }
        }
        return ViewCompat.canScrollVertically(recyclerView, 1);
    }

    private static class RecyclerViewOnScrollListener extends RecyclerView.OnScrollListener {
        private OnScrollBottomListener onScrollBottomListener;

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }

        public RecyclerViewOnScrollListener(OnScrollBottomListener onScrollBottomListener) {
            this.onScrollBottomListener = onScrollBottomListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            OnScrollBottomListener onScrollBottomListener;
            if (i == 0 && isScollBottom(recyclerView) && (onScrollBottomListener = this.onScrollBottomListener) != null) {
                onScrollBottomListener.onScorllBootom();
            }
        }

        private boolean isScollBottom(RecyclerView recyclerView) {
            return !isCanScollVertically(recyclerView);
        }

        private boolean isCanScollVertically(RecyclerView recyclerView) {
            if (Build.VERSION.SDK_INT < 14) {
                return ViewCompat.canScrollVertically(recyclerView, 1) || recyclerView.getScrollY() < recyclerView.getHeight();
            }
            return ViewCompat.canScrollVertically(recyclerView, 1);
        }
    }
}
