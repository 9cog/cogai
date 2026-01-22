package com.google.android.setupdesign.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
/* compiled from: PG */
/* loaded from: classes.dex */
public class StickyHeaderRecyclerView extends HeaderRecyclerView {
    private View ab;
    private int ac;
    private final RectF ad;

    public StickyHeaderRecyclerView(Context context) {
        super(context);
        this.ac = 0;
        this.ad = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.ad.contains(motionEvent.getX(), motionEvent.getY())) {
            motionEvent.offsetLocation(-this.ad.left, -this.ad.top);
            return this.aa.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        View view;
        int i;
        super.draw(canvas);
        if (this.ab != null) {
            View view2 = this.aa;
            int save = canvas.save();
            if (view2 != null) {
                view = view2;
            } else {
                view = this.ab;
            }
            if (view2 != null) {
                i = this.ab.getTop();
            } else {
                i = 0;
            }
            if (view.getTop() + i >= this.ac && view.isShown()) {
                this.ad.setEmpty();
            } else {
                this.ad.set(0.0f, (-i) + this.ac, view.getWidth(), (view.getHeight() - i) + this.ac);
                canvas.translate(0.0f, this.ad.top);
                canvas.clipRect(0, 0, view.getWidth(), view.getHeight());
                view.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (getFitsSystemWindows()) {
            this.ac = windowInsets.getSystemWindowInsetTop();
            windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.ab == null && (view2 = this.aa) != null) {
            this.ab = view2.findViewWithTag("sticky");
        }
        if (this.ab != null && (view = this.aa) != null && view.getHeight() == 0) {
            view.layout(0, -view.getMeasuredHeight(), view.getMeasuredWidth(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.ab != null) {
            measureChild(this.aa, i, i2);
        }
    }

    public StickyHeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ac = 0;
        this.ad = new RectF();
    }

    public StickyHeaderRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ac = 0;
        this.ad = new RectF();
    }
}
