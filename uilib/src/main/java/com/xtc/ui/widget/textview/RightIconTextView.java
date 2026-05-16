package com.xtc.ui.widget.textview;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.TypedValueCompat;

/* JADX INFO: loaded from: classes2.dex */
public class RightIconTextView extends FrameLayout {
    private AttributeSet attrs;
    private ImageView imageView;
    private TextView textView;

    public RightIconTextView(Context context) {
        super(context);
        init();
    }

    public RightIconTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.attrs = attributeSet;
        init();
    }

    public RightIconTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.attrs = attributeSet;
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.item_right_icon_textview, (ViewGroup) this, true);
        this.textView = (TextView) findViewById(R.id.right_icon_tv);
        this.imageView = (ImageView) findViewById(R.id.right_icon_iv);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, R.styleable.RightIconTextView);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.RightIconTextView_ritv_title);
            if (!TextUtils.isEmpty(string)) {
                this.textView.setText(string);
            } else {
                this.textView.setText(String.format(getResources().getString(R.string.about_settings), getAppName()));
            }
            this.textView.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.RightIconTextView_ritv_title_color, getResources().getColor(R.color.color_4dd865)));
            this.textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RightIconTextView_ritv_title_size, getResources().getDimensionPixelSize(R.dimen.sp_12)));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RightIconTextView_ritv_icon);
            if (drawable != null) {
                this.imageView.setImageDrawable(drawable);
            }
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.RightIconTextView_ritv_icon_color, -1);
            if (color != -1) {
                this.imageView.setColorFilter(color);
            }
            this.imageView.getLayoutParams().height = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RightIconTextView_ritv_icon_height, getResources().getDimensionPixelSize(R.dimen.dp_11));
            this.imageView.getLayoutParams().width = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RightIconTextView_ritv_icon_width, getResources().getDimensionPixelSize(R.dimen.dp_11));
            int i = typedArrayObtainStyledAttributes.getInt(R.styleable.RightIconTextView_ritv_icon_visibility, 0);
            this.imageView.setVisibility(i);
            int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.RightIconTextView_ritv_bg_color, 0);
            if (color2 != 0) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.textView.getLayoutParams();
                layoutParams.setMarginStart((int) TypedValueCompat.applyDimensionDip(6.0f));
                if (i == 0) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.imageView.getLayoutParams();
                    layoutParams2.setMarginEnd((int) TypedValueCompat.applyDimensionDip(4.0f));
                    this.imageView.setLayoutParams(layoutParams2);
                } else {
                    layoutParams.setMarginStart((int) TypedValueCompat.applyDimensionDip(6.0f));
                }
                this.textView.setLayoutParams(layoutParams);
            }
            ((GradientDrawable) findViewById(R.id.right_icon_ll).getBackground()).setColor(color2);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Deprecated
    public void setTextView(String str) {
        this.textView.setText(str);
    }

    public void setText(String str) {
        this.textView.setText(str);
    }

    public void setTextColor(int i) {
        this.textView.setTextColor(i);
    }

    public void setIconResource(int i) {
        if (i != 0) {
            this.imageView.setImageResource(i);
        }
    }

    public void setIconColor(int i) {
        this.imageView.setColorFilter(i);
    }

    public ImageView getImageView() {
        return this.imageView;
    }

    public void setImageView(ImageView imageView) {
        this.imageView = imageView;
    }

    public TextView getTextView() {
        return this.textView;
    }

    public void setText(TextView textView) {
        this.textView = textView;
    }

    private String getAppName() {
        try {
            PackageManager packageManager = getContext().getPackageManager();
            return (String) packageManager.getApplicationInfo(getContext().getPackageName(), 0).loadLabel(packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }
}
