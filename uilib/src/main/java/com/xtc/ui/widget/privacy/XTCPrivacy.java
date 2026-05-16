package com.xtc.ui.widget.privacy;

import android.app.Dialog;
import android.content.Context;
import com.xtc.ui.widget.util.DialogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class XTCPrivacy {
    private Dialog dialog;

    public interface PrivacyResponse {
        String getH5Domain();

        void onAllow();

        void onHadAllowed();

        void onRefuse();

        boolean shouldRequest();
    }

    public void requestPrivacy(Context context, PrivacyResponse privacyResponse) {
        requestPrivacy(context, context.getPackageName(), privacyResponse);
    }

    public void requestPrivacy(Context context, String str, PrivacyResponse privacyResponse) {
        requestPrivacy(context, str, "", privacyResponse);
    }

    public void requestPrivacy(Context context, String str, String str2, PrivacyResponse privacyResponse) {
        requestPrivacy(context, str, str2, (String) null, privacyResponse);
    }

    public void requestPrivacy(Context context, String str, String str2, String str3, PrivacyResponse privacyResponse) {
        requestPrivacy(context, str, str2, str3, (Map) null, privacyResponse);
    }

    public void requestPrivacy(Context context, String str, String str2, String str3, Map<String, String> map, final PrivacyResponse privacyResponse) {
        if (privacyResponse == null) {
            return;
        }
        if (!privacyResponse.shouldRequest()) {
            privacyResponse.onHadAllowed();
            return;
        }
        Dialog dialog = this.dialog;
        if (dialog != null) {
            if (dialog.isShowing()) {
                try {
                    this.dialog.dismiss();
                } catch (Exception unused) {
                }
            }
            this.dialog = null;
        }
        this.dialog = DialogUtil.makePrivacyDialog(context, str, str2, str3, map, new IPrivacyDialogListener() { // from class: com.xtc.ui.widget.privacy.XTCPrivacy.1
            @Override // com.xtc.ui.widget.privacy.IPrivacyDialogListener
            public void allow() {
                privacyResponse.onAllow();
            }

            @Override // com.xtc.ui.widget.privacy.IPrivacyDialogListener
            public void refuse() {
                privacyResponse.onRefuse();
            }

            @Override // com.xtc.ui.widget.privacy.IPrivacyDialogListener
            public String getH5Domain() {
                return privacyResponse.getH5Domain();
            }
        });
        this.dialog.show();
    }

    public void onDestroy() {
        Dialog dialog = this.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        try {
            this.dialog.dismiss();
        } catch (Exception unused) {
        }
    }
}
