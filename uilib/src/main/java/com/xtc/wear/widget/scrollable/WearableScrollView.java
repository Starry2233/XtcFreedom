import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;

public class WearableScrollView extends ScrollView {
    public static final int EDGE_OVER_SCROLL_DIRECTION_DOWN = 1;
    public static final int EDGE_OVER_SCROLL_DIRECTION_NONE = 0;
    public static final int EDGE_OVER_SCROLL_DIRECTION_UP = 2;

    private Object mEdgeAnimator;
    private int mEdgeOverScrollDirection;
    private boolean mEdgeOverScrollEnabled;
    private final Runnable mResetScrollValuesRunnable;
    private final int mScrollFactor;
    private final Object mScrollSmoothFilter;
    private boolean mSupportGenericMotion;

    public WearableScrollView(Context context) {
        this(context, null);
    }

    public WearableScrollView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public WearableScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        mSupportGenericMotion = true;
        mScrollSmoothFilter = new Object();
        mEdgeOverScrollDirection = 0;
        mScrollFactor = 2;
        mResetScrollValuesRunnable = new Runnable() {
            @Override
            public void run() {
            }
        };
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        try {
            return super.onInterceptTouchEvent(ev);
        } catch (Exception e) {
            return false;
        }
    }
}
