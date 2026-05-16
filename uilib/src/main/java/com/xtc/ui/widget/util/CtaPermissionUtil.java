package com.xtc.ui.widget.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xtc.moment.module.personalinfo.b.c;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.dialog.bean.noIcon.CtaPermissionBean;
import com.xtc.ui.widget.permission.cta.interfaces.ICtaPermissionCallback;
import com.xtc.ui.widget.privacy.PrivacyBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CtaPermissionUtil {
    public static final String LAUNCHER_SELF_START_URI = "content://com.xtc.launcher.self.start";
    public static final String META_DATA_AGREEMENT_URL = "agreement_url";
    public static final String META_DATA_DISCLAIMER_URL = "disclaimer_url";
    public static final String META_DATA_PRIVACY_URL = "privacy_url";
    public static final String META_DATA_REQUIRED_PERMISSIONS = "required_permissions";
    public static final String METHOD_SELF_START = "METHOD_SELF_START";
    private static final String PACKAGE_MESSAGE = "com.xtc.message";
    private static final String PACKAGE_MOMENT = "com.xtc.moment";
    private static final String PACKAGE_WEICHAT = "com.xtc.weichat";
    public static final String PERMISSION_NO_USE = "permission_no_use";
    public static final String SELF_START_STR = "SELF_START_STR";
    public static final String SELF_START_SUCCESS_STR = "SUCCESS";
    private static final String TAG = "AuthorityUtil";
    private static final String[] MULTI_ENTRY_APPS = {c.b.b, "com.xtc.camera.app"};
    private static final ArrayList<String> MULTI_ENTRY_APP_LIST = new ArrayList<>(Arrays.asList(MULTI_ENTRY_APPS));
    public static final String[] ANDROID_PERM_NAME = {"android.permission.CALL_PHONE", "android.permission.SEND_SMS", "android.permission.INTERNET", "android.permission.RECORD_AUDIO", "android.permission.READ_SMS", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "android.permission.ACCESS_FINE_LOCATION", "android.permission.CAMERA", "android.permission.CHANGE_NETWORK_STATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.BLUETOOTH_ADMIN", "android.permission.READ_PHONE_STATE", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "org.simalliance.openmobileapi.SMARTCARD"};
    public static final String[] DANGEROUS_NAME = {"android.permission.CALL_PHONE", "android.permission.SEND_SMS", "android.permission.RECORD_AUDIO", "android.permission.READ_SMS", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "android.permission.ACCESS_FINE_LOCATION", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final ArrayList<String> PERM_LABELS = new ArrayList<>(Arrays.asList(ANDROID_PERM_NAME));
    private static final ArrayList<String> DANGEROUS_LABELS = new ArrayList<>(Arrays.asList(DANGEROUS_NAME));

    public static String getMessageBody(Context context, String str) {
        return getMessageBody(context, str, null, null);
    }

    public static String getMessageBody(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            String[] stringArray = context.getResources().getStringArray(R.array.permission_label);
            int iIndexOf = PERM_LABELS.indexOf(str);
            if (iIndexOf >= 0) {
                str3 = stringArray[iIndexOf];
            }
        }
        return TextUtils.isEmpty(str2) ? str3 : String.format(context.getResources().getString(R.string.privacy_list_format_permission_reason), str3, str2);
    }

    private static boolean isRuntime(PermissionInfo permissionInfo) {
        if (permissionInfo == null) {
            return false;
        }
        return PERM_LABELS.contains(permissionInfo.name) || (permissionInfo.protectionLevel & 15) == 1;
    }

    private static boolean isDangerous(PermissionInfo permissionInfo) {
        if (Build.VERSION.SDK_INT <= 19) {
            return DANGEROUS_LABELS.contains(permissionInfo.name);
        }
        return (permissionInfo.protectionLevel & 15) == 1;
    }

    public static List<String> getAuthorityInfos(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 4096);
            if (packageInfo != null && packageInfo.requestedPermissions != null) {
                for (String str2 : packageInfo.requestedPermissions) {
                    PermissionInfo permissionInfo = null;
                    try {
                        permissionInfo = packageManager.getPermissionInfo(str2, 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                    }
                    if (isRuntime(permissionInfo) && PERM_LABELS.contains(permissionInfo.name)) {
                        String messageBody = getMessageBody(context, permissionInfo.name);
                        if (!arrayList.contains(messageBody)) {
                            arrayList.add(messageBody);
                        }
                    }
                }
                if ("com.xtc.weichat".equals(str) || "com.xtc.moment".equals(str)) {
                    String string = context.getResources().getString(R.string.get_location_info);
                    if (!arrayList.contains(string)) {
                        arrayList.add(string);
                    }
                }
                if (PACKAGE_MESSAGE.equals(str)) {
                    String string2 = context.getResources().getString(R.string.get_contact_info);
                    if (!arrayList.contains(string2)) {
                        arrayList.add(string2);
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    public static PrivacyBean getPrivacy(Context context, String str) {
        return getPrivacy(context, str, null, null, null);
    }

    public static PrivacyBean getPrivacy(Context context, String str, String str2, Map<String, String> map, Map<String, String> map2) {
        PermissionInfo permissionInfo;
        CharSequence charSequenceLoadLabel;
        Map<String, String> map3 = map;
        PrivacyBean privacyBean = new PrivacyBean();
        privacyBean.setPackageName(str);
        privacyBean.setPackageNameAlias(str2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        privacyBean.setAppName(getApplicationName(context, str));
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 4224);
            if (packageInfo != null && packageInfo.requestedPermissions != null) {
                Bundle bundle = packageInfo.applicationInfo.metaData;
                ArrayList arrayList4 = new ArrayList();
                if (bundle != null) {
                    String string = bundle.getString(META_DATA_PRIVACY_URL);
                    if (string != null) {
                        privacyBean.setPrivacyUrl(string);
                    }
                    String string2 = bundle.getString(META_DATA_AGREEMENT_URL);
                    if (string2 != null) {
                        privacyBean.setAgreementUrl(string2);
                    }
                    String string3 = bundle.getString(META_DATA_DISCLAIMER_URL);
                    if (string3 != null) {
                        privacyBean.setDisclaimerUrl(string3);
                    }
                    ArrayList arrayList5 = (ArrayList) new Gson().fromJson(bundle.getString(META_DATA_REQUIRED_PERMISSIONS), new TypeToken<List<String>>() { // from class: com.xtc.ui.widget.util.CtaPermissionUtil.1
                    }.getType());
                    if (arrayList5 != null) {
                        arrayList4.addAll(arrayList5);
                    }
                }
                String[] strArr = packageInfo.requestedPermissions;
                int length = strArr.length;
                int i = 0;
                int i2 = 0;
                boolean z = false;
                while (i2 < length) {
                    String string4 = null;
                    try {
                        permissionInfo = packageManager.getPermissionInfo(strArr[i2], i);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                        permissionInfo = null;
                    }
                    if (permissionInfo != null && "android.permission.INTERNET".equals(permissionInfo.name)) {
                        z = true;
                    }
                    if (isRuntime(permissionInfo)) {
                        String str3 = map3 != null ? map3.get(permissionInfo.name) : null;
                        if (map2 != null) {
                            string4 = map2.get(permissionInfo.name);
                            if (PERMISSION_NO_USE.equals(string4)) {
                            }
                        }
                        if (TextUtils.isEmpty(string4) && (charSequenceLoadLabel = permissionInfo.loadLabel(packageManager)) != null) {
                            string4 = charSequenceLoadLabel.toString();
                        }
                        String messageBody = getMessageBody(context, permissionInfo.name, str3, string4);
                        if (isDangerous(permissionInfo) && !arrayList4.contains(permissionInfo.name)) {
                            if (!arrayList2.contains(messageBody)) {
                                arrayList2.add(messageBody);
                            }
                        } else if (!arrayList3.contains(messageBody) && isDangerous(permissionInfo)) {
                            arrayList3.add(messageBody);
                        }
                        if (!isDangerous(permissionInfo) && !arrayList.contains(messageBody)) {
                            arrayList.add(messageBody);
                        }
                    }
                    i2++;
                    map3 = map;
                    i = 0;
                }
                privacyBean.setInternetAccess(z);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        privacyBean.setList1(arrayList);
        privacyBean.setList2(arrayList2);
        privacyBean.setList3(arrayList3);
        return privacyBean;
    }

    public static void showPermissionReminder(Context context, CtaPermissionBean ctaPermissionBean, ICtaPermissionCallback iCtaPermissionCallback) {
        DialogUtil.makeCtaPermissionDialog(context, ctaPermissionBean, iCtaPermissionCallback).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setPackageWhiteListByLauncher(android.content.Context r4) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "AuthorityUtil"
            java.lang.String r1 = "content://com.xtc.launcher.self.start"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r2 = 0
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            android.content.ContentProviderClient r4 = r4.acquireUnstableContentProviderClient(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            java.lang.String r1 = "METHOD_SELF_START"
            android.os.Bundle r1 = r4.call(r1, r2, r2)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
            if (r1 == 0) goto L20
            java.lang.String r3 = "SELF_START_STR"
            java.lang.String r1 = r1.getString(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
            r2 = r1
        L20:
            if (r4 == 0) goto L37
        L22:
            r4.release()
            goto L37
        L26:
            r0 = move-exception
            goto L52
        L28:
            r1 = move-exception
            goto L2f
        L2a:
            r0 = move-exception
            r4 = r2
            goto L52
        L2d:
            r1 = move-exception
            r4 = r2
        L2f:
            java.lang.String r3 = "setPackageWhiteListByLauncher error"
            com.xtc.log.LogUtil.e(r0, r3, r1)     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L37
            goto L22
        L37:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = "set self start success or not "
            r4.append(r1)
            java.lang.String r1 = "SUCCESS"
            boolean r1 = r1.equals(r2)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            com.xtc.log.LogUtil.d(r0, r4)
            return
        L52:
            if (r4 == 0) goto L57
            r4.release()
        L57:
            goto L59
        L58:
            throw r0
        L59:
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.util.CtaPermissionUtil.setPackageWhiteListByLauncher(android.content.Context):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setPackageWhiteListByLauncher(android.content.Context r3, java.lang.String r4) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "AuthorityUtil"
            java.lang.String r1 = "content://com.xtc.launcher.self.start"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r2 = 0
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            android.content.ContentProviderClient r3 = r3.acquireUnstableContentProviderClient(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            java.lang.String r1 = "METHOD_SELF_START"
            android.os.Bundle r4 = r3.call(r1, r4, r2)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
            if (r4 == 0) goto L20
            java.lang.String r1 = "SELF_START_STR"
            java.lang.String r4 = r4.getString(r1)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
            r2 = r4
        L20:
            if (r3 == 0) goto L37
        L22:
            r3.release()
            goto L37
        L26:
            r4 = move-exception
            goto L52
        L28:
            r4 = move-exception
            goto L2f
        L2a:
            r4 = move-exception
            r3 = r2
            goto L52
        L2d:
            r4 = move-exception
            r3 = r2
        L2f:
            java.lang.String r1 = "setPackageWhiteListByLauncher error"
            com.xtc.log.LogUtil.e(r0, r1, r4)     // Catch: java.lang.Throwable -> L26
            if (r3 == 0) goto L37
            goto L22
        L37:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "set self start success or not "
            r3.append(r4)
            java.lang.String r4 = "SUCCESS"
            boolean r4 = r4.equals(r2)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.xtc.log.LogUtil.d(r0, r3)
            return
        L52:
            if (r3 == 0) goto L57
            r3.release()
        L57:
            goto L59
        L58:
            throw r4
        L59:
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.util.CtaPermissionUtil.setPackageWhiteListByLauncher(android.content.Context, java.lang.String):void");
    }

    public static String getApplicationName(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
