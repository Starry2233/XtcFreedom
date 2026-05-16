package com.xtc.ui.widget.dialog.bean.icon;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.xtc.ui.widget.dialog.bean.BaseDialogBean;
import com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleIconBtnWithTitleBean extends BaseDialogBean {
    private Context context;
    private boolean forbidSwipeToDismiss;
    private int[] leftBtnBgColorIds;
    private int leftIconConstants;
    private int leftStringId;
    private OnClickListener listener;
    private int[] rightBtnBgColorIds;
    private int rightIconConstants;
    private int rightStringId;
    private CharSequence titleString;

    public interface OnClickListener extends NormalIconDialogBean.OnClickListener {
        @Override // com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean.OnClickListener
        void onLeftBtnClick(Dialog dialog, View view);

        @Override // com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean.OnClickListener
        void onRightBtnClick(Dialog dialog, View view);
    }

    public DoubleIconBtnWithTitleBean(Context context, boolean z, CharSequence charSequence, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, OnClickListener onClickListener) {
        this.context = context;
        this.forbidSwipeToDismiss = z;
        this.titleString = charSequence;
        this.leftBtnBgColorIds = iArr;
        this.leftIconConstants = i;
        this.leftStringId = i2;
        this.rightBtnBgColorIds = iArr2;
        this.rightIconConstants = i3;
        this.rightStringId = i4;
        this.listener = onClickListener;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public CharSequence getTitleString() {
        return this.titleString;
    }

    public void setTitleString(CharSequence charSequence) {
        this.titleString = charSequence;
    }

    public int[] getLeftBtnBgColorIds() {
        return this.leftBtnBgColorIds;
    }

    public void setLeftBtnBgColorIds(int[] iArr) {
        this.leftBtnBgColorIds = iArr;
    }

    public int getLeftIconConstants() {
        return this.leftIconConstants;
    }

    public void setLeftIconConstants(int i) {
        this.leftIconConstants = i;
    }

    public int getLeftStringId() {
        return this.leftStringId;
    }

    public void setLeftStringId(int i) {
        this.leftStringId = i;
    }

    public int[] getRightBtnBgColorIds() {
        return this.rightBtnBgColorIds;
    }

    public void setRightBtnBgColorIds(int[] iArr) {
        this.rightBtnBgColorIds = iArr;
    }

    public int getRightIconConstants() {
        return this.rightIconConstants;
    }

    public void setRightIconConstants(int i) {
        this.rightIconConstants = i;
    }

    public int getRightStringId() {
        return this.rightStringId;
    }

    public void setRightStringId(int i) {
        this.rightStringId = i;
    }

    public OnClickListener getListener() {
        return this.listener;
    }

    public void setListener(OnClickListener onClickListener) {
        this.listener = onClickListener;
    }

    public boolean isForbidSwipeToDismiss() {
        return this.forbidSwipeToDismiss;
    }

    public void setForbidSwipeToDismiss(boolean z) {
        this.forbidSwipeToDismiss = z;
    }

    public String toString() {
        return "DoubleIconBtnWithTitleBean{context=" + this.context + ", forbidSwipeToDismiss=" + this.forbidSwipeToDismiss + ", titleString=" + ((Object) this.titleString) + ", leftBtnBgColorIds=" + Arrays.toString(this.leftBtnBgColorIds) + ", leftIconConstants=" + this.leftIconConstants + ", leftStringId=" + this.leftStringId + ", rightBtnBgColorIds=" + Arrays.toString(this.rightBtnBgColorIds) + ", rightIconConstants=" + this.rightIconConstants + ", rightStringId=" + this.rightStringId + ", listener=" + this.listener + '}';
    }
}
