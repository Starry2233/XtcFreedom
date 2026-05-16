package com.xtc.log.util;

public final class TextUtils {
    private TextUtils() {
        throw new AssertionError();
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
