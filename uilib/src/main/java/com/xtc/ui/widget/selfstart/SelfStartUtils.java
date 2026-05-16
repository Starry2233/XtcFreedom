package com.xtc.ui.widget.selfstart;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.xtc.log.LogUtil;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public class SelfStartUtils {
    private static final String TAG = "SelfStartUtils";
    private static boolean isTargetActivityExist;

    public static void checkSelfStartReminded(Context context, String str) {
        checkSelfStartReminded(context, context.getPackageName(), str, null);
    }

    public static void checkSelfStartReminded(Context context, String str, String str2) {
        checkSelfStartReminded(context, str2, str, null);
    }

    public static void checkSelfStartReminded(final Context context, final String str, final String str2, final OnResultCallback<Boolean> callback) {
        final Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final Boolean result;
                    if (!SelfStartUtils.isHadSelfStartPermission(context, str)) {
                        result = Boolean.valueOf(SelfStartUtils.isTargetActivityExist(context));
                    } else {
                        LogUtil.d(SelfStartUtils.TAG, str + " 有权限或当前桌面/设置版本不支持自启动");
                        result = false;
                    }
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (result.booleanValue()) {
                                context.startActivity(new Intent(context, SelfStartActivity.class)
                                    .putExtra(SelfStartConstant.EXTRA_CONTENT_TEXT, str2)
                                    .putExtra(SelfStartConstant.EXTRA_PACKAGE_NAME, str));
                            }
                            if (callback != null) {
                                callback.onResult(result);
                            }
                        }
                    });
                } catch (final Exception e) {
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            LogUtil.e(SelfStartUtils.TAG, "checkSelfStartReminded error: ", e);
                            if (callback != null) {
                                callback.onResult(false);
                            }
                        }
                    });
                }
            }
        }).start();
    }

    public interface OnResultCallback<T> {
        void onResult(T result);
    }

    public static boolean isHadSelfStartPermission(Context context, String str) throws Throwable {
        ContentProviderClient client = null;
        boolean z = true;
        try {
            client = context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://com.xtc.launcher.self.start"));
        } catch (Exception e) {
            LogUtil.e(TAG, "检查应用是否有自启权限,error = " + e.getMessage());
        }
        if (client == null) {
            return true;
        }
        try {
            Bundle bundleCall = client.call(SelfStartConstant.METHOD_GET_PACKAGE, str, null);
            if (bundleCall != null) {
                z = bundleCall.getBoolean(SelfStartConstant.EXTRA_SELF_START_PACKAGE);
            }
            client.release();
        } catch (Exception e2) {
            LogUtil.e(TAG, "检查应用是否有自启权限,error = " + e2.getMessage());
            if (client != null) {
                client.release();
            }
        } catch (Throwable th) {
            if (client != null) {
                client.release();
            }
            throw th;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTargetActivityExist(Context context) {
        if (isTargetActivityExist) {
            return true;
        }
        Intent intent = new Intent();
        intent.setAction(SelfStartConstant.ACTION_SETTINGS_SELF_START);
        isTargetActivityExist = context.getPackageManager().resolveActivity(intent, 65536) != null;
        return isTargetActivityExist;
    }
}
