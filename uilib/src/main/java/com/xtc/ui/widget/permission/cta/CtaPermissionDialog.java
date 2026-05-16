package com.xtc.ui.widget.permission.cta;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.button.DoubleFlatButton;
import com.xtc.ui.widget.dialog.bean.noIcon.CtaPermissionBean;
import com.xtc.ui.widget.permission.cta.interfaces.ICtaPermissionCallback;
import com.xtc.ui.widget.util.CtaPermissionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class CtaPermissionDialog extends Dialog {
    private static final String TAG = "CtaPermissionDialog";
    private ICtaPermissionCallback callback;
    private CtaPermissionView ctaPermissionView;
    private Context mContext;

    public CtaPermissionDialog(Context context, boolean z) {
        this(context, z ? R.style.dialog_default_style_forbidSwipe : R.style.dialog_default_style);
    }

    public CtaPermissionDialog(Context context, int i) {
        super(context, i);
        super.setContentView(R.layout.layout_cta_permission_dialog);
        this.mContext = context;
        initView();
        initListener();
    }

    private void initView() {
        this.ctaPermissionView = (CtaPermissionView) findViewById(R.id.view_cta);
    }

    public void initData(CtaPermissionBean ctaPermissionBean) {
        this.ctaPermissionView.initData(ctaPermissionBean);
    }

    private void initListener() {
        final DoubleFlatButton doubleFlatButton = ((CtaPermissionView) findViewById(R.id.view_cta)).bfbOperate;
        doubleFlatButton.getLeftButton().setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                doubleFlatButton.postDelayed(new Runnable() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionDialog.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CtaPermissionDialog.this.dismiss();
                    }
                }, 100L);
                if (CtaPermissionDialog.this.callback != null) {
                    CtaPermissionDialog.this.callback.refuse();
                }
            }
        });
        doubleFlatButton.getRightButton().setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                doubleFlatButton.postDelayed(new Runnable() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionDialog.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CtaPermissionDialog.this.dismiss();
                    }
                }, 100L);
                if (CtaPermissionDialog.this.callback != null) {
                    CtaPermissionDialog.this.callback.allow();
                }
                CtaPermissionUtil.setPackageWhiteListByLauncher(CtaPermissionDialog.this.getContext());
            }
        });
    }

    public void setCallBack(ICtaPermissionCallback iCtaPermissionCallback) {
        this.callback = iCtaPermissionCallback;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window == null) {
            LogUtil.e(TAG, "error , window = null !");
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        LogUtil.i(TAG, "dismiss()");
        super.dismiss();
    }
}
