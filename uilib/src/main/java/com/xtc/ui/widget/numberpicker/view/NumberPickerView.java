package com.xtc.ui.widget.numberpicker.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.core.view.MotionEventCompat;
import android.widget.Scroller;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.xtc.log.LogUtil;
import com.xtc.ui.widget.R;
import com.xtc.ui.widget.numberpicker.interfaces.IValueChangeListener;
import com.xtc.ui.widget.numberpicker.interfaces.IValueChangeListenerRelativeToRaw;
import com.xtc.ui.widget.numberpicker.interfaces.OnClickItemListener;
import com.xtc.ui.widget.numberpicker.interfaces.OnScrollListener;
import com.xtc.utils.ui.a;

/* JADX INFO: loaded from: classes2.dex */
public class NumberPickerView extends View {
    private static final boolean DEFAULT_CURRENT_ITEM_INDEX_EFFECT = false;
    private static final int DEFAULT_DIVIDER_HEIGHT = 2;
    private static final int DEFAULT_DIVIDER_MARGIN_HORIZONTAL = 0;
    private static final int DEFAULT_INTERVAL_REVISE_DURATION = 300;
    private static final int DEFAULT_ITEM_PADDING_DP_H = 5;
    private static final int DEFAULT_ITEM_PADDING_DP_V = 2;
    private static final int DEFAULT_MARGIN_END_OF_HINT_DP = 8;
    private static final int DEFAULT_MARGIN_START_OF_HINT_DP = 8;
    private static final int DEFAULT_MAX_SCROLL_BY_INDEX_DURATION = 600;
    private static final int DEFAULT_MIN_SCROLL_BY_INDEX_DURATION = 300;
    private static final boolean DEFAULT_RESPOND_CHANGE_IN_MAIN_THREAD = true;
    private static final boolean DEFAULT_RESPOND_CHANGE_ON_DETACH = false;
    private static final boolean DEFAULT_SHOW_CENTER_BOTTOM_SHADOW = false;
    private static final int DEFAULT_SHOW_COUNT = 3;
    private static final boolean DEFAULT_SHOW_DIVIDER = true;
    private static final int DEFAULT_TEXT_SIZE_HINT_SP = 14;
    private static final int DEFAULT_TEXT_SIZE_NORMAL_SP = 14;
    private static final int DEFAULT_TEXT_SIZE_SELECTED_SP = 16;
    private static final boolean DEFAULT_WRAP_SELECTOR_WHEEL = true;
    private static final int HANDLER_INTERVAL_REFRESH = 30;
    private static final int HANDLER_WHAT_LISTENER_VALUE_CHANGED = 2;
    private static final int HANDLER_WHAT_REFRESH = 1;
    private static final int HANDLER_WHAT_REQUEST_LAYOUT = 3;
    private static final String TAG = NumberPickerView.class.getSimpleName();
    private Context context;
    private float currY;
    private float dividerY0;
    private float dividerY1;
    private float downY;
    private float downYGlobal;
    private String mAlterHint;
    private CharSequence[] mAlterTextArrayWithMeasureHint;
    private CharSequence[] mAlterTextArrayWithoutMeasureHint;
    private int mCurrDrawFirstItemIndex;
    private int mCurrDrawFirstItemY;
    private int mCurrDrawGlobalY;
    private boolean mCurrentItemIndexEffect;
    private String[] mDisplayedValues;
    private int mDividerColor;
    private int mDividerHeight;
    private int mDividerIndex0;
    private int mDividerIndex1;
    private int mDividerMarginL;
    private int mDividerMarginR;
    private String mEmptyItemHint;
    private boolean mFlagMayPress;
    private float mFriction;
    private Handler mHandlerInMainThread;
    private Handler mHandlerInNewThread;
    private HandlerThread mHandlerThread;
    private boolean mHasInit;
    private String mHintText;
    private int mImagePaddingHorizontalNormal;
    private int mImagePaddingHorizontalSelected;
    private int mItemHeight;
    private int mItemPaddingHorizontal;
    private int mItemPaddingVertical;
    private int mMarginEndOfHint;
    private int mMarginStartOfHint;
    private int mMaxHeightOfDisplayedValues;
    private int mMaxShowIndex;
    private int mMaxValue;
    private int mMaxWidthOfAlterArrayWithMeasureHint;
    private int mMaxWidthOfAlterArrayWithoutMeasureHint;
    private int mMaxWidthOfDisplayedValues;
    private int mMinShowIndex;
    private int mMinValue;
    private int mMiniVelocityFling;
    private Bitmap mNormalBitmap;
    private int mNotWrapLimitYBottom;
    private int mNotWrapLimitYTop;
    private OnScrollListener mOnScrollListener;
    private IValueChangeListener mOnValueChangeListener;
    private IValueChangeListenerRelativeToRaw mOnValueChangeListenerRaw;
    private Paint mPaintDivider;
    private Paint mPaintHint;
    private Paint mPaintText;
    private boolean mPendingWrapToLinear;
    private int mPrevPickedIndex;
    private boolean mRespondChangeInMainThread;
    private boolean mRespondChangeOnDetach;
    private int mScaledTouchSlop;
    private int mScrollState;
    private Scroller mScroller;
    private Bitmap mSelectedBitmap;
    private boolean mShowCenterBottomShadow;
    private int mShowCount;
    private boolean mShowDivider;
    private int mSpecModeH;
    private int mSpecModeW;
    private int mTextColorHint;
    private int mTextColorNormal;
    private int mTextColorSelected;
    private int mTextSizeHint;
    private float mTextSizeHintCenterYOffset;
    private int mTextSizeNormal;
    private float mTextSizeNormalCenterYOffset;
    private int mTextSizeSelected;
    private float mTextSizeSelectedCenterYOffset;
    private VelocityTracker mVelocityTracker;
    private float mViewCenterX;
    private int mViewHeight;
    private int mViewWidth;
    private int mWidthOfAlterHint;
    private int mWidthOfHintText;
    private boolean mWrapSelectorWheel;
    private boolean mWrapSelectorWheelCheck;
    private int newValue;
    private OnClickItemListener onClickItemListener;

    private int getEvaluateColor(float f, int i, int i2) {
        int i3 = (i & (-16777216)) >>> 24;
        int i4 = (i & 16711680) >>> 16;
        int i5 = (i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >>> 8;
        return ((int) (((i & 255) >>> 0) + ((((i2 & 255) >>> 0) - r9) * f))) | (((int) (i3 + (((((-16777216) & i2) >>> 24) - i3) * f))) << 24) | (((int) (i4 + ((((16711680 & i2) >>> 16) - i4) * f))) << 16) | (((int) (i5 + ((((65280 & i2) >>> 8) - i5) * f))) << 8);
    }

    private float getEvaluateSize(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    public NumberPickerView(Context context) {
        this(context, null);
    }

    public NumberPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NumberPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTextSizeSelected = 0;
        this.mTextSizeHint = 0;
        this.mWidthOfHintText = 0;
        this.mWidthOfAlterHint = 0;
        this.mMarginStartOfHint = 0;
        this.mMarginEndOfHint = 0;
        this.mItemPaddingVertical = 0;
        this.mItemPaddingHorizontal = 0;
        this.mMinValue = 0;
        this.mMaxValue = 0;
        this.mDividerIndex0 = 0;
        this.mDividerIndex1 = 0;
        this.mMaxWidthOfDisplayedValues = 0;
        this.mMaxHeightOfDisplayedValues = 0;
        this.mMaxWidthOfAlterArrayWithMeasureHint = 0;
        this.mMaxWidthOfAlterArrayWithoutMeasureHint = 0;
        this.mPrevPickedIndex = 0;
        this.mMiniVelocityFling = 150;
        this.mScaledTouchSlop = 8;
        this.mFriction = 1.0f;
        this.mTextSizeNormalCenterYOffset = 0.0f;
        this.mTextSizeSelectedCenterYOffset = 0.0f;
        this.mTextSizeHintCenterYOffset = 0.0f;
        this.mCurrentItemIndexEffect = false;
        this.mHasInit = false;
        this.mWrapSelectorWheelCheck = true;
        this.mPendingWrapToLinear = false;
        this.mRespondChangeOnDetach = false;
        this.mRespondChangeInMainThread = true;
        this.mPaintDivider = new Paint();
        this.mPaintText = new Paint();
        this.mPaintHint = new Paint();
        this.mScrollState = 0;
        this.mImagePaddingHorizontalSelected = 0;
        this.mImagePaddingHorizontalNormal = 0;
        this.downYGlobal = 0.0f;
        this.downY = 0.0f;
        this.currY = 0.0f;
        this.mFlagMayPress = false;
        this.mCurrDrawFirstItemIndex = 0;
        this.mCurrDrawFirstItemY = 0;
        this.mCurrDrawGlobalY = 0;
        this.mSpecModeW = 0;
        this.mSpecModeH = 0;
        if (context == null) {
            LogUtil.e(TAG, "context is null.");
            return;
        }
        this.context = context;
        initAttr(context, attributeSet, i);
        init(context);
    }

    private void initAttr(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.NumberPickerView, i, 0);
        this.mShowCount = typedArrayObtainStyledAttributes.getInt(R.styleable.NumberPickerView_npv_ShowCount, 3);
        this.mDividerColor = typedArrayObtainStyledAttributes.getColor(R.styleable.NumberPickerView_npv_DividerColor, getResources().getColor(R.color.color_f56313));
        this.mDividerHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_DividerHeight, 2);
        this.mDividerMarginL = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_DividerMarginLeft, 0);
        this.mDividerMarginR = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_DividerMarginRight, 0);
        this.mDisplayedValues = convertCharSequenceArrayToStringArray(typedArrayObtainStyledAttributes.getTextArray(R.styleable.NumberPickerView_npv_TextArray));
        this.mTextColorNormal = typedArrayObtainStyledAttributes.getColor(R.styleable.NumberPickerView_npv_TextColorNormal, getResources().getColor(R.color.color_333333));
        this.mTextColorSelected = typedArrayObtainStyledAttributes.getColor(R.styleable.NumberPickerView_npv_TextColorSelected, getResources().getColor(R.color.color_f56313));
        this.mTextColorHint = typedArrayObtainStyledAttributes.getColor(R.styleable.NumberPickerView_npv_TextColorHint, getResources().getColor(R.color.color_f56313));
        this.mTextSizeNormal = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_TextSizeNormal, 14);
        this.mTextSizeSelected = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_TextSizeSelected, 16);
        this.mTextSizeHint = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_TextSizeHint, 14);
        this.mMinShowIndex = typedArrayObtainStyledAttributes.getInteger(R.styleable.NumberPickerView_npv_MinValue, 0);
        this.mMaxShowIndex = typedArrayObtainStyledAttributes.getInteger(R.styleable.NumberPickerView_npv_MaxValue, 0);
        this.mWrapSelectorWheel = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NumberPickerView_npv_WrapSelectorWheel, true);
        this.mShowDivider = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NumberPickerView_npv_ShowDivider, true);
        this.mHintText = typedArrayObtainStyledAttributes.getString(R.styleable.NumberPickerView_npv_HintText);
        this.mAlterHint = typedArrayObtainStyledAttributes.getString(R.styleable.NumberPickerView_npv_AlternativeHint);
        this.mEmptyItemHint = typedArrayObtainStyledAttributes.getString(R.styleable.NumberPickerView_npv_EmptyItemHint);
        this.mMarginStartOfHint = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_MarginStartOfHint, 8);
        this.mMarginEndOfHint = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_MarginEndOfHint, 8);
        this.mItemPaddingVertical = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_ItemPaddingVertical, 2);
        this.mItemPaddingHorizontal = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_ItemPaddingHorizontal, 5);
        this.mAlterTextArrayWithMeasureHint = typedArrayObtainStyledAttributes.getTextArray(R.styleable.NumberPickerView_npv_AlternativeTextArrayWithMeasureHint);
        this.mAlterTextArrayWithoutMeasureHint = typedArrayObtainStyledAttributes.getTextArray(R.styleable.NumberPickerView_npv_AlternativeTextArrayWithoutMeasureHint);
        this.mRespondChangeOnDetach = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NumberPickerView_npv_RespondChangeOnDetached, false);
        this.mRespondChangeInMainThread = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NumberPickerView_npv_RespondChangeInMainThread, true);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.NumberPickerView_npv_ImageViewNormal);
        if (drawable != null) {
            this.mNormalBitmap = a.a(drawable);
        } else {
            this.mNormalBitmap = null;
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.NumberPickerView_npv_ImageViewSelected);
        if (drawable2 != null) {
            this.mSelectedBitmap = a.a(drawable2);
        } else {
            this.mSelectedBitmap = null;
        }
        this.mImagePaddingHorizontalSelected = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_ImagePaddingHorizontalSelected, 5);
        this.mImagePaddingHorizontalNormal = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPickerView_npv_ImagePaddingHorizontalNormal, 5);
        this.mShowCenterBottomShadow = typedArrayObtainStyledAttributes.getBoolean(R.styleable.NumberPickerView_npv_CenterBottomShadow, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void init(Context context) {
        this.mScroller = new Scroller(context);
        this.mMiniVelocityFling = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.mScaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (this.mTextSizeNormal <= 0) {
            this.mTextSizeNormal = 14;
        }
        if (this.mTextSizeSelected <= 0) {
            this.mTextSizeSelected = 16;
        }
        if (this.mTextSizeHint <= 0) {
            this.mTextSizeHint = 14;
        }
        if (this.mMarginStartOfHint <= 0) {
            this.mMarginStartOfHint = 8;
        }
        if (this.mMarginEndOfHint <= 0) {
            this.mMarginEndOfHint = 8;
        }
        this.mPaintDivider.setColor(this.mDividerColor);
        this.mPaintDivider.setAntiAlias(true);
        this.mPaintDivider.setStyle(Paint.Style.STROKE);
        this.mPaintDivider.setStrokeWidth(this.mDividerHeight);
        this.mPaintText.setColor(this.mTextColorNormal);
        this.mPaintText.setAntiAlias(true);
        this.mPaintText.setTextAlign(Paint.Align.CENTER);
        this.mPaintHint.setColor(this.mTextColorHint);
        this.mPaintHint.setAntiAlias(true);
        this.mPaintHint.setTextAlign(Paint.Align.CENTER);
        this.mPaintHint.setTextSize(this.mTextSizeHint);
        int i = this.mShowCount;
        if (i % 2 == 0) {
            this.mShowCount = i + 1;
        }
        if (this.mMinShowIndex < 0 || this.mMaxShowIndex < 1) {
            updateValueForInit();
        }
        initHandler();
    }

    private void updateValueForInit() {
        inflateDisplayedValuesIfNull();
        updateWrapStateByContent();
        if (this.mMinShowIndex < 0) {
            this.mMinShowIndex = 0;
        }
        if (this.mMaxShowIndex < 1) {
            this.mMaxShowIndex = this.mDisplayedValues.length - 1;
        }
        setMinAndMaxShowIndex(this.mMinShowIndex, this.mMaxShowIndex, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.numberpicker.view.NumberPickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void initHandler() {
        this.mHandlerThread = new HandlerThread("HandlerThread-For-Refreshing");
        this.mHandlerThread.start();
        this.mHandlerInNewThread = new Handler(this.mHandlerThread.getLooper()) { // from class: com.xtc.ui.widget.numberpicker.view.NumberPickerView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int willPickIndexByGlobalY;
                int i;
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    }
                    NumberPickerView.this.respondPickedValueChanged(message.arg1, message.arg2, message.obj);
                    return;
                }
                int i3 = 0;
                if (!NumberPickerView.this.mScroller.isFinished()) {
                    if (NumberPickerView.this.mScrollState == 0) {
                        NumberPickerView.this.onScrollStateChange(1);
                    }
                    NumberPickerView.this.mHandlerInNewThread.sendMessageDelayed(NumberPickerView.this.getMsg(1, 0, 0, message.obj), 30L);
                    return;
                }
                if (NumberPickerView.this.mCurrDrawFirstItemY != 0) {
                    if (NumberPickerView.this.mScrollState == 0) {
                        NumberPickerView.this.onScrollStateChange(1);
                    }
                    if (NumberPickerView.this.mCurrDrawFirstItemY < (-NumberPickerView.this.mItemHeight) / 2) {
                        i = (int) (((NumberPickerView.this.mItemHeight + NumberPickerView.this.mCurrDrawFirstItemY) * 300.0f) / NumberPickerView.this.mItemHeight);
                        NumberPickerView.this.mScroller.startScroll(0, NumberPickerView.this.mCurrDrawGlobalY, 0, NumberPickerView.this.mCurrDrawFirstItemY + NumberPickerView.this.mItemHeight, i * 2);
                        NumberPickerView numberPickerView = NumberPickerView.this;
                        willPickIndexByGlobalY = numberPickerView.getWillPickIndexByGlobalY(numberPickerView.mCurrDrawGlobalY + NumberPickerView.this.mItemHeight + NumberPickerView.this.mCurrDrawFirstItemY);
                    } else {
                        i = (int) (((-NumberPickerView.this.mCurrDrawFirstItemY) * 300.0f) / NumberPickerView.this.mItemHeight);
                        NumberPickerView.this.mScroller.startScroll(0, NumberPickerView.this.mCurrDrawGlobalY, 0, NumberPickerView.this.mCurrDrawFirstItemY, i * 2);
                        NumberPickerView numberPickerView2 = NumberPickerView.this;
                        willPickIndexByGlobalY = numberPickerView2.getWillPickIndexByGlobalY(numberPickerView2.mCurrDrawGlobalY + NumberPickerView.this.mCurrDrawFirstItemY);
                    }
                    i3 = i;
                    NumberPickerView.this.postInvalidate();
                } else {
                    NumberPickerView.this.onScrollStateChange(0);
                    NumberPickerView numberPickerView3 = NumberPickerView.this;
                    willPickIndexByGlobalY = numberPickerView3.getWillPickIndexByGlobalY(numberPickerView3.mCurrDrawGlobalY);
                }
                NumberPickerView numberPickerView4 = NumberPickerView.this;
                Message msg = numberPickerView4.getMsg(2, numberPickerView4.mPrevPickedIndex, willPickIndexByGlobalY, message.obj);
                if (NumberPickerView.this.mRespondChangeInMainThread) {
                    NumberPickerView.this.mHandlerInMainThread.sendMessageDelayed(msg, i3 * 2);
                } else {
                    NumberPickerView.this.mHandlerInNewThread.sendMessageDelayed(msg, i3 * 2);
                }
            }
        };
        this.mHandlerInMainThread = new Handler() { // from class: com.xtc.ui.widget.numberpicker.view.NumberPickerView.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.what;
                if (i == 2) {
                    NumberPickerView.this.respondPickedValueChanged(message.arg1, message.arg2, message.obj);
                } else {
                    if (i != 3) {
                        return;
                    }
                    NumberPickerView.this.requestLayout();
                }
            }
        };
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            initHandler();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        updateMaxWHOfDisplayedValues(false);
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        /*
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            r0.mViewWidth = r1
            r0.mViewHeight = r2
            int r1 = r0.mViewHeight
            int r2 = r0.mShowCount
            int r1 = r1 / r2
            r0.mItemHeight = r1
            int r1 = r0.mViewWidth
            int r2 = r0.getPaddingLeft()
            int r1 = r1 - r2
            int r2 = r0.getPaddingRight()
            int r1 = r1 - r2
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.mViewCenterX = r1
            int r1 = r0.getOneRecycleSize()
            r2 = 0
            r3 = 1
            if (r1 <= r3) goto L41
            boolean r1 = r0.mHasInit
            if (r1 == 0) goto L34
            int r1 = r0.getValue()
            int r4 = r0.mMinValue
            int r1 = r1 - r4
            goto L42
        L34:
            boolean r1 = r0.mCurrentItemIndexEffect
            if (r1 == 0) goto L41
            int r1 = r0.mCurrDrawFirstItemIndex
            int r4 = r0.mShowCount
            int r4 = r4 - r3
            int r4 = r4 / 2
            int r1 = r1 + r4
            goto L42
        L41:
            r1 = 0
        L42:
            boolean r4 = r0.mWrapSelectorWheel
            if (r4 == 0) goto L4b
            boolean r4 = r0.mWrapSelectorWheelCheck
            if (r4 == 0) goto L4b
            r2 = 1
        L4b:
            r0.correctPositionByDefaultValue(r1, r2)
            r0.updateFontAttr()
            r0.updateNotWrapYLimit()
            r0.updateDividerAttr()
            r0.mHasInit = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xtc.ui.widget.numberpicker.view.NumberPickerView.onSizeChanged(int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawContent(canvas);
        drawLine(canvas);
        drawHint(canvas);
    }

    private void drawContent(Canvas canvas) {
        float evaluateSize;
        float evaluateSize2;
        float f;
        int evaluateColor;
        Bitmap bitmap;
        int i;
        float f2;
        int width;
        float width2;
        float height;
        if (this.mShowCenterBottomShadow) {
            int i2 = this.mItemHeight;
            Rect rect = new Rect(0, i2, this.mViewWidth, i2 * 2);
            Paint paint = new Paint();
            paint.setColor(this.context.getResources().getColor(R.color.color_f5f5f5));
            paint.setAlpha(255);
            canvas.drawRect(rect, paint);
        }
        int i3 = 0;
        float f3 = 0.0f;
        while (i3 < this.mShowCount + 1) {
            float f4 = this.mCurrDrawFirstItemY + (this.mItemHeight * i3);
            int indexByRawIndex = getIndexByRawIndex(this.mCurrDrawFirstItemIndex + i3, getOneRecycleSize(), this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
            int i4 = this.mShowCount;
            if (i3 == i4 / 2) {
                f = (this.mCurrDrawFirstItemY + r2) / this.mItemHeight;
                evaluateColor = getEvaluateColor(f, this.mTextColorNormal, this.mTextColorSelected);
                evaluateSize = getEvaluateSize(f, this.mTextSizeNormal, this.mTextSizeSelected);
                evaluateSize2 = getEvaluateSize(f, this.mTextSizeNormalCenterYOffset, this.mTextSizeSelectedCenterYOffset);
            } else if (i3 == (i4 / 2) + 1) {
                float f5 = 1.0f - f3;
                int evaluateColor2 = getEvaluateColor(f5, this.mTextColorNormal, this.mTextColorSelected);
                float evaluateSize3 = getEvaluateSize(f5, this.mTextSizeNormal, this.mTextSizeSelected);
                float evaluateSize4 = getEvaluateSize(f5, this.mTextSizeNormalCenterYOffset, this.mTextSizeSelectedCenterYOffset);
                f = f3;
                evaluateColor = evaluateColor2;
                evaluateSize = evaluateSize3;
                evaluateSize2 = evaluateSize4;
            } else {
                int i5 = this.mTextColorNormal;
                evaluateSize = this.mTextSizeNormal;
                evaluateSize2 = this.mTextSizeNormalCenterYOffset;
                f = f3;
                evaluateColor = i5;
            }
            this.mPaintText.setColor(evaluateColor);
            this.mPaintText.setTextSize(evaluateSize);
            if (i3 == this.mShowCount / 2) {
                bitmap = this.mSelectedBitmap;
                i = this.mImagePaddingHorizontalSelected;
            } else {
                bitmap = this.mNormalBitmap;
                i = this.mImagePaddingHorizontalNormal;
            }
            float f6 = (this.mItemHeight / 2) + f4 + evaluateSize2;
            if (indexByRawIndex >= 0 && indexByRawIndex < getOneRecycleSize()) {
                if (bitmap != null) {
                    f2 = this.mViewCenterX + (i / 2);
                    width = bitmap.getWidth() / 2;
                } else {
                    f2 = this.mViewCenterX;
                    width = i / 2;
                }
                float f7 = f2 + width;
                canvas.drawText(this.mDisplayedValues[this.mMinShowIndex + indexByRawIndex], f7, f6, this.mPaintText);
                float fMeasureText = this.mPaintText.measureText(this.mDisplayedValues[indexByRawIndex + this.mMinShowIndex]) / 2.0f;
                if (bitmap != null) {
                    width2 = ((f7 - bitmap.getWidth()) - i) - fMeasureText;
                    height = (f4 + (this.mItemHeight / 2)) - (bitmap.getHeight() / 2);
                } else {
                    width2 = (f7 - i) - fMeasureText;
                    height = f4 + (this.mItemHeight / 2);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, width2, height, (Paint) null);
                }
            } else if (!TextUtils.isEmpty(this.mEmptyItemHint)) {
                canvas.drawText(this.mEmptyItemHint, this.mViewCenterX, f6, this.mPaintText);
            }
            i3++;
            f3 = f;
        }
    }

    private void drawLine(Canvas canvas) {
        if (this.mShowDivider) {
            canvas.drawLine(getPaddingLeft() + this.mDividerMarginL, this.dividerY0, (this.mViewWidth - getPaddingRight()) - this.mDividerMarginR, this.dividerY0, this.mPaintDivider);
            canvas.drawLine(getPaddingLeft() + this.mDividerMarginL, this.dividerY1, (this.mViewWidth - getPaddingRight()) - this.mDividerMarginR, this.dividerY1, this.mPaintDivider);
        }
    }

    private void drawHint(Canvas canvas) {
        if (TextUtils.isEmpty(this.mHintText)) {
            return;
        }
        canvas.drawText(this.mHintText, this.mViewCenterX + ((this.mMaxWidthOfDisplayedValues + this.mWidthOfHintText) / 2) + this.mMarginStartOfHint, ((this.dividerY0 + this.dividerY1) / 2.0f) + this.mTextSizeHintCenterYOffset, this.mPaintHint);
        Bitmap bitmap = this.mSelectedBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.mViewCenterX + ((this.mMaxWidthOfDisplayedValues + this.mWidthOfHintText) / 2) + this.mMarginStartOfHint, (this.dividerY0 + this.dividerY1) / 2.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mItemHeight != 0 && this.mScroller.computeScrollOffset()) {
            this.mCurrDrawGlobalY = this.mScroller.getCurrY();
            calculateFirstItemParameterByGlobalY();
            postInvalidate();
        }
    }

    public void setMinAndMaxShowIndex(int i, int i2, boolean z) {
        if (i > i2) {
            throw new IllegalArgumentException("设置的最小值应该小于最大值, minShowIndex:" + i + ", maxShowIndex: " + i2 + ".");
        }
        String[] strArr = this.mDisplayedValues;
        if (strArr == null) {
            throw new IllegalArgumentException("用于在滚轮中显示的值不能为空.");
        }
        if (i < 0) {
            throw new IllegalArgumentException("设置的最小值不能小于0, 当前的 minShowIndex：" + i);
        }
        if (i > strArr.length - 1) {
            throw new IllegalArgumentException("设置的最小值不能大于(mDisplayedValues.length - 1), 当前的 (mDisplayedValues.length - 1): " + (this.mDisplayedValues.length - 1) + ",minShowIndex:" + i);
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("设置的最大值不能小于0,当前的 maxShowIndex：" + i2);
        }
        if (i2 > strArr.length - 1) {
            throw new IllegalArgumentException("设置的最大值不能大于(mDisplayedValues.length - 1), 当前的(mDisplayedValues.length - 1):" + (this.mDisplayedValues.length - 1) + ",maxShowIndex:" + i2);
        }
        this.mMinShowIndex = i;
        this.mMaxShowIndex = i2;
        if (z) {
            this.mPrevPickedIndex = this.mMinShowIndex;
            correctPositionByDefaultValue(0, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
            postInvalidate();
        }
    }

    private void inflateDisplayedValuesIfNull() {
        if (this.mDisplayedValues == null) {
            this.mDisplayedValues = new String[1];
            this.mDisplayedValues[0] = "0";
        }
    }

    private String[] convertCharSequenceArrayToStringArray(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            return null;
        }
        String[] strArr = new String[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            strArr[i] = charSequenceArr[i].toString();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void respondPickedValueChanged(int i, int i2, Object obj) {
        onScrollStateChange(0);
        if (i != i2 && (obj == null || !(obj instanceof Boolean) || ((Boolean) obj).booleanValue())) {
            IValueChangeListener iValueChangeListener = this.mOnValueChangeListener;
            if (iValueChangeListener != null) {
                int i3 = this.mMinValue;
                iValueChangeListener.onValueChange(this, i + i3, i3 + i2);
                LogUtil.d(TAG, "旧的值和新的值" + (this.mMinValue + i2) + (this.mMinValue + i));
                this.newValue = this.mMinValue + i2;
            }
            IValueChangeListenerRelativeToRaw iValueChangeListenerRelativeToRaw = this.mOnValueChangeListenerRaw;
            if (iValueChangeListenerRelativeToRaw != null) {
                iValueChangeListenerRelativeToRaw.onValueChangeRelativeToRaw(this, i, i2, this.mDisplayedValues);
            }
        }
        this.mPrevPickedIndex = i2;
        if (this.mPendingWrapToLinear) {
            this.mPendingWrapToLinear = false;
            internalSetWrapToLinear();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHandlerThread.quit();
        if (this.mItemHeight == 0) {
            return;
        }
        if (!this.mScroller.isFinished()) {
            this.mScroller.abortAnimation();
            this.mCurrDrawGlobalY = this.mScroller.getCurrY();
            calculateFirstItemParameterByGlobalY();
            int i = this.mCurrDrawFirstItemY;
            if (i != 0) {
                int i2 = this.mItemHeight;
                if (i < (-i2) / 2) {
                    this.mCurrDrawGlobalY = this.mCurrDrawGlobalY + i2 + i;
                } else {
                    this.mCurrDrawGlobalY += i;
                }
                calculateFirstItemParameterByGlobalY();
            }
            onScrollStateChange(0);
        }
        int willPickIndexByGlobalY = getWillPickIndexByGlobalY(this.mCurrDrawGlobalY);
        int i3 = this.mPrevPickedIndex;
        if (willPickIndexByGlobalY != i3 && this.mRespondChangeOnDetach) {
            try {
                if (this.mOnValueChangeListener != null) {
                    this.mOnValueChangeListener.onValueChange(this, i3 + this.mMinValue, this.mMinValue + willPickIndexByGlobalY);
                    LogUtil.d("test", "currPickedIndex + mMinValue--->>" + (this.mMinValue + willPickIndexByGlobalY));
                }
                if (this.mOnValueChangeListenerRaw != null) {
                    this.mOnValueChangeListenerRaw.onValueChangeRelativeToRaw(this, this.mPrevPickedIndex, willPickIndexByGlobalY, this.mDisplayedValues);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.mPrevPickedIndex = willPickIndexByGlobalY;
    }

    public int getOneRecycleSize() {
        return (this.mMaxShowIndex - this.mMinShowIndex) + 1;
    }

    public int getRawContentSize() {
        String[] strArr = this.mDisplayedValues;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public void setDisplayedValuesAndPickedIndex(String[] strArr, int i, boolean z) {
        stopScrolling();
        if (strArr == null) {
            throw new IllegalArgumentException("newDisplayedValues should not be null.");
        }
        if (i < 0) {
            throw new IllegalArgumentException("pickedIndex should not be negative, now pickedIndex is " + i);
        }
        updateContent(strArr);
        updateMaxWHOfDisplayedValues(true);
        updateNotWrapYLimit();
        updateValue();
        this.mPrevPickedIndex = this.mMinShowIndex + i;
        correctPositionByDefaultValue(i, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        if (z) {
            this.mHandlerInNewThread.sendMessageDelayed(getMsg(1), 0L);
            postInvalidate();
        }
    }

    public void setDisplayedValues(String[] strArr, boolean z) {
        setDisplayedValuesAndPickedIndex(strArr, 0, z);
    }

    public void setDisplayedValues(String[] strArr) {
        stopRefreshing();
        stopScrolling();
        if (strArr == null) {
            throw new IllegalArgumentException("newDisplayedValues should not be null.");
        }
        if ((this.mMaxValue - this.mMinValue) + 1 > strArr.length) {
            throw new IllegalArgumentException("mMaxValue - mMinValue + 1 should not be greater than mDisplayedValues.length, now ((mMaxValue - mMinValue + 1) is " + ((this.mMaxValue - this.mMinValue) + 1) + " newDisplayedValues.length is " + strArr.length + ", you need to set MaxValue and MinValue before setDisplayedValues(String[])");
        }
        updateContent(strArr);
        updateMaxWHOfDisplayedValues(true);
        this.mPrevPickedIndex = this.mMinShowIndex + 0;
        correctPositionByDefaultValue(0, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        postInvalidate();
        this.mHandlerInMainThread.sendEmptyMessage(3);
    }

    public String[] getDisplayedValues() {
        return this.mDisplayedValues;
    }

    public void setWrapSelectorWheel(boolean z) {
        if (this.mWrapSelectorWheel != z) {
            if (!z) {
                if (this.mScrollState == 0) {
                    internalSetWrapToLinear();
                    return;
                } else {
                    this.mPendingWrapToLinear = true;
                    return;
                }
            }
            this.mWrapSelectorWheel = z;
            updateWrapStateByContent();
            postInvalidate();
        }
    }

    public void smoothScrollToValue(int i) {
        smoothScrollToValue(getValue(), i, true);
    }

    public void smoothScrollToValue(int i, boolean z) {
        smoothScrollToValue(getValue(), i, z);
    }

    public void smoothScrollToValue(int i, int i2) {
        smoothScrollToValue(i, i2, true);
    }

    public void smoothScrollToValue(int i, int i2, boolean z) {
        int i3;
        int iRefineValueByLimit = refineValueByLimit(i, this.mMinValue, this.mMaxValue, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        int iRefineValueByLimit2 = refineValueByLimit(i2, this.mMinValue, this.mMaxValue, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            i3 = iRefineValueByLimit2 - iRefineValueByLimit;
            int oneRecycleSize = getOneRecycleSize() / 2;
            if (i3 < (-oneRecycleSize) || oneRecycleSize < i3) {
                int oneRecycleSize2 = getOneRecycleSize();
                i3 = i3 > 0 ? i3 - oneRecycleSize2 : i3 + oneRecycleSize2;
            }
        } else {
            i3 = iRefineValueByLimit2 - iRefineValueByLimit;
        }
        setValue(iRefineValueByLimit);
        if (iRefineValueByLimit == iRefineValueByLimit2) {
            return;
        }
        scrollByIndexSmoothly(i3, z);
    }

    public void refreshByNewDisplayedValues(String[] strArr) {
        int minValue = getMinValue();
        int maxValue = (getMaxValue() - minValue) + 1;
        int length = strArr.length - 1;
        if ((length - minValue) + 1 > maxValue) {
            setDisplayedValues(strArr);
            setMaxValue(length);
        } else {
            setMaxValue(length);
            setDisplayedValues(strArr);
        }
    }

    private void scrollByIndexSmoothly(int i) {
        scrollByIndexSmoothly(i, true);
    }

    private void scrollByIndexSmoothly(int i, boolean z) {
        int pickedIndexRelativeToRaw;
        int pickedIndexRelativeToRaw2;
        int i2;
        int i3;
        if ((!this.mWrapSelectorWheel || !this.mWrapSelectorWheelCheck) && ((pickedIndexRelativeToRaw2 = (pickedIndexRelativeToRaw = getPickedIndexRelativeToRaw()) + i) > (i2 = this.mMaxShowIndex) || pickedIndexRelativeToRaw2 < (i2 = this.mMinShowIndex))) {
            i = i2 - pickedIndexRelativeToRaw;
        }
        int i4 = this.mCurrDrawFirstItemY;
        int i5 = this.mItemHeight;
        if (i4 < (-i5) / 2) {
            int i6 = i5 + i4;
            int i7 = (int) (((i4 + i5) * 300.0f) / i5);
            i3 = i < 0 ? (-i7) - (i * 300) : i7 + (i * 300);
            i4 = i6;
        } else {
            int i8 = (int) (((-i4) * 300.0f) / i5);
            i3 = i < 0 ? i8 - (i * 300) : i8 + (i * 300);
        }
        int i9 = i4 + (i * this.mItemHeight);
        int i10 = i3 >= 300 ? i3 : 300;
        if (i10 > 600) {
            i10 = 600;
        }
        this.mScroller.startScroll(0, this.mCurrDrawGlobalY, 0, i9, i10);
        if (z) {
            this.mHandlerInNewThread.sendMessageDelayed(getMsg(1), i10 / 4);
        } else {
            this.mHandlerInNewThread.sendMessageDelayed(getMsg(1, 0, 0, new Boolean(z)), i10 / 4);
        }
        postInvalidate();
    }

    public int getMinValue() {
        return this.mMinValue;
    }

    public int getMaxValue() {
        return this.mMaxValue;
    }

    public void setMinValue(int i) {
        this.mMinValue = i;
        this.mMinShowIndex = 0;
        updateNotWrapYLimit();
    }

    public void setMaxValue(int i) {
        String[] strArr = this.mDisplayedValues;
        if (strArr == null) {
            throw new NullPointerException("mDisplayedValues should not be null");
        }
        int i2 = this.mMinValue;
        if ((i - i2) + 1 > strArr.length) {
            throw new IllegalArgumentException("(maxValue - mMinValue + 1) should not be greater than mDisplayedValues.length now  (maxValue - mMinValue + 1) is " + ((i - this.mMinValue) + 1) + " and mDisplayedValues.length is " + this.mDisplayedValues.length);
        }
        this.mMaxValue = i;
        int i3 = this.mMaxValue - i2;
        int i4 = this.mMinShowIndex;
        this.mMaxShowIndex = i3 + i4;
        setMinAndMaxShowIndex(i4, this.mMaxShowIndex);
        updateNotWrapYLimit();
    }

    public void setValue(int i) {
        int i2 = this.mMinValue;
        if (i < i2) {
            throw new IllegalArgumentException("should not set a value less than mMinValue, value is " + i);
        }
        if (i > this.mMaxValue) {
            throw new IllegalArgumentException("should not set a value greater than mMaxValue, value is " + i);
        }
        setPickedIndexRelativeToRaw(i - i2);
    }

    public int getValue() {
        return getPickedIndexRelativeToRaw() + this.mMinValue;
    }

    public String getContentByCurrValue() {
        return this.mDisplayedValues[getValue() - this.mMinValue];
    }

    public boolean getWrapSelectorWheel() {
        return this.mWrapSelectorWheel;
    }

    public boolean getWrapSelectorWheelAbsolutely() {
        return this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck;
    }

    public void setHintText(String str) {
        if (isStringEqual(this.mHintText, str)) {
            return;
        }
        this.mHintText = str;
        this.mTextSizeHintCenterYOffset = getTextCenterYOffset(this.mPaintHint.getFontMetrics());
        this.mWidthOfHintText = getTextWidth(this.mHintText, this.mPaintHint);
        this.mHandlerInMainThread.sendEmptyMessage(3);
    }

    public void setPickedIndexRelativeToMin(int i) {
        if (i < 0 || i >= getOneRecycleSize()) {
            return;
        }
        this.mPrevPickedIndex = this.mMinShowIndex + i;
        correctPositionByDefaultValue(i, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        postInvalidate();
    }

    public void setNormalTextColor(int i) {
        if (this.mTextColorNormal == i) {
            return;
        }
        this.mTextColorNormal = i;
        postInvalidate();
    }

    public void setSelectedTextColor(int i) {
        if (this.mTextColorSelected == i) {
            return;
        }
        this.mTextColorSelected = i;
        postInvalidate();
    }

    public void setHintTextColor(int i) {
        if (this.mTextColorHint == i) {
            return;
        }
        this.mTextColorHint = i;
        this.mPaintHint.setColor(this.mTextColorHint);
        postInvalidate();
    }

    public void setDividerColor(int i) {
        if (this.mDividerColor == i) {
            return;
        }
        this.mDividerColor = i;
        this.mPaintDivider.setColor(this.mDividerColor);
        postInvalidate();
    }

    public void setPickedIndexRelativeToRaw(int i) {
        int i2 = this.mMinShowIndex;
        if (i2 <= -1 || i2 > i || i > this.mMaxShowIndex) {
            return;
        }
        this.mPrevPickedIndex = i;
        correctPositionByDefaultValue(i - i2, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        postInvalidate();
    }

    public int getPickedIndexRelativeToRaw() {
        int i = this.mCurrDrawFirstItemY;
        if (i != 0) {
            int i2 = this.mItemHeight;
            if (i < (-i2) / 2) {
                return getWillPickIndexByGlobalY(this.mCurrDrawGlobalY + i2 + i);
            }
            return getWillPickIndexByGlobalY(this.mCurrDrawGlobalY + i);
        }
        return getWillPickIndexByGlobalY(this.mCurrDrawGlobalY);
    }

    public void setMinAndMaxShowIndex(int i, int i2) {
        setMinAndMaxShowIndex(i, i2, true);
    }

    public void setFriction(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("you should set a a positive float friction, now friction is " + f);
        }
        ViewConfiguration.get(getContext());
        this.mFriction = ViewConfiguration.getScrollFriction() / f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScrollStateChange(int i) {
        if (this.mScrollState == i) {
            return;
        }
        this.mScrollState = i;
        OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChange(this, i);
        }
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    public void setOnValueChangedListener(IValueChangeListener iValueChangeListener) {
        this.mOnValueChangeListener = iValueChangeListener;
    }

    public void setOnValueChangedListenerRelativeToRaw(IValueChangeListenerRelativeToRaw iValueChangeListenerRelativeToRaw) {
        this.mOnValueChangeListenerRaw = iValueChangeListenerRelativeToRaw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getWillPickIndexByGlobalY(int i) {
        int i2 = this.mItemHeight;
        boolean z = false;
        if (i2 == 0) {
            return 0;
        }
        int i3 = (i / i2) + (this.mShowCount / 2);
        int oneRecycleSize = getOneRecycleSize();
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            z = true;
        }
        int indexByRawIndex = getIndexByRawIndex(i3, oneRecycleSize, z);
        if (indexByRawIndex >= 0 && indexByRawIndex < getOneRecycleSize()) {
            return indexByRawIndex + this.mMinShowIndex;
        }
        throw new IllegalArgumentException("getWillPickIndexByGlobalY illegal index : " + indexByRawIndex + " getOneRecycleSize() : " + getOneRecycleSize() + " mWrapSelectorWheel : " + this.mWrapSelectorWheel);
    }

    private int getIndexByRawIndex(int i, int i2, boolean z) {
        if (i2 <= 0) {
            return 0;
        }
        if (!z) {
            return i;
        }
        int i3 = i % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    private void internalSetWrapToLinear() {
        correctPositionByDefaultValue(getPickedIndexRelativeToRaw() - this.mMinShowIndex, false);
        this.mWrapSelectorWheel = false;
        postInvalidate();
    }

    private void updateDividerAttr() {
        this.mDividerIndex0 = this.mShowCount / 2;
        this.mDividerIndex1 = this.mDividerIndex0 + 1;
        int i = this.mViewHeight;
        this.dividerY0 = (r1 * i) / r0;
        this.dividerY1 = (this.mDividerIndex1 * i) / r0;
        if (this.mDividerMarginL < 0) {
            this.mDividerMarginL = 0;
        }
        if (this.mDividerMarginR < 0) {
            this.mDividerMarginR = 0;
        }
        if (this.mDividerMarginL + this.mDividerMarginR != 0 && getPaddingLeft() + this.mDividerMarginL >= (this.mViewWidth - getPaddingRight()) - this.mDividerMarginR) {
            int paddingLeft = getPaddingLeft() + this.mDividerMarginL + getPaddingRight();
            int i2 = this.mDividerMarginR;
            int i3 = (paddingLeft + i2) - this.mViewWidth;
            int i4 = this.mDividerMarginL;
            float f = i3;
            this.mDividerMarginL = (int) (i4 - ((i4 * f) / (i4 + i2)));
            this.mDividerMarginR = (int) (i2 - ((f * i2) / (this.mDividerMarginL + i2)));
        }
    }

    private void updateFontAttr() {
        int i = this.mTextSizeNormal;
        int i2 = this.mItemHeight;
        if (i > i2) {
            this.mTextSizeNormal = i2;
        }
        int i3 = this.mTextSizeSelected;
        int i4 = this.mItemHeight;
        if (i3 > i4) {
            this.mTextSizeSelected = i4;
        }
        Paint paint = this.mPaintHint;
        if (paint == null) {
            throw new IllegalArgumentException("mPaintHint should not be null.");
        }
        paint.setTextSize(this.mTextSizeHint);
        this.mTextSizeHintCenterYOffset = getTextCenterYOffset(this.mPaintHint.getFontMetrics());
        this.mWidthOfHintText = getTextWidth(this.mHintText, this.mPaintHint);
        Paint paint2 = this.mPaintText;
        if (paint2 == null) {
            throw new IllegalArgumentException("mPaintText should not be null.");
        }
        paint2.setTextSize(this.mTextSizeSelected);
        this.mTextSizeSelectedCenterYOffset = getTextCenterYOffset(this.mPaintText.getFontMetrics());
        this.mPaintText.setTextSize(this.mTextSizeNormal);
        this.mTextSizeNormalCenterYOffset = getTextCenterYOffset(this.mPaintText.getFontMetrics());
    }

    private void updateNotWrapYLimit() {
        this.mNotWrapLimitYTop = 0;
        this.mNotWrapLimitYBottom = (-this.mShowCount) * this.mItemHeight;
        if (this.mDisplayedValues != null) {
            int oneRecycleSize = getOneRecycleSize();
            int i = this.mShowCount;
            int i2 = this.mItemHeight;
            this.mNotWrapLimitYTop = ((oneRecycleSize - (i / 2)) - 1) * i2;
            this.mNotWrapLimitYBottom = (-(i / 2)) * i2;
        }
    }

    private int limitY(int i) {
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            return i;
        }
        int i2 = this.mNotWrapLimitYBottom;
        if (i < i2) {
            return i2;
        }
        int i3 = this.mNotWrapLimitYTop;
        return i > i3 ? i3 : i;
    }

    private void click(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        for (int i = 0; i < this.mShowCount; i++) {
            int i2 = this.mItemHeight;
            if (i2 * i <= y && y < i2 * (i + 1)) {
                clickItem(i);
                return;
            }
        }
    }

    private void clickItem(int i) {
        int i2;
        OnClickItemListener onClickItemListener;
        if (i < 0 || i >= (i2 = this.mShowCount)) {
            return;
        }
        scrollByIndexSmoothly(i - (i2 / 2));
        if (i != this.mShowCount / 2 || (onClickItemListener = this.onClickItemListener) == null) {
            return;
        }
        onClickItemListener.onClickItemPosition(this.newValue);
        LogUtil.d("test", "newValue--->>" + this.newValue + "," + i);
    }

    private float getTextCenterYOffset(Paint.FontMetrics fontMetrics) {
        if (fontMetrics != null) {
            return Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f;
        }
        return 0.0f;
    }

    private void correctPositionByDefaultValue(int i, boolean z) {
        this.mCurrDrawFirstItemIndex = i - ((this.mShowCount - 1) / 2);
        this.mCurrDrawFirstItemIndex = getIndexByRawIndex(this.mCurrDrawFirstItemIndex, getOneRecycleSize(), z);
        int i2 = this.mItemHeight;
        if (i2 == 0) {
            this.mCurrentItemIndexEffect = true;
        } else {
            this.mCurrDrawGlobalY = this.mCurrDrawFirstItemIndex * i2;
            calculateFirstItemParameterByGlobalY();
        }
    }

    private void calculateFirstItemParameterByGlobalY() {
        this.mCurrDrawFirstItemIndex = (int) Math.floor(this.mCurrDrawGlobalY / this.mItemHeight);
        this.mCurrDrawFirstItemY = -(this.mCurrDrawGlobalY - (this.mCurrDrawFirstItemIndex * this.mItemHeight));
    }

    private void releaseVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void updateMaxWHOfDisplayedValues(boolean z) {
        updateMaxWidthOfDisplayedValues();
        updateMaxHeightOfDisplayedValues();
        if (z) {
            if (this.mSpecModeW == Integer.MIN_VALUE || this.mSpecModeH == Integer.MIN_VALUE) {
                this.mHandlerInMainThread.sendEmptyMessage(3);
            }
        }
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        this.mSpecModeW = mode;
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int iMax = Math.max(this.mMaxWidthOfAlterArrayWithMeasureHint, Math.max(this.mMaxWidthOfDisplayedValues, this.mMaxWidthOfAlterArrayWithoutMeasureHint) + (((Math.max(this.mWidthOfHintText, this.mWidthOfAlterHint) != 0 ? this.mMarginStartOfHint : 0) + Math.max(this.mWidthOfHintText, this.mWidthOfAlterHint) + (Math.max(this.mWidthOfHintText, this.mWidthOfAlterHint) == 0 ? 0 : this.mMarginEndOfHint) + (this.mItemPaddingHorizontal * 2)) * 2)) + getPaddingLeft() + getPaddingRight();
        return mode == Integer.MIN_VALUE ? Math.min(iMax, size) : iMax;
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        this.mSpecModeH = mode;
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (this.mShowCount * (this.mMaxHeightOfDisplayedValues + (this.mItemPaddingVertical * 2))) + getPaddingTop() + getPaddingBottom();
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    private void updateMaxWidthOfDisplayedValues() {
        float textSize = this.mPaintText.getTextSize();
        this.mPaintText.setTextSize(this.mTextSizeSelected);
        this.mMaxWidthOfDisplayedValues = getMaxWidthOfTextArray(this.mDisplayedValues, this.mPaintText);
        this.mMaxWidthOfAlterArrayWithMeasureHint = getMaxWidthOfTextArray(this.mAlterTextArrayWithMeasureHint, this.mPaintText);
        this.mMaxWidthOfAlterArrayWithoutMeasureHint = getMaxWidthOfTextArray(this.mAlterTextArrayWithoutMeasureHint, this.mPaintText);
        this.mPaintText.setTextSize(this.mTextSizeHint);
        this.mWidthOfAlterHint = getTextWidth(this.mAlterHint, this.mPaintText);
        this.mPaintText.setTextSize(textSize);
    }

    private int getMaxWidthOfTextArray(CharSequence[] charSequenceArr, Paint paint) {
        if (charSequenceArr == null) {
            return 0;
        }
        int iMax = 0;
        for (CharSequence charSequence : charSequenceArr) {
            if (charSequence != null) {
                iMax = Math.max(getTextWidth(charSequence, paint), iMax);
            }
        }
        return iMax;
    }

    private int getTextWidth(CharSequence charSequence, Paint paint) {
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        return (int) (paint.measureText(charSequence.toString()) + 0.5f);
    }

    private void updateMaxHeightOfDisplayedValues() {
        float textSize = this.mPaintText.getTextSize();
        this.mPaintText.setTextSize(this.mTextSizeSelected);
        double d = this.mPaintText.getFontMetrics().bottom - this.mPaintText.getFontMetrics().top;
        Double.isNaN(d);
        this.mMaxHeightOfDisplayedValues = (int) (d + 0.5d);
        this.mPaintText.setTextSize(textSize);
    }

    private void updateContentAndIndex(String[] strArr) {
        this.mMinShowIndex = 0;
        this.mMaxShowIndex = strArr.length - 1;
        this.mDisplayedValues = strArr;
        updateWrapStateByContent();
    }

    private void updateContent(String[] strArr) {
        this.mDisplayedValues = strArr;
        updateWrapStateByContent();
    }

    private void updateValue() {
        inflateDisplayedValuesIfNull();
        updateWrapStateByContent();
        this.mMinShowIndex = 0;
        this.mMaxShowIndex = this.mDisplayedValues.length - 1;
    }

    private void updateWrapStateByContent() {
        this.mWrapSelectorWheelCheck = this.mDisplayedValues.length > this.mShowCount;
    }

    private int refineValueByLimit(int i, int i2, int i3, boolean z) {
        if (!z) {
            return i > i3 ? i3 : i < i2 ? i2 : i;
        }
        if (i > i3) {
            return (((i - i3) % getOneRecycleSize()) + i2) - 1;
        }
        return i < i2 ? ((i - i2) % getOneRecycleSize()) + i3 + 1 : i;
    }

    private void stopRefreshing() {
        Handler handler = this.mHandlerInNewThread;
        if (handler != null) {
            handler.removeMessages(1);
        }
    }

    private void stopScrolling() {
        Scroller scrollerCompat = this.mScroller;
        if (scrollerCompat == null || scrollerCompat.isFinished()) {
            return;
        }
        Scroller scrollerCompat2 = this.mScroller;
        scrollerCompat2.startScroll(0, scrollerCompat2.getCurrY(), 0, 0, 1);
        this.mScroller.abortAnimation();
        postInvalidate();
    }

    private Message getMsg(int i) {
        return getMsg(i, 0, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message getMsg(int i, int i2, int i3, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.arg1 = i2;
        messageObtain.arg2 = i3;
        messageObtain.obj = obj;
        return messageObtain;
    }

    private boolean isStringEqual(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    private int sp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setOnClickItemListener(OnClickItemListener onClickItemListener) {
        this.onClickItemListener = onClickItemListener;
    }
}
