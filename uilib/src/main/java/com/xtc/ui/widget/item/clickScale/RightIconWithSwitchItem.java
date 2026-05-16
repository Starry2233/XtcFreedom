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
import com.xtc.ui.widget.toggleswitch.SwitchButton;

/* JADX INFO: loaded from: classes2.dex */
public class RightIconWithSwitchItem extends FrameLayout {
    private static final String TAG = "RightIconWithSwitchItem";
    private Context context;
    private ImageView iv;
    private View.OnClickListener listener;
    private View rlHolder;
    private View rlHolderSwitch;
    private AppLinearLayout root;
    private AppLinearLayout rootIcon;
    private AppLinearLayout rootSwitch;
    private SwitchButton sb;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private TextView f10tv;
    private TextView tvSwitch;

    public interface OnClickListener extends View.OnClickListener {
        @Override // android.view.View.OnClickListener
        void onClick(View view);
    }

    public RightIconWithSwitchItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RightIconWithSwitchItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.item_right_icon_with_switch, (ViewGroup) this, true);
        this.root = (AppLinearLayout) findViewById(R.id.all_root_click_scale_right_icon_with_switch);
        this.rootIcon = (AppLinearLayout) findViewById(R.id.all_root_click_scale_right_icon);
        this.rootSwitch = (AppLinearLayout) findViewById(R.id.all_click_scale_right_switch);
        this.f10tv = (TextView) findViewById(R.id.tv_click_scale_right_icon);
        this.iv = (ImageView) findViewById(R.id.iv_click_scale_right_icon);
        this.tvSwitch = (TextView) findViewById(R.id.tv_click_scale_right_switch);
        this.sb = (SwitchButton) findViewById(R.id.sb__right_switch);
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconWithSwitchItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightIconWithSwitchItem.TAG, "root onClick");
                if (RightIconWithSwitchItem.this.listener != null) {
                    RightIconWithSwitchItem.this.listener.onClick(view);
                }
            }
        });
        this.rootIcon.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconWithSwitchItem.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightIconWithSwitchItem.TAG, "rootIcon onClick");
                if (RightIconWithSwitchItem.this.listener != null) {
                    RightIconWithSwitchItem.this.listener.onClick(view);
                }
            }
        });
        this.iv.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.item.clickScale.RightIconWithSwitchItem.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.d(RightIconWithSwitchItem.TAG, "iv onClick");
                if (RightIconWithSwitchItem.this.listener != null) {
                    RightIconWithSwitchItem.this.listener.onClick(view);
                }
            }
        });
    }

    public SwitchButton getSwitchButton() {
        return this.sb;
    }

    public TextView getTextView() {
        return this.f10tv;
    }

    public TextView getSwitchTextView() {
        return this.tvSwitch;
    }

    public ImageView getImageView() {
        return this.iv;
    }

    public AppLinearLayout getRootSwitch() {
        return this.rootSwitch;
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
        this.rootIcon.setMinimumHeight((int) getResources().getDimension(R.dimen.item_click_scale_min_height_1));
    }

    public void setMinHeightBig() {
        this.rootIcon.setMinimumHeight((int) getResources().getDimension(R.dimen.item_click_scale_min_height_2));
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
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10tv.getLayoutParams();
        layoutParams.setMarginEnd(i);
        this.f10tv.setLayoutParams(layoutParams);
    }

    public void setForbidView(View view) {
        this.rootIcon.setForbidView(view);
    }
}
