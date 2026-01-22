package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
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
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import androidx.core.view.j0;
import androidx.core.view.k0;
import androidx.core.view.v0;
import java.util.ArrayList;
import x0.n;
/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements j0, g0 {
    private static final float H = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final a I = new a();
    private static final int[] J = {16843130};
    private e A;
    private final k0 B;
    private final h0 C;
    private float D;
    private d E;
    final c F;
    androidx.core.view.f G;

    /* renamed from: e  reason: collision with root package name */
    private final float f3709e;

    /* renamed from: f  reason: collision with root package name */
    private long f3710f;

    /* renamed from: g  reason: collision with root package name */
    private final Rect f3711g;

    /* renamed from: h  reason: collision with root package name */
    private OverScroller f3712h;

    /* renamed from: i  reason: collision with root package name */
    public EdgeEffect f3713i;

    /* renamed from: j  reason: collision with root package name */
    public EdgeEffect f3714j;

    /* renamed from: k  reason: collision with root package name */
    private int f3715k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f3716l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f3717m;

    /* renamed from: n  reason: collision with root package name */
    private View f3718n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f3719o;

    /* renamed from: p  reason: collision with root package name */
    private VelocityTracker f3720p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f3721q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f3722r;

    /* renamed from: s  reason: collision with root package name */
    private int f3723s;

    /* renamed from: t  reason: collision with root package name */
    private int f3724t;

    /* renamed from: u  reason: collision with root package name */
    private int f3725u;

    /* renamed from: v  reason: collision with root package name */
    private int f3726v;

    /* renamed from: w  reason: collision with root package name */
    private final int[] f3727w;

    /* renamed from: x  reason: collision with root package name */
    private final int[] f3728x;

    /* renamed from: y  reason: collision with root package name */
    private int f3729y;

    /* renamed from: z  reason: collision with root package name */
    private int f3730z;

    /* loaded from: classes.dex */
    static class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            x0.s.a(accessibilityEvent, nestedScrollView.getScrollX());
            x0.s.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.a
        public void g(View view, x0.n nVar) {
            int scrollRange;
            super.g(view, nVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nVar.j0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            nVar.B0(true);
            if (nestedScrollView.getScrollY() > 0) {
                nVar.b(n.a.f16088r);
                nVar.b(n.a.C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                nVar.b(n.a.f16087q);
                nVar.b(n.a.E);
            }
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (super.j(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (nestedScrollView.isEnabled()) {
                int height = nestedScrollView.getHeight();
                Rect rect = new Rect();
                if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                    height = rect.height();
                }
                if (i10 != 4096) {
                    if (i10 == 8192 || i10 == 16908344) {
                        int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                        if (max != nestedScrollView.getScrollY()) {
                            nestedScrollView.Q(0, max, true);
                            return true;
                        }
                        return false;
                    } else if (i10 != 16908346) {
                        return false;
                    }
                }
                int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (min != nestedScrollView.getScrollY()) {
                    nestedScrollView.Q(0, min, true);
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* loaded from: classes.dex */
    class c implements androidx.core.view.g {
        c() {
        }

        @Override // androidx.core.view.g
        public boolean a(float f10) {
            if (f10 == 0.0f) {
                return false;
            }
            c();
            NestedScrollView.this.p((int) f10);
            return true;
        }

        @Override // androidx.core.view.g
        public float b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // androidx.core.view.g
        public void c() {
            NestedScrollView.this.f3712h.abortAnimation();
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        public int f3732e;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        e(Parcel parcel) {
            super(parcel);
            this.f3732e = parcel.readInt();
        }

        e(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f3732e + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3732e);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, s0.a.f15233c);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3711g = new Rect();
        this.f3716l = true;
        this.f3717m = false;
        this.f3718n = null;
        this.f3719o = false;
        this.f3722r = true;
        this.f3726v = -1;
        this.f3727w = new int[2];
        this.f3728x = new int[2];
        c cVar = new c();
        this.F = cVar;
        this.G = new androidx.core.view.f(getContext(), cVar);
        this.f3713i = androidx.core.widget.e.a(context, attributeSet);
        this.f3714j = androidx.core.widget.e.a(context, attributeSet);
        this.f3709e = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        v();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, J, i10, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.B = new k0(this);
        this.C = new h0(this);
        setNestedScrollingEnabled(true);
        v0.r0(this, I);
    }

    private boolean A(View view, int i10, int i11) {
        view.getDrawingRect(this.f3711g);
        offsetDescendantRectToMyCoords(view, this.f3711g);
        return this.f3711g.bottom + i10 >= getScrollY() && this.f3711g.top - i10 <= getScrollY() + i11;
    }

    private void B(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.C.e(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    private void C(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3726v) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f3715k = (int) motionEvent.getY(i10);
            this.f3726v = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f3720p;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void F() {
        VelocityTracker velocityTracker = this.f3720p;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3720p = null;
        }
    }

    private int G(int i10, float f10) {
        float d10;
        EdgeEffect edgeEffect;
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        float f11 = 0.0f;
        if (androidx.core.widget.e.b(this.f3713i) != 0.0f) {
            d10 = -androidx.core.widget.e.d(this.f3713i, -height, width);
            if (androidx.core.widget.e.b(this.f3713i) == 0.0f) {
                edgeEffect = this.f3713i;
                edgeEffect.onRelease();
            }
            f11 = d10;
        } else if (androidx.core.widget.e.b(this.f3714j) != 0.0f) {
            d10 = androidx.core.widget.e.d(this.f3714j, height, 1.0f - width);
            if (androidx.core.widget.e.b(this.f3714j) == 0.0f) {
                edgeEffect = this.f3714j;
                edgeEffect.onRelease();
            }
            f11 = d10;
        }
        int round = Math.round(f11 * getHeight());
        if (round != 0) {
            invalidate();
        }
        return round;
    }

    private void H(boolean z9) {
        if (z9) {
            R(2, 1);
        } else {
            T(1);
        }
        this.f3730z = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean I(int i10, int i11, int i12) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z9 = false;
        boolean z10 = i10 == 33;
        View o10 = o(z10, i11, i12);
        if (o10 == null) {
            o10 = this;
        }
        if (i11 < scrollY || i12 > i13) {
            J(z10 ? i11 - scrollY : i12 - i13, 0, 1, true);
            z9 = true;
        }
        if (o10 != findFocus()) {
            o10.requestFocus(i10);
        }
        return z9;
    }

    private int J(int i10, int i11, int i12, boolean z9) {
        int i13;
        int i14;
        EdgeEffect edgeEffect;
        VelocityTracker velocityTracker;
        if (i12 == 1) {
            R(2, i12);
        }
        boolean z10 = false;
        if (i(0, i10, this.f3728x, this.f3727w, i12)) {
            i13 = i10 - this.f3728x[1];
            i14 = this.f3727w[1] + 0;
        } else {
            i13 = i10;
            i14 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z11 = d() && !z9;
        boolean z12 = D(0, i13, 0, scrollY, 0, scrollRange, 0, 0, true) && !s(i12);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.f3728x;
        iArr[1] = 0;
        j(0, scrollY2, 0, i13 - scrollY2, this.f3727w, i12, iArr);
        int i15 = i14 + this.f3727w[1];
        int i16 = i13 - this.f3728x[1];
        int i17 = scrollY + i16;
        if (i17 < 0) {
            if (z11) {
                androidx.core.widget.e.d(this.f3713i, (-i16) / getHeight(), i11 / getWidth());
                if (!this.f3714j.isFinished()) {
                    edgeEffect = this.f3714j;
                    edgeEffect.onRelease();
                }
            }
        } else if (i17 > scrollRange && z11) {
            androidx.core.widget.e.d(this.f3714j, i16 / getHeight(), 1.0f - (i11 / getWidth()));
            if (!this.f3713i.isFinished()) {
                edgeEffect = this.f3713i;
                edgeEffect.onRelease();
            }
        }
        if (this.f3713i.isFinished() && this.f3714j.isFinished()) {
            z10 = z12;
        } else {
            postInvalidateOnAnimation();
        }
        if (z10 && i12 == 0 && (velocityTracker = this.f3720p) != null) {
            velocityTracker.clear();
        }
        if (i12 == 1) {
            T(i12);
            this.f3713i.onRelease();
            this.f3714j.onRelease();
        }
        return i15;
    }

    private void K(View view) {
        view.getDrawingRect(this.f3711g);
        offsetDescendantRectToMyCoords(view, this.f3711g);
        int g10 = g(this.f3711g);
        if (g10 != 0) {
            scrollBy(0, g10);
        }
    }

    private boolean L(Rect rect, boolean z9) {
        int g10 = g(rect);
        boolean z10 = g10 != 0;
        if (z10) {
            if (z9) {
                scrollBy(0, g10);
            } else {
                N(0, g10);
            }
        }
        return z10;
    }

    private boolean M(EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        return r(-i10) < androidx.core.widget.e.b(edgeEffect) * ((float) getHeight());
    }

    private void O(int i10, int i11, int i12, boolean z9) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3710f > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int scrollY = getScrollY();
            OverScroller overScroller = this.f3712h;
            int scrollX = getScrollX();
            overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i12);
            H(z9);
        } else {
            if (!this.f3712h.isFinished()) {
                a();
            }
            scrollBy(i10, i11);
        }
        this.f3710f = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean S(MotionEvent motionEvent) {
        boolean z9;
        if (androidx.core.widget.e.b(this.f3713i) != 0.0f) {
            androidx.core.widget.e.d(this.f3713i, 0.0f, motionEvent.getX() / getWidth());
            z9 = true;
        } else {
            z9 = false;
        }
        if (androidx.core.widget.e.b(this.f3714j) != 0.0f) {
            androidx.core.widget.e.d(this.f3714j, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z9;
    }

    private void a() {
        this.f3712h.abortAnimation();
        T(1);
    }

    private boolean d() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0) {
            return overScrollMode == 1 && getScrollRange() > 0;
        }
        return true;
    }

    private boolean e() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
        }
        return false;
    }

    private static int f(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    private void k(int i10) {
        if (i10 != 0) {
            if (this.f3722r) {
                N(0, i10);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    private boolean l(int i10) {
        EdgeEffect edgeEffect;
        if (androidx.core.widget.e.b(this.f3713i) != 0.0f) {
            if (M(this.f3713i, i10)) {
                edgeEffect = this.f3713i;
                edgeEffect.onAbsorb(i10);
            } else {
                i10 = -i10;
                p(i10);
            }
        } else if (androidx.core.widget.e.b(this.f3714j) == 0.0f) {
            return false;
        } else {
            i10 = -i10;
            if (M(this.f3714j, i10)) {
                edgeEffect = this.f3714j;
                edgeEffect.onAbsorb(i10);
            }
            p(i10);
        }
        return true;
    }

    private void m() {
        this.f3726v = -1;
        this.f3719o = false;
        F();
        T(0);
        this.f3713i.onRelease();
        this.f3714j.onRelease();
    }

    private View o(boolean z9, int i10, int i11) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z11 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z10 = z11;
                } else {
                    boolean z12 = (z9 && top < view.getTop()) || (!z9 && bottom > view.getBottom());
                    if (z10) {
                        if (z11) {
                            if (!z12) {
                            }
                            view = view2;
                        }
                    } else if (z11) {
                        view = view2;
                        z10 = true;
                    } else {
                        if (!z12) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private float r(int i10) {
        double log = Math.log((Math.abs(i10) * 0.35f) / (this.f3709e * 0.015f));
        float f10 = H;
        return (float) (this.f3709e * 0.015f * Math.exp((f10 / (f10 - 1.0d)) * log));
    }

    private boolean t(int i10, int i11) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            return i11 >= childAt.getTop() - scrollY && i11 < childAt.getBottom() - scrollY && i10 >= childAt.getLeft() && i10 < childAt.getRight();
        }
        return false;
    }

    private void u() {
        VelocityTracker velocityTracker = this.f3720p;
        if (velocityTracker == null) {
            this.f3720p = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void v() {
        this.f3712h = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3723s = viewConfiguration.getScaledTouchSlop();
        this.f3724t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3725u = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void w() {
        if (this.f3720p == null) {
            this.f3720p = VelocityTracker.obtain();
        }
    }

    private void x(int i10, int i11) {
        this.f3715k = i10;
        this.f3726v = i11;
        R(2, 0);
    }

    private boolean y(View view) {
        return !A(view, 0, getHeight());
    }

    private static boolean z(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && z((View) parent, view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean D(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z9) {
        boolean z10;
        boolean z11;
        int overScrollMode = getOverScrollMode();
        boolean z12 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z13 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z14 = overScrollMode == 0 || (overScrollMode == 1 && z12);
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        int i18 = i12 + i10;
        int i19 = !z14 ? 0 : i16;
        int i20 = i13 + i11;
        int i21 = !z15 ? 0 : i17;
        int i22 = -i19;
        int i23 = i19 + i14;
        int i24 = -i21;
        int i25 = i21 + i15;
        if (i18 > i23) {
            i18 = i23;
        } else if (i18 >= i22) {
            z10 = false;
            if (i20 <= i25) {
                i20 = i25;
            } else if (i20 >= i24) {
                z11 = false;
                if (z11 && !s(1)) {
                    this.f3712h.springBack(i18, i20, 0, 0, 0, getScrollRange());
                }
                onOverScrolled(i18, i20, z10, z11);
                return !z10 || z11;
            } else {
                i20 = i24;
            }
            z11 = true;
            if (z11) {
                this.f3712h.springBack(i18, i20, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i18, i20, z10, z11);
            if (z10) {
            }
        } else {
            i18 = i22;
        }
        z10 = true;
        if (i20 <= i25) {
        }
        z11 = true;
        if (z11) {
        }
        onOverScrolled(i18, i20, z10, z11);
        if (z10) {
        }
    }

    public boolean E(int i10) {
        boolean z9 = i10 == 130;
        int height = getHeight();
        if (z9) {
            this.f3711g.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f3711g;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f3711g.top = getScrollY() - height;
            Rect rect2 = this.f3711g;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f3711g;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return I(i10, i11, i12);
    }

    public final void N(int i10, int i11) {
        O(i10, i11, 250, false);
    }

    void P(int i10, int i11, int i12, boolean z9) {
        O(i10 - getScrollX(), i11 - getScrollY(), i12, z9);
    }

    void Q(int i10, int i11, boolean z9) {
        P(i10, i11, 250, z9);
    }

    public boolean R(int i10, int i11) {
        return this.C.q(i10, i11);
    }

    public void T(int i10) {
        this.C.s(i10);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    public boolean c(int i10) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !A(findNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            J(maxScrollAmount, 0, 1, true);
        } else {
            findNextFocus.getDrawingRect(this.f3711g);
            offsetDescendantRectToMyCoords(findNextFocus, this.f3711g);
            J(g(this.f3711g), 0, 1, true);
            findNextFocus.requestFocus(i10);
        }
        if (findFocus != null && findFocus.isFocused() && y(findFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f3712h.isFinished()) {
            return;
        }
        this.f3712h.computeScrollOffset();
        int currY = this.f3712h.getCurrY();
        int h10 = h(currY - this.f3730z);
        this.f3730z = currY;
        int[] iArr = this.f3728x;
        boolean z9 = false;
        iArr[1] = 0;
        i(0, h10, iArr, null, 1);
        int i10 = h10 - this.f3728x[1];
        int scrollRange = getScrollRange();
        if (i10 != 0) {
            int scrollY = getScrollY();
            D(0, i10, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i11 = i10 - scrollY2;
            int[] iArr2 = this.f3728x;
            iArr2[1] = 0;
            j(0, scrollY2, 0, i11, this.f3727w, 1, iArr2);
            i10 = i11 - this.f3728x[1];
        }
        if (i10 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z9 = true;
            }
            if (z9) {
                if (i10 < 0) {
                    if (this.f3713i.isFinished()) {
                        edgeEffect = this.f3713i;
                        edgeEffect.onAbsorb((int) this.f3712h.getCurrVelocity());
                    }
                } else if (this.f3714j.isFinished()) {
                    edgeEffect = this.f3714j;
                    edgeEffect.onAbsorb((int) this.f3712h.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f3712h.isFinished()) {
            T(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || n(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z9) {
        return this.C.a(f10, f11, z9);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.C.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return i(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.C.f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i11 = 0;
        if (!this.f3713i.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i10 = getPaddingLeft() + 0;
            } else {
                i10 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate(i10, min);
            this.f3713i.setSize(width, height);
            if (this.f3713i.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        if (this.f3714j.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            i11 = 0 + getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            max -= getPaddingBottom();
        }
        canvas.translate(i11 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f3714j.setSize(width2, height2);
        if (this.f3714j.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    protected int g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i11) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        } else if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        } else {
            return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
        }
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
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

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.B.a();
    }

    int getScrollRange() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
        }
        return 0;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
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

    float getVerticalScrollFactorCompat() {
        if (this.D == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.D = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.D;
    }

    int h(int i10) {
        int height = getHeight();
        if (i10 > 0 && androidx.core.widget.e.b(this.f3713i) != 0.0f) {
            int round = Math.round(((-height) / 4.0f) * androidx.core.widget.e.d(this.f3713i, ((-i10) * 4.0f) / height, 0.5f));
            if (round != i10) {
                this.f3713i.finish();
            }
            return i10 - round;
        } else if (i10 >= 0 || androidx.core.widget.e.b(this.f3714j) == 0.0f) {
            return i10;
        } else {
            float f10 = height;
            int round2 = Math.round((f10 / 4.0f) * androidx.core.widget.e.d(this.f3714j, (i10 * 4.0f) / f10, 0.5f));
            if (round2 != i10) {
                this.f3714j.finish();
            }
            return i10 - round2;
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return s(0);
    }

    public boolean i(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return this.C.d(i10, i11, iArr, iArr2, i12);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.C.m();
    }

    public void j(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        this.C.e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public boolean n(KeyEvent keyEvent) {
        this.f3711g.setEmpty();
        int i10 = 130;
        if (!e()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
        } else if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode != 20) {
                    if (keyCode != 62) {
                        if (keyCode != 92) {
                            if (keyCode != 93) {
                                if (keyCode == 122) {
                                    E(33);
                                    return false;
                                } else if (keyCode != 123) {
                                    return false;
                                }
                            }
                        }
                    } else if (keyEvent.isShiftPressed()) {
                        i10 = 33;
                    }
                    E(i10);
                    return false;
                } else if (!keyEvent.isAltPressed()) {
                    return c(130);
                }
                return q(130);
            } else if (!keyEvent.isAltPressed()) {
                return c(33);
            }
            return q(33);
        } else {
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3717m = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        int i10;
        if (motionEvent.getAction() == 8 && !this.f3719o) {
            int i11 = 26;
            if (f0.a(motionEvent, 2)) {
                f10 = motionEvent.getAxisValue(9);
                i10 = (int) motionEvent.getX();
                i11 = 9;
            } else if (f0.a(motionEvent, 4194304)) {
                float axisValue = motionEvent.getAxisValue(26);
                i10 = getWidth() / 2;
                f10 = axisValue;
            } else {
                f10 = 0.0f;
                i10 = 0;
                i11 = 0;
            }
            if (f10 != 0.0f) {
                J(-((int) (f10 * getVerticalScrollFactorCompat())), i10, 1, f0.a(motionEvent, 8194));
                if (i11 != 0) {
                    this.G.g(motionEvent, i11);
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z9 = true;
        if (action == 2 && this.f3719o) {
            return true;
        }
        int i10 = action & 255;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = this.f3726v;
                    if (i11 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i11);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                        } else {
                            int y9 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y9 - this.f3715k) > this.f3723s && (2 & getNestedScrollAxes()) == 0) {
                                this.f3719o = true;
                                this.f3715k = y9;
                                w();
                                this.f3720p.addMovement(motionEvent);
                                this.f3729y = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i10 != 3) {
                    if (i10 == 6) {
                        C(motionEvent);
                    }
                }
            }
            this.f3719o = false;
            this.f3726v = -1;
            F();
            if (this.f3712h.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            T(0);
        } else {
            int y10 = (int) motionEvent.getY();
            if (t((int) motionEvent.getX(), y10)) {
                this.f3715k = y10;
                this.f3726v = motionEvent.getPointerId(0);
                u();
                this.f3720p.addMovement(motionEvent);
                this.f3712h.computeScrollOffset();
                if (!S(motionEvent) && this.f3712h.isFinished()) {
                    z9 = false;
                }
                this.f3719o = z9;
                R(2, 0);
            } else {
                if (!S(motionEvent) && this.f3712h.isFinished()) {
                    z9 = false;
                }
                this.f3719o = z9;
                F();
            }
        }
        return this.f3719o;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        int i14 = 0;
        this.f3716l = false;
        View view = this.f3718n;
        if (view != null && z(view, this)) {
            K(this.f3718n);
        }
        this.f3718n = null;
        if (!this.f3717m) {
            if (this.A != null) {
                scrollTo(getScrollX(), this.A.f3732e);
                this.A = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i14 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int f10 = f(scrollY, paddingTop, i14);
            if (f10 != scrollY) {
                scrollTo(getScrollX(), f10);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3717m = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f3721q && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z9) {
        if (z9) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        p((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // androidx.core.view.i0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        i(i10, i11, iArr, null, i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        B(i13, 0, null);
    }

    @Override // androidx.core.view.i0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        B(i13, i14, null);
    }

    @Override // androidx.core.view.j0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        B(i13, i14, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // androidx.core.view.i0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        this.B.c(view, view2, i10, i11);
        R(2, i11);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z9, boolean z10) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View findNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i10) : focusFinder.findNextFocusFromRect(this, rect, i10);
        if (findNextFocus == null || y(findNextFocus)) {
            return false;
        }
        return findNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        this.A = eVar;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.f3732e = getScrollY();
        return eVar;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        d dVar = this.E;
        if (dVar != null) {
            dVar.a(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !A(findFocus, 0, i13)) {
            return;
        }
        findFocus.getDrawingRect(this.f3711g);
        offsetDescendantRectToMyCoords(findFocus, this.f3711g);
        k(g(this.f3711g));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    @Override // androidx.core.view.i0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // androidx.core.view.i0
    public void onStopNestedScroll(View view, int i10) {
        this.B.e(view, i10);
        T(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        if (r12.f3712h.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        postInvalidateOnAnimation();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012a, code lost:
        if (r12.f3712h.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        w();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3729y = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f3729y);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3720p;
                velocityTracker.computeCurrentVelocity(1000, this.f3725u);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3726v);
                if (Math.abs(yVelocity) >= this.f3724t) {
                    if (!l(yVelocity)) {
                        int i10 = -yVelocity;
                        float f10 = i10;
                        if (!dispatchNestedPreFling(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            p(i10);
                        }
                    }
                }
                m();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f3726v);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3726v + " in onTouchEvent");
                } else {
                    int y9 = (int) motionEvent.getY(findPointerIndex);
                    int i11 = this.f3715k - y9;
                    int G = i11 - G(i11, motionEvent.getX(findPointerIndex));
                    if (!this.f3719o && Math.abs(G) > this.f3723s) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3719o = true;
                        int i12 = this.f3723s;
                        G = G > 0 ? G - i12 : G + i12;
                    }
                    if (this.f3719o) {
                        int J2 = J(G, (int) motionEvent.getX(findPointerIndex), 0, false);
                        this.f3715k = y9 - J2;
                        this.f3729y += J2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3719o) {
                    if (getChildCount() > 0) {
                    }
                }
                m();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3715k = (int) motionEvent.getY(actionIndex);
                this.f3726v = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                C(motionEvent);
                this.f3715k = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3726v));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            if (this.f3719o && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3712h.isFinished()) {
                a();
            }
            x((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.f3720p;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public void p(int i10) {
        if (getChildCount() > 0) {
            this.f3712h.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            H(true);
        }
    }

    public boolean q(int i10) {
        int childCount;
        boolean z9 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f3711g;
        rect.top = 0;
        rect.bottom = height;
        if (z9 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f3711g.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f3711g;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f3711g;
        return I(i10, rect3.top, rect3.bottom);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f3716l) {
            this.f3718n = view2;
        } else {
            K(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return L(rect, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z9) {
        if (z9) {
            F();
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f3716l = true;
        super.requestLayout();
    }

    public boolean s(int i10) {
        return this.C.l(i10);
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int f10 = f(i10, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int f11 = f(i11, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (f10 == getScrollX() && f11 == getScrollY()) {
                return;
            }
            super.scrollTo(f10, f11);
        }
    }

    public void setFillViewport(boolean z9) {
        if (z9 != this.f3721q) {
            this.f3721q = z9;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z9) {
        this.C.n(z9);
    }

    public void setOnScrollChangeListener(d dVar) {
        this.E = dVar;
    }

    public void setSmoothScrollingEnabled(boolean z9) {
        this.f3722r = z9;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return R(i10, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        T(0);
    }
}
