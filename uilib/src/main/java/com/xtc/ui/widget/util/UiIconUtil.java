package com.xtc.ui.widget.util;

import com.xtc.ui.widget.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class UiIconUtil {

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface IconType {
    }

    public static int getIconResourceId(int i) {
        switch (i) {
        }
        return R.drawable.cancel;
    }
}
