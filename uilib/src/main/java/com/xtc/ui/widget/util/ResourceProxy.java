package com.xtc.ui.widget.util;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceProxy {
    private static final String TAG = "ResourceProxy";

    public static String getString(Context context, int i) {
        return getString(context, i, "com.xtc.i3launcher");
    }

    private static String getString(Context context, int i, String str) {
        try {
            String resourceEntryName = context.getResources().getResourceEntryName(i);
            Context contextCreatePackageContext = context.createPackageContext(str, 0);
            int identifier = contextCreatePackageContext.getResources().getIdentifier(resourceEntryName, "string", str);
            if (identifier > 0) {
                return contextCreatePackageContext.getResources().getString(identifier);
            }
            return context.getResources().getString(i);
        } catch (Exception unused) {
            return context.getResources().getString(i);
        }
    }
}
