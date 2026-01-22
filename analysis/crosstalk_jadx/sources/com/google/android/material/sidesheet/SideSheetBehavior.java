package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import com.google.android.material.sidesheet.SideSheetBehavior;
import d1.c;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import r4.k;
import x0.n;
import x0.t;
import x3.i;
import x3.j;
/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    private d f7796a;

    /* renamed from: b  reason: collision with root package name */
    private float f7797b;

    /* renamed from: c  reason: collision with root package name */
    private r4.g f7798c;

    /* renamed from: d  reason: collision with root package name */
    private ColorStateList f7799d;

    /* renamed from: e  reason: collision with root package name */
    private k f7800e;

    /* renamed from: f  reason: collision with root package name */
    private final SideSheetBehavior<V>.c f7801f;

    /* renamed from: g  reason: collision with root package name */
    private float f7802g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7803h;

    /* renamed from: i  reason: collision with root package name */
    private int f7804i;

    /* renamed from: j  reason: collision with root package name */
    private int f7805j;

    /* renamed from: k  reason: collision with root package name */
    private d1.c f7806k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f7807l;

    /* renamed from: m  reason: collision with root package name */
    private float f7808m;

    /* renamed from: n  reason: collision with root package name */
    private int f7809n;

    /* renamed from: o  reason: collision with root package name */
    private int f7810o;

    /* renamed from: p  reason: collision with root package name */
    private int f7811p;

    /* renamed from: q  reason: collision with root package name */
    private int f7812q;

    /* renamed from: r  reason: collision with root package name */
    private WeakReference<V> f7813r;

    /* renamed from: s  reason: collision with root package name */
    private WeakReference<View> f7814s;

    /* renamed from: t  reason: collision with root package name */
    private int f7815t;

    /* renamed from: u  reason: collision with root package name */
    private VelocityTracker f7816u;

    /* renamed from: v  reason: collision with root package name */
    private m4.d f7817v;

    /* renamed from: w  reason: collision with root package name */
    private int f7818w;

    /* renamed from: x  reason: collision with root package name */
    private final Set<g> f7819x;

    /* renamed from: y  reason: collision with root package name */
    private final c.AbstractC0108c f7820y;

    /* renamed from: z  reason: collision with root package name */
    private static final int f7795z = i.side_sheet_accessibility_pane_title;
    private static final int A = j.Widget_Material3_SideSheet;

    /* loaded from: classes.dex */
    class a extends c.AbstractC0108c {
        a() {
        }

        @Override // d1.c.AbstractC0108c
        public int a(View view, int i10, int i11) {
            return u0.a.c(i10, SideSheetBehavior.this.f7796a.f(), SideSheetBehavior.this.f7796a.e());
        }

        @Override // d1.c.AbstractC0108c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // d1.c.AbstractC0108c
        public int d(View view) {
            return SideSheetBehavior.this.f7809n + SideSheetBehavior.this.d0();
        }

        @Override // d1.c.AbstractC0108c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f7803h) {
                SideSheetBehavior.this.B0(1);
            }
        }

        @Override // d1.c.AbstractC0108c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View Z = SideSheetBehavior.this.Z();
            if (Z != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) Z.getLayoutParams()) != null) {
                SideSheetBehavior.this.f7796a.n(marginLayoutParams, view.getLeft(), view.getRight());
                Z.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.V(view, i10);
        }

        @Override // d1.c.AbstractC0108c
        public void l(View view, float f10, float f11) {
            int R = SideSheetBehavior.this.R(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.G0(view, R, sideSheetBehavior.F0());
        }

        @Override // d1.c.AbstractC0108c
        public boolean m(View view, int i10) {
            return (SideSheetBehavior.this.f7804i == 1 || SideSheetBehavior.this.f7813r == null || SideSheetBehavior.this.f7813r.get() != view) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class b extends c1.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        final int f7822g;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7822g = parcel.readInt();
        }

        public b(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f7822g = ((SideSheetBehavior) sideSheetBehavior).f7804i;
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7822g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        private int f7823a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7824b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f7825c = new Runnable() { // from class: com.google.android.material.sidesheet.f
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.this.c();
            }
        };

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            this.f7824b = false;
            if (SideSheetBehavior.this.f7806k != null && SideSheetBehavior.this.f7806k.k(true)) {
                b(this.f7823a);
            } else if (SideSheetBehavior.this.f7804i == 2) {
                SideSheetBehavior.this.B0(this.f7823a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f7813r == null || SideSheetBehavior.this.f7813r.get() == null) {
                return;
            }
            this.f7823a = i10;
            if (this.f7824b) {
                return;
            }
            v0.j0((View) SideSheetBehavior.this.f7813r.get(), this.f7825c);
            this.f7824b = true;
        }
    }

    public SideSheetBehavior() {
        this.f7801f = new c();
        this.f7803h = true;
        this.f7804i = 5;
        this.f7805j = 5;
        this.f7808m = 0.1f;
        this.f7815t = -1;
        this.f7819x = new LinkedHashSet();
        this.f7820y = new a();
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7801f = new c();
        this.f7803h = true;
        this.f7804i = 5;
        this.f7805j = 5;
        this.f7808m = 0.1f;
        this.f7815t = -1;
        this.f7819x = new LinkedHashSet();
        this.f7820y = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x3.k.f16321y4);
        int i10 = x3.k.A4;
        if (obtainStyledAttributes.hasValue(i10)) {
            this.f7799d = o4.c.a(context, obtainStyledAttributes, i10);
        }
        if (obtainStyledAttributes.hasValue(x3.k.D4)) {
            this.f7800e = k.e(context, attributeSet, 0, A).m();
        }
        int i11 = x3.k.C4;
        if (obtainStyledAttributes.hasValue(i11)) {
            w0(obtainStyledAttributes.getResourceId(i11, -1));
        }
        U(context);
        this.f7802g = obtainStyledAttributes.getDimension(x3.k.f16329z4, -1.0f);
        x0(obtainStyledAttributes.getBoolean(x3.k.B4, true));
        obtainStyledAttributes.recycle();
        this.f7797b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private boolean C0() {
        return this.f7806k != null && (this.f7803h || this.f7804i == 1);
    }

    private boolean E0(V v9) {
        return (v9.isShown() || v0.q(v9) != null) && this.f7803h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(View view, int i10, boolean z9) {
        if (!p0(view, i10, z9)) {
            B0(i10);
            return;
        }
        B0(2);
        this.f7801f.b(i10);
    }

    private void H0() {
        V v9;
        WeakReference<V> weakReference = this.f7813r;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        v0.l0(v9, 262144);
        v0.l0(v9, 1048576);
        if (this.f7804i != 5) {
            t0(v9, n.a.f16095y, 5);
        }
        if (this.f7804i != 3) {
            t0(v9, n.a.f16093w, 3);
        }
    }

    private void I0(k kVar) {
        r4.g gVar = this.f7798c;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
    }

    private void J0(View view) {
        int i10 = this.f7804i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int P(int i10, V v9) {
        int i11 = this.f7804i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f7796a.g(v9);
        }
        if (i11 != 3) {
            if (i11 == 5) {
                return this.f7796a.d();
            }
            throw new IllegalStateException("Unexpected value: " + this.f7804i);
        }
        return 0;
    }

    private float Q(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int R(View view, float f10, float f11) {
        if (!n0(f10)) {
            if (D0(view, f10)) {
                if (this.f7796a.l(f10, f11) || this.f7796a.k(view)) {
                    return 5;
                }
            } else if (f10 != 0.0f && e.a(f10, f11)) {
                return 5;
            } else {
                int left = view.getLeft();
                if (Math.abs(left - a0()) >= Math.abs(left - this.f7796a.d())) {
                    return 5;
                }
            }
        }
        return 3;
    }

    private void S() {
        WeakReference<View> weakReference = this.f7814s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f7814s = null;
    }

    private t T(final int i10) {
        return new t() { // from class: s4.a
            @Override // x0.t
            public final boolean a(View view, t.a aVar) {
                boolean q02;
                q02 = SideSheetBehavior.this.q0(i10, view, aVar);
                return q02;
            }
        };
    }

    private void U(Context context) {
        if (this.f7800e == null) {
            return;
        }
        r4.g gVar = new r4.g(this.f7800e);
        this.f7798c = gVar;
        gVar.O(context);
        ColorStateList colorStateList = this.f7799d;
        if (colorStateList != null) {
            this.f7798c.Y(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842801, typedValue, true);
        this.f7798c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(View view, int i10) {
        if (this.f7819x.isEmpty()) {
            return;
        }
        float b10 = this.f7796a.b(i10);
        for (g gVar : this.f7819x) {
            gVar.b(view, b10);
        }
    }

    private void W(View view) {
        if (v0.q(view) == null) {
            v0.u0(view, view.getResources().getString(f7795z));
        }
    }

    private int X(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i12 = Math.min(size, i12);
            }
            return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
    }

    private CoordinatorLayout.f j0() {
        V v9;
        WeakReference<V> weakReference = this.f7813r;
        if (weakReference == null || (v9 = weakReference.get()) == null || !(v9.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) v9.getLayoutParams();
    }

    private boolean k0() {
        CoordinatorLayout.f j02 = j0();
        return j02 != null && ((ViewGroup.MarginLayoutParams) j02).leftMargin > 0;
    }

    private boolean l0() {
        CoordinatorLayout.f j02 = j0();
        return j02 != null && ((ViewGroup.MarginLayoutParams) j02).rightMargin > 0;
    }

    private boolean m0(MotionEvent motionEvent) {
        return C0() && Q((float) this.f7818w, motionEvent.getX()) > ((float) this.f7806k.u());
    }

    private boolean n0(float f10) {
        return this.f7796a.j(f10);
    }

    private boolean o0(V v9) {
        ViewParent parent = v9.getParent();
        return parent != null && parent.isLayoutRequested() && v0.U(v9);
    }

    private boolean p0(View view, int i10, boolean z9) {
        int e02 = e0(i10);
        d1.c i02 = i0();
        return i02 != null && (!z9 ? !i02.H(view, e02, view.getTop()) : !i02.F(e02, view.getTop()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q0(int i10, View view, t.a aVar) {
        A0(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(int i10) {
        V v9 = this.f7813r.get();
        if (v9 != null) {
            G0(v9, i10, false);
        }
    }

    private void s0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View findViewById;
        if (this.f7814s != null || (i10 = this.f7815t) == -1 || (findViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f7814s = new WeakReference<>(findViewById);
    }

    private void t0(V v9, n.a aVar, int i10) {
        v0.n0(v9, aVar, null, T(i10));
    }

    private void u0() {
        VelocityTracker velocityTracker = this.f7816u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7816u = null;
        }
    }

    private void v0(V v9, Runnable runnable) {
        if (o0(v9)) {
            v9.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void y0(int i10) {
        d dVar = this.f7796a;
        if (dVar == null || dVar.i() != i10) {
            if (i10 == 0) {
                this.f7796a = new com.google.android.material.sidesheet.b(this);
                if (this.f7800e == null || l0()) {
                    return;
                }
                k.b v9 = this.f7800e.v();
                v9.E(0.0f).w(0.0f);
                I0(v9.m());
            } else if (i10 == 1) {
                this.f7796a = new com.google.android.material.sidesheet.a(this);
                if (this.f7800e == null || k0()) {
                    return;
                }
                k.b v10 = this.f7800e.v();
                v10.A(0.0f).s(0.0f);
                I0(v10.m());
            } else {
                throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
            }
        }
    }

    private void z0(V v9, int i10) {
        y0(androidx.core.view.i.b(((CoordinatorLayout.f) v9.getLayoutParams()).f3066c, i10) == 3 ? 1 : 0);
    }

    public void A0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference<V> weakReference = this.f7813r;
        if (weakReference == null || weakReference.get() == null) {
            B0(i10);
        } else {
            v0(this.f7813r.get(), new Runnable() { // from class: s4.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.this.r0(i10);
                }
            });
        }
    }

    void B0(int i10) {
        V v9;
        if (this.f7804i == i10) {
            return;
        }
        this.f7804i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f7805j = i10;
        }
        WeakReference<V> weakReference = this.f7813r;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        J0(v9);
        for (g gVar : this.f7819x) {
            gVar.a(v9, i10);
        }
        H0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (v9.isShown()) {
            int actionMasked = motionEvent.getActionMasked();
            if (this.f7804i == 1 && actionMasked == 0) {
                return true;
            }
            if (C0()) {
                this.f7806k.z(motionEvent);
            }
            if (actionMasked == 0) {
                u0();
            }
            if (this.f7816u == null) {
                this.f7816u = VelocityTracker.obtain();
            }
            this.f7816u.addMovement(motionEvent);
            if (C0() && actionMasked == 2 && !this.f7807l && m0(motionEvent)) {
                this.f7806k.b(v9, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            return !this.f7807l;
        }
        return false;
    }

    boolean D0(View view, float f10) {
        return this.f7796a.m(view, f10);
    }

    public boolean F0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int Y() {
        return this.f7809n;
    }

    public View Z() {
        WeakReference<View> weakReference = this.f7814s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int a0() {
        return this.f7796a.c();
    }

    public float b0() {
        return this.f7808m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c0() {
        return 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d0() {
        return this.f7812q;
    }

    int e0(int i10) {
        if (i10 != 3) {
            if (i10 == 5) {
                return this.f7796a.d();
            }
            throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
        }
        return a0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f0() {
        return this.f7811p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f7813r = null;
        this.f7806k = null;
        this.f7817v = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g0() {
        return this.f7810o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h0() {
        return 500;
    }

    d1.c i0() {
        return this.f7806k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f7813r = null;
        this.f7806k = null;
        this.f7817v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        d1.c cVar;
        if (!E0(v9)) {
            this.f7807l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            u0();
        }
        if (this.f7816u == null) {
            this.f7816u = VelocityTracker.obtain();
        }
        this.f7816u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f7818w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f7807l) {
            this.f7807l = false;
            return false;
        }
        return (this.f7807l || (cVar = this.f7806k) == null || !cVar.G(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        if (v0.A(coordinatorLayout) && !v0.A(v9)) {
            v9.setFitsSystemWindows(true);
        }
        if (this.f7813r == null) {
            this.f7813r = new WeakReference<>(v9);
            this.f7817v = new m4.d(v9);
            r4.g gVar = this.f7798c;
            if (gVar != null) {
                v0.v0(v9, gVar);
                r4.g gVar2 = this.f7798c;
                float f10 = this.f7802g;
                if (f10 == -1.0f) {
                    f10 = v0.x(v9);
                }
                gVar2.X(f10);
            } else {
                ColorStateList colorStateList = this.f7799d;
                if (colorStateList != null) {
                    v0.w0(v9, colorStateList);
                }
            }
            J0(v9);
            H0();
            if (v0.B(v9) == 0) {
                v0.B0(v9, 1);
            }
            W(v9);
        }
        z0(v9, i10);
        if (this.f7806k == null) {
            this.f7806k = d1.c.m(coordinatorLayout, this.f7820y);
        }
        int g10 = this.f7796a.g(v9);
        coordinatorLayout.C(v9, i10);
        this.f7810o = coordinatorLayout.getWidth();
        this.f7811p = this.f7796a.h(coordinatorLayout);
        this.f7809n = v9.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v9.getLayoutParams();
        this.f7812q = marginLayoutParams != null ? this.f7796a.a(marginLayoutParams) : 0;
        v0.b0(v9, P(g10, v9));
        s0(coordinatorLayout);
        for (g gVar3 : this.f7819x) {
            if (gVar3 instanceof g) {
                gVar3.c(v9);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v9.getLayoutParams();
        v9.measure(X(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), X(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    public void w0(int i10) {
        this.f7815t = i10;
        S();
        WeakReference<V> weakReference = this.f7813r;
        if (weakReference != null) {
            V v9 = weakReference.get();
            if (i10 == -1 || !v0.V(v9)) {
                return;
            }
            v9.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        b bVar = (b) parcelable;
        if (bVar.a() != null) {
            super.x(coordinatorLayout, v9, bVar.a());
        }
        int i10 = bVar.f7822g;
        i10 = (i10 == 1 || i10 == 2) ? 5 : 5;
        this.f7804i = i10;
        this.f7805j = i10;
    }

    public void x0(boolean z9) {
        this.f7803h = z9;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v9) {
        return new b(super.y(coordinatorLayout, v9), (SideSheetBehavior<?>) this);
    }
}
