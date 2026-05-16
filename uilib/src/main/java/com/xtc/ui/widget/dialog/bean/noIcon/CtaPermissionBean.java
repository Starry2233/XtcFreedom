package com.xtc.ui.widget.dialog.bean.noIcon;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CtaPermissionBean {
    private List<String> data;
    private boolean isAppStore;
    private String tip;
    private String title;

    public CtaPermissionBean(List<String> list, String str) {
        this(list, str, "");
    }

    public CtaPermissionBean(List<String> list, String str, String str2) {
        this(list, str, str2, false);
    }

    public CtaPermissionBean(List<String> list, String str, String str2, boolean z) {
        this.data = list;
        this.title = str;
        this.tip = str2;
        this.isAppStore = z;
    }

    public boolean isAppStore() {
        return this.isAppStore;
    }

    public void setAppStore(boolean z) {
        this.isAppStore = z;
    }

    public List<String> getData() {
        return this.data;
    }

    public void setData(List<String> list) {
        this.data = list;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getTip() {
        return this.tip;
    }

    public void setTip(String str) {
        this.tip = str;
    }

    public String toString() {
        return "DoubleFlatBtnBean{, data=" + this.data + ", title=" + this.title + ", tip=" + this.tip + ", isAppStore=" + this.isAppStore + '}';
    }
}
