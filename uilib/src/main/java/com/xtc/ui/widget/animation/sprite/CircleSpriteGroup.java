package com.xtc.ui.widget.animation.sprite;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.util.UiCommonUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CircleSpriteGroup extends SpriteGroup {
    private static final String TAG = "CircleSpriteGroup";
    private float groupScale;
    protected int radiusPx;

    public CircleSpriteGroup(Context context) {
        super(context);
        this.groupScale = 1.0f;
        this.radiusPx = UiCommonUtil.dp2Px(context, 4.0f);
    }

    public void setRadiusDp(int i) {
        LogUtil.d(TAG, "setRadiusdp = " + i);
        this.radiusPx = UiCommonUtil.dp2Px(this.context, (float) i);
    }

    @Override // com.xtc.ui.widget.animation.sprite.SpriteGroup
    public void drawChild(Canvas canvas) {
        for (int i = 0; i < getChildCount(); i++) {
            Sprite childAt = getChildAt(i);
            int iSave = canvas.save();
            canvas.rotate((i * 360) / getChildCount(), getBounds().centerX(), getBounds().centerY());
            childAt.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // com.xtc.ui.widget.animation.sprite.SpriteGroup, com.xtc.ui.widget.animation.sprite.Sprite, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectScaleFix = scaleFix(clipSquare(rect));
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setDrawBounds(rectScaleFix.left, rectScaleFix.top, rectScaleFix.right + (this.radiusPx * 2), rectScaleFix.top + (this.radiusPx * 2));
        }
    }

    public void setGroupScale(float f) {
        LogUtil.i(TAG, "setGroupScale = " + f);
        if (f > 1.0f) {
            LogUtil.w(TAG, "error , scale > 1.0f , return !");
        } else {
            this.groupScale = f;
        }
    }

    private Rect scaleFix(Rect rect) {
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int iWidth = (int) ((rect.width() / 2) * this.groupScale);
        return new Rect(iCenterX - iWidth, iCenterY - iWidth, iCenterX + iWidth, iCenterY + iWidth);
    }
}
