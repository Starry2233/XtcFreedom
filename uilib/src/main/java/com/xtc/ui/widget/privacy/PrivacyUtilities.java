package com.xtc.ui.widget.privacy;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.xtc.log.LogUtil;
import com.xtc.utils.system.a.a;
import com.xtc.utils.system.a.d;
import com.xtc.utils_screenshot_carry_data.ScreenshotUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyUtilities {
    private static final String AMPERSAND = "&";
    private static final String APP_BRAND = "appBrand=";
    private static final String EXTRA = "extra=";
    private static final String IMOO = "imoo";
    private static final String LANG = "lang=";
    private static final String LANGUAGE = "language=";
    private static final int MAX_LENGTH = 156;
    private static final int MIN_LENGTH = 139;
    private static final String PACKAGE_NAME = "packageName=";
    private static final String PKG = "pkg=";
    static final String PROPERTY_HARDWARE = "ro.hardware";
    static final String PROPERTY_LOCALE_REGION = "ro.product.locale.region";
    static final String PROPERTY_PRODUCT_INNER_MODEL = "ro.product.innermodel";
    static final String PROPERTY_PRODUCT_INNER_MODEL_EX = "ro.product.innermodel.ex";
    static final String PROPERTY_SERVER_INNER_MODEL = "persist.sys.serverinner";
    private static final String QUESTION_MARK = "?";
    private static final String SUFFIX = "#/";
    private static final String TAG = "PrivacyUtilities";
    private static final String TCX = "tiancaixing";
    private static final String TYPE = "type=";
    private static final String W_MODEL = "wModel=";
    private static final String XTC = "okii";
    private static String watchInnerModel;

    interface Model {

        public interface Inner {
            public static final String I11 = "IB";
            public static final String I13 = "I13";
            public static final String IDI13 = "IDI13";
            public static final String Unknown = "";
        }
    }

    interface Region {
        public static final String Indonesia = "ID";
        public static final String Unknown = "";
    }

    static String getLocalLanguage(Context context) {
        String localLanguageImpl = getLocalLanguageImpl(context);
        return localLanguageImpl.startsWith(a.InterfaceC0168a.d) ? a.InterfaceC0168a.d : localLanguageImpl;
    }

    static String getWatchInnerModel() {
        String serverInnerModel;
        if (!TextUtils.isEmpty(watchInnerModel)) {
            return watchInnerModel;
        }
        String systemLocaleRegion = getSystemLocaleRegion();
        if (systemLocaleRegion.equals("") || isZhanxun()) {
            serverInnerModel = getServerInnerModel();
            if (serverInnerModel.equals("")) {
                serverInnerModel = getSystemInnerModel() + contactInnerModelExtend();
            }
        } else {
            if (getSystemInnerModel().equals("I13") && systemLocaleRegion.equals("ID")) {
                return "IDI13";
            }
            serverInnerModel = getSystemInnerModel() + ScreenshotUtils.PHOTO_MD5_KEY + systemLocaleRegion + contactInnerModelExtend();
        }
        watchInnerModel = serverInnerModel;
        return watchInnerModel;
    }

    private static String getLocalLanguageImpl(Context context) {
        Configuration configuration;
        Resources resources = context.getResources();
        Locale locale = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : configuration.locale;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if (TextUtils.isEmpty(country)) {
            return language;
        }
        return language + ScreenshotUtils.PHOTO_MD5_KEY + country;
    }

    private static String getSystemLocaleRegion() {
        return getString("ro.product.locale.region", "");
    }

    private static boolean isZhanxun() {
        return !isGaotong();
    }

    private static boolean isGaotong() {
        return d.b.equals(getString("ro.hardware", ""));
    }

    private static String getServerInnerModel() {
        return getString("persist.sys.serverinner", "");
    }

    private static String getSystemInnerModel() {
        return getString("ro.product.innermodel", "IB");
    }

    private static String contactInnerModelExtend() {
        String string = getString("ro.product.innermodel.ex", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return ScreenshotUtils.PHOTO_MD5_KEY + string;
    }

    private static String getString(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public static String jointUrl(String str, Context context, String str2) {
        return jointUrl(str, context, str2, 0);
    }

    public static String jointUrl(String str, Context context, String str2, int i) {
        LogUtil.d(TAG, " originalUrl：   " + str);
        if (TextUtils.isEmpty(str)) {
            LogUtil.w(TAG, " OriginalUrl is Empty");
            return null;
        }
        String str3 = QUESTION_MARK;
        boolean zContains = str.contains(QUESTION_MARK);
        boolean zContains2 = str.contains(XTC);
        boolean zContains3 = str.contains(TCX);
        boolean zContains4 = str.contains(IMOO);
        if (zContains3 || zContains2 || zContains4) {
            if (zContains) {
                str3 = AMPERSAND;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = context.getPackageName();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(W_MODEL);
            sb.append(getWatchInnerModel());
            sb.append(AMPERSAND);
            sb.append(PKG);
            sb.append(str2);
            sb.append(AMPERSAND);
            sb.append(LANG);
            sb.append(getLocalLanguage(context));
            sb.append(AMPERSAND);
            sb.append(APP_BRAND);
            sb.append(Build.BRAND);
            sb.append(getUrlTypeString(i));
            int length = (str + ((Object) sb) + SUFFIX).length();
            if (length <= 139) {
                sb.append(getExtra((139 - length) + 1));
            }
            sb.append(SUFFIX);
            str = str + ((Object) sb);
        }
        LogUtil.d(TAG, " final url：   " + str);
        return str;
    }

    private static String getExtra(int i) {
        return "&extra=" + generateRandomString(i);
    }

    public static String generateRandomString(int i) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62)));
        }
        return sb.toString();
    }

    private static String getUrlTypeString(int i) {
        if (i == 0) {
            return "";
        }
        return "&type=" + i;
    }

    public static String dealH5Domain(String str, String str2) {
        LogUtil.d(TAG, "dealH5Domain: " + str2);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            String userInfo = uri.getUserInfo();
            int port = uri.getPort();
            String path = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sb = new StringBuilder();
            if (userInfo != null) {
                sb.append(userInfo);
                sb.append("@");
            }
            sb.append(str2);
            if (port != -1) {
                sb.append(':');
                sb.append(port);
            }
            URI uri2 = new URI(scheme, sb.toString(), path, query, fragment);
            LogUtil.d(TAG, "原URL: " + str + "新URL: " + uri2);
            return uri2.toString();
        } catch (URISyntaxException e) {
            LogUtil.e(TAG, "URL解析失败: " + str, e);
            return "";
        }
    }
}
