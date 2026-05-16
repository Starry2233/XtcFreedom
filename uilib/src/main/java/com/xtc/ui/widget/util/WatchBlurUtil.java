package com.xtc.ui.widget.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class WatchBlurUtil {
    private static final String TAG = "WatchBlurUtil";

    public static Bitmap getBlurBitmap(View view, Context context, float f) {
        if (view != null) {
            LogUtil.i(TAG, "originView width=" + view.getWidth() + "originView height=" + view.getHeight());
            view.destroyDrawingCache();
            view.setDrawingCacheEnabled(true);
            try {
                Bitmap drawingCache = view.getDrawingCache();
                LogUtil.i(TAG, "cache=" + drawingCache);
                return blur(context, drawingCache, f);
            } catch (Exception unused) {
                LogUtil.e(TAG, "高斯模糊传入view宽高过大，内存不够");
                return null;
            }
        }
        LogUtil.e(TAG, "传入view = null");
        return null;
    }

    public static Bitmap getBlurBitmap(View view, Context context) {
        if (view != null) {
            LogUtil.i(TAG, "originView width=" + view.getWidth() + "originView height=" + view.getHeight());
            view.destroyDrawingCache();
            view.setDrawingCacheEnabled(true);
            try {
                Bitmap drawingCache = view.getDrawingCache();
                if (drawingCache != null && !drawingCache.isRecycled()) {
                    Rect rect = new Rect();
                    rect.left = 0;
                    rect.top = 0;
                    rect.right = view.getWidth();
                    rect.bottom = view.getHeight();
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawColor(context.getResources().getColor(R.color.color_000000));
                    canvas.drawBitmap(Bitmap.createBitmap(drawingCache), rect, rect, (Paint) null);
                    LogUtil.i(TAG, "newCache=" + drawingCache);
                    return blur(context, bitmapCreateBitmap, 25.0f);
                }
            } catch (Exception unused) {
                LogUtil.e(TAG, "高斯模糊传入view宽高过大，内存不够");
            }
        } else {
            LogUtil.e(TAG, "传入view = null");
        }
        return null;
    }

    private static Bitmap blur(Context context, Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
        RenderScript renderScriptCreate = RenderScript.create(context);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
        scriptIntrinsicBlurCreate.setRadius(f);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
        renderScriptCreate.destroy();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_blur_mask);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmapDecodeResource, new Matrix(), paint);
        return bitmapCreateBitmap;
    }
}
