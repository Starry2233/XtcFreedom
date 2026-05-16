package com.xtc.ui.widget.privacy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.privacy.PrivacyCommon;
import com.xtc.ui.widget.util.ResourceProxy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyUriActivity extends Activity {
    private static final String TAG = "PrivacyUriActivity";
    private ImageView imageView;
    private TextView textView;
    private int mQrWidth = 0;
    private int mQrHeight = 0;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_privacy_url);
        this.imageView = (ImageView) findViewById(R.id.iv_url);
        this.textView = (TextView) findViewById(R.id.tv_string);
        ViewGroup.LayoutParams layoutParams = this.imageView.getLayoutParams();
        this.mQrWidth = layoutParams.width;
        this.mQrHeight = layoutParams.height;
        buildQrCode();
        String stringExtra = getIntent().getStringExtra(PrivacyCommon.PrivacyExtras.EXTRA_CUSTOM_STRING);
        if (TextUtils.isEmpty(stringExtra)) {
            this.textView.setText(ResourceProxy.getString(this, R.string.privacy_url));
        } else {
            this.textView.setText(String.format(ResourceProxy.getString(this, R.string.privacy_custom), stringExtra));
        }
    }

    private void buildQrCode() {
        final Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final Bitmap bitmap = PrivacyUriActivity.this.createQRImage(
                            PrivacyUriActivity.this.getIntent().getStringExtra("url"),
                            PrivacyUriActivity.this.getIntent().getIntExtra(PrivacyCommon.PrivacyExtras.EXTRA_URL_TYPE, 1));
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (!PrivacyUriActivity.this.isActivityEnable() || bitmap == null) {
                                return;
                            }
                            PrivacyUriActivity.this.imageView.setImageBitmap(bitmap);
                        }
                    });
                } catch (final Exception e) {
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            LogUtil.e(PrivacyUriActivity.TAG, "buildQrCode throwable: " + e);
                        }
                    });
                }
            }
        }).start();
    }

    public Bitmap createQRImage(String str) {
        return createQRImage(str, 1);
    }

    public Bitmap createQRImage(String str, int i) {
        try {
            String strJointUrl = PrivacyUtilities.jointUrl(str, this, getIntent().getStringExtra(PrivacyCommon.PrivacyExtras.EXTRA_PACKAGE_NAME), i);
            if (TextUtils.isEmpty(strJointUrl)) {
                LogUtil.w(TAG, "NewUrl is empty");
                return null;
            }
            LogUtil.d(TAG, "createQRImage: " + strJointUrl);
            HashMap map = new HashMap();
            map.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            map.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            map.put(EncodeHintType.MARGIN, 0);
            BitMatrix bitMatrixEncode = new QRCodeWriter().encode(strJointUrl, BarcodeFormat.QR_CODE, this.mQrWidth, this.mQrHeight, map);
            int[] iArr = new int[this.mQrWidth * this.mQrHeight];
            for (int i2 = 0; i2 < this.mQrHeight; i2++) {
                for (int i3 = 0; i3 < this.mQrWidth; i3++) {
                    if (bitMatrixEncode.get(i3, i2)) {
                        iArr[(this.mQrWidth * i2) + i3] = -16436962;
                    } else {
                        iArr[(this.mQrWidth * i2) + i3] = -1;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.mQrWidth, this.mQrHeight, Bitmap.Config.RGB_565);
            if (bitmapCreateBitmap == null) {
                return null;
            }
            bitmapCreateBitmap.setPixels(iArr, 0, this.mQrWidth, 0, 0, this.mQrWidth, this.mQrHeight);
            return bitmapCreateBitmap;
        } catch (WriterException e) {
            LogUtil.e(TAG, "createQRImage()", e);
            return null;
        }
    }

    public static void start(Context context, String str) {
        start(context, str, "");
    }

    public static void start(Context context, String str, String str2) {
        start(context, str, str2, 1, "");
    }

    public static void start(Context context, String str, String str2, int i) {
        start(context, str, str2, i, "");
    }

    public static void start(Context context, String str, String str2, int i, String str3) {
        Intent intent = new Intent(context, (Class<?>) PrivacyUriActivity.class);
        intent.putExtra("url", str);
        intent.putExtra(PrivacyCommon.PrivacyExtras.EXTRA_CUSTOM_STRING, str2);
        intent.putExtra(PrivacyCommon.PrivacyExtras.EXTRA_URL_TYPE, i);
        intent.putExtra(PrivacyCommon.PrivacyExtras.EXTRA_PACKAGE_NAME, str3);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isActivityEnable() {
        return (isDestroyed() || isFinishing()) ? false : true;
    }
}
