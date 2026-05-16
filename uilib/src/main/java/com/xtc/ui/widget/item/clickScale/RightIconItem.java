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
public class RightIconItem extends FrameLayout {
    private static final String TAG = "RightIconItem";
    private Context context;
    private ImageView iv;
    private View.OnClickListener listener;
    private View rlHolder;
    private AppLinearLayout root;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private TextView f9tv;

    public interface OnClickListener extends View.OnClickListener {
        @Override // android.view.View.OnClickListener
        void onClick(View view);
    }

    public RightIconItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightIconItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.item_right_icon, (ViewGroup) this, true);
        this.root = (AppLinearLayout) findViewById(R.id.all_root_click_scale_right_icon);
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightIconItem.TAG, "root onClick");
                if (RightIconItem.this.listener != null) {
                    RightIconItem.this.listener.onClick(view);
                }
            }
        });
        this.f9tv = (TextView) findViewById(R.id.tv_click_scale_right_icon);
        this.iv = (ImageView) findViewById(R.id.iv_click_scale_right_icon);
        this.iv.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItem.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightIconItem.TAG, "iv onClick");
                if (RightIconItem.this.listener != null) {
                    RightIconItem.this.listener.onClick(view);
                }
            }
        });
        this.rlHolder = findViewById(R.id.rl_click_scale_right_icon);
        this.rlHolder.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconItem.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightIconItem.TAG, "rlHolder onClick");
                if (RightIconItem.this.listener != null) {
                    RightIconItem.this.listener.onClick(view);
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RightIconItem);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.RightIconItem_ri_title);
            if (!TextUtils.isEmpty(string)) {
                this.f9tv.setText(string);
            }
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RightIconItem_ri_icon);
            if (drawable != null) {
                this.iv.setImageDrawable(drawable);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RightIconItem_ri_minHeightX, -1);
            if (dimensionPixelSize != -1) {
                this.root.setMinimumHeight(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.root.setForbidView(this.rlHolder);
    }

    public void setTitle(String str) {
        this.f9tv.setText(str);
    }

    public void setIconResource(int i) {
        if (i != 0) {
            this.iv.setImageResource(i);
        }
    }

    public TextView getTextView() {
        return this.f9tv;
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

    public void setMinHeightSmall() {
        this.root.setMinimumHeight((int) getResources().getDimension(R.dimen.item_click_scale_min_height_1));
    }

    public void setMinHeightBig() {
        this.root.setMinimumHeight((int) getResources().getDimension(R.dimen.item_click_scale_min_height_2));
    }

    public void hideRightIcon() {
        if (this.iv.getVisibility() != 8) {
            this.iv.setVisibility(8);
            setTvMarginEnd((int) getResources().getDimension(R.dimen.item_click_scale_tv_margin_left));
        }
    }

    public void showRightIcon() {
        if (this.iv.getVisibility() == 8) {
            this.iv.setVisibility(0);
            setTvMarginEnd(0);
        }
    }

    private void setTvMarginEnd(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f9tv.getLayoutParams();
        layoutParams.setMarginEnd(i);
        this.f9tv.setLayoutParams(layoutParams);
    }

    public void setForbidView(View view) {
        this.root.setForbidView(view);
    }

    public View getForbidView() {
        return this.root.getForbidView();
    }
}
