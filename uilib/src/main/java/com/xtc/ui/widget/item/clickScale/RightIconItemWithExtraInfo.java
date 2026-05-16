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
public class RightIconItemWithExtraInfo extends FrameLayout {
    private static final String TAG = "RightIconItemWithExtraInfo";
    private Context context;
    private ImageView iv;
    private View.OnClickListener listener;
    private LinearLayout llContent;
    private View.OnLongClickListener longClickListener;
    private View rlHolder;
    private AppLinearLayout root;
    private TextView tvExtra;
    private TextView tvTitle;

    public interface OnClickListener extends View.OnClickListener {
        @Override // android.view.View.OnClickListener
        void onClick(View view);
    }

    public RightIconItemWithExtraInfo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightIconItemWithExtraInfo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.item_right_icon_with_extra, (ViewGroup) this, true);
        this.root = (AppLinearLayout) findViewById(R.id.all_root_click_scale_right_icon_with_extra);
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItemWithExtraInfo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RightIconItemWithExtraInfo.this.listener != null) {
                    RightIconItemWithExtraInfo.this.listener.onClick(view);
                }
            }
        });
        this.root.setLongClickable(true);
        this.root.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItemWithExtraInfo.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (RightIconItemWithExtraInfo.this.longClickListener != null) {
                    return RightIconItemWithExtraInfo.this.longClickListener.onLongClick(view);
                }
                return false;
            }
        });
        this.llContent = (LinearLayout) findViewById(R.id.ll_click_scale_right_icon_with_extra);
        this.tvTitle = (TextView) findViewById(R.id.tv_click_scale_right_icon_with_extra);
        this.tvExtra = (TextView) findViewById(R.id.tv_extra_click_scale_right_icon_with_extra);
        this.iv = (ImageView) findViewById(R.id.iv_click_scale_right_icon_with_extra);
        this.iv.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItemWithExtraInfo.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RightIconItemWithExtraInfo.this.listener != null) {
                    RightIconItemWithExtraInfo.this.listener.onClick(view);
                }
            }
        });
        this.rlHolder = findViewById(R.id.rl_click_scale_right_icon_with_extra);
        this.rlHolder.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItemWithExtraInfo.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RightIconItemWithExtraInfo.this.listener != null) {
                    RightIconItemWithExtraInfo.this.listener.onClick(view);
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RightIconItemWithExtraInfo);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.RightIconItemWithExtraInfo_ris_title);
            if (!TextUtils.isEmpty(string)) {
                this.tvTitle.setText(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.RightIconItemWithExtraInfo_ris_summary);
            if (!TextUtils.isEmpty(string2)) {
                this.tvExtra.setText(string2);
            }
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RightIconItemWithExtraInfo_ris_icon);
            if (drawable != null) {
                this.iv.setImageDrawable(drawable);
            }
            this.iv.setVisibility(typedArrayObtainStyledAttributes.getInt(R.styleable.RightIconItemWithExtraInfo_ris_icon_visibility, 0));
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RightIconItemWithExtraInfo_ris_minHeightX, -1);
            if (dimensionPixelSize != -1) {
                this.root.setMinimumHeight(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.root.setForbidView(this.rlHolder);
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }

    public void setTitleMaxLines(int i) {
        this.tvTitle.setMaxLines(i);
    }

    public void setSummary(String str) {
        this.tvExtra.setText(str);
    }

    public void setSummary(String str, int i) {
        this.tvExtra.setText(str);
        this.tvExtra.setTextColor(i);
    }

    public void setSummaryMaxLines(int i) {
        this.tvExtra.setMaxLines(i);
    }

    public void setIconResource(int i) {
        if (i != 0) {
            this.iv.setImageResource(i);
        }
    }

    public TextView getTvTitle() {
        return this.tvTitle;
    }

    public TextView getTvExtra() {
        return this.tvExtra;
    }

    public ImageView getImageView() {
        return this.iv;
    }

    @Deprecated
    public void setClickListener(OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.listener = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.longClickListener = onLongClickListener;
    }

    public void hideRightIcon() {
        if (this.iv.getVisibility() != 8) {
            this.iv.setVisibility(8);
            setContentMarginEnd((int) getResources().getDimension(R.dimen.item_click_scale_tv_margin_left));
        }
    }

    public void showRightIcon() {
        if (this.iv.getVisibility() == 8) {
            this.iv.setVisibility(0);
            setContentMarginEnd(0);
        }
    }

    private void setContentMarginEnd(int i) {
        LogUtil.d(TAG, "setContentMarginEnd = " + i);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.llContent.getLayoutParams();
        layoutParams.setMarginEnd(i);
        this.llContent.setLayoutParams(layoutParams);
    }

    public void setForbidView(View view) {
        this.root.setForbidView(view);
    }

    public View getForbidView() {
        return this.root.getForbidView();
    }
}
