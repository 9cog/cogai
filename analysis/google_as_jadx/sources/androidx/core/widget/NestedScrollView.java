package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.android.as.R;
import java.util.ArrayList;
/* compiled from: PG */
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements wc, wa {
    private static final float f = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final yg g = new yg();
    private static final int[] h = {16843130};
    private int A;
    private yj B;
    private float C;
    private final bvf D;
    private final amq E;
    public OverScroller a;
    public EdgeEffect b;
    public EdgeEffect c;
    final yh d;
    vv e;
    private final float i;
    private long j;
    private final Rect k;
    private int l;
    private boolean m;
    private boolean n;
    private View o;
    private boolean p;
    private VelocityTracker q;
    private boolean r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private int w;
    private final int[] x;
    private final int[] y;
    private int z;

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private final void A() {
        if (this.q == null) {
            this.q = VelocityTracker.obtain();
        }
    }

    private final void B(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.D.g(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    private final void C(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.w) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.l = (int) motionEvent.getY(i);
            this.w = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.q;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private final void D() {
        VelocityTracker velocityTracker = this.q;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.q = null;
        }
    }

    private final void E(boolean z) {
        if (z) {
            p(2, 1);
        } else {
            j(1);
        }
        this.A = getScrollY();
        postInvalidateOnAnimation();
    }

    private final void F(View view) {
        view.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(view, this.k);
        int b = b(this.k);
        if (b != 0) {
            scrollBy(0, b);
        }
    }

    private final boolean G(View view) {
        if (I(view, 0, getHeight())) {
            return false;
        }
        return true;
    }

    private static boolean H(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && H((View) parent, view2)) {
            return true;
        }
        return false;
    }

    private final boolean I(View view, int i, int i2) {
        view.getDrawingRect(this.k);
        offsetDescendantRectToMyCoords(view, this.k);
        if (this.k.bottom + i >= getScrollY() && this.k.top - i <= getScrollY() + i2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
        if (r18 == 33) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
        if (r18 == 33) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
        r2 = r19 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
        r2 = r20 - r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean J(int i, int i2, int i3) {
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = height + scrollY;
        ArrayList focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z4 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) focusables.get(i6);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                if (i2 < top && bottom < i3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (view == null) {
                    view = view2;
                    z4 = z2;
                } else {
                    if (i != 33 ? bottom > view.getBottom() : top < view.getTop()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z4) {
                        if (z2) {
                            if (!z3) {
                            }
                            view = view2;
                        }
                    } else {
                        if (z2) {
                            z4 = true;
                        } else if (!z3) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i2 >= scrollY) {
            if (i3 <= i5) {
                z = false;
                if (view != findFocus()) {
                    view.requestFocus(i);
                }
                return z;
            }
        }
        x(i4, 0, 1, true);
        z = true;
        if (view != findFocus()) {
        }
        return z;
    }

    private final boolean K(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float a = yf.a(edgeEffect) * getHeight();
        double log = Math.log((Math.abs(-i) * 0.35f) / (this.i * 0.015f));
        double d = f;
        if (((float) (this.i * 0.015f * Math.exp((d / ((-1.0d) + d)) * log))) < a) {
            return true;
        }
        return false;
    }

    private final boolean L(MotionEvent motionEvent) {
        boolean z;
        if (yf.a(this.b) != 0.0f) {
            yf.b(this.b, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        if (yf.a(this.c) != 0.0f) {
            yf.b(this.c, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z;
    }

    private final void M(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.j > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int scrollY = getScrollY();
            this.a.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, 250);
            E(z);
        } else {
            if (!this.a.isFinished()) {
                y();
            }
            scrollBy(i, i2);
        }
        this.j = AnimationUtils.currentAnimationTimeMillis();
    }

    private static int w(int i, int i2, int i3) {
        if (i2 < i3 && i >= 0) {
            if (i2 + i > i3) {
                return i3 - i2;
            }
            return i;
        }
        return 0;
    }

    private final int x(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            p(2, 1);
        }
        if (l(0, i, this.y, this.x, i3)) {
            i4 = i - this.y[1];
            i5 = this.x[1];
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int c = c();
        int overScrollMode = getOverScrollMode();
        if ((overScrollMode == 0 || (overScrollMode == 1 && c() > 0)) && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (r(i4, 0, scrollY, c) && !o(i3)) {
            z3 = true;
        } else {
            z3 = false;
        }
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.y;
        iArr[1] = 0;
        q(scrollY2, i4 - scrollY2, this.x, i3, iArr);
        int i6 = i5 + this.x[1];
        int i7 = i4 - this.y[1];
        int i8 = scrollY + i7;
        if (i8 < 0) {
            if (z2) {
                yf.b(this.b, (-i7) / getHeight(), i2 / getWidth());
                if (!this.c.isFinished()) {
                    this.c.onRelease();
                }
            }
        } else if (i8 > c && z2) {
            yf.b(this.c, i7 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!this.b.isFinished()) {
                this.b.onRelease();
            }
        }
        if (this.b.isFinished() && this.c.isFinished()) {
            if (z3 && i3 == 0 && (velocityTracker = this.q) != null) {
                velocityTracker.clear();
            }
        } else {
            postInvalidateOnAnimation();
        }
        if (i3 == 1) {
            j(1);
            this.b.onRelease();
            this.c.onRelease();
        }
        return i6;
    }

    private final void y() {
        this.a.abortAnimation();
        j(1);
    }

    private final void z() {
        this.w = -1;
        this.p = false;
        D();
        j(0);
        this.b.onRelease();
        this.c.onRelease();
    }

    public final float a() {
        float f2 = this.C;
        if (f2 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                float dimension = typedValue.getDimension(context.getResources().getDisplayMetrics());
                this.C = dimension;
                return dimension;
            }
            throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
        }
        return f2;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    protected final int b(Rect rect) {
        int i;
        int i2;
        int i3;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i = i4 - verticalFadingEdgeLength;
        } else {
            i = i4;
        }
        if (rect.bottom > i && rect.top > scrollY) {
            if (rect.height() > height) {
                i3 = rect.top - scrollY;
            } else {
                i3 = rect.bottom - i;
            }
            return Math.min(i3, (childAt.getBottom() + layoutParams.bottomMargin) - i4);
        } else if (rect.top >= scrollY || rect.bottom >= i) {
            return 0;
        } else {
            if (rect.height() > height) {
                i2 = -(i - rect.bottom);
            } else {
                i2 = -(scrollY - rect.top);
            }
            return Math.max(i2, -getScrollY());
        }
    }

    public final int c() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i;
        if (this.a.isFinished()) {
            return;
        }
        this.a.computeScrollOffset();
        int currY = this.a.getCurrY();
        int i2 = currY - this.A;
        int height = getHeight();
        if (i2 > 0 && yf.a(this.b) != 0.0f) {
            round = Math.round(((-height) / 4.0f) * yf.b(this.b, ((-i2) * 4.0f) / height, 0.5f));
            if (round != i2) {
                this.b.finish();
            }
        } else {
            if (i2 < 0 && yf.a(this.c) != 0.0f) {
                float f2 = height;
                round = Math.round((f2 / 4.0f) * yf.b(this.c, (i2 * 4.0f) / f2, 0.5f));
                if (round != i2) {
                    this.c.finish();
                }
            }
            this.A = currY;
            int[] iArr = this.y;
            iArr[1] = 0;
            l(0, i2, iArr, null, 1);
            i = i2 - this.y[1];
            int c = c();
            if (us.a()) {
                wq.e(this, Math.abs(this.a.getCurrVelocity()));
            }
            if (i != 0) {
                int scrollY = getScrollY();
                r(i, getScrollX(), scrollY, c);
                int scrollY2 = getScrollY() - scrollY;
                int[] iArr2 = this.y;
                iArr2[1] = 0;
                int i3 = i - scrollY2;
                q(scrollY2, i3, this.x, 1, iArr2);
                i = i3 - this.y[1];
            }
            if (i != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && c > 0)) {
                    if (i < 0) {
                        if (this.b.isFinished()) {
                            this.b.onAbsorb((int) this.a.getCurrVelocity());
                        }
                    } else if (this.c.isFinished()) {
                        this.c.onAbsorb((int) this.a.getCurrVelocity());
                    }
                }
                y();
            }
            if (this.a.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                j(1);
                return;
            }
        }
        i2 -= round;
        this.A = currY;
        int[] iArr3 = this.y;
        iArr3[1] = 0;
        l(0, i2, iArr3, null, 1);
        i = i2 - this.y[1];
        int c2 = c();
        if (us.a()) {
        }
        if (i != 0) {
        }
        if (i != 0) {
        }
        if (this.a.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY <= max) {
            return bottom;
        }
        return bottom + (scrollY - max);
    }

    @Override // defpackage.wb
    public final void d(View view, int i, int i2, int[] iArr, int i3) {
        l(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !m(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.D.c(f2, f3, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return this.D.d(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return l(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.D.f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i2 = 0;
        if (!this.b.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingLeft() + getPaddingRight();
                i = getPaddingLeft();
            } else {
                i = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate(i, min);
            this.b.setSize(width, height);
            if (this.b.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        if (!this.c.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(c(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingLeft() + getPaddingRight();
                i2 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingTop() + getPaddingBottom();
                max -= getPaddingBottom();
            }
            canvas.translate(i2 - width2, max);
            canvas.rotate(180.0f, width2, 0.0f);
            this.c.setSize(width2, height2);
            if (this.c.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    @Override // defpackage.wb
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        B(i4, i5, null);
    }

    @Override // defpackage.wc
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        B(i4, i5, iArr);
    }

    @Override // defpackage.wb
    public final void g(View view, View view2, int i, int i2) {
        this.E.e(i, i2);
        p(2, i2);
    }

    @Override // android.view.View
    protected final float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.E.d();
    }

    @Override // android.view.View
    protected final float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // defpackage.wb
    public final void h(View view, int i) {
        this.E.f(i);
        j(i);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return o(0);
    }

    public final void i(int i) {
        if (getChildCount() > 0) {
            this.a.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            E(true);
            if (us.a()) {
                wq.e(this, Math.abs(this.a.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.D.a;
    }

    public final void j(int i) {
        this.D.b(i);
    }

    public final boolean k(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int height = (int) (getHeight() * 0.5f);
        if (findNextFocus != null && I(findNextFocus, height, getHeight())) {
            findNextFocus.getDrawingRect(this.k);
            offsetDescendantRectToMyCoords(findNextFocus, this.k);
            x(b(this.k), 0, 1, true);
            findNextFocus.requestFocus(i);
        } else {
            if (i == 33 && getScrollY() < height) {
                height = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                height = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), height);
            }
            if (height == 0) {
                return false;
            }
            if (i != 130) {
                height = -height;
            }
            x(height, 0, 1, true);
        }
        if (findFocus != null && findFocus.isFocused() && G(findFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final boolean l(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.D.e(i, i2, iArr, iArr2, i3);
    }

    public final boolean m(KeyEvent keyEvent) {
        this.k.setEmpty();
        int i = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19) {
                    if (keyCode != 20) {
                        if (keyCode != 62) {
                            if (keyCode != 92) {
                                if (keyCode != 93) {
                                    if (keyCode != 122) {
                                        if (keyCode != 123) {
                                            return false;
                                        }
                                        s(130);
                                        return false;
                                    }
                                    s(33);
                                    return false;
                                }
                                return n(130);
                            }
                            return n(33);
                        }
                        if (true == keyEvent.isShiftPressed()) {
                            i = 33;
                        }
                        s(i);
                        return false;
                    } else if (keyEvent.isAltPressed()) {
                        return n(130);
                    } else {
                        return k(130);
                    }
                } else if (keyEvent.isAltPressed()) {
                    return n(33);
                } else {
                    return k(33);
                }
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected final void measureChild(View view, int i, int i2) {
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final boolean n(int i) {
        int childCount;
        Rect rect = this.k;
        int height = getHeight();
        rect.top = 0;
        this.k.bottom = height;
        if (i == 130 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.k.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.k;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.k;
        return J(i, rect3.top, rect3.bottom);
    }

    public final boolean o(int i) {
        return this.D.h(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        float f2;
        if (motionEvent.getAction() == 8 && !this.p) {
            if (wl.j(motionEvent, 2)) {
                i = 9;
                f2 = motionEvent.getAxisValue(9);
                i2 = (int) motionEvent.getX();
            } else if (wl.j(motionEvent, 4194304)) {
                float axisValue = motionEvent.getAxisValue(26);
                i2 = getWidth() / 2;
                i = 26;
                f2 = axisValue;
            } else {
                i = 0;
                i2 = 0;
                f2 = 0.0f;
            }
            if (f2 != 0.0f) {
                x(-((int) (f2 * a())), i2, 1, wl.j(motionEvent, 8194));
                this.e.a(motionEvent, i);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2) {
            if (this.p) {
                return true;
            }
            action = 2;
        }
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6) {
                            C(motionEvent);
                        }
                    }
                } else {
                    int i2 = this.w;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", a.ar(i2, "Invalid pointerId=", " in onInterceptTouchEvent"));
                        } else {
                            int y = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y - this.l) > this.t && (2 & getNestedScrollAxes()) == 0) {
                                this.p = true;
                                this.l = y;
                                A();
                                this.q.addMovement(motionEvent);
                                this.z = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                }
            }
            this.p = false;
            this.w = -1;
            D();
            if (this.a.springBack(getScrollX(), getScrollY(), 0, 0, 0, c())) {
                postInvalidateOnAnimation();
            }
            j(0);
        } else {
            int y2 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y2 >= childAt.getTop() - scrollY && y2 < childAt.getBottom() - scrollY && x >= childAt.getLeft() && x < childAt.getRight()) {
                    this.l = y2;
                    this.w = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker = this.q;
                    if (velocityTracker == null) {
                        this.q = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    this.q.addMovement(motionEvent);
                    this.a.computeScrollOffset();
                    if (!L(motionEvent) && this.a.isFinished()) {
                        z = false;
                    }
                    this.p = z;
                    p(2, 0);
                }
            }
            if (!L(motionEvent) && this.a.isFinished()) {
                z = false;
            }
            this.p = z;
            D();
        }
        return this.p;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.m = false;
        View view = this.o;
        if (view != null && H(view, this)) {
            F(this.o);
        }
        this.o = null;
        if (!this.n) {
            if (this.B != null) {
                scrollTo(getScrollX(), this.B.a);
                this.B = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int w = w(scrollY, paddingTop, i5);
            if (w != scrollY) {
                scrollTo(getScrollX(), w);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.n = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.r && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z) {
        if (!z) {
            dispatchNestedFling(0.0f, f3, true);
            i((int) f3);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        d(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        B(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        g(view, view2, i, 0);
    }

    @Override // android.view.View
    protected final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    protected final boolean onRequestFocusInDescendants(int i, Rect rect) {
        View findNextFocusFromRect;
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        if (rect == null) {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (findNextFocusFromRect != null && !G(findNextFocusFromRect)) {
            return findNextFocusFromRect.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof yj)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        yj yjVar = (yj) parcelable;
        super.onRestoreInstanceState(yjVar.getSuperState());
        this.B = yjVar;
        requestLayout();
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        yj yjVar = new yj(super.onSaveInstanceState());
        yjVar.a = getScrollY();
        return yjVar;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && I(findFocus, 0, i4)) {
            findFocus.getDrawingRect(this.k);
            offsetDescendantRectToMyCoords(findFocus, this.k);
            int b = b(this.k);
            if (b != 0) {
                if (this.s) {
                    u(b);
                } else {
                    scrollBy(0, b);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return t(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        h(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float b;
        int round;
        int i;
        ViewParent parent2;
        A();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.z = 0;
            actionMasked = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f2 = 0.0f;
        obtain.offsetLocation(0.0f, this.z);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                C(motionEvent);
                                this.l = (int) motionEvent.getY(motionEvent.findPointerIndex(this.w));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.l = (int) motionEvent.getY(actionIndex);
                            this.w = motionEvent.getPointerId(actionIndex);
                        }
                    } else {
                        if (this.p && getChildCount() > 0 && this.a.springBack(getScrollX(), getScrollY(), 0, 0, 0, c())) {
                            postInvalidateOnAnimation();
                        }
                        z();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.w);
                    if (findPointerIndex == -1) {
                        Log.e("NestedScrollView", "Invalid pointerId=" + this.w + " in onTouchEvent");
                    } else {
                        int y = (int) motionEvent.getY(findPointerIndex);
                        int i2 = this.l - y;
                        float x = motionEvent.getX(findPointerIndex) / getWidth();
                        float height = i2 / getHeight();
                        if ((yf.a(this.b) > 0.0f ? 1 : (yf.a(this.b) == 0.0f ? 0 : -1)) != 0) {
                            b = -yf.b(this.b, -height, x);
                            if (yf.a(this.b) == 0.0f) {
                                this.b.onRelease();
                            }
                        } else {
                            if (yf.a(this.c) != 0.0f) {
                                b = yf.b(this.c, height, 1.0f - x);
                                if (yf.a(this.c) == 0.0f) {
                                    this.c.onRelease();
                                }
                            }
                            round = Math.round(f2 * getHeight());
                            if (round != 0) {
                                invalidate();
                            }
                            i = i2 - round;
                            if (!this.p && Math.abs(i) > this.t) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.p = true;
                                i = i <= 0 ? i - this.t : i + this.t;
                            }
                            if (this.p) {
                                int x2 = x(i, (int) motionEvent.getX(findPointerIndex), 0, false);
                                this.l = y - x2;
                                this.z += x2;
                            }
                        }
                        f2 = b;
                        round = Math.round(f2 * getHeight());
                        if (round != 0) {
                        }
                        i = i2 - round;
                        if (!this.p) {
                            parent2 = getParent();
                            if (parent2 != null) {
                            }
                            this.p = true;
                            if (i <= 0) {
                            }
                        }
                        if (this.p) {
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker = this.q;
                velocityTracker.computeCurrentVelocity(1000, this.v);
                int yVelocity = (int) velocityTracker.getYVelocity(this.w);
                if (Math.abs(yVelocity) >= this.u) {
                    if (yf.a(this.b) != 0.0f) {
                        if (K(this.b, yVelocity)) {
                            this.b.onAbsorb(yVelocity);
                        } else {
                            i(-yVelocity);
                        }
                    } else {
                        int i3 = -yVelocity;
                        if (yf.a(this.c) != 0.0f) {
                            if (K(this.c, i3)) {
                                this.c.onAbsorb(i3);
                            } else {
                                i(i3);
                            }
                        } else {
                            float f3 = i3;
                            if (!dispatchNestedPreFling(0.0f, f3)) {
                                dispatchNestedFling(0.0f, f3, true);
                                i(i3);
                            }
                        }
                    }
                } else if (this.a.springBack(getScrollX(), getScrollY(), 0, 0, 0, c())) {
                    postInvalidateOnAnimation();
                }
                z();
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            if (this.p && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.a.isFinished()) {
                y();
            }
            int pointerId = motionEvent.getPointerId(0);
            this.l = (int) motionEvent.getY();
            this.w = pointerId;
            p(2, 0);
        }
        VelocityTracker velocityTracker2 = this.q;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final boolean p(int i, int i2) {
        return this.D.i(i, i2);
    }

    public final void q(int i, int i2, int[] iArr, int i3, int[] iArr2) {
        this.D.g(0, i, 0, i2, iArr, i3, iArr2);
    }

    final boolean r(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        if (i2 > 0 || i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        int i5 = i3 + i;
        if (i5 <= i4) {
            if (i5 < 0) {
                i4 = 0;
            } else {
                i4 = i5;
                z2 = false;
                if (z2 && !o(1)) {
                    this.a.springBack(0, i4, 0, 0, 0, c());
                }
                super.scrollTo(0, i4);
                if (z && !z2) {
                    return false;
                }
                return true;
            }
        }
        z2 = true;
        if (z2) {
            this.a.springBack(0, i4, 0, 0, 0, c());
        }
        super.scrollTo(0, i4);
        if (z) {
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.m) {
            F(view2);
        } else {
            this.o = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        boolean z2;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int b = b(rect);
        if (b != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                scrollBy(0, b);
            } else {
                u(b);
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            D();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.m = true;
        super.requestLayout();
    }

    public final void s(int i) {
        int height = getHeight();
        if (i == 130) {
            this.k.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                if (this.k.top + height > bottom) {
                    this.k.top = bottom - height;
                }
            }
        } else {
            this.k.top = getScrollY() - height;
            if (this.k.top < 0) {
                this.k.top = 0;
            }
        }
        Rect rect = this.k;
        rect.bottom = rect.top + height;
        Rect rect2 = this.k;
        J(i, rect2.top, rect2.bottom);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int w = w(i, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int w2 = w(i2, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (w != getScrollX() || w2 != getScrollY()) {
                super.scrollTo(w, w2);
            }
        }
    }

    @Override // android.view.View
    public final void setNestedScrollingEnabled(boolean z) {
        this.D.a(z);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return p(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        j(0);
    }

    @Override // defpackage.wb
    public final boolean t(View view, View view2, int i, int i2) {
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    public final void u(int i) {
        M(0, i, false);
    }

    public final void v(int i) {
        M(-getScrollX(), i - getScrollY(), true);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new Rect();
        this.m = true;
        this.n = false;
        this.o = null;
        this.p = false;
        this.s = true;
        this.w = -1;
        this.x = new int[2];
        this.y = new int[2];
        yh yhVar = new yh(this);
        this.d = yhVar;
        this.e = new vv(getContext(), yhVar);
        this.b = yf.c(context, attributeSet);
        this.c = yf.c(context, attributeSet);
        this.i = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.a = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.t = viewConfiguration.getScaledTouchSlop();
        this.u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.v = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h, i, 0);
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        if (z != this.r) {
            this.r = z;
            requestLayout();
        }
        obtainStyledAttributes.recycle();
        this.E = new amq(null);
        this.D = new bvf(this);
        setNestedScrollingEnabled(true);
        wt.g(this, g);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
