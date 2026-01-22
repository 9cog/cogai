package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g0;
import androidx.core.view.g3;
import androidx.core.view.v0;
import java.lang.ref.WeakReference;
import java.util.List;
import r4.g;
import r4.h;
import x0.n;
import x0.t;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    private static final int C = j.Widget_Design_AppBarLayout;
    private final float A;
    private Behavior B;

    /* renamed from: e  reason: collision with root package name */
    private int f7022e;

    /* renamed from: f  reason: collision with root package name */
    private int f7023f;

    /* renamed from: g  reason: collision with root package name */
    private int f7024g;

    /* renamed from: h  reason: collision with root package name */
    private int f7025h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f7026i;

    /* renamed from: j  reason: collision with root package name */
    private int f7027j;

    /* renamed from: k  reason: collision with root package name */
    private g3 f7028k;

    /* renamed from: l  reason: collision with root package name */
    private List<a> f7029l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f7030m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f7031n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f7032o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f7033p;

    /* renamed from: q  reason: collision with root package name */
    private int f7034q;

    /* renamed from: r  reason: collision with root package name */
    private WeakReference<View> f7035r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f7036s;

    /* renamed from: t  reason: collision with root package name */
    private ValueAnimator f7037t;

    /* renamed from: u  reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f7038u;

    /* renamed from: v  reason: collision with root package name */
    private final long f7039v;

    /* renamed from: w  reason: collision with root package name */
    private final TimeInterpolator f7040w;

    /* renamed from: x  reason: collision with root package name */
    private int[] f7041x;

    /* renamed from: y  reason: collision with root package name */
    private Drawable f7042y;

    /* renamed from: z  reason: collision with root package name */
    private Integer f7043z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends com.google.android.material.appbar.a<T> {

        /* renamed from: k  reason: collision with root package name */
        private int f7044k;

        /* renamed from: l  reason: collision with root package name */
        private int f7045l;

        /* renamed from: m  reason: collision with root package name */
        private ValueAnimator f7046m;

        /* renamed from: n  reason: collision with root package name */
        private e f7047n;

        /* renamed from: o  reason: collision with root package name */
        private WeakReference<View> f7048o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f7049p;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f7050a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f7051b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f7050a = coordinatorLayout;
                this.f7051b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f7050a, this.f7051b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends androidx.core.view.a {
            b() {
            }

            @Override // androidx.core.view.a
            public void g(View view, n nVar) {
                super.g(view, nVar);
                nVar.B0(BaseBehavior.this.f7049p);
                nVar.j0(ScrollView.class.getName());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements t {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f7054a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f7055b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ View f7056c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f7057d;

            c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
                this.f7054a = coordinatorLayout;
                this.f7055b = appBarLayout;
                this.f7056c = view;
                this.f7057d = i10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // x0.t
            public boolean a(View view, t.a aVar) {
                BaseBehavior.this.q(this.f7054a, this.f7055b, this.f7056c, 0, this.f7057d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements t {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f7059a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f7060b;

            d(AppBarLayout appBarLayout, boolean z9) {
                this.f7059a = appBarLayout;
                this.f7060b = z9;
            }

            @Override // x0.t
            public boolean a(View view, t.a aVar) {
                this.f7059a.setExpanded(this.f7060b);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* loaded from: classes.dex */
        public static class e extends c1.a {
            public static final Parcelable.Creator<e> CREATOR = new a();

            /* renamed from: g  reason: collision with root package name */
            boolean f7062g;

            /* renamed from: h  reason: collision with root package name */
            boolean f7063h;

            /* renamed from: i  reason: collision with root package name */
            int f7064i;

            /* renamed from: j  reason: collision with root package name */
            float f7065j;

            /* renamed from: k  reason: collision with root package name */
            boolean f7066k;

            /* loaded from: classes.dex */
            class a implements Parcelable.ClassLoaderCreator<e> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public e createFromParcel(Parcel parcel) {
                    return new e(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b */
                public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new e(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c */
                public e[] newArray(int i10) {
                    return new e[i10];
                }
            }

            public e(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f7062g = parcel.readByte() != 0;
                this.f7063h = parcel.readByte() != 0;
                this.f7064i = parcel.readInt();
                this.f7065j = parcel.readFloat();
                this.f7066k = parcel.readByte() != 0;
            }

            public e(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // c1.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f7062g ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f7063h ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f7064i);
                parcel.writeFloat(this.f7065j);
                parcel.writeByte(this.f7066k ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private boolean T(CoordinatorLayout coordinatorLayout, T t9, View view) {
            boolean z9 = false;
            if (M() != (-t9.getTotalScrollRange())) {
                U(coordinatorLayout, t9, n.a.f16087q, false);
                z9 = true;
            }
            if (M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    U(coordinatorLayout, t9, n.a.f16088r, true);
                    return true;
                }
                int i10 = -t9.getDownNestedPreScrollRange();
                if (i10 != 0) {
                    v0.n0(coordinatorLayout, n.a.f16088r, null, new c(coordinatorLayout, t9, view, i10));
                    return true;
                }
            }
            return z9;
        }

        private void U(CoordinatorLayout coordinatorLayout, T t9, n.a aVar, boolean z9) {
            v0.n0(coordinatorLayout, aVar, null, new d(t9, z9));
        }

        private void V(CoordinatorLayout coordinatorLayout, T t9, int i10, float f10) {
            int abs = Math.abs(M() - i10);
            float abs2 = Math.abs(f10);
            W(coordinatorLayout, t9, i10, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / t9.getHeight()) + 1.0f) * 150.0f));
        }

        private void W(CoordinatorLayout coordinatorLayout, T t9, int i10, int i11) {
            int M = M();
            if (M == i10) {
                ValueAnimator valueAnimator = this.f7046m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f7046m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f7046m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f7046m = valueAnimator3;
                valueAnimator3.setInterpolator(y3.a.f16478e);
                this.f7046m.addUpdateListener(new a(coordinatorLayout, t9));
            } else {
                valueAnimator2.cancel();
            }
            this.f7046m.setDuration(Math.min(i11, 600));
            this.f7046m.setIntValues(M, i10);
            this.f7046m.start();
        }

        private int X(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        private boolean Z(CoordinatorLayout coordinatorLayout, T t9, View view) {
            return t9.i() && coordinatorLayout.getHeight() - view.getHeight() <= t9.getHeight();
        }

        private static boolean a0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        private boolean b0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((d) appBarLayout.getChildAt(i10).getLayoutParams()).f7069a != 0) {
                    return true;
                }
            }
            return false;
        }

        private View c0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof g0) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View d0(AppBarLayout appBarLayout, int i10) {
            int abs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int e0(T t9, int i10) {
            int childCount = t9.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t9.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                d dVar = (d) childAt.getLayoutParams();
                if (a0(dVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) dVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) dVar).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        private View f0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int i0(T t9, int i10) {
            int abs = Math.abs(i10);
            int childCount = t9.getChildCount();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    break;
                }
                View childAt = t9.getChildAt(i12);
                d dVar = (d) childAt.getLayoutParams();
                Interpolator d10 = dVar.d();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i12++;
                } else if (d10 != null) {
                    int c10 = dVar.c();
                    if ((c10 & 1) != 0) {
                        i11 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                        if ((c10 & 2) != 0) {
                            i11 -= v0.E(childAt);
                        }
                    }
                    if (v0.A(childAt)) {
                        i11 -= t9.getTopInset();
                    }
                    if (i11 > 0) {
                        float f10 = i11;
                        return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * d10.getInterpolation((abs - childAt.getTop()) / f10)));
                    }
                }
            }
            return i10;
        }

        private boolean v0(CoordinatorLayout coordinatorLayout, T t9) {
            List<View> m10 = coordinatorLayout.m(t9);
            int size = m10.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.c f10 = ((CoordinatorLayout.f) m10.get(i10).getLayoutParams()).f();
                if (f10 instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) f10).K() != 0;
                }
            }
            return false;
        }

        private void w0(CoordinatorLayout coordinatorLayout, T t9) {
            int topInset = t9.getTopInset() + t9.getPaddingTop();
            int M = M() - topInset;
            int e02 = e0(t9, M);
            if (e02 >= 0) {
                View childAt = t9.getChildAt(e02);
                d dVar = (d) childAt.getLayoutParams();
                int c10 = dVar.c();
                if ((c10 & 17) == 17) {
                    int i10 = -childAt.getTop();
                    int i11 = -childAt.getBottom();
                    if (e02 == 0 && v0.A(t9) && v0.A(childAt)) {
                        i10 -= t9.getTopInset();
                    }
                    if (a0(c10, 2)) {
                        i11 += v0.E(childAt);
                    } else if (a0(c10, 5)) {
                        int E = v0.E(childAt) + i11;
                        if (M < E) {
                            i10 = E;
                        } else {
                            i11 = E;
                        }
                    }
                    if (a0(c10, 32)) {
                        i10 += ((LinearLayout.LayoutParams) dVar).topMargin;
                        i11 -= ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    }
                    V(coordinatorLayout, t9, u0.a.c(X(M, i11, i10) + topInset, -t9.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void x0(CoordinatorLayout coordinatorLayout, T t9) {
            View f02;
            v0.l0(coordinatorLayout, n.a.f16087q.b());
            v0.l0(coordinatorLayout, n.a.f16088r.b());
            if (t9.getTotalScrollRange() == 0 || (f02 = f0(coordinatorLayout)) == null || !b0(t9)) {
                return;
            }
            if (!v0.P(coordinatorLayout)) {
                v0.r0(coordinatorLayout, new b());
            }
            this.f7049p = T(coordinatorLayout, t9, f02);
        }

        private void y0(CoordinatorLayout coordinatorLayout, T t9, int i10, int i11, boolean z9) {
            View d02 = d0(t9, i10);
            boolean z10 = false;
            if (d02 != null) {
                int c10 = ((d) d02.getLayoutParams()).c();
                if ((c10 & 1) != 0) {
                    int E = v0.E(d02);
                    if (i11 <= 0 || (c10 & 12) == 0 ? !((c10 & 2) == 0 || (-i10) < (d02.getBottom() - E) - t9.getTopInset()) : (-i10) >= (d02.getBottom() - E) - t9.getTopInset()) {
                        z10 = true;
                    }
                }
            }
            if (t9.k()) {
                z10 = t9.u(c0(coordinatorLayout));
            }
            boolean r9 = t9.r(z10);
            if (z9 || (r9 && v0(coordinatorLayout, t9))) {
                if (t9.getBackground() != null) {
                    t9.getBackground().jumpToCurrentState();
                }
                if (Build.VERSION.SDK_INT >= 23 && t9.getForeground() != null) {
                    t9.getForeground().jumpToCurrentState();
                }
                if (t9.getStateListAnimator() != null) {
                    t9.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // com.google.android.material.appbar.a
        int M() {
            return E() + this.f7044k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* renamed from: Y */
        public boolean H(T t9) {
            WeakReference<View> weakReference = this.f7048o;
            if (weakReference != null) {
                View view = weakReference.get();
                return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* renamed from: g0 */
        public int K(T t9) {
            return (-t9.getDownNestedScrollRange()) + t9.getTopInset();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* renamed from: h0 */
        public int L(T t9) {
            return t9.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* renamed from: j0 */
        public void N(CoordinatorLayout coordinatorLayout, T t9) {
            w0(coordinatorLayout, t9);
            if (t9.k()) {
                t9.r(t9.u(c0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: k0 */
        public boolean l(CoordinatorLayout coordinatorLayout, T t9, int i10) {
            int i11;
            boolean l10 = super.l(coordinatorLayout, t9, i10);
            int pendingAction = t9.getPendingAction();
            e eVar = this.f7047n;
            if (eVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z9 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        i11 = -t9.getUpNestedPreScrollRange();
                        if (z9) {
                            V(coordinatorLayout, t9, i11, 0.0f);
                        }
                        P(coordinatorLayout, t9, i11);
                    } else if ((pendingAction & 1) != 0) {
                        if (z9) {
                            V(coordinatorLayout, t9, 0, 0.0f);
                        }
                        P(coordinatorLayout, t9, 0);
                    }
                }
            } else if (eVar.f7062g) {
                i11 = -t9.getTotalScrollRange();
                P(coordinatorLayout, t9, i11);
            } else {
                if (!eVar.f7063h) {
                    View childAt = t9.getChildAt(eVar.f7064i);
                    P(coordinatorLayout, t9, (-childAt.getBottom()) + (this.f7047n.f7066k ? v0.E(childAt) + t9.getTopInset() : Math.round(childAt.getHeight() * this.f7047n.f7065j)));
                }
                P(coordinatorLayout, t9, 0);
            }
            t9.n();
            this.f7047n = null;
            G(u0.a.c(E(), -t9.getTotalScrollRange(), 0));
            y0(coordinatorLayout, t9, E(), 0, true);
            t9.m(E());
            x0(coordinatorLayout, t9);
            return l10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: l0 */
        public boolean m(CoordinatorLayout coordinatorLayout, T t9, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t9.getLayoutParams())).height == -2) {
                coordinatorLayout.D(t9, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
                return true;
            }
            return super.m(coordinatorLayout, t9, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: m0 */
        public void q(CoordinatorLayout coordinatorLayout, T t9, View view, int i10, int i11, int[] iArr, int i12) {
            int i13;
            int i14;
            if (i11 != 0) {
                if (i11 < 0) {
                    int i15 = -t9.getTotalScrollRange();
                    i13 = i15;
                    i14 = t9.getDownNestedPreScrollRange() + i15;
                } else {
                    i13 = -t9.getUpNestedPreScrollRange();
                    i14 = 0;
                }
                if (i13 != i14) {
                    iArr[1] = O(coordinatorLayout, t9, i11, i13, i14);
                }
            }
            if (t9.k()) {
                t9.r(t9.u(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: n0 */
        public void t(CoordinatorLayout coordinatorLayout, T t9, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            if (i13 < 0) {
                iArr[1] = O(coordinatorLayout, t9, i13, -t9.getDownNestedScrollRange(), 0);
            }
            if (i13 == 0) {
                x0(coordinatorLayout, t9);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: o0 */
        public void x(CoordinatorLayout coordinatorLayout, T t9, Parcelable parcelable) {
            if (parcelable instanceof e) {
                s0((e) parcelable, true);
                super.x(coordinatorLayout, t9, this.f7047n.a());
                return;
            }
            super.x(coordinatorLayout, t9, parcelable);
            this.f7047n = null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: p0 */
        public Parcelable y(CoordinatorLayout coordinatorLayout, T t9) {
            Parcelable y9 = super.y(coordinatorLayout, t9);
            e t02 = t0(y9, t9);
            return t02 == null ? y9 : t02;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: q0 */
        public boolean A(CoordinatorLayout coordinatorLayout, T t9, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z9 = (i10 & 2) != 0 && (t9.k() || Z(coordinatorLayout, t9, view));
            if (z9 && (valueAnimator = this.f7046m) != null) {
                valueAnimator.cancel();
            }
            this.f7048o = null;
            this.f7045l = i11;
            return z9;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: r0 */
        public void C(CoordinatorLayout coordinatorLayout, T t9, View view, int i10) {
            if (this.f7045l == 0 || i10 == 1) {
                w0(coordinatorLayout, t9);
                if (t9.k()) {
                    t9.r(t9.u(view));
                }
            }
            this.f7048o = new WeakReference<>(view);
        }

        void s0(e eVar, boolean z9) {
            if (this.f7047n == null || z9) {
                this.f7047n = eVar;
            }
        }

        e t0(Parcelable parcelable, T t9) {
            int E = E();
            int childCount = t9.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t9.getChildAt(i10);
                int bottom = childAt.getBottom() + E;
                if (childAt.getTop() + E <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = c1.a.f5810f;
                    }
                    e eVar = new e(parcelable);
                    boolean z9 = E == 0;
                    eVar.f7063h = z9;
                    eVar.f7062g = !z9 && (-E) >= t9.getTotalScrollRange();
                    eVar.f7064i = i10;
                    eVar.f7066k = bottom == v0.E(childAt) + t9.getTopInset();
                    eVar.f7065j = bottom / childAt.getHeight();
                    return eVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.a
        /* renamed from: u0 */
        public int Q(CoordinatorLayout coordinatorLayout, T t9, int i10, int i11, int i12) {
            int M = M();
            int i13 = 0;
            if (i11 == 0 || M < i11 || M > i12) {
                this.f7044k = 0;
            } else {
                int c10 = u0.a.c(i10, i11, i12);
                if (M != c10) {
                    int i02 = t9.g() ? i0(t9, c10) : c10;
                    boolean G = G(i02);
                    int i14 = M - c10;
                    this.f7044k = c10 - i02;
                    if (G) {
                        while (i13 < t9.getChildCount()) {
                            d dVar = (d) t9.getChildAt(i13).getLayoutParams();
                            b b10 = dVar.b();
                            if (b10 != null && (dVar.c() & 1) != 0) {
                                b10.a(t9, t9.getChildAt(i13), E());
                            }
                            i13++;
                        }
                    }
                    if (!G && t9.g()) {
                        coordinatorLayout.f(t9);
                    }
                    t9.m(E());
                    y0(coordinatorLayout, t9, c10, c10 < M ? -1 : 1, false);
                    i13 = i14;
                }
            }
            x0(coordinatorLayout, t9);
            return i13;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.a, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ boolean G(int i10) {
            return super.G(i10);
        }

        @Override // com.google.android.material.appbar.a, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean k0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.l(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean l0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.m(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.q(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void n0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void o0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable p0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean q0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void r0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.C(coordinatorLayout, appBarLayout, view, i10);
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends com.google.android.material.appbar.b {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f16193i4);
            O(obtainStyledAttributes.getDimensionPixelSize(k.f16201j4, 0));
            obtainStyledAttributes.recycle();
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (f10 instanceof BaseBehavior) {
                return ((BaseBehavior) f10).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (f10 instanceof BaseBehavior) {
                v0.c0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) f10).f7044k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.k()) {
                    appBarLayout.r(appBarLayout.u(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.b
        float J(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int R = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + R > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (R / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.b
        int L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.b
        /* renamed from: Q */
        public AppBarLayout H(List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                v0.l0(coordinatorLayout, n.a.f16087q.b());
                v0.l0(coordinatorLayout, n.a.f16088r.b());
                v0.r0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.l(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.b, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.m(coordinatorLayout, view, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z9) {
            AppBarLayout H = H(coordinatorLayout.l(view));
            if (H != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f7089d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    H.o(false, !z9);
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface a<T extends AppBarLayout> {
        void a(T t9, int i10);
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract void a(AppBarLayout appBarLayout, View view, float f10);
    }

    /* loaded from: classes.dex */
    public static class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f7067a = new Rect();

        /* renamed from: b  reason: collision with root package name */
        private final Rect f7068b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, View view, float f10) {
            b(this.f7067a, appBarLayout, view);
            float abs = this.f7067a.top - Math.abs(f10);
            if (abs > 0.0f) {
                v0.y0(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float b10 = 1.0f - u0.a.b(Math.abs(abs / this.f7067a.height()), 0.0f, 1.0f);
            float height = (-abs) - ((this.f7067a.height() * 0.3f) * (1.0f - (b10 * b10)));
            view.setTranslationY(height);
            view.getDrawingRect(this.f7068b);
            this.f7068b.offset(0, (int) (-height));
            v0.y0(view, this.f7068b);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends LinearLayout.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        int f7069a;

        /* renamed from: b  reason: collision with root package name */
        private b f7070b;

        /* renamed from: c  reason: collision with root package name */
        Interpolator f7071c;

        public d(int i10, int i11) {
            super(i10, i11);
            this.f7069a = 1;
        }

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7069a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f16220m);
            this.f7069a = obtainStyledAttributes.getInt(k.f16236o, 0);
            f(obtainStyledAttributes.getInt(k.f16228n, 0));
            int i10 = k.f16244p;
            if (obtainStyledAttributes.hasValue(i10)) {
                this.f7071c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i10, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7069a = 1;
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7069a = 1;
        }

        public d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7069a = 1;
        }

        private b a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new c();
        }

        public b b() {
            return this.f7070b;
        }

        public int c() {
            return this.f7069a;
        }

        public Interpolator d() {
            return this.f7071c;
        }

        boolean e() {
            int i10 = this.f7069a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        public void f(int i10) {
            this.f7070b = a(i10);
        }

        public void g(int i10) {
            this.f7069a = i10;
        }
    }

    private void a() {
        WeakReference<View> weakReference = this.f7035r;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f7035r = null;
    }

    private Integer b() {
        int defaultColor;
        Drawable drawable = this.f7042y;
        if (drawable instanceof g) {
            defaultColor = ((g) drawable).y();
        } else {
            ColorStateList f10 = i4.c.f(drawable);
            if (f10 == null) {
                return null;
            }
            defaultColor = f10.getDefaultColor();
        }
        return Integer.valueOf(defaultColor);
    }

    private View c(View view) {
        int i10;
        if (this.f7035r == null && (i10 = this.f7034q) != -1) {
            View findViewById = view != null ? view.findViewById(i10) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f7034q);
            }
            if (findViewById != null) {
                this.f7035r = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f7035r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean h() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((d) getChildAt(i10).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void j() {
        Behavior behavior = this.B;
        BaseBehavior.e t02 = (behavior == null || this.f7023f == -1 || this.f7027j != 0) ? null : behavior.t0(c1.a.f5810f, this);
        this.f7023f = -1;
        this.f7024g = -1;
        this.f7025h = -1;
        if (t02 != null) {
            this.B.s0(t02, false);
        }
    }

    private boolean l() {
        return getBackground() instanceof g;
    }

    private void p(boolean z9, boolean z10, boolean z11) {
        this.f7027j = (z9 ? 1 : 2) | (z10 ? 4 : 0) | (z11 ? 8 : 0);
        requestLayout();
    }

    private boolean q(boolean z9) {
        if (this.f7031n != z9) {
            this.f7031n = z9;
            refreshDrawableState();
            return true;
        }
        return false;
    }

    private boolean t() {
        return this.f7042y != null && getTopInset() > 0;
    }

    private boolean v() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            return (childAt.getVisibility() == 8 || v0.A(childAt)) ? false : true;
        }
        return false;
    }

    private void w(float f10, float f11) {
        ValueAnimator valueAnimator = this.f7037t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f10, f11);
        this.f7037t = ofFloat;
        ofFloat.setDuration(this.f7039v);
        this.f7037t.setInterpolator(this.f7040w);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f7038u;
        if (animatorUpdateListener != null) {
            this.f7037t.addUpdateListener(animatorUpdateListener);
        }
        this.f7037t.start();
    }

    private void x() {
        setWillNotDraw(!t());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: d */
    public d generateDefaultLayoutParams() {
        return new d(-1, -2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (t()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f7022e);
            this.f7042y.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7042y;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e */
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f */
    public d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new d((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    boolean g() {
        return this.f7026i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.B = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int i10;
        int E;
        int i11 = this.f7024g;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = dVar.f7069a;
                if ((i13 & 5) == 5) {
                    int i14 = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    if ((i13 & 8) != 0) {
                        E = v0.E(childAt);
                    } else if ((i13 & 2) != 0) {
                        E = measuredHeight - v0.E(childAt);
                    } else {
                        i10 = i14 + measuredHeight;
                        if (childCount == 0 && v0.A(childAt)) {
                            i10 = Math.min(i10, measuredHeight - getTopInset());
                        }
                        i12 += i10;
                    }
                    i10 = i14 + E;
                    if (childCount == 0) {
                        i10 = Math.min(i10, measuredHeight - getTopInset());
                    }
                    i12 += i10;
                } else if (i12 > 0) {
                    break;
                }
            }
        }
        int max = Math.max(0, i12);
        this.f7024g = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i10 = this.f7025h;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                int i13 = dVar.f7069a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight;
                if ((i13 & 2) != 0) {
                    i12 -= v0.E(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f7025h = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f7034q;
    }

    public g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof g) {
            return (g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int E = v0.E(this);
        if (E == 0) {
            int childCount = getChildCount();
            E = childCount >= 1 ? v0.E(getChildAt(childCount - 1)) : 0;
            if (E == 0) {
                return getHeight() / 3;
            }
        }
        return (E * 2) + topInset;
    }

    int getPendingAction() {
        return this.f7027j;
    }

    public Drawable getStatusBarForeground() {
        return this.f7042y;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        g3 g3Var = this.f7028k;
        if (g3Var != null) {
            return g3Var.k();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f7023f;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = dVar.f7069a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                if (i11 == 0 && v0.A(childAt)) {
                    i12 -= getTopInset();
                }
                if ((i13 & 2) != 0) {
                    i12 -= v0.E(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f7023f = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean i() {
        return getTotalScrollRange() != 0;
    }

    public boolean k() {
        return this.f7033p;
    }

    void m(int i10) {
        this.f7022e = i10;
        if (!willNotDraw()) {
            v0.i0(this);
        }
        List<a> list = this.f7029l;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = this.f7029l.get(i11);
                if (aVar != null) {
                    aVar.a(this, i10);
                }
            }
        }
    }

    void n() {
        this.f7027j = 0;
    }

    public void o(boolean z9, boolean z10) {
        p(z9, z10, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        if (this.f7041x == null) {
            this.f7041x = new int[4];
        }
        int[] iArr = this.f7041x;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z9 = this.f7031n;
        int i11 = x3.b.state_liftable;
        if (!z9) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z9 && this.f7032o) ? x3.b.state_lifted : -x3.b.state_lifted;
        int i12 = x3.b.state_collapsible;
        if (!z9) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z9 && this.f7032o) ? x3.b.state_collapsed : -x3.b.state_collapsed;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        boolean z10 = true;
        if (v0.A(this) && v()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                v0.c0(getChildAt(childCount), topInset);
            }
        }
        j();
        this.f7026i = false;
        int childCount2 = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 >= childCount2) {
                break;
            } else if (((d) getChildAt(i14).getLayoutParams()).d() != null) {
                this.f7026i = true;
                break;
            } else {
                i14++;
            }
        }
        Drawable drawable = this.f7042y;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f7030m) {
            return;
        }
        if (!this.f7033p && !h()) {
            z10 = false;
        }
        q(z10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && v0.A(this) && v()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = u0.a.c(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        j();
    }

    boolean r(boolean z9) {
        return s(z9, !this.f7030m);
    }

    boolean s(boolean z9, boolean z10) {
        if (!z10 || this.f7032o == z9) {
            return false;
        }
        this.f7032o = z9;
        refreshDrawableState();
        if (l()) {
            if (this.f7036s) {
                w(z9 ? 0.0f : 1.0f, z9 ? 1.0f : 0.0f);
                return true;
            } else if (this.f7033p) {
                w(z9 ? 0.0f : this.A, z9 ? this.A : 0.0f);
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setExpanded(boolean z9) {
        o(z9, v0.V(this));
    }

    public void setLiftOnScroll(boolean z9) {
        this.f7033p = z9;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f7034q = -1;
        if (view == null) {
            a();
        } else {
            this.f7035r = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f7034q = i10;
        a();
    }

    public void setLiftableOverrideEnabled(boolean z9) {
        this.f7030m = z9;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f7042y;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f7042y = drawable != null ? drawable.mutate() : null;
            this.f7043z = b();
            Drawable drawable3 = this.f7042y;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f7042y.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.m(this.f7042y, v0.D(this));
                this.f7042y.setVisible(getVisibility() == 0, false);
                this.f7042y.setCallback(this);
            }
            x();
            v0.i0(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(i.a.b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        e.a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z9 = i10 == 0;
        Drawable drawable = this.f7042y;
        if (drawable != null) {
            drawable.setVisible(z9, false);
        }
    }

    boolean u(View view) {
        View c10 = c(view);
        if (c10 != null) {
            view = c10;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7042y;
    }
}
