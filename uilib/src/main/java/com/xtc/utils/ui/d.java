package com.xtc.utils.ui;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;

public class d {
    private static DisplayMetrics a;

    public static float a(Context context) {
        return b(context).density;
    }

    public static int a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, b(context));
    }

    public static float b(Context context, float f) {
        return TypedValue.applyDimension(1, f, b(context));
    }

    public static int c(Context context, float f) {
        return (int) (f / a(context));
    }

    public static int d(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, b(context));
    }

    public static int e(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private static DisplayMetrics b(Context context) {
        DisplayMetrics dm = a;
        if (dm != null) return dm;
        a = context.getApplicationContext().getResources().getDisplayMetrics();
        return a;
    }
}
