package com.xtc.ui.widget.dialog.bean.icon;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.xtc.ui.widget.dialog.bean.BaseDialogBean;
import com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ThreeIconBtnBean extends BaseDialogBean {
    private int bottomStringId;
    private Context context;
    private boolean forbidSwipeToDismiss;
    private int[] leftBtnBgColorIds;
    private int leftIconConstants;
    private int leftStringId;
    private OnClickListener listener;
    private int[] rightBtnBgColorIds;
    private int rightIconConstants;
    private int rightStringId;

    public interface OnClickListener extends NormalIconDialogBean.OnClickListener {
        @Override // com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean.OnClickListener
        void onBottomBtnClick(Dialog dialog, View view);

        @Override // com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean.OnClickListener
        void onLeftBtnClick(Dialog dialog, View view);

        @Override // com.xtc.ui.widget.dialog.bean.icon.NormalIconDialogBean.OnClickListener
        void onRightBtnClick(Dialog dialog, View view);
    }

    public ThreeIconBtnBean(Context context, boolean z, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5, OnClickListener onClickListener) {
        this.context = context;
        this.forbidSwipeToDismiss = z;
        this.leftBtnBgColorIds = iArr;
        this.leftIconConstants = i;
        this.leftStringId = i2;
        this.rightBtnBgColorIds = iArr2;
        this.rightIconConstants = i3;
        this.rightStringId = i4;
        this.bottomStringId = i5;
        this.listener = onClickListener;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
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

    public int getBottomStringId() {
        return this.bottomStringId;
    }

    public void setBottomStringId(int i) {
        this.bottomStringId = i;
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
        return "ThreeIconBtnBean{context=" + this.context + ", forbidSwipeToDismiss=" + this.forbidSwipeToDismiss + ", leftBtnBgColorIds=" + Arrays.toString(this.leftBtnBgColorIds) + ", leftIconConstants=" + this.leftIconConstants + ", leftStringId=" + this.leftStringId + ", rightBtnBgColorIds=" + Arrays.toString(this.rightBtnBgColorIds) + ", rightIconConstants=" + this.rightIconConstants + ", rightStringId=" + this.rightStringId + ", bottomStringId=" + this.bottomStringId + ", listener=" + this.listener + '}';
    }
}
