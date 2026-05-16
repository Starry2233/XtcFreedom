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
import com.xtc.ui.widget.dialog.bean.icon.FourIconBtnBuilder;
import com.xtc.ui.widget.util.UiBgUtil;
import com.xtc.ui.widget.util.UiCommonUtil;
import com.xtc.ui.widget.util.UiIconUtil;
import com.xtc.utils.ui.m;

/* JADX INFO: loaded from: classes2.dex */
public class FourIconBtnDialog extends Dialog {
    private static final String INVALID = "";
    private static final String TAG = "FourIconBtnDialog";
    private ImageView ivBottomNegative;
    private ImageView ivBottomPositive;
    private ImageView ivTopNegative;
    private ImageView ivTopPositive;
    private Context mContext;
    private RelativeLayout rlBottomNegative;
    private RelativeLayout rlBottomPositive;
    private RelativeLayout rlRoot;
    private RelativeLayout rlTopNegative;
    private RelativeLayout rlTopPositive;
    private TextView tvBottomNegative;
    private TextView tvBottomPositive;
    private TextView tvTopNegative;
    private TextView tvTopPositive;

    public FourIconBtnDialog(Context context, boolean z) {
        this(context, z ? R.style.dialog_default_style_forbidSwipe : R.style.dialog_default_style);
    }

    public FourIconBtnDialog(Context context, int i) {
        super(context, i);
        super.setContentView(R.layout.layout_four_icon_dialog);
        this.mContext = context;
        initView();
    }

    private void initView() {
        this.rlRoot = (RelativeLayout) findViewById(R.id.rl_root_normal_dialog);
        this.rlTopPositive = (RelativeLayout) findViewById(R.id.rl_top_positive);
        this.ivTopPositive = (ImageView) findViewById(R.id.iv_top_positive);
        this.tvTopPositive = (TextView) findViewById(R.id.tv_top_positive);
        this.rlBottomPositive = (RelativeLayout) findViewById(R.id.rl_bottom_positive);
        this.ivBottomPositive = (ImageView) findViewById(R.id.iv_bottom_positive);
        this.tvBottomPositive = (TextView) findViewById(R.id.tv_bottom_positive);
        this.rlTopNegative = (RelativeLayout) findViewById(R.id.rl_top_negative);
        this.ivTopNegative = (ImageView) findViewById(R.id.iv_top_negative);
        this.tvTopNegative = (TextView) findViewById(R.id.tv_top_negative);
        this.rlBottomNegative = (RelativeLayout) findViewById(R.id.rl_bottom_negative);
        this.ivBottomNegative = (ImageView) findViewById(R.id.iv_bottom_negative);
        this.tvBottomNegative = (TextView) findViewById(R.id.tv_bottom_negative);
    }

    public void initData(FourIconBtnBuilder fourIconBtnBuilder) {
        Resources resources = this.mContext.getResources();
        final FourIconBtnBuilder.OnClickListener listener = fourIconBtnBuilder.getListener();
        setIconBackground(this.ivTopPositive, fourIconBtnBuilder.getTopPositiveBtnBgColorIds(), UiConstants.Color.MASK, 30);
        setIcon(this.ivTopPositive, fourIconBtnBuilder.getTopPositiveIconConstants());
        setIconOnClickListener(this.ivTopPositive, new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.FourIconBtnDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FourIconBtnBuilder.OnClickListener onClickListener = listener;
                if (onClickListener != null) {
                    onClickListener.onTopPositiveBtnClick(FourIconBtnDialog.this, view);
                }
            }
        });
        setIconBackground(this.ivTopNegative, fourIconBtnBuilder.getTopNegativeBtnBgColorIds(), UiConstants.Color.MASK, 30);
        setIcon(this.ivTopNegative, fourIconBtnBuilder.getTopNegativeIconConstants());
        setIconOnClickListener(this.ivTopNegative, new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.FourIconBtnDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FourIconBtnBuilder.OnClickListener onClickListener = listener;
                if (onClickListener != null) {
                    onClickListener.onTopNegativeBtnClick(FourIconBtnDialog.this, view);
                }
            }
        });
        setIconBackground(this.ivBottomPositive, fourIconBtnBuilder.getBottomPositiveBtnBgColorIds(), UiConstants.Color.MASK, 30);
        setIcon(this.ivBottomPositive, fourIconBtnBuilder.getBottomPositiveIconConstants());
        setIconOnClickListener(this.ivBottomPositive, new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.FourIconBtnDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FourIconBtnBuilder.OnClickListener onClickListener = listener;
                if (onClickListener != null) {
                    onClickListener.onBottomPositiveBtnClick(FourIconBtnDialog.this, view);
                }
            }
        });
        setIconBackground(this.ivBottomNegative, fourIconBtnBuilder.getBottomNegativeBtnBgColorIds(), UiConstants.Color.MASK, 30);
        setIcon(this.ivBottomNegative, fourIconBtnBuilder.getBottomNegativeIconConstants());
        setIconOnClickListener(this.ivBottomNegative, new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.FourIconBtnDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FourIconBtnBuilder.OnClickListener onClickListener = listener;
                if (onClickListener != null) {
                    onClickListener.onBottomNegativeBtnClick(FourIconBtnDialog.this, view);
                }
            }
        });
        setLeftAndRightText(this.tvTopPositive, this.tvTopNegative, resources.getString(fourIconBtnBuilder.getTopPositiveStringId()), resources.getString(fourIconBtnBuilder.getTopNegativeStringId()));
        setLeftAndRightText(this.tvBottomPositive, this.tvBottomNegative, resources.getString(fourIconBtnBuilder.getBottomPositiveStringId()), resources.getString(fourIconBtnBuilder.getBottomNegativeStringId()));
    }

    public void setLeftAndRightText(TextView textView, TextView textView2, String str, String str2) {
        setText(textView, str);
        setText(textView2, str2);
        resetTextViewHeight(textView, textView2, (String) textView.getText(), (String) textView2.getText());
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

    private void setIconOnClickListener(View view, View.OnClickListener onClickListener) {
        view.setOnClickListener(onClickListener);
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

    public void setIconBackground(ImageView imageView, int[] iArr, int[] iArr2, int i) {
        if (imageView != null) {
            imageView.setBackground(UiBgUtil.getGradientRoundStateDrawable(this.mContext, iArr, iArr2, i));
        }
    }

    public void setIcon(ImageView imageView, int i) {
        if (imageView != null) {
            imageView.setImageResource(UiIconUtil.getIconResourceId(i));
        }
    }

    private void setText(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    private void resetTextViewHeight(TextView textView, TextView textView2, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        }
        int dimension = (int) this.mContext.getResources().getDimension(R.dimen.normal_dialog_tv_width_under_btn);
        int iMeasureTextViewHeight = measureTextViewHeight(textView, str, dimension, 2);
        int iMeasureTextViewHeight2 = measureTextViewHeight(textView2, str2, dimension, 2);
        if (iMeasureTextViewHeight != iMeasureTextViewHeight2) {
            LogUtil.d(TAG, "leftHeight = " + iMeasureTextViewHeight + " , rightHeight = " + iMeasureTextViewHeight2);
            int iMax = Math.max(iMeasureTextViewHeight, iMeasureTextViewHeight2);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.height = iMax;
            textView.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            layoutParams2.height = iMax;
            textView2.setLayoutParams(layoutParams2);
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
