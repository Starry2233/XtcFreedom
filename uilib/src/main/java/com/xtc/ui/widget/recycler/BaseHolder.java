package com.xtc.ui.widget.recycler;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class BaseHolder extends RecyclerView.ViewHolder {
    private SparseArray<View> viewArray;

    public BaseHolder(ViewGroup viewGroup, int i) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        this.viewArray = new SparseArray<>();
    }

    public BaseHolder(View view) {
        super(view);
        this.viewArray = new SparseArray<>();
    }

    protected <T extends View> T getView(int i) {
        T t = (T) this.viewArray.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.itemView.findViewById(i);
        this.viewArray.put(i, t2);
        return t2;
    }

    protected Context getContext() {
        return this.itemView.getContext();
    }
}
