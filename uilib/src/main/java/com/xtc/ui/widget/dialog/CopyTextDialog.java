package com.xtc.ui.widget.dialog;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.textview.AutoSelectableTextView;
import com.xtc.ui.widget.toast.view.ToastUtil;

/* JADX INFO: loaded from: classes2.dex */
public class CopyTextDialog extends Dialog {
    private static final String TAG = "CopyTextDialog";
    private Button btnCancel;
    private Button btnCopy;
    private OnDialogCopyListener listener;
    private Context mContext;
    private AutoSelectableTextView tvContent;

    public interface OnDialogCopyListener {
        void onDialogCancel();

        void onDialogCopy();
    }

    public CopyTextDialog(Context context) {
        this(context, R.style.dialog_default_style_forbidSwipe);
    }

    public CopyTextDialog(Context context, int i) {
        super(context, i);
        super.setContentView(R.layout.layout_copy_text_dialog);
        this.mContext = context;
        initView();
    }

    private void initView() {
        this.tvContent = (AutoSelectableTextView) findViewById(R.id.tv_content_copy_dialog);
        this.btnCancel = (Button) findViewById(R.id.btn_cancel);
        this.btnCopy = (Button) findViewById(R.id.btn_copy);
        this.btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.CopyTextDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CopyTextDialog.this.listener != null) {
                    CopyTextDialog.this.listener.onDialogCancel();
                }
                CopyTextDialog.this.dismiss();
            }
        });
        this.tvContent.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.xtc.ui.widget.dialog.CopyTextDialog.2
            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                menu.clear();
                return true;
            }
        });
        this.btnCopy.setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.dialog.CopyTextDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int selectionStart = CopyTextDialog.this.tvContent.getSelectionStart();
                int selectionEnd = CopyTextDialog.this.tvContent.getSelectionEnd();
                String string = CopyTextDialog.this.tvContent.getText().toString();
                String strSubstring = (selectionStart == selectionEnd || selectionStart < 0 || selectionEnd < 0 || selectionStart >= string.length() || selectionEnd > string.length()) ? "" : string.substring(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd));
                if (!TextUtils.isEmpty(strSubstring)) {
                    ClipboardManager clipboardManager = (ClipboardManager) CopyTextDialog.this.mContext.getSystemService("clipboard");
                    ClipData clipDataNewPlainText = ClipData.newPlainText(null, strSubstring);
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(clipDataNewPlainText);
                    }
                    ToastUtil.showShortCover(CopyTextDialog.this.mContext, CopyTextDialog.this.mContext.getString(R.string.copy_success));
                }
                if (CopyTextDialog.this.listener != null) {
                    CopyTextDialog.this.listener.onDialogCopy();
                }
                CopyTextDialog.this.dismiss();
            }
        });
    }

    public void initData(String str) {
        setContentString(str);
    }

    public void setContentString(CharSequence charSequence) {
        this.tvContent.setText(charSequence);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        this.tvContent.post(new Runnable() { // from class: com.xtc.ui.widget.dialog.CopyTextDialog.4
            @Override // java.lang.Runnable
            public void run() {
                CopyTextDialog.this.tvContent.requestFocus();
                CopyTextDialog.this.tvContent.forceShowSelectionHandles();
            }
        });
    }

    public TextView getTvContent() {
        return this.tvContent;
    }

    public void setOnDialogCopyListener(OnDialogCopyListener onDialogCopyListener) {
        this.listener = onDialogCopyListener;
    }

    @Override // android.app.Dialog
    public void show() {
        LogUtil.i(TAG, "show()");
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
    }
}
