package com.xtc.ui.widget.util;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.xtc.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class SlideCalculationUtil {
    private static final String TAG = SlideCalculationUtil.class.getSimpleName();

    public static void setListViewHeight(ListView listView) {
        int listViewItemsHeight = getListViewItemsHeight(listView);
        int dividesHeight = getDividesHeight(listView);
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = listViewItemsHeight + dividesHeight;
        listView.setLayoutParams(layoutParams);
        listView.requestLayout();
    }

    public static int getListViewItemsHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int measuredHeight = 0;
        for (int i = 0; i < adapter.getCount(); i++) {
            View view = adapter.getView(i, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight += view.getMeasuredHeight();
        }
        return measuredHeight;
    }

    public static int getListViewItemHeight(ListView listView) {
        return getListViewItemHeight(listView, 0);
    }

    public static int getListViewItemHeight(ListView listView, int i) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null || i >= adapter.getCount()) {
            return 0;
        }
        View view = adapter.getView(i, null, listView);
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    public static int getDividesHeight(ListView listView) {
        if (listView.getAdapter() == null) {
            return 0;
        }
        return listView.getDividerHeight() * (r0.getCount() - 1);
    }

    public static int getListViewScrollY(ListView listView) {
        View childAt = listView.getChildAt(0);
        if (childAt == null) {
            return 0;
        }
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        return (firstVisiblePosition * childAt.getHeight()) - childAt.getTop();
    }

    public static int getListViewVisibleHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        if (lastVisiblePosition == -1) {
            Log.d(TAG, "ListView has not been loaded ,Please use View.Post(new Runnable)  method");
            return 0;
        }
        int height = 0;
        for (int i = firstVisiblePosition; i <= lastVisiblePosition; i++) {
            View view = adapter.getView(i, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            height += view.getHeight();
        }
        return height + (listView.getDividerHeight() * (lastVisiblePosition - firstVisiblePosition));
    }

    public static int getListViewContainerHeight(ListView listView) {
        return listView.getHeight();
    }

    public int getRecyclerViewScrollY(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        return (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
    }

    public int getRecyclerViewVisibleHeight(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int height = 0;
        for (int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            viewFindViewByPosition.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            height += viewFindViewByPosition.getHeight();
        }
        return height;
    }

    public int getRecyclerViewContarinerHeight(RecyclerView recyclerView) {
        return recyclerView.getHeight();
    }
}
