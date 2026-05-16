package com.xtc.ui.widget.privacy;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyBean {
    private List<String> list3 = new ArrayList();
    private List<String> list2 = new ArrayList();
    private List<String> list1 = new ArrayList();
    private String privacyUrl = "";
    private String agreementUrl = "";
    private String disclaimerUrl = "";
    private String appName = "";
    private String firstTitle = "";
    private String secondTitle = "";
    private String packageName = "";
    private String packageNameAlias = "";
    private boolean internetAccess = false;

    public List<String> getList1() {
        return this.list1;
    }

    public void setList1(List<String> list) {
        this.list1 = list;
    }

    public List<String> getList2() {
        return this.list2;
    }

    public void setList2(List<String> list) {
        this.list2 = list;
    }

    public List<String> getList3() {
        return this.list3;
    }

    public void setList3(List<String> list) {
        this.list3 = list;
    }

    public String getPrivacyUrl() {
        return this.privacyUrl;
    }

    public void setPrivacyUrl(String str) {
        this.privacyUrl = str;
    }

    public String getAgreementUrl() {
        return this.agreementUrl;
    }

    public void setAgreementUrl(String str) {
        this.agreementUrl = str;
    }

    public String getDisclaimerUrl() {
        return this.disclaimerUrl;
    }

    public void setDisclaimerUrl(String str) {
        this.disclaimerUrl = str;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public String getFirstTitle() {
        return this.firstTitle;
    }

    public void setFirstTitle(String str) {
        this.firstTitle = str;
    }

    public String getSecondTitle() {
        return this.secondTitle;
    }

    public void setSecondTitle(String str) {
        this.secondTitle = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getPackageNameAlias() {
        return this.packageNameAlias;
    }

    public void setPackageNameAlias(String str) {
        this.packageNameAlias = str;
    }

    public void setInternetAccess(boolean z) {
        this.internetAccess = z;
    }

    public boolean isInternetAccess() {
        return this.internetAccess;
    }

    public String toString() {
        return "PrivacyBean{list1=" + this.list1 + ", list2=" + this.list2 + ", list3=" + this.list3 + ", privacyUrl='" + this.privacyUrl + "', agreementUrl='" + this.agreementUrl + "', disclaimerUrl='" + this.disclaimerUrl + "', appName='" + this.appName + "', firstTitle='" + this.firstTitle + "', secondTitle='" + this.secondTitle + "', packageName='" + this.packageName + "', packageNameAlias='" + this.packageNameAlias + "', internetAccess='" + this.internetAccess + "'}";
    }
}
