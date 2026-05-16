package com.xtc.ui.widget.button;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class MidDoubleButton extends LinearLayout implements View.OnClickListener {
    private Button leftBtn;
    private OnClickListener mClickListener;
    private Button rightBtn;

    public interface OnClickListener {
        void onLeftClicked();

        void onRightClicked();
    }

    public MidDoubleButton(Context context) {
        this(context, null);
    }

    public MidDoubleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MidDoubleButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    private void initView(Context context) {
        View viewInflate = inflate(context, R.layout.layout_double_button_mid, this);
        this.leftBtn = (Button) viewInflate.findViewById(R.id.double_button_mid_left_btn);
        this.rightBtn = (Button) viewInflate.findViewById(R.id.double_button_mid_right_btn);
        this.leftBtn.setOnClickListener(this);
        this.rightBtn.setOnClickListener(this);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dimen_button_text_shadow_x);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dimen_button_text_shadow_y);
        float dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dimen_button_text_shadow_radius);
        float f = dimensionPixelSize;
        float f2 = dimensionPixelSize2;
        this.leftBtn.setShadowLayer(dimensionPixelSize3, f, f2, R.color.color_button_text_shadow);
        this.rightBtn.setShadowLayer(dimensionPixelSize3, f, f2, R.color.color_button_text_shadow);
    }

    public void setClickListener(OnClickListener onClickListener) {
        this.mClickListener = onClickListener;
    }

    public void setLeftButtonText(String str) {
        this.leftBtn.setText(str);
    }

    public void setRightButtonText(String str) {
        this.rightBtn.setText(str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mClickListener == null) {
            return;
        }
        if (view.getId() == R.id.double_button_mid_left_btn) {
            this.mClickListener.onLeftClicked();
        }
        if (view.getId() == R.id.double_button_mid_right_btn) {
            this.mClickListener.onRightClicked();
        }
    }
}
