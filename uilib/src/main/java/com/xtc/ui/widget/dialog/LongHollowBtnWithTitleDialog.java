package com.xtc.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.button.LongHollowButton;
import com.xtc.ui.widget.dialog.bean.noIcon.LongHollowBtnWithTitleBean;
import com.xtc.ui.widget.textview.RightIconTextView;
import com.xtc.ui.widget.util.UiCommonUtil;
import com.xtc.utils.ui.m;

/* JADX INFO: loaded from: classes2.dex */
public class LongHollowBtnWithTitleDialog extends Dialog {
    private static final String TAG = "LongHollowBtnWithTitleDialog";
    private Context mContext;
    private RelativeLayout rlRoot;
    private LongHollowButton tvBottom;
    private TextView tvContent;
    private RightIconTextView tvExtra;
    private TextView tvTitle;

    public LongHollowBtnWithTitleDialog(Context context, boolean z) {
        this(context, z ? R.style.dialog_default_style_forbidSwipe : R.style.dialog_default_style);
    }

    public LongHollowBtnWithTitleDialog(Context context, int i) {
        super(context, i);
        super.setContentView(R.layout.layout_long_hollow_button_with_title_dialog);
        this.mContext = context;
        initView();
    }

    private void initView() {
        this.rlRoot = (RelativeLayout) findViewById(R.id.rl_root_normal_dialog_with_title);
        this.tvTitle = (TextView) findViewById(R.id.tv_title_normal_dialog_with_title);
        this.tvContent = (TextView) findViewById(R.id.tv_content_normal_dialog_with_title);
        this.tvBottom = (LongHollowButton) findViewById(R.id.btn_bottom_with_title);
        this.tvExtra = (RightIconTextView) findViewById(R.id.tv_extra);
    }

    public void initData(LongHollowBtnWithTitleBean longHollowBtnWithTitleBean) {
        setTitleString(longHollowBtnWithTitleBean.getTitleString());
        setContentString(longHollowBtnWithTitleBean.getContentString());
        this.tvBottom.getTv().setText(longHollowBtnWithTitleBean.getBtnStringId());
    }

    public void setTitleString(CharSequence charSequence) {
        LogUtil.d(TAG, "setTitleString = " + ((Object) charSequence));
        if (TextUtils.isEmpty(charSequence)) {
            this.tvTitle.setVisibility(8);
        } else {
            this.tvTitle.setVisibility(0);
            this.tvTitle.setText(charSequence);
        }
    }

    public void setContentString(CharSequence charSequence) {
        LogUtil.d(TAG, "setContentString = " + ((Object) charSequence));
        if (TextUtils.isEmpty(charSequence)) {
            this.tvContent.setVisibility(8);
        } else {
            this.tvContent.setVisibility(0);
            this.tvContent.setText(charSequence);
        }
    }

    public TextView getTvTitle() {
        return this.tvTitle;
    }

    public TextView getTvContent() {
        return this.tvContent;
    }

    public LongHollowButton getBottomBtn() {
        return this.tvBottom;
    }

    public void setTransparentBackgroud() {
        RelativeLayout relativeLayout = this.rlRoot;
        if (relativeLayout != null) {
            relativeLayout.setBackground(null);
        }
    }

    @Deprecated
    public void setWholeBackgroud(View view) {
        if (this.rlRoot == null) {
            LogUtil.e(TAG, "rlRoot = null , return !");
            return;
        }
        Resources resources = this.mContext.getResources();
        Bitmap bitmapA = m.a(view, this.mContext);
        if (bitmapA != null) {
            this.rlRoot.setBackground(new BitmapDrawable(resources, bitmapA));
        } else {
            LogUtil.w(TAG, "dialog 高斯模糊失败 !");
        }
    }

    public void setWholeBackgroud(int i) {
        RelativeLayout relativeLayout = this.rlRoot;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(UiCommonUtil.getColor(this.mContext, i));
        }
    }

    public void setWholeBackgroud(Drawable drawable) {
        RelativeLayout relativeLayout = this.rlRoot;
        if (relativeLayout != null) {
            relativeLayout.setBackground(drawable);
        }
    }

    public void setTvExtra(String str) {
        this.tvExtra.setText(str);
        this.tvExtra.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setExtraTextColor(int i) {
        this.tvExtra.setTextColor(i);
    }

    public void setExtraIcon(int i) {
        this.tvExtra.setIconResource(i);
    }

    public void setExtraIconColor(int i) {
        this.tvExtra.setIconColor(i);
    }

    public void setTvExtraClickListener(View.OnClickListener onClickListener) {
        this.tvExtra.setOnClickListener(onClickListener);
    }

    @Override // android.app.Dialog
    public void show() {
        LogUtil.i(TAG, "show()");
        super.show();
        Window window = getWindow();
        if (window == null) {
            LogUtil.e(TAG, "error , window = null !");
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        LogUtil.i(TAG, "dismiss()");
        super.dismiss();
    }
}
