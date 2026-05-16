package com.xtc.ui.widget.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class TypedValueCompat {
    private static final String TAG = "TypedValueCompat";
    private static DisplayMetrics metrics;

    public static void init(Context context) {
        if (context != null && metrics == null) {
            metrics = context.getApplicationContext().getResources().getDisplayMetrics();
        }
    }

    public static float applyDimensionDip(float f) {
        requireInit();
        return TypedValue.applyDimension(1, f, metrics);
    }

    public static float applyDimensionSp(float f) {
        requireInit();
        return TypedValue.applyDimension(2, f, metrics);
    }

    public static int obtainScreenWidthPixels() {
        requireInit();
        return metrics.widthPixels;
    }

    public static int obtainScreenHeightPixels() {
        requireInit();
        return metrics.heightPixels;
    }

    private static void requireInit() {
        if (metrics == null) {
            Log.d(TAG, "call TypedValueCompat.init() first !!!");
        }
    }
}
