package com.xtc.ui.widget.refreshview.interfaces;

import com.xtc.ui.widget.refreshview.PtrFrameLayout;
import com.xtc.ui.widget.refreshview.PtrIndicator;

/* JADX INFO: loaded from: classes2.dex */
public interface PtrUIHandler {
    void onUIPositionChange(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator ptrIndicator);

    void onUIRefreshBegin(PtrFrameLayout ptrFrameLayout);

    void onUIRefreshComplete(PtrFrameLayout ptrFrameLayout);

    void onUIRefreshPrepare(PtrFrameLayout ptrFrameLayout);

    void onUIReset(PtrFrameLayout ptrFrameLayout);
}
