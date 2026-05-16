package com.xtc.wear.widget.scrollable;

import android.content.Context;
import android.util.AttributeSet;

import androidx.recyclerview.widget.RecyclerView;

public class WearableRecyclerView extends RecyclerView {
    public static final int EDGE_OVER_SCROLL_DIRECTION_DOWN = 1;
    public static final int EDGE_OVER_SCROLL_DIRECTION_NONE = 0;
    public static final int EDGE_OVER_SCROLL_DIRECTION_UP = 2;

    private boolean mSupportOverScroll;
    private int mEdgeOverScrollDirection;

    public WearableRecyclerView(Context context) {
        this(context, null);
    }

    public WearableRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public WearableRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        mEdgeOverScrollDirection = 0;
    }

    public void setSupportOverScroll(boolean supportOverScroll) {
        this.mSupportOverScroll = supportOverScroll;
    }

    public boolean getSupportOverScroll() {
        return this.mSupportOverScroll;
    }

    public void setEdgeOverScrollDirection(int direction) {
        this.mEdgeOverScrollDirection = direction;
    }

    public int getEdgeOverScrollDirection() {
        return this.mEdgeOverScrollDirection;
    }

    public boolean getIsScrollFromTouch() {
        return true;
    }

    public void onScrolled(int dx, int dy) {
    }

    @Override
    public void onScrollStateChanged(int state) {
        super.onScrollStateChanged(state);
    }
}
