package com.xtc.ui.widget.privacy;

/* JADX INFO: loaded from: classes2.dex */
public interface PrivacyCommon {

    public interface PrivacyExtras {
        public static final String EXTRA_CUSTOM_STRING = "custom_string";
        public static final String EXTRA_PACKAGE_NAME = "package_name";
        public static final String EXTRA_URL = "url";
        public static final String EXTRA_URL_TYPE = "url_type";
    }

    /* JADX INFO: loaded from: classes.dex */
    public @interface UrlType {
        public static final int AGREEMENT_TYPE = 2;
        public static final int OTHER_TYPE = 0;
        public static final int PRIVACY_TYPE = 1;
    }
}
