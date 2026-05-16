package com.xtc.ui.widget.recycler;

import android.content.Context;
import com.xtc.ui.widget.recycler.BaseHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAdapter<M, VH extends BaseHolder> extends AbsAdapter<M, VH> {
    private List<M> dataList;

    public abstract int getCustomViewType(int i);

    @Override // com.xtc.ui.widget.recycler.AbsAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public BaseAdapter(Context context) {
        super(context);
        this.dataList = new ArrayList();
    }

    public BaseAdapter(Context context, List<M> list) {
        super(context);
        this.dataList = new ArrayList();
        this.dataList.addAll(list);
    }

    public boolean fillList(List<M> list) {
        this.dataList.clear();
        boolean zAddAll = this.dataList.addAll(list);
        notifyDataSetChanged();
        return zAddAll;
    }

    public boolean appendItem(M m) {
        boolean zAdd = this.dataList.add(m);
        notifyDataSetChanged();
        return zAdd;
    }

    public boolean appendList(List<M> list) {
        boolean zAddAll = this.dataList.addAll(list);
        notifyDataSetChanged();
        return zAddAll;
    }

    public void proposeItem(M m) {
        this.dataList.add(0, m);
        notifyDataSetChanged();
    }

    public void proposeList(List<M> list) {
        this.dataList.addAll(0, list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.headerView != null && i == 0) {
            return 1024;
        }
        if (this.footerView == null || i != this.dataList.size() + getHeaderViewCount()) {
            return getCustomViewType(i);
        }
        return 1025;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size() + getExtraViewCount();
    }

    public M getItem(int i) {
        List<M> list;
        if ((this.headerView != null && i == 0) || i >= this.dataList.size() + getHeaderViewCount()) {
            return null;
        }
        if (this.headerView == null) {
            list = this.dataList;
        } else {
            list = this.dataList;
            i--;
        }
        return list.get(i);
    }

    public M getItem(VH vh) {
        return getItem(vh.getAdapterPosition());
    }

    public List<M> getAllData() {
        return this.dataList;
    }

    public void updateItem(M m) {
        int iIndexOf = this.dataList.indexOf(m);
        if (iIndexOf < 0) {
            return;
        }
        this.dataList.set(iIndexOf, m);
        notifyDataSetChanged();
    }

    public void removeItem(int i) {
        if (this.headerView == null) {
            this.dataList.remove(i);
        } else {
            this.dataList.remove(i - 1);
        }
        notifyItemRemoved(i);
    }

    public void removeItem(M m) {
        int iIndexOf = this.dataList.indexOf(m);
        if (iIndexOf < 0) {
            return;
        }
        this.dataList.remove(iIndexOf);
        notifyDataSetChanged();
    }

    public void clear() {
        this.dataList.clear();
        notifyDataSetChanged();
    }
}
