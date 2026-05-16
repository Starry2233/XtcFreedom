package com.xtc.ui.widget.selfstart;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.GravityCompat;
import android.view.View;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.dialog.DoubleFlatBtnDialog;

/* JADX INFO: loaded from: classes2.dex */
public class SelfStartActivity extends Activity {
    private String contentTextExtra;
    private DoubleFlatBtnDialog dialog;
    private String packageNameExtra;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        initData();
        showOpenSelfStartPermissionDialog(this, this.packageNameExtra, this.contentTextExtra);
    }

    private void initData() {
        if (getIntent() == null) {
            finish();
        } else {
            this.contentTextExtra = getIntent().getStringExtra(SelfStartConstant.EXTRA_CONTENT_TEXT);
            this.packageNameExtra = getIntent().getStringExtra(SelfStartConstant.EXTRA_PACKAGE_NAME);
        }
    }

    private void showOpenSelfStartPermissionDialog(final Context context, final String str, String str2) {
        this.dialog = new DoubleFlatBtnDialog(context, true);
        this.dialog.setTitleString(str2);
        this.dialog.getTvTitle().setGravity(GravityCompat.START);
        this.dialog.setWholeBackgroud(R.color.color_ff000000);
        this.dialog.getBottomBtn().setVisibility(0);
        this.dialog.getBottomBtn().getLeftButton().setText(R.string.cancel);
        this.dialog.getBottomBtn().getLeftButton().setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.selfstart.SelfStartActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelfStartActivity.this.finish();
            }
        });
        this.dialog.getBottomBtn().getRightButton().setText(R.string.self_start_go_to_set);
        this.dialog.getBottomBtn().getRightButton().setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.selfstart.SelfStartActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent();
                intent.setAction(SelfStartConstant.ACTION_SETTINGS_SELF_START);
                intent.putExtra(SelfStartConstant.EXTRA_PACKAGE_NAME, str);
                context.startActivity(intent);
                SelfStartActivity.this.finish();
            }
        });
        this.dialog.show();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        DoubleFlatBtnDialog doubleFlatBtnDialog = this.dialog;
        if (doubleFlatBtnDialog != null) {
            doubleFlatBtnDialog.dismiss();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}
