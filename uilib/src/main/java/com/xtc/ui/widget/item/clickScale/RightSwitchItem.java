package com.xtc.ui.widget.item.clickScale;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.scalablecontainer.AppLinearLayout;
import com.xtc.ui.widget.toggleswitch.SwitchButton;

/* JADX INFO: loaded from: classes2.dex */
public class RightSwitchItem extends FrameLayout {
    private static final String TAG = "RightSwitchItem";
    private Context context;
    private View rlHolder;
    private AppLinearLayout root;
    private SwitchButton sb;
    private TextView tvSummary;
    private TextView tvTitle;

    public RightSwitchItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightSwitchItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.item_right_switch, (ViewGroup) this, true);
        this.root = (AppLinearLayout) findViewById(R.id.all_root_click_scale_right_switch);
        this.tvTitle = (TextView) findViewById(R.id.tv_click_scale_right_switch);
        this.tvSummary = (TextView) findViewById(R.id.tv_click_scale_right_switch_summary);
        if (Build.VERSION.SDK_INT >= 28) {
            this.tvTitle.setFallbackLineSpacing(false);
            this.tvSummary.setFallbackLineSpacing(false);
        }
        this.sb = (SwitchButton) findViewById(R.id.sb_click_scale_right_switch);
        this.rlHolder = findViewById(R.id.rl_click_scale_right_switch);
        this.rlHolder.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightSwitchItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightSwitchItem.TAG, "rlHolder onClick");
                RightSwitchItem.this.sb.toggle();
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RightSwitchItem);
        if (typedArrayObtainStyledAttributes != null) {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.RightSwitchItem_rsi_title);
            if (!TextUtils.isEmpty(string)) {
                this.tvTitle.setText(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.RightSwitchItem_rsi_summary);
            if (!TextUtils.isEmpty(string2)) {
                this.tvSummary.setText(string2);
            }
            this.tvSummary.setVisibility(typedArrayObtainStyledAttributes.getInt(R.styleable.RightSwitchItem_rsi_summary_visibility, 8));
            this.tvSummary.setMaxLines(typedArrayObtainStyledAttributes.getInt(R.styleable.RightSwitchItem_rsi_summary_maxLines, 3));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.root.setForbidView(this.rlHolder);
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }

    public void setSummary(String str) {
        this.tvSummary.setText(str);
    }

    public void setSummary(String str, int i) {
        this.tvSummary.setText(str);
        this.tvSummary.setTextColor(i);
    }

    public void setSummaryVisibility(int i) {
        this.tvSummary.setVisibility(i);
    }

    public void setChecked(boolean z) {
        this.sb.setChecked(z);
    }

    public void setOnCheckedChangeListener(SwitchButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.sb.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    @Deprecated
    public TextView getTextView() {
        return this.tvTitle;
    }

    @Deprecated
    public SwitchButton getSwitchButton() {
        return this.sb;
    }

    @Override // android.view.View
    public AppLinearLayout getRootView() {
        return this.root;
    }

    public void setMinHeightSmall() {
        this.root.setMinimumHeight((int) getResources().getDimension(R.dimen.item_click_scale_min_height_1));
    }

    public void setMinHeightBig() {
        this.root.setMinimumHeight((int) getResources().getDimension(R.dimen.item_click_scale_min_height_2));
    }
}
