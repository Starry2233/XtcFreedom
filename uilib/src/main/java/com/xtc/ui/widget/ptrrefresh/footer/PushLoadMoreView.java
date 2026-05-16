package com.xtc.ui.widget.ptrrefresh.footer;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.animation.loadinganim.CircleLoadingView;

/* JADX INFO: loaded from: classes2.dex */
public class PushLoadMoreView implements LoadMoreView {
    private static final float ARC_SIZE = 90.0f;
    private CircleLoadingView mCircleLoadingView;
    private float mDensity;
    private View mFooter;
    private TextView mFooterTv;

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreView
    public void init(FootViewAdder footViewAdder, View.OnClickListener onClickListener) {
        this.mFooter = footViewAdder.addFootView(R.layout.push_loadmore_footer);
        this.mFooterTv = (TextView) this.mFooter.findViewById(R.id.footer_text_view);
        this.mCircleLoadingView = (CircleLoadingView) this.mFooter.findViewById(R.id.Loading_anim_view);
        this.mDensity = this.mFooter.getResources().getDisplayMetrics().density;
        this.mCircleLoadingView.setRadius((int) (8 * this.mDensity));
        this.mCircleLoadingView.setColor(-5066062);
        this.mCircleLoadingView.setArcSize(ARC_SIZE);
        this.mFooter.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xtc.ui.widget.ptrrefresh.footer.PushLoadMoreView.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                PushLoadMoreView.this.mFooter.getViewTreeObserver().removeOnPreDrawListener(this);
                PushLoadMoreView.this.showNormal();
                return false;
            }
        });
        this.mFooter.setOnClickListener(onClickListener);
    }

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreView
    public void showNormal() {
        this.mFooterTv.setVisibility(8);
        this.mCircleLoadingView.setVisibility(8);
        this.mCircleLoadingView.cancelAnim();
    }

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreView
    public void showLoading() {
        this.mFooterTv.setText(R.string.loading);
        this.mFooterTv.setVisibility(0);
        this.mCircleLoadingView.setVisibility(0);
        this.mCircleLoadingView.startAnim();
    }

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreView
    public void showNoMore() {
        this.mFooterTv.setText(R.string.no_mores);
        this.mFooterTv.setVisibility(0);
        this.mCircleLoadingView.setVisibility(8);
        this.mCircleLoadingView.cancelAnim();
        this.mFooter.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xtc.ui.widget.ptrrefresh.footer.PushLoadMoreView.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                PushLoadMoreView.this.mFooter.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            }
        });
    }

    @Override // com.xtc.ui.widget.ptrrefresh.footer.LoadMoreView
    public void showFail(Exception exc) {
        this.mFooterTv.setVisibility(8);
        this.mCircleLoadingView.setVisibility(8);
        this.mCircleLoadingView.cancelAnim();
    }

    public void setFooterHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.mFooter.getLayoutParams();
        layoutParams.height = i;
        this.mFooter.setLayoutParams(layoutParams);
    }

    public void getFooterHeight(int i) {
        View view = this.mFooter;
        if (view != null) {
            view.getHeight();
        }
    }

    public void hideFooter() {
        this.mFooterTv.setVisibility(8);
        this.mCircleLoadingView.setVisibility(8);
        this.mCircleLoadingView.cancelAnim();
    }

    public void setCirCleColor(int i) {
        this.mCircleLoadingView.setColor(i);
    }

    public void setCirCleRadius(int i) {
        this.mCircleLoadingView.setRadius(i);
    }
}
