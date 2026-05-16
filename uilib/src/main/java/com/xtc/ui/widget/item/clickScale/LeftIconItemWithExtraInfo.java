package com.xtc.ui.widget.item.clickScale;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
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
public class LeftIconItemWithExtraInfo extends FrameLayout {
    private static final String TAG = "LeftIconItemWithExtraInfo";
    private final ImageView ivIcon;
    private final LinearLayout llContent;
    private View.OnClickListener onClickListener;
    private final TextView tvExtra;
    private final TextView tvTitle;

    public interface OnClickListener extends View.OnClickListener {
        @Override // android.view.View.OnClickListener
        void onClick(View view);
    }

    public LeftIconItemWithExtraInfo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LeftIconItemWithExtraInfo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.item_left_icon_with_extra, (ViewGroup) this, true);
        AppLinearLayout appLinearLayout = (AppLinearLayout) findViewById(R.id.all_root_click_scale_left_icon_with_extra);
        appLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.LeftIconItemWithExtraInfo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(LeftIconItemWithExtraInfo.TAG, "allRoot onClick");
                if (LeftIconItemWithExtraInfo.this.onClickListener != null) {
                    LeftIconItemWithExtraInfo.this.onClickListener.onClick(view);
                }
            }
        });
        this.llContent = (LinearLayout) findViewById(R.id.ll_click_scale_left_icon_with_extra);
        this.tvTitle = (TextView) findViewById(R.id.tv_click_scale_left_icon_with_extra);
        this.tvExtra = (TextView) findViewById(R.id.tv_extra_click_scale_left_icon_with_extra);
        this.ivIcon = (ImageView) findViewById(R.id.iv_click_scale_left_icon_with_extra);
        this.ivIcon.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.LeftIconItemWithExtraInfo.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(LeftIconItemWithExtraInfo.TAG, "ivIcon onClick");
                if (LeftIconItemWithExtraInfo.this.onClickListener != null) {
                    LeftIconItemWithExtraInfo.this.onClickListener.onClick(view);
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LeftIconItemWithExtraInfo);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.LeftIconItemWithExtraInfo_lis_title);
            if (!TextUtils.isEmpty(string)) {
                this.tvTitle.setText(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.LeftIconItemWithExtraInfo_lis_summary);
            if (!TextUtils.isEmpty(string2)) {
                this.tvExtra.setText(string2);
            }
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.LeftIconItemWithExtraInfo_lis_icon);
            if (drawable != null) {
                this.ivIcon.setImageDrawable(drawable);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.LeftIconItemWithExtraInfo_lis_minHeightX, -1);
            if (dimensionPixelSize != -1) {
                appLinearLayout.setMinimumHeight(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }

    public void setSummary(String str) {
        this.tvExtra.setText(str);
    }

    public void setIconResource(int i) {
        if (i != 0) {
            this.ivIcon.setImageResource(i);
        }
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

    public ImageView getImageView() {
        return this.ivIcon;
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
