package com.xtc.ui.widget.scalablecontainer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.util.PressAnimHelper;
import com.xtc.ui.widget.util.TypeArrayUtils;
import com.xtc.ui.widget.util.UiTouchPointUtil;

/* JADX INFO: loaded from: classes2.dex */
public class AppLinearLayout extends LinearLayout {
    private static final String TAG = "AppLinearLayout";
    int extraBottom;
    int extraLeft;
    int extraRight;
    int extraTop;
    private View forbidView;
    private PressAnimHelper pressAnimHelper;
    private final Runnable pressTask;
    private final Runnable releaseTask;
    private Point touchPoint;

    public AppLinearLayout(Context context) {
        this(context, null);
    }

    public AppLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.touchPoint = new Point();
        this.pressTask = new Runnable() { // from class: com.xtc.ui.widget.scalablecontainer.AppLinearLayout.1
            @Override // java.lang.Runnable
            public void run() {
                AppLinearLayout.this.pressAnimHelper.press();
            }
        };
        this.releaseTask = new Runnable() { // from class: com.xtc.ui.widget.scalablecontainer.AppLinearLayout.2
            @Override // java.lang.Runnable
            public void run() {
                AppLinearLayout.this.pressAnimHelper.release();
            }
        };
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = attributeSet != null ? context.obtainStyledAttributes(attributeSet, R.styleable.AppLinearLayout) : null;
        boolean zOptBoolean = TypeArrayUtils.optBoolean(typedArrayObtainStyledAttributes, R.styleable.AppLinearLayout_useAlphaForLL, true);
        boolean zOptBoolean2 = TypeArrayUtils.optBoolean(typedArrayObtainStyledAttributes, R.styleable.AppLinearLayout_useZoomForLL, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.pressAnimHelper = new PressAnimHelper(this, zOptBoolean, zOptBoolean2);
    }

    public View getForbidView() {
        return this.forbidView;
    }

    public void setForbidView(View view) {
        this.forbidView = view;
    }

    @Deprecated
    public void setForbidViewExtra(int i, int i2, int i3, int i4) {
        this.extraLeft = i;
        this.extraRight = i2;
        this.extraTop = i3;
        this.extraBottom = i4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.touchPoint.set((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        if (UiTouchPointUtil.isTouchPointInView(this.forbidView, this.touchPoint)) {
            this.pressAnimHelper.release();
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            post(this.pressTask);
        } else if (action == 1 || action == 3) {
            post(this.releaseTask);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
