package com.xtc.ui.widget.permission.cta;

import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.button.DoubleFlatButton;
import com.xtc.ui.widget.dialog.bean.noIcon.CtaPermissionBean;
import com.xtc.ui.widget.permission.cta.adapter.CtaPermissionAdapter;
import com.xtc.ui.widget.permission.cta.interfaces.ICtaPermissionCallback;
import com.xtc.ui.widget.util.CtaPermissionUtil;
import com.xtc.ui.widget.util.UiCommonUtil;
import java.text.MessageFormat;

/* JADX INFO: loaded from: classes2.dex */
public class CtaPermissionView extends RelativeLayout {
    public CtaPermissionAdapter adapter;
    public DoubleFlatButton bfbOperate;
    public ICtaPermissionCallback iCtaPermissionCallback;
    public RecyclerView lvPermission;

    public CtaPermissionView(Context context) {
        this(context, null);
    }

    public CtaPermissionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CtaPermissionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    private void initView(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_cta_permission, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        this.lvPermission = (RecyclerView) findViewById(R.id.lv_permission);
        this.lvPermission.setLayoutManager(linearLayoutManager);
        this.lvPermission.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionView.1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                super.getItemOffsets(rect, view, recyclerView, state);
                if (recyclerView.getChildLayoutPosition(view) < recyclerView.getAdapter().getItemCount() - 1) {
                    rect.bottom = 0;
                } else {
                    rect.bottom = UiCommonUtil.dp2Px(CtaPermissionView.this.getContext(), 10.0f);
                }
            }
        });
        this.bfbOperate = (DoubleFlatButton) findViewById(R.id.dfb_operate);
        this.bfbOperate.getLeftButton().setText(R.string.cancel);
        this.bfbOperate.getRightButton().setText(R.string.agree);
    }

    public void setCallBack(ICtaPermissionCallback iCtaPermissionCallback) {
        this.iCtaPermissionCallback = iCtaPermissionCallback;
        this.bfbOperate.getLeftButton().setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CtaPermissionView.this.iCtaPermissionCallback != null) {
                    CtaPermissionView.this.iCtaPermissionCallback.refuse();
                }
            }
        });
        this.bfbOperate.getRightButton().setOnClickListener(new View.OnClickListener() { // from class: com.xtc.ui.widget.permission.cta.CtaPermissionView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                if (CtaPermissionView.this.iCtaPermissionCallback != null) {
                    CtaPermissionView.this.iCtaPermissionCallback.allow();
                    CtaPermissionUtil.setPackageWhiteListByLauncher(CtaPermissionView.this.getContext());
                }
            }
        });
    }

    public void initData(CtaPermissionBean ctaPermissionBean) {
        String str;
        String title = ctaPermissionBean.getTitle();
        if (ctaPermissionBean.isAppStore()) {
            str = MessageFormat.format(getContext().getString(R.string.cta_allow_permission_pre_icon), title);
        } else {
            str = MessageFormat.format(getContext().getString(R.string.cta_allow_permission), title);
        }
        this.lvPermission.setAdapter(new CtaPermissionAdapter(getContext(), ctaPermissionBean.getData(), str, ctaPermissionBean.getTip()));
    }
}
