package com.xtc.ui.widget.dialog.bean.noIcon;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class LongHollowBtnBean {
    private int btnStringId;
    private Context context;
    private boolean forbidSwipeToDismiss;
    private CharSequence titleString;

    public LongHollowBtnBean(Context context, boolean z, CharSequence charSequence, int i) {
        this.context = context;
        this.forbidSwipeToDismiss = z;
        this.titleString = charSequence;
        this.btnStringId = i;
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

    public int getBtnStringId() {
        return this.btnStringId;
    }

    public void setBtnStringId(int i) {
        this.btnStringId = i;
    }

    public String toString() {
        return "LongHollowBtnBean{context=" + this.context + ", forbidSwipeToDismiss=" + this.forbidSwipeToDismiss + ", titleString=" + ((Object) this.titleString) + ", btnStringId=" + this.btnStringId + '}';
    }
}
