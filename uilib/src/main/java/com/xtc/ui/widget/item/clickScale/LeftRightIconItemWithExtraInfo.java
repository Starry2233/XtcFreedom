package com.xtc.ui.widget.item.clickScale;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.scalablecontainer.AppLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class LeftRightIconItemWithExtraInfo extends FrameLayout {
    private static final String TAG = "LeftRightIconItemWithExtraInfo";
    private final ImageView ivLeftIcon;
    private final ImageView ivRightIcon;
    private final LinearLayout llContent;
    private View.OnClickListener onClickListener;
    private final TextView tvExtra;
    private final TextView tvTitle;

    public interface OnClickListener extends View.OnClickListener {
        @Override // android.view.View.OnClickListener
        void onClick(View view);
    }

    public LeftRightIconItemWithExtraInfo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LeftRightIconItemWithExtraInfo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.item_left_and_right_icon_with_extra, (ViewGroup) this, true);
        ((AppLinearLayout) findViewById(R.id.all_root_click_scale_left_icon_with_extra)).setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.LeftRightIconItemWithExtraInfo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(LeftRightIconItemWithExtraInfo.TAG, "allRoot onClick");
                if (LeftRightIconItemWithExtraInfo.this.onClickListener != null) {
                    LeftRightIconItemWithExtraInfo.this.onClickListener.onClick(view);
                }
            }
        });
        this.llContent = (LinearLayout) findViewById(R.id.ll_click_scale_left_icon_with_extra);
        this.tvTitle = (TextView) findViewById(R.id.tv_click_scale_left_icon_with_extra);
        this.tvExtra = (TextView) findViewById(R.id.tv_extra_click_scale_left_icon_with_extra);
        this.ivLeftIcon = (ImageView) findViewById(R.id.iv_click_scale_left_icon_with_extra);
        this.ivRightIcon = (ImageView) findViewById(R.id.iv_click_scale_right_icon_with_extra);
        this.ivLeftIcon.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.LeftRightIconItemWithExtraInfo.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(LeftRightIconItemWithExtraInfo.TAG, "ivIcon onClick");
                if (LeftRightIconItemWithExtraInfo.this.onClickListener != null) {
                    LeftRightIconItemWithExtraInfo.this.onClickListener.onClick(view);
                }
            }
        });
    }

    public TextView getTvTitle() {
        return this.tvTitle;
    }

    public TextView getTvExtra() {
        return this.tvExtra;
    }

    public LinearLayout getContentLayout() {
        return this.llContent;
    }

    public ImageView getLeftImageView() {
        return this.ivLeftIcon;
    }

    public ImageView getRightImageView() {
        return this.ivRightIcon;
    }

    @Deprecated
    public void setClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.onClickListener = onClickListener;
    }

    public void setContentMarginStart(int i) {
        LogUtil.d(TAG, "setContentMarginStart = " + i);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.llContent.getLayoutParams();
        layoutParams.setMarginStart(i);
        this.llContent.setLayoutParams(layoutParams);
    }

    public void setContentMarginEnd(int i) {
        LogUtil.d(TAG, "setContentMarginEnd = " + i);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.llContent.getLayoutParams();
        layoutParams.setMarginEnd(i);
        this.llContent.setLayoutParams(layoutParams);
    }
}
