package com.xtc.ui.widget.dialog.bean.noIcon;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleLongBtnBean {
    private String btnBottomString;
    private String btnTopString;
    private Context context;
    private boolean forbidSwipeToDismiss;
    private CharSequence titleString;

    public DoubleLongBtnBean(Context context, boolean z, CharSequence charSequence, String str, String str2) {
        this.context = context;
        this.forbidSwipeToDismiss = z;
        this.titleString = charSequence;
        this.btnTopString = str;
        this.btnBottomString = str2;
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

    public String getBtnTopString() {
        return this.btnTopString;
    }

    public void setBtnTopString(String str) {
        this.btnTopString = str;
    }

    public String getBtnBottomString() {
        return this.btnBottomString;
    }

    public void setBtnBottomString(String str) {
        this.btnBottomString = str;
    }
}
