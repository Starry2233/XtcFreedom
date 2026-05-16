package com.xtc.ui.widget.dialog.bean.noIcon;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleFlatBtnWithTitleBean {
    private CharSequence contentString;
    private Context context;
    private CharSequence extraString;
    private boolean forbidSwipeToDismiss;
    private int leftStringId;
    private int rightStringId;
    private CharSequence titleString;

    public DoubleFlatBtnWithTitleBean(Context context, boolean z, CharSequence charSequence, CharSequence charSequence2, int i, int i2) {
        this.context = context;
        this.forbidSwipeToDismiss = z;
        this.titleString = charSequence;
        this.contentString = charSequence2;
        this.leftStringId = i;
        this.rightStringId = i2;
    }

    public DoubleFlatBtnWithTitleBean(Context context, boolean z, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, int i2) {
        this.context = context;
        this.forbidSwipeToDismiss = z;
        this.titleString = charSequence;
        this.contentString = charSequence2;
        this.extraString = charSequence3;
        this.leftStringId = i;
        this.rightStringId = i2;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public boolean isForbidSwipeToDismiss() {
        return this.forbidSwipeToDismiss;
    }

    public void setForbidSwipeToDismiss(boolean z) {
        this.forbidSwipeToDismiss = z;
    }

    public CharSequence getTitleString() {
        return this.titleString;
    }

    public void setTitleString(CharSequence charSequence) {
        this.titleString = charSequence;
    }

    public int getLeftStringId() {
        return this.leftStringId;
    }

    public void setLeftStringId(int i) {
        this.leftStringId = i;
    }

    public int getRightStringId() {
        return this.rightStringId;
    }

    public void setRightStringId(int i) {
        this.rightStringId = i;
    }

    public CharSequence getContentString() {
        return this.contentString;
    }

    public void setContentString(CharSequence charSequence) {
        this.contentString = charSequence;
    }

    public CharSequence getExtraString() {
        return this.extraString;
    }

    public void setExtraString(CharSequence charSequence) {
        this.extraString = charSequence;
    }

    public String toString() {
        return "DoubleFlatBtnWithTitleBean{context=" + this.context + ", forbidSwipeToDismiss=" + this.forbidSwipeToDismiss + ", titleString=" + ((Object) this.titleString) + ", contentString=" + ((Object) this.contentString) + ", extraString=" + ((Object) this.extraString) + ", leftStringId=" + this.leftStringId + ", rightStringId=" + this.rightStringId + '}';
    }
}
