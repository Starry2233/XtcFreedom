package com.xtc.ui.widget.refreshview.loadmorefooter;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler;

/* JADX INFO: loaded from: classes2.dex */
public class PtlmClassicDefaultFooter implements PtlmUIHandler {
    @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler
    public PtlmUIHandler.ILoadMoreView madeLoadMoreView() {
        return new LoadMoreHelper();
    }

    private class LoadMoreHelper implements PtlmUIHandler.ILoadMoreView {
        private ProgressBar footerBar;
        private TextView footerTv;
        private View footerView;
        private View.OnClickListener onClickRefreshListener;

        private LoadMoreHelper() {
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void init(PtlmUIHandler.FootViewAdder footViewAdder, View.OnClickListener onClickListener) {
            this.footerView = footViewAdder.addFootView(R.layout.loadmore_default_footer);
            this.footerTv = (TextView) this.footerView.findViewById(R.id.load_more_default_footer_tv);
            this.footerBar = (ProgressBar) this.footerView.findViewById(R.id.load_more_default_footer_progressbar);
            this.onClickRefreshListener = onClickListener;
            showNormal();
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void showNormal() {
            this.footerTv.setText(R.string.click_to_load_more);
            this.footerBar.setVisibility(8);
            this.footerView.setOnClickListener(this.onClickRefreshListener);
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void showLoading() {
            this.footerTv.setText(R.string.loading_now);
            this.footerBar.setVisibility(0);
            this.footerView.setOnClickListener(null);
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void showFail(Exception exc) {
            this.footerTv.setText(R.string.load_fail);
            this.footerBar.setVisibility(8);
            this.footerView.setOnClickListener(this.onClickRefreshListener);
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void showNoMore() {
            this.footerTv.setText(R.string.load_complete);
            this.footerBar.setVisibility(8);
            this.footerView.setOnClickListener(null);
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void setFooterVisibility(boolean z) {
            this.footerView.setVisibility(z ? 0 : 8);
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void showView() {
            this.footerView.setVisibility(0);
        }

        @Override // com.xtc.ui.widget.refreshview.interfaces.PtlmUIHandler.ILoadMoreView
        public void hideView() {
            this.footerView.setVisibility(8);
        }
    }
}
