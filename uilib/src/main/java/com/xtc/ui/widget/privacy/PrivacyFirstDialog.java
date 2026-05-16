package com.xtc.ui.widget.privacy;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.log.util.TextUtils;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.button.DoubleFlatButton;
import com.xtc.ui.widget.util.CtaPermissionUtil;
import com.xtc.ui.widget.util.ResourceProxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyFirstDialog extends Dialog implements View.OnClickListener {
    private static final String TAG = "PrivacyFirstDialog";
    private long clickTime;
    private Handler mHandler;
    private IPrivacyDialogListener mListener;
    private PrivacyBean mPrivacyBean;
    private TextView tvAgreement;
    private TextView tvDisclaimer;
    private TextView tvPrivacy;

    public PrivacyFirstDialog(Context context) {
        super(context, R.style.dialog_default_style_forbidSwipe);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.clickTime = 0L;
        setContentView(R.layout.dialog_privacy_first);
    }

    public void setListener(IPrivacyDialogListener iPrivacyDialogListener) {
        this.mListener = iPrivacyDialogListener;
    }

    public void init(PrivacyBean privacyBean) {
        this.mPrivacyBean = privacyBean;
        TextView textView = (TextView) findViewById(R.id.tv_title);
        TextView textView2 = (TextView) findViewById(R.id.tv_title1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_list1);
        boolean zIsInternetAccess = this.mPrivacyBean.isInternetAccess();
        List<String> list2 = this.mPrivacyBean.getList2();
        List<String> list3 = this.mPrivacyBean.getList3();
        ArrayList arrayList = new ArrayList();
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        if (list3 != null) {
            arrayList.addAll(list3);
        }
        textView2.setGravity(8388659);
        if (!arrayList.isEmpty() && zIsInternetAccess) {
            textView.setText(ResourceProxy.getString(getContext(), R.string.privacy_title_complete));
            textView2.setVisibility(0);
            textView2.setText(ResourceProxy.getString(getContext(), R.string.privacy_dangerous_permissions_title));
            linearLayout.setVisibility(0);
            fullList(getContext(), linearLayout, arrayList);
        } else if (arrayList.isEmpty() && zIsInternetAccess) {
            textView.setText(ResourceProxy.getString(getContext(), R.string.privacy_title_no_permission));
            textView2.setVisibility(0);
            textView2.setText(ResourceProxy.getString(getContext(), R.string.privacy_dangerous_permissions_title_only_net));
            textView2.setGravity(1);
        } else if (!arrayList.isEmpty()) {
            textView.setText(ResourceProxy.getString(getContext(), R.string.privacy_title_complete));
            textView2.setVisibility(0);
            textView2.setText(ResourceProxy.getString(getContext(), R.string.privacy_list_titile2));
            linearLayout.setVisibility(0);
            fullList(getContext(), linearLayout, arrayList);
        } else {
            textView.setText(ResourceProxy.getString(getContext(), R.string.privacy_title_no_network_no_permission));
            textView2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(privacyBean.getFirstTitle())) {
            textView.setText(privacyBean.getFirstTitle());
        }
        this.tvPrivacy = (TextView) findViewById(R.id.tv_privacy);
        this.tvPrivacy.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.mPrivacyBean.getAgreementUrl())) {
            this.tvAgreement = (TextView) findViewById(R.id.tv_agreement);
            this.tvAgreement.setOnClickListener(this);
            this.tvAgreement.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.mPrivacyBean.getDisclaimerUrl())) {
            this.tvDisclaimer = (TextView) findViewById(R.id.tv_disclaimer);
            this.tvDisclaimer.setOnClickListener(this);
            this.tvDisclaimer.setVisibility(0);
        }
        DoubleFlatButton doubleFlatButton = (DoubleFlatButton) findViewById(R.id.dfb_operate);
        doubleFlatButton.getLeftButton().setText(R.string.disagree);
        doubleFlatButton.getRightButton().setText(R.string.agree);
        doubleFlatButton.getLeftButton().setOnClickListener(this);
        doubleFlatButton.getRightArea().setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.clickTime < 500) {
            return;
        }
        this.clickTime = jElapsedRealtime;
        int id = view.getId();
        if (id == R.id.tv_privacy) {
            PrivacyUriActivity.start(getContext(), PrivacyUtilities.dealH5Domain(this.mPrivacyBean.getPrivacyUrl(), this.mListener.getH5Domain()), "", 1, TextUtils.isEmpty(this.mPrivacyBean.getPackageNameAlias()) ? this.mPrivacyBean.getPackageName() : this.mPrivacyBean.getPackageNameAlias());
            return;
        }
        if (id == R.id.tv_agreement) {
            PrivacyUriActivity.start(getContext(), PrivacyUtilities.dealH5Domain(this.mPrivacyBean.getAgreementUrl(), this.mListener.getH5Domain()), ResourceProxy.getString(getContext(), R.string.privacy_agreement), 2, TextUtils.isEmpty(this.mPrivacyBean.getPackageNameAlias()) ? this.mPrivacyBean.getPackageName() : this.mPrivacyBean.getPackageNameAlias());
            return;
        }
        if (id == R.id.tv_disclaimer) {
            PrivacyUriActivity.start(getContext(), PrivacyUtilities.dealH5Domain(this.mPrivacyBean.getDisclaimerUrl(), this.mListener.getH5Domain()), ResourceProxy.getString(getContext(), R.string.privacy_disclaimer), 0, TextUtils.isEmpty(this.mPrivacyBean.getPackageNameAlias()) ? this.mPrivacyBean.getPackageName() : this.mPrivacyBean.getPackageNameAlias());
            return;
        }
        if (id == R.id.btn_left) {
            this.mListener.refuse();
            this.mHandler.postDelayed(new Runnable() { // from class: com.xtc.ui.widget.privacy.PrivacyFirstDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    PrivacyFirstDialog.this.dismiss();
                }
            }, 100L);
        } else if (id == R.id.ll_right) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.xtc.ui.widget.privacy.PrivacyFirstDialog.2
                @Override // java.lang.Runnable
                public void run() {
                    PrivacyFirstDialog.this.dismiss();
                }
            }, 100L);
            CtaPermissionUtil.setPackageWhiteListByLauncher(getContext(), this.mPrivacyBean.getPackageName());
            this.mListener.allow();
        }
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
        super.dismiss();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public static void fullList(Context context, LinearLayout linearLayout, List<String> list) {
        for (String str : list) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_privacy, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.tv_desc)).setText(str);
            linearLayout.addView(viewInflate);
        }
    }
}
