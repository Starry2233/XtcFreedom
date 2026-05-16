package com.xtc.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.UiConstants;
import com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean;
import com.xtc.ui.widget.util.UiBgUtil;
import com.xtc.ui.widget.util.UiCommonUtil;
import com.xtc.ui.widget.util.UiIconUtil;
import com.xtc.utils.ui.m;

/* JADX INFO: loaded from: classes2.dex */
public class NormalIconDialog extends Dialog {
    public static final int DOUBLE_BUTTON = 0;
    public static final int DOUBLE_BUTTON_WITH_TITLE = 1;
    private static final String INVALID = "";
    private static final String TAG = "NormalIconDialog";
    public static final int THREE_BUTTON = 2;
    public static final int THREE_BUTTON_WITH_TITLE = 3;
    private boolean ischeck;
    private ImageView ivLeft;
    private ImageView ivRight;
    private Context mContext;
    private RelativeLayout rlLeft;
    private RelativeLayout rlRight;
    private RelativeLayout rlRoot;
    private TextView tvBottom;
    private TextView tvLeft;
    private TextView tvRight;
    private TextView tvTitle;

    public NormalIconDialog(Context context, boolean z, boolean z2) {
        this(context, z ? R.style.dialog_default_style_forbidSwipe : R.style.dialog_default_style);
        this.ischeck = z2;
    }

    public NormalIconDialog(Context context, int i) {
        super(context, i);
        super.setContentView(R.layout.layout_normal_icon_dialog);
        this.mContext = context;
        initView();
    }

    private void initView() {
        this.rlRoot = (RelativeLayout) findViewById(R.id.rl_root_normal_dialog);
        this.tvTitle = (TextView) findViewById(R.id.tv_title_normal_dialog);
        this.rlLeft = (RelativeLayout) findViewById(R.id.rl_left_normal_dialog);
        this.ivLeft = (ImageView) findViewById(R.id.iv_left_normal_dialog);
        this.tvLeft = (TextView) findViewById(R.id.tv_left_normal_dialog);
        this.rlRight = (RelativeLayout) findViewById(R.id.rl_right_normal_dialog);
        this.ivRight = (ImageView) findViewById(R.id.iv_right_normal_dialog);
        this.tvRight = (TextView) findViewById(R.id.tv_right_normal_dialog);
        this.tvBottom = (TextView) findViewById(R.id.tv_bottom_normal_dialog);
    }

    public void initData(NormalIconDialogBean normalIconDialogBean) {
        Resources resources = this.mContext.getResources();
        final NormalIconDialogBean.OnClickListener listener = normalIconDialogBean.getListener();
        setLeftIconBackground(normalIconDialogBean.getLeftBtnBgColorIds(), UiConstants.Color.MASK, 30);
        LogUtil.i(TAG, "initData" + this.ischeck);
        if (this.ischeck) {
            setIvLeftIcon(normalIconDialogBean.getLeftIconConstants());
        } else {
            setLeftIcon(normalIconDialogBean.getLeftIconConstants());
        }
        setLeftIconOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.NormalIconDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                listener.onLeftBtnClick(NormalIconDialog.this, view);
            }
        });
        setRightIconBackground(normalIconDialogBean.getRightBtnBgColorIds(), UiConstants.Color.MASK, 30);
        if (this.ischeck) {
            setIvRightIcon(normalIconDialogBean.getRightIconConstants());
        } else {
            setRightIcon(normalIconDialogBean.getRightIconConstants());
        }
        setRightIconOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.NormalIconDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                listener.onRightBtnClick(NormalIconDialog.this, view);
            }
        });
        setBottomBtnOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.NormalIconDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                listener.onBottomBtnClick(NormalIconDialog.this, view);
            }
        });
        setLeftAndRightText(resources.getString(normalIconDialogBean.getLeftStringId()), resources.getString(normalIconDialogBean.getRightStringId()));
        int style = normalIconDialogBean.getStyle();
        if (style == 1) {
            whenDoubleButtonWithTitle(normalIconDialogBean);
            return;
        }
        if (style == 2) {
            whenThreeButton(normalIconDialogBean);
        } else if (style != 3) {
            whenDoubleButton(normalIconDialogBean);
        } else {
            whenThreeButtonWithTitle(normalIconDialogBean);
        }
    }

    public void setLeftAndRightText(String str, String str2) {
        setLeftText(str);
        setRightText(str2);
        resetTextViewHeight((String) this.tvLeft.getText(), (String) this.tvRight.getText());
    }

    private void whenDoubleButton(NormalIconDialogBean normalIconDialogBean) {
        this.tvTitle.setVisibility(8);
        this.tvBottom.setVisibility(8);
        setRlCenterInVertical(this.rlLeft);
        setRlCenterInVertical(this.rlRight);
    }

    private void setRlCenterInVertical(RelativeLayout relativeLayout) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.addRule(15);
        layoutParams.removeRule(12);
        relativeLayout.setLayoutParams(layoutParams);
        LogUtil.d(TAG, "setRlCenterInVertical done ---");
    }

    private void whenDoubleButtonWithTitle(NormalIconDialogBean normalIconDialogBean) {
        this.tvBottom.setVisibility(8);
        setTitleText(normalIconDialogBean.getTitleString());
        setRlAlignParentBottom(this.rlLeft);
        setRlAlignParentBottom(this.rlRight);
    }

    private void setRlAlignParentBottom(RelativeLayout relativeLayout) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.addRule(12);
        layoutParams.removeRule(15);
        relativeLayout.setLayoutParams(layoutParams);
        LogUtil.d(TAG, "setRlAlignParentBottom done---");
    }

    private void whenThreeButton(NormalIconDialogBean normalIconDialogBean) {
        this.tvTitle.setVisibility(8);
        this.tvBottom.setVisibility(0);
        int bottomStringId = normalIconDialogBean.getBottomStringId();
        if (bottomStringId != 0 && bottomStringId != -1) {
            setBottomText(this.mContext.getResources().getString(bottomStringId));
        }
        setBottomTVBackground(UiConstants.Color.GRAY_NO_GRADIENT, UiConstants.Color.MASK, 16);
        setRlMarginTop(this.rlLeft);
        setRlMarginTop(this.rlRight);
    }

    private void whenThreeButtonWithTitle(NormalIconDialogBean normalIconDialogBean) {
        setTitleTextSingleLine(normalIconDialogBean.getTitleString());
        this.tvBottom.setVisibility(0);
        int bottomStringId = normalIconDialogBean.getBottomStringId();
        if (bottomStringId != 0 && bottomStringId != -1) {
            setBottomText(this.mContext.getResources().getString(bottomStringId));
        }
        setBottomTVBackground(UiConstants.Color.GRAY_NO_GRADIENT, UiConstants.Color.MASK, 16);
        setRlMarginTop(this.rlLeft);
        setRlMarginTop(this.rlRight);
    }

    private void setRlMarginTop(RelativeLayout relativeLayout) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.removeRule(12);
        layoutParams.removeRule(15);
        float dimension = this.mContext.getResources().getDimension(R.dimen.normal_dialog_three_btn_margin_vertical_top);
        relativeLayout.setY(dimension);
        relativeLayout.setLayoutParams(layoutParams);
        LogUtil.w(TAG, "setRlMarginTop done --> " + dimension);
    }

    private void setLeftIconOnClickListener(View.OnClickListener onClickListener) {
        LogUtil.i(TAG, "setLeftIconOnClickListener()");
        this.ivLeft.setOnClickListener(onClickListener);
    }

    private void setRightIconOnClickListener(View.OnClickListener onClickListener) {
        LogUtil.i(TAG, "setRightIconOnClickListener()");
        this.ivRight.setOnClickListener(onClickListener);
    }

    private void setBottomBtnOnClickListener(View.OnClickListener onClickListener) {
        LogUtil.i(TAG, "setBottomBtnOnClickListener()");
        this.tvBottom.setOnClickListener(onClickListener);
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

    public void setTitleText(CharSequence charSequence) {
        if (this.tvTitle == null) {
            LogUtil.e(TAG, "error , tvTitle = null !");
            return;
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.tvTitle.setVisibility(0);
            int integer = this.mContext.getResources().getInteger(R.integer.normal_dialog_with_icon_title_max_line);
            LogUtil.i(TAG, "动态适配的 title 的 maxLines = " + integer);
            this.tvTitle.setMaxLines(integer);
            this.tvTitle.setText(charSequence);
            return;
        }
        this.tvTitle.setVisibility(8);
    }

    public void setTitleTextSingleLine(CharSequence charSequence) {
        if (this.tvTitle == null) {
            LogUtil.e(TAG, "error , tvTitle = null !");
        } else {
            if (!TextUtils.isEmpty(charSequence)) {
                this.tvTitle.setVisibility(0);
                this.tvTitle.setMaxLines(1);
                this.tvTitle.setText(charSequence);
                return;
            }
            this.tvTitle.setVisibility(8);
        }
    }

    public void setLeftIconBackground(int[] iArr, int[] iArr2, int i) {
        if (this.ivLeft == null || this.ischeck) {
            return;
        }
        this.ivLeft.setBackground(UiBgUtil.getGradientRoundStateDrawable(this.mContext, iArr, iArr2, i));
    }

    public void setLeftIcon(int i) {
        if (this.ivLeft == null || this.ischeck) {
            return;
        }
        this.ivLeft.setImageResource(UiIconUtil.getIconResourceId(i));
    }

    public void setIvLeftIcon(int i) {
        ImageView imageView = this.ivLeft;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setIvRightIcon(int i) {
        if (this.ivLeft != null) {
            this.ivRight.setImageResource(i);
        }
    }

    private void setLeftText(CharSequence charSequence) {
        if (this.tvLeft == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.tvLeft.setText(charSequence);
    }

    public void setRightIconBackground(int[] iArr, int[] iArr2, int i) {
        if (this.ivRight != null) {
            this.ivRight.setBackground(UiBgUtil.getGradientRoundStateDrawable(this.mContext, iArr, iArr2, i));
        }
    }

    public void setRightIcon(int i) {
        if (this.ivRight != null) {
            this.ivRight.setImageResource(UiIconUtil.getIconResourceId(i));
        }
    }

    private void setRightText(CharSequence charSequence) {
        if (this.tvRight == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.tvRight.setText(charSequence);
    }

    public void setBottomText(CharSequence charSequence) {
        if (this.tvBottom == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.tvBottom.setText(charSequence);
    }

    public void setBottomTVBackground(int[] iArr, int[] iArr2, int i) {
        if (this.tvBottom != null) {
            float f = i;
            this.tvBottom.setBackground(UiBgUtil.getGradientRoundRectStateDrawable(this.mContext, 0, iArr, iArr2, f, f, 80, i * 2));
        }
    }

    private void resetTextViewHeight(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        }
        int dimension = (int) this.mContext.getResources().getDimension(R.dimen.normal_dialog_tv_width_under_btn);
        int iMeasureTextViewHeight = measureTextViewHeight(this.tvLeft, str, dimension, 2);
        int iMeasureTextViewHeight2 = measureTextViewHeight(this.tvRight, str2, dimension, 2);
        if (iMeasureTextViewHeight != iMeasureTextViewHeight2) {
            LogUtil.d(TAG, "leftHeight = " + iMeasureTextViewHeight + " , rightHeight = " + iMeasureTextViewHeight2);
            int iMax = Math.max(iMeasureTextViewHeight, iMeasureTextViewHeight2);
            ViewGroup.LayoutParams layoutParams = this.tvLeft.getLayoutParams();
            layoutParams.height = iMax;
            this.tvLeft.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.tvRight.getLayoutParams();
            layoutParams2.height = iMax;
            this.tvRight.setLayoutParams(layoutParams2);
        }
    }

    private int measureTextViewHeight(TextView textView, String str, int i, int i2) {
        TextPaint paint = textView.getPaint();
        StaticLayout staticLayout = new StaticLayout(str, paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int[] iArr = new int[2];
        if (staticLayout.getLineCount() > i2) {
            int lineStart = staticLayout.getLineStart(i2) - 1;
            iArr[0] = lineStart;
            iArr[1] = new StaticLayout(str.substring(0, lineStart), paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
        } else {
            iArr[0] = -1;
            iArr[1] = staticLayout.getHeight();
        }
        return iArr[1];
    }

    public TextView getTvTitle() {
        return this.tvTitle;
    }

    public TextView getTvLeft() {
        return this.tvLeft;
    }

    public TextView getTvRight() {
        return this.tvRight;
    }

    public TextView getTvBottom() {
        return this.tvBottom;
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
