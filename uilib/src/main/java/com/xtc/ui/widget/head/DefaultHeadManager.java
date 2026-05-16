package com.xtc.ui.widget.head;

import android.content.Context;
import com.xtc.moment.module.Constants;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultHeadManager {
    public static String getDefaultHead(Context context) {
        return "android.resource://" + context.getPackageName() + Constants.ae.b + R.drawable.default_head;
    }
}
