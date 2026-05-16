package com.xtc.ui.widget.animation.sprite;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SpriteGroup extends Sprite {
    private int color;
    private Sprite[] sprites;

    @Override // com.xtc.ui.widget.animation.sprite.Sprite
    protected void drawSelf(Canvas canvas) {
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite
    public ValueAnimator getAnimation() {
        return null;
    }

    public void onChildCreated(Sprite... spriteArr) {
    }

    public abstract Sprite[] onCreateChild();

    public SpriteGroup(Context context) {
        super(context);
        this.sprites = onCreateChild();
        initCallBack();
        onChildCreated(this.sprites);
    }

    private void initCallBack() {
        Sprite[] spriteArr = this.sprites;
        if (spriteArr != null) {
            for (Sprite sprite : spriteArr) {
                sprite.setCallback(this);
            }
        }
    }

    public int getChildCount() {
        Sprite[] spriteArr = this.sprites;
        if (spriteArr == null) {
            return 0;
        }
        return spriteArr.length;
    }

    public Sprite getChildAt(int i) {
        Sprite[] spriteArr = this.sprites;
        if (spriteArr == null) {
            return null;
        }
        return spriteArr[i];
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite
    public void setColor(int i) {
        this.color = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildAt(i2).setColor(i);
        }
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite
    public int getColor() {
        return this.color;
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        drawChild(canvas);
    }

    public void drawChild(Canvas canvas) {
        Sprite[] spriteArr = this.sprites;
        if (spriteArr != null) {
            for (Sprite sprite : spriteArr) {
                int iSave = canvas.save();
                sprite.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (Sprite sprite : this.sprites) {
            sprite.setBounds(rect);
        }
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        AnimationUtils.start(this.sprites);
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        AnimationUtils.stop(this.sprites);
    }

    @Override // com.xtc.ui.widget.animation.sprite.Sprite, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return AnimationUtils.isRunning(this.sprites) || super.isRunning();
    }
}
