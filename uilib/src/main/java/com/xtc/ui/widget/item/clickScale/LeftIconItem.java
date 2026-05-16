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
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.scalablecontainer.AppLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class LeftIconItem extends FrameLayout {
    private static final String TAG = "LeftIconItem";
    private Context context;
    private ImageView iv;
    private View.OnClickListener listener;
    private AppLinearLayout root;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private TextView f8tv;

    public interface OnClickListener extends View.OnClickListener {
        @Override // android.view.View.OnClickListener
        void onClick(View view);
    }

    public LeftIconItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LeftIconItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.item_left_icon, (ViewGroup) this, true);
        this.root = (AppLinearLayout) findViewById(R.id.all_root_click_scale_left_icon);
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.LeftIconItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LeftIconItem.this.listener != null) {
                    LeftIconItem.this.listener.onClick(view);
                }
            }
        });
        this.f8tv = (TextView) findViewById(R.id.tv_click_scale_left_icon);
        this.iv = (ImageView) findViewById(R.id.iv_click_scale_left_icon);
        this.iv.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.LeftIconItem.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LeftIconItem.this.listener != null) {
                    LeftIconItem.this.listener.onClick(view);
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LeftIconItem);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.LeftIconItem_li_title);
            if (!TextUtils.isEmpty(string)) {
                this.f8tv.setText(string);
            }
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.LeftIconItem_li_icon);
            if (drawable != null) {
                this.iv.setImageDrawable(drawable);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.LeftIconItem_li_iconSize, -1);
            if (dimensionPixelSize != -1) {
                setIvSize(dimensionPixelSize);
            }
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.LeftIconItem_li_minHeightX, -1);
            if (dimensionPixelSize2 != -1) {
                this.root.setMinimumHeight(dimensionPixelSize2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setTitle(String str) {
        this.f8tv.setText(str);
    }

    public void setIconResource(int i) {
        if (i != 0) {
            this.iv.setImageResource(i);
        }
    }

    public TextView getTextView() {
        return this.f8tv;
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

    public void setIvBigSize() {
        setIvSize((int) getResources().getDimension(R.dimen.item_click_scale_icon_big_width));
    }

    public void setIvSmallSize() {
        setIvSize((int) getResources().getDimension(R.dimen.item_click_scale_icon_small_width));
    }

    private void setIvSize(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.iv.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.iv.setLayoutParams(layoutParams);
    }
}
