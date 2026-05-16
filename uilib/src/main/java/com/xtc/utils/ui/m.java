package com.xtc.utils.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import com.xtc.log.LogUtil;

public class m {
    public static Bitmap a(View view, Context context, float radius) {
        if (view != null) {
            LogUtil.i("originView width=" + view.getWidth() + " originView height=" + view.getHeight());
            view.destroyDrawingCache();
            view.setDrawingCacheEnabled(true);
            try {
                Bitmap cache = view.getDrawingCache();
                LogUtil.i("cache=" + cache);
                return a(context, cache, radius);
            } catch (Exception e) {
                LogUtil.e("Blur: view too large, OOM");
                return null;
            }
        }
        LogUtil.e("Blur: view = null");
        return null;
    }

    public static Bitmap a(View view, Context context) {
        if (view != null) {
            LogUtil.i("originView width=" + view.getWidth() + " originView height=" + view.getHeight());
            view.destroyDrawingCache();
            view.setDrawingCacheEnabled(true);
            try {
                Bitmap cache = view.getDrawingCache();
                if (cache != null && !cache.isRecycled()) {
                    Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
                    Bitmap result = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(result);
                    canvas.drawColor(0xFF000000);
                    canvas.drawBitmap(Bitmap.createBitmap(cache), rect, rect, null);
                    LogUtil.i("newCache=" + result);
                    return a(context, result, 25.0f);
                }
            } catch (Exception e) {
                LogUtil.e("Blur: view too large, OOM");
            }
        } else {
            LogUtil.e("Blur: view = null");
        }
        return null;
    }

    private static Bitmap a(Context context, Bitmap bitmap, float radius) {
        Bitmap output = Bitmap.createBitmap(bitmap);
        RenderScript rs = RenderScript.create(context);
        ScriptIntrinsicBlur blur = ScriptIntrinsicBlur.create(rs, Element.U8_4(rs));
        Allocation inputAlloc = Allocation.createFromBitmap(rs, bitmap);
        Allocation outputAlloc = Allocation.createFromBitmap(rs, output);
        blur.setRadius(radius);
        blur.setInput(inputAlloc);
        blur.forEach(outputAlloc);
        outputAlloc.copyTo(output);
        rs.destroy();
        return output;
    }
}
