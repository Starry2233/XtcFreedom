package com.xtc.ui.widget.toast.view;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Toast;
import com.xtc.log.LogUtil;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class ToastUtil {
    private static final long LONG_DURATION_TIMEOUT = 3500;
    private static final long SHORT_DURATION_TIMEOUT = 2000;
    private static final String TAG = "ToastUtil";
    private static String lastMsg;
    private static long lastTime;
    private static Field sFieldTN;
    private static Field sFieldTNHandler;
    private static Handler mainHandler = new Handler(Looper.getMainLooper());
    private static Toast toast = null;
    private static volatile boolean callbackRegistered = false;
    private static final ComponentCallbacks componentCallback = new ComponentCallbacks() { // from class: com.xtc.ui.widget.toast.view.ToastUtil.1
        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            Toast unused = ToastUtil.toast = null;
        }
    };

    static {
        try {
            sFieldTN = Toast.class.getDeclaredField("mTN");
            sFieldTN.setAccessible(true);
            sFieldTNHandler = sFieldTN.getType().getDeclaredField("mHandler");
            sFieldTNHandler.setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void hook(Toast toast2) {
        try {
            LogUtil.i(TAG, "Toast Hook");
            Object obj = sFieldTN.get(toast2);
            sFieldTNHandler.set(obj, new SafelyHandlerWrapper((Handler) sFieldTNHandler.get(obj)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static class SafelyHandlerWrapper extends Handler {
        private final Handler impl;

        SafelyHandlerWrapper(Handler handler) {
            this.impl = handler;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.impl.handleMessage(message);
        }
    }

    public static void showShortCover(Context context, String str) {
        showCover(context, str, 0);
    }

    public static void showLongCover(Context context, String str) {
        showCover(context, str, 1);
    }

    private static void showCover(final Context context, final String str, final int i) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            showCoverImpl(context, str, i);
        } else {
            mainHandler.post(new Runnable() { // from class: com.xtc.ui.widget.toast.view.ToastUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    ToastUtil.showCoverImpl(context, str, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showCoverImpl(Context context, String str, int i) {
        if (str == null || str.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = i == 1 ? LONG_DURATION_TIMEOUT : 2000L;
        if (!str.equals(lastMsg) || jCurrentTimeMillis - lastTime >= j) {
            lastMsg = str;
            lastTime = jCurrentTimeMillis;
            try {
                if (toast != null) {
                    toast.setText(str);
                    toast.setDuration(i);
                    LogUtil.d(TAG, "showCover: " + toast.hashCode() + ";msg = " + str);
                    toast.show();
                } else {
                    toast = Toast.makeText(context.getApplicationContext(), str, i);
                    registerComponentCallback(context);
                    hook(toast);
                    LogUtil.d(TAG, "showCover: " + toast.hashCode() + ";msg = " + str);
                    toast.show();
                }
            } catch (Exception unused) {
                toast = null;
            }
        }
    }

    private static void registerComponentCallback(Context context) {
        if (callbackRegistered) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(componentCallback);
        callbackRegistered = true;
    }
}
