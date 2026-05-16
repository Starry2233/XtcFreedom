package com.xtc.ui.widget.privacy.setting;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractSettingActivity extends Activity {

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Visibility {
    }

    protected abstract int setContentViewId();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(setContentViewId());
    }

    protected final void setItemViewStateByViewId(int i, View.OnClickListener onClickListener) {
        setItemViewStateByViewId(i, 0, onClickListener);
    }

    protected final void setItemViewStateByViewId(int i, int i2, View.OnClickListener onClickListener) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(i2);
        viewFindViewById.setOnClickListener(onClickListener);
    }
}
