package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g3;
import androidx.core.view.v0;
import com.google.android.material.internal.s;
import d1.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import r4.k;
import x0.n;
import x0.t;
import x3.i;
import x3.j;
/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: i0  reason: collision with root package name */
    private static final int f7189i0 = j.Widget_Design_BottomSheet_Modal;
    private boolean A;
    private final BottomSheetBehavior<V>.h B;
    private ValueAnimator C;
    int D;
    int E;
    int F;
    float G;
    int H;
    float I;
    boolean J;
    private boolean K;
    private boolean L;
    int M;
    int N;
    d1.c O;
    private boolean P;
    private int Q;
    private boolean R;
    private float S;
    private int T;
    int U;
    int V;
    WeakReference<V> W;
    WeakReference<View> X;
    WeakReference<View> Y;
    private final ArrayList<f> Z;

    /* renamed from: a  reason: collision with root package name */
    private int f7190a;

    /* renamed from: a0  reason: collision with root package name */
    private VelocityTracker f7191a0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7192b;

    /* renamed from: b0  reason: collision with root package name */
    m4.b f7193b0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7194c;

    /* renamed from: c0  reason: collision with root package name */
    int f7195c0;

    /* renamed from: d  reason: collision with root package name */
    private float f7196d;

    /* renamed from: d0  reason: collision with root package name */
    private int f7197d0;

    /* renamed from: e  reason: collision with root package name */
    private int f7198e;

    /* renamed from: e0  reason: collision with root package name */
    boolean f7199e0;

    /* renamed from: f  reason: collision with root package name */
    private int f7200f;

    /* renamed from: f0  reason: collision with root package name */
    private Map<View, Integer> f7201f0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f7202g;

    /* renamed from: g0  reason: collision with root package name */
    final SparseIntArray f7203g0;

    /* renamed from: h  reason: collision with root package name */
    private int f7204h;

    /* renamed from: h0  reason: collision with root package name */
    private final c.AbstractC0108c f7205h0;

    /* renamed from: i  reason: collision with root package name */
    private int f7206i;

    /* renamed from: j  reason: collision with root package name */
    private r4.g f7207j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f7208k;

    /* renamed from: l  reason: collision with root package name */
    private int f7209l;

    /* renamed from: m  reason: collision with root package name */
    private int f7210m;

    /* renamed from: n  reason: collision with root package name */
    private int f7211n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f7212o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f7213p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f7214q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f7215r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f7216s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f7217t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f7218u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f7219v;

    /* renamed from: w  reason: collision with root package name */
    private int f7220w;

    /* renamed from: x  reason: collision with root package name */
    private int f7221x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f7222y;

    /* renamed from: z  reason: collision with root package name */
    private k f7223z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f7224e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f7225f;

        a(View view, int i10) {
            this.f7224e = view;
            this.f7225f = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.V0(this.f7224e, this.f7225f, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f7207j != null) {
                BottomSheetBehavior.this.f7207j.Z(floatValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements s.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f7228a;

        c(boolean z9) {
            this.f7228a = z9;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
        @Override // com.google.android.material.internal.s.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public g3 a(View view, g3 g3Var, s.d dVar) {
            boolean z9;
            androidx.core.graphics.b f10 = g3Var.f(g3.m.d());
            androidx.core.graphics.b f11 = g3Var.f(g3.m.c());
            BottomSheetBehavior.this.f7221x = f10.f3361b;
            boolean g10 = s.g(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f7213p) {
                BottomSheetBehavior.this.f7220w = g3Var.h();
                paddingBottom = dVar.f7754d + BottomSheetBehavior.this.f7220w;
            }
            if (BottomSheetBehavior.this.f7214q) {
                paddingLeft = (g10 ? dVar.f7753c : dVar.f7751a) + f10.f3360a;
            }
            if (BottomSheetBehavior.this.f7215r) {
                paddingRight = (g10 ? dVar.f7751a : dVar.f7753c) + f10.f3362c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z10 = true;
            if (BottomSheetBehavior.this.f7217t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = f10.f3360a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z9 = true;
                    if (BottomSheetBehavior.this.f7218u) {
                        int i12 = marginLayoutParams.rightMargin;
                        int i13 = f10.f3362c;
                        if (i12 != i13) {
                            marginLayoutParams.rightMargin = i13;
                            z9 = true;
                        }
                    }
                    if (BottomSheetBehavior.this.f7219v) {
                        int i14 = marginLayoutParams.topMargin;
                        int i15 = f10.f3361b;
                        if (i14 != i15) {
                            marginLayoutParams.topMargin = i15;
                            if (z10) {
                                view.setLayoutParams(marginLayoutParams);
                            }
                            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                            if (this.f7228a) {
                                BottomSheetBehavior.this.f7211n = f11.f3363d;
                            }
                            if (!BottomSheetBehavior.this.f7213p || this.f7228a) {
                                BottomSheetBehavior.this.a1(false);
                            }
                            return g3Var;
                        }
                    }
                    z10 = z9;
                    if (z10) {
                    }
                    view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                    if (this.f7228a) {
                    }
                    if (!BottomSheetBehavior.this.f7213p) {
                    }
                    BottomSheetBehavior.this.a1(false);
                    return g3Var;
                }
            }
            z9 = false;
            if (BottomSheetBehavior.this.f7218u) {
            }
            if (BottomSheetBehavior.this.f7219v) {
            }
            z10 = z9;
            if (z10) {
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f7228a) {
            }
            if (!BottomSheetBehavior.this.f7213p) {
            }
            BottomSheetBehavior.this.a1(false);
            return g3Var;
        }
    }

    /* loaded from: classes.dex */
    class d extends c.AbstractC0108c {

        /* renamed from: a  reason: collision with root package name */
        private long f7230a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.V + bottomSheetBehavior.m0()) / 2;
        }

        @Override // d1.c.AbstractC0108c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // d1.c.AbstractC0108c
        public int b(View view, int i10, int i11) {
            return u0.a.c(i10, BottomSheetBehavior.this.m0(), e(view));
        }

        @Override // d1.c.AbstractC0108c
        public int e(View view) {
            return BottomSheetBehavior.this.e0() ? BottomSheetBehavior.this.V : BottomSheetBehavior.this.H;
        }

        @Override // d1.c.AbstractC0108c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.L) {
                BottomSheetBehavior.this.O0(1);
            }
        }

        @Override // d1.c.AbstractC0108c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.j0(i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
            if (r11.Q0(r4, (r10 * 100.0f) / r11.V) != false) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
            if (r10 > r8.f7231b.F) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
            if (java.lang.Math.abs(r9.getTop() - r8.f7231b.m0()) < java.lang.Math.abs(r9.getTop() - r8.f7231b.F)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d0, code lost:
            if (r8.f7231b.T0() == false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
            if (java.lang.Math.abs(r10 - r8.f7231b.E) < java.lang.Math.abs(r10 - r8.f7231b.H)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
            if (r8.f7231b.T0() != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0128, code lost:
            if (r8.f7231b.T0() == false) goto L6;
         */
        @Override // d1.c.AbstractC0108c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 < 0.0f) {
                if (!BottomSheetBehavior.this.f7192b) {
                    int top = view.getTop();
                    long currentTimeMillis = System.currentTimeMillis() - this.f7230a;
                    if (BottomSheetBehavior.this.T0()) {
                        BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    }
                }
                i10 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (bottomSheetBehavior2.J && bottomSheetBehavior2.S0(view, f11)) {
                    if ((Math.abs(f10) >= Math.abs(f11) || f11 <= BottomSheetBehavior.this.f7198e) && !n(view)) {
                        if (!BottomSheetBehavior.this.f7192b) {
                        }
                        i10 = 3;
                    } else {
                        i10 = 5;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top2 = view.getTop();
                    if (!BottomSheetBehavior.this.f7192b) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior3.F;
                        if (top2 < i11) {
                            if (top2 >= Math.abs(top2 - bottomSheetBehavior3.H)) {
                            }
                            i10 = 3;
                        } else {
                            if (Math.abs(top2 - i11) < Math.abs(top2 - BottomSheetBehavior.this.H)) {
                            }
                            i10 = 4;
                        }
                    }
                } else {
                    if (!BottomSheetBehavior.this.f7192b) {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - BottomSheetBehavior.this.F) < Math.abs(top3 - BottomSheetBehavior.this.H)) {
                        }
                    }
                    i10 = 4;
                }
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.V0(view, i10, bottomSheetBehavior4.U0());
        }

        @Override // d1.c.AbstractC0108c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.M;
            if (i11 == 1 || bottomSheetBehavior.f7199e0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f7195c0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.Y;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f7230a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7232a;

        e(int i10) {
            this.f7232a = i10;
        }

        @Override // x0.t
        public boolean a(View view, t.a aVar) {
            BottomSheetBehavior.this.N0(this.f7232a);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
        void a(View view) {
        }

        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class g extends c1.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        final int f7234g;

        /* renamed from: h  reason: collision with root package name */
        int f7235h;

        /* renamed from: i  reason: collision with root package name */
        boolean f7236i;

        /* renamed from: j  reason: collision with root package name */
        boolean f7237j;

        /* renamed from: k  reason: collision with root package name */
        boolean f7238k;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7234g = parcel.readInt();
            this.f7235h = parcel.readInt();
            this.f7236i = parcel.readInt() == 1;
            this.f7237j = parcel.readInt() == 1;
            this.f7238k = parcel.readInt() == 1;
        }

        public g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f7234g = bottomSheetBehavior.M;
            this.f7235h = ((BottomSheetBehavior) bottomSheetBehavior).f7200f;
            this.f7236i = ((BottomSheetBehavior) bottomSheetBehavior).f7192b;
            this.f7237j = bottomSheetBehavior.J;
            this.f7238k = ((BottomSheetBehavior) bottomSheetBehavior).K;
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7234g);
            parcel.writeInt(this.f7235h);
            parcel.writeInt(this.f7236i ? 1 : 0);
            parcel.writeInt(this.f7237j ? 1 : 0);
            parcel.writeInt(this.f7238k ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        private int f7239a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7240b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f7241c;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f7240b = false;
                d1.c cVar = BottomSheetBehavior.this.O;
                if (cVar != null && cVar.k(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f7239a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.M == 2) {
                    bottomSheetBehavior.O0(hVar2.f7239a);
                }
            }
        }

        private h() {
            this.f7241c = new a();
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }

        void c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f7239a = i10;
            if (this.f7240b) {
                return;
            }
            v0.j0(BottomSheetBehavior.this.W.get(), this.f7241c);
            this.f7240b = true;
        }
    }

    public BottomSheetBehavior() {
        this.f7190a = 0;
        this.f7192b = true;
        this.f7194c = false;
        this.f7209l = -1;
        this.f7210m = -1;
        this.B = new h(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList<>();
        this.f7197d0 = -1;
        this.f7203g0 = new SparseIntArray();
        this.f7205h0 = new d();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10;
        this.f7190a = 0;
        this.f7192b = true;
        this.f7194c = false;
        this.f7209l = -1;
        this.f7210m = -1;
        this.B = new h(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList<>();
        this.f7197d0 = -1;
        this.f7203g0 = new SparseIntArray();
        this.f7205h0 = new d();
        this.f7206i = context.getResources().getDimensionPixelSize(x3.d.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x3.k.A);
        int i11 = x3.k.E;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f7208k = o4.c.a(context, obtainStyledAttributes, i11);
        }
        if (obtainStyledAttributes.hasValue(x3.k.W)) {
            this.f7223z = k.e(context, attributeSet, x3.b.bottomSheetStyle, f7189i0).m();
        }
        h0(context);
        i0();
        this.I = obtainStyledAttributes.getDimension(x3.k.D, -1.0f);
        int i12 = x3.k.B;
        if (obtainStyledAttributes.hasValue(i12)) {
            H0(obtainStyledAttributes.getDimensionPixelSize(i12, -1));
        }
        int i13 = x3.k.C;
        if (obtainStyledAttributes.hasValue(i13)) {
            G0(obtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        int i14 = x3.k.K;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i14);
        if (peekValue == null || (i10 = peekValue.data) != -1) {
            I0(obtainStyledAttributes.getDimensionPixelSize(i14, -1));
        } else {
            I0(i10);
        }
        F0(obtainStyledAttributes.getBoolean(x3.k.J, false));
        D0(obtainStyledAttributes.getBoolean(x3.k.O, false));
        C0(obtainStyledAttributes.getBoolean(x3.k.H, true));
        M0(obtainStyledAttributes.getBoolean(x3.k.N, false));
        A0(obtainStyledAttributes.getBoolean(x3.k.F, true));
        K0(obtainStyledAttributes.getInt(x3.k.L, 0));
        E0(obtainStyledAttributes.getFloat(x3.k.I, 0.5f));
        int i15 = x3.k.G;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i15);
        B0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i15, 0) : peekValue2.data);
        L0(obtainStyledAttributes.getInt(x3.k.M, 500));
        this.f7213p = obtainStyledAttributes.getBoolean(x3.k.S, false);
        this.f7214q = obtainStyledAttributes.getBoolean(x3.k.T, false);
        this.f7215r = obtainStyledAttributes.getBoolean(x3.k.U, false);
        this.f7216s = obtainStyledAttributes.getBoolean(x3.k.V, true);
        this.f7217t = obtainStyledAttributes.getBoolean(x3.k.P, false);
        this.f7218u = obtainStyledAttributes.getBoolean(x3.k.Q, false);
        this.f7219v = obtainStyledAttributes.getBoolean(x3.k.R, false);
        this.f7222y = obtainStyledAttributes.getBoolean(x3.k.X, true);
        obtainStyledAttributes.recycle();
        this.f7196d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private void P0(View view) {
        boolean z9 = (Build.VERSION.SDK_INT < 29 || r0() || this.f7202g) ? false : true;
        if (this.f7213p || this.f7214q || this.f7215r || this.f7217t || this.f7218u || this.f7219v || z9) {
            s.b(view, new c(z9));
        }
    }

    private boolean R0() {
        return this.O != null && (this.L || this.M == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(View view, int i10, boolean z9) {
        int n02 = n0(i10);
        d1.c cVar = this.O;
        if (!(cVar != null && (!z9 ? !cVar.H(view, view.getLeft(), n02) : !cVar.F(view.getLeft(), n02)))) {
            O0(i10);
            return;
        }
        O0(2);
        Y0(i10, true);
        this.B.c(i10);
    }

    private void W0() {
        WeakReference<V> weakReference = this.W;
        if (weakReference != null) {
            X0(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.X;
        if (weakReference2 != null) {
            X0(weakReference2.get(), 1);
        }
    }

    private int X(View view, int i10, int i11) {
        return v0.c(view, view.getResources().getString(i10), g0(i11));
    }

    private void X0(View view, int i10) {
        int i11;
        n.a aVar;
        if (view == null) {
            return;
        }
        f0(view, i10);
        if (!this.f7192b && this.M != 6) {
            this.f7203g0.put(i10, X(view, i.bottomsheet_action_expand_halfway, 6));
        }
        if (this.J && t0() && this.M != 5) {
            w0(view, n.a.f16095y, 5);
        }
        int i12 = this.M;
        if (i12 == 3) {
            i11 = this.f7192b ? 4 : 6;
            aVar = n.a.f16094x;
        } else if (i12 != 4) {
            if (i12 != 6) {
                return;
            }
            w0(view, n.a.f16094x, 4);
            w0(view, n.a.f16093w, 3);
            return;
        } else {
            i11 = this.f7192b ? 3 : 6;
            aVar = n.a.f16093w;
        }
        w0(view, aVar, i11);
    }

    private void Y() {
        int c02 = c0();
        if (this.f7192b) {
            this.H = Math.max(this.V - c02, this.E);
        } else {
            this.H = this.V - c02;
        }
    }

    private void Y0(int i10, boolean z9) {
        boolean q02;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.A == (q02 = q0()) || this.f7207j == null) {
            return;
        }
        this.A = q02;
        if (!z9 || (valueAnimator = this.C) == null) {
            ValueAnimator valueAnimator2 = this.C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.C.cancel();
            }
            this.f7207j.Z(this.A ? b0() : 1.0f);
        } else if (valueAnimator.isRunning()) {
            this.C.reverse();
        } else {
            this.C.setFloatValues(this.f7207j.w(), q02 ? b0() : 1.0f);
            this.C.start();
        }
    }

    private float Z(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    private void Z0(boolean z9) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z9) {
                if (this.f7201f0 != null) {
                    return;
                }
                this.f7201f0 = new HashMap(childCount);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.W.get()) {
                    if (z9) {
                        this.f7201f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f7194c) {
                            intValue = 4;
                            v0.B0(childAt, intValue);
                        }
                    } else if (this.f7194c && (map = this.f7201f0) != null && map.containsKey(childAt)) {
                        intValue = this.f7201f0.get(childAt).intValue();
                        v0.B0(childAt, intValue);
                    }
                }
            }
            if (!z9) {
                this.f7201f0 = null;
            } else if (this.f7194c) {
                this.W.get().sendAccessibilityEvent(8);
            }
        }
    }

    private void a0() {
        this.F = (int) (this.V * (1.0f - this.G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(boolean z9) {
        V v9;
        if (this.W != null) {
            Y();
            if (this.M != 4 || (v9 = this.W.get()) == null) {
                return;
            }
            if (z9) {
                N0(4);
            } else {
                v9.requestLayout();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
        r0 = r0.getRootWindowInsets();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float b0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        RoundedCorner roundedCorner2;
        if (this.f7207j == null || (weakReference = this.W) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v9 = this.W.get();
        if (!p0() || rootWindowInsets == null) {
            return 0.0f;
        }
        float H = this.f7207j.H();
        roundedCorner = rootWindowInsets.getRoundedCorner(0);
        float Z = Z(H, roundedCorner);
        float I = this.f7207j.I();
        roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
        return Math.max(Z, Z(I, roundedCorner2));
    }

    private int c0() {
        int i10;
        return this.f7202g ? Math.min(Math.max(this.f7204h, this.V - ((this.U * 9) / 16)), this.T) + this.f7220w : (this.f7212o || this.f7213p || (i10 = this.f7211n) <= 0) ? this.f7200f + this.f7220w : Math.max(this.f7200f, i10 + this.f7206i);
    }

    private float d0(int i10) {
        float f10;
        float f11;
        int i11 = this.H;
        if (i10 > i11 || i11 == m0()) {
            int i12 = this.H;
            f10 = i12 - i10;
            f11 = this.V - i12;
        } else {
            int i13 = this.H;
            f10 = i13 - i10;
            f11 = i13 - m0();
        }
        return f10 / f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e0() {
        return s0() && t0();
    }

    private void f0(View view, int i10) {
        if (view == null) {
            return;
        }
        v0.l0(view, 524288);
        v0.l0(view, 262144);
        v0.l0(view, 1048576);
        int i11 = this.f7203g0.get(i10, -1);
        if (i11 != -1) {
            v0.l0(view, i11);
            this.f7203g0.delete(i10);
        }
    }

    private t g0(int i10) {
        return new e(i10);
    }

    private void h0(Context context) {
        if (this.f7223z == null) {
            return;
        }
        r4.g gVar = new r4.g(this.f7223z);
        this.f7207j = gVar;
        gVar.O(context);
        ColorStateList colorStateList = this.f7208k;
        if (colorStateList != null) {
            this.f7207j.Y(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842801, typedValue, true);
        this.f7207j.setTint(typedValue.data);
    }

    private void i0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(b0(), 1.0f);
        this.C = ofFloat;
        ofFloat.setDuration(500L);
        this.C.addUpdateListener(new b());
    }

    private int l0(int i10, int i11, int i12, int i13) {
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

    private int n0(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        return this.F;
                    }
                    throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
                }
                return this.V;
            }
            return this.H;
        }
        return m0();
    }

    private float o0() {
        VelocityTracker velocityTracker = this.f7191a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f7196d);
        return this.f7191a0.getYVelocity(this.f7195c0);
    }

    private boolean p0() {
        WeakReference<V> weakReference = this.W;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        this.W.get().getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    private boolean q0() {
        return this.M == 3 && (this.f7222y || p0());
    }

    private boolean u0(V v9) {
        ViewParent parent = v9.getParent();
        return parent != null && parent.isLayoutRequested() && v0.U(v9);
    }

    private void w0(View view, n.a aVar, int i10) {
        v0.n0(view, aVar, null, g0(i10));
    }

    private void x0() {
        this.f7195c0 = -1;
        this.f7197d0 = -1;
        VelocityTracker velocityTracker = this.f7191a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7191a0 = null;
        }
    }

    private void y0(g gVar) {
        int i10 = this.f7190a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f7200f = gVar.f7235h;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f7192b = gVar.f7236i;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.J = gVar.f7237j;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.K = gVar.f7238k;
        }
    }

    private void z0(V v9, Runnable runnable) {
        if (u0(v9)) {
            v9.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
        this.Q = 0;
        this.R = false;
        return (i10 & 2) != 0;
    }

    public void A0(boolean z9) {
        this.L = z9;
    }

    public void B0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.D = i10;
        Y0(this.M, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
        if (r4.getTop() <= r2.F) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
        if (java.lang.Math.abs(r3 - r2.E) < java.lang.Math.abs(r3 - r2.H)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
        if (T0() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.H)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
        if (java.lang.Math.abs(r3 - r2.F) < java.lang.Math.abs(r3 - r2.H)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a9, code lost:
        r0 = 6;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        WeakReference<View> weakReference;
        int i11 = 3;
        if (v9.getTop() == m0()) {
            O0(3);
        } else if (!v0() || ((weakReference = this.Y) != null && view == weakReference.get() && this.R)) {
            if (this.Q > 0) {
                if (!this.f7192b) {
                }
                V0(v9, i11, false);
                this.R = false;
            }
            if (this.J && S0(v9, o0())) {
                i11 = 5;
            } else if (this.Q == 0) {
                int top = v9.getTop();
                if (!this.f7192b) {
                    int i12 = this.F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.H)) {
                        }
                    }
                }
            } else {
                if (!this.f7192b) {
                    int top2 = v9.getTop();
                }
                i11 = 4;
            }
            V0(v9, i11, false);
            this.R = false;
        }
    }

    public void C0(boolean z9) {
        if (this.f7192b == z9) {
            return;
        }
        this.f7192b = z9;
        if (this.W != null) {
            Y();
        }
        O0((this.f7192b && this.M == 6) ? 3 : this.M);
        Y0(this.M, true);
        W0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (v9.isShown()) {
            int actionMasked = motionEvent.getActionMasked();
            if (this.M == 1 && actionMasked == 0) {
                return true;
            }
            if (R0()) {
                this.O.z(motionEvent);
            }
            if (actionMasked == 0) {
                x0();
            }
            if (this.f7191a0 == null) {
                this.f7191a0 = VelocityTracker.obtain();
            }
            this.f7191a0.addMovement(motionEvent);
            if (R0() && actionMasked == 2 && !this.P && Math.abs(this.f7197d0 - motionEvent.getY()) > this.O.u()) {
                this.O.b(v9, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            return !this.P;
        }
        return false;
    }

    public void D0(boolean z9) {
        this.f7212o = z9;
    }

    public void E0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.G = f10;
        if (this.W != null) {
            a0();
        }
    }

    public void F0(boolean z9) {
        if (this.J != z9) {
            this.J = z9;
            if (!z9 && this.M == 5) {
                N0(4);
            }
            W0();
        }
    }

    public void G0(int i10) {
        this.f7210m = i10;
    }

    public void H0(int i10) {
        this.f7209l = i10;
    }

    public void I0(int i10) {
        J0(i10, false);
    }

    public final void J0(int i10, boolean z9) {
        boolean z10 = true;
        if (i10 == -1) {
            if (!this.f7202g) {
                this.f7202g = true;
            }
            z10 = false;
        } else {
            if (this.f7202g || this.f7200f != i10) {
                this.f7202g = false;
                this.f7200f = Math.max(0, i10);
            }
            z10 = false;
        }
        if (z10) {
            a1(z9);
        }
    }

    public void K0(int i10) {
        this.f7190a = i10;
    }

    public void L0(int i10) {
        this.f7198e = i10;
    }

    public void M0(boolean z9) {
        this.K = z9;
    }

    public void N0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        } else if (!this.J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
        } else {
            int i11 = (i10 == 6 && this.f7192b && n0(i10) <= this.E) ? 3 : i10;
            WeakReference<V> weakReference = this.W;
            if (weakReference == null || weakReference.get() == null) {
                O0(i10);
                return;
            }
            V v9 = this.W.get();
            z0(v9, new a(v9, i11));
        }
    }

    void O0(int i10) {
        V v9;
        if (this.M == i10) {
            return;
        }
        this.M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.J && i10 == 5)) {
            this.N = i10;
        }
        WeakReference<V> weakReference = this.W;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            Z0(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            Z0(false);
        }
        Y0(i10, true);
        for (int i11 = 0; i11 < this.Z.size(); i11++) {
            this.Z.get(i11).c(v9, i10);
        }
        W0();
    }

    public boolean Q0(long j10, float f10) {
        return false;
    }

    boolean S0(View view, float f10) {
        if (this.K) {
            return true;
        }
        if (t0() && view.getTop() >= this.H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.S)) - ((float) this.H)) / ((float) c0()) > 0.5f;
        }
        return false;
    }

    public boolean T0() {
        return false;
    }

    public boolean U0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.W = null;
        this.O = null;
        this.f7193b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.W = null;
        this.O = null;
        this.f7193b0 = null;
    }

    void j0(int i10) {
        V v9 = this.W.get();
        if (v9 == null || this.Z.isEmpty()) {
            return;
        }
        float d02 = d0(i10);
        for (int i11 = 0; i11 < this.Z.size(); i11++) {
            this.Z.get(i11).b(v9, d02);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        int i10;
        d1.c cVar;
        if (!v9.isShown() || !this.L) {
            this.P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            x0();
        }
        if (this.f7191a0 == null) {
            this.f7191a0 = VelocityTracker.obtain();
        }
        this.f7191a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x9 = (int) motionEvent.getX();
            this.f7197d0 = (int) motionEvent.getY();
            if (this.M != 2) {
                WeakReference<View> weakReference = this.Y;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.v(view, x9, this.f7197d0)) {
                    this.f7195c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f7199e0 = true;
                }
            }
            this.P = this.f7195c0 == -1 && !coordinatorLayout.v(v9, x9, this.f7197d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7199e0 = false;
            this.f7195c0 = -1;
            if (this.P) {
                this.P = false;
                return false;
            }
        }
        if (this.P || (cVar = this.O) == null || !cVar.G(motionEvent)) {
            WeakReference<View> weakReference2 = this.Y;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            return (actionMasked != 2 || view2 == null || this.P || this.M == 1 || coordinatorLayout.v(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.O == null || (i10 = this.f7197d0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.O.u())) ? false : true;
        }
        return true;
    }

    View k0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (v0.W(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View k02 = k0(viewGroup.getChildAt(i10));
                if (k02 != null) {
                    return k02;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
        if (r5 == (-1)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
        if (r5 == (-1)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
        r7 = java.lang.Math.min(r7, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
        r4.T = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0102 A[LOOP:0: B:56:0x00fa->B:58:0x0102, LOOP_END] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        int i11;
        int i12;
        if (v0.A(coordinatorLayout) && !v0.A(v9)) {
            v9.setFitsSystemWindows(true);
        }
        if (this.W == null) {
            this.f7204h = coordinatorLayout.getResources().getDimensionPixelSize(x3.d.design_bottom_sheet_peek_height_min);
            P0(v9);
            v0.K0(v9, new com.google.android.material.bottomsheet.a(v9));
            this.W = new WeakReference<>(v9);
            this.f7193b0 = new m4.b(v9);
            r4.g gVar = this.f7207j;
            if (gVar != null) {
                v0.v0(v9, gVar);
                r4.g gVar2 = this.f7207j;
                float f10 = this.I;
                if (f10 == -1.0f) {
                    f10 = v0.x(v9);
                }
                gVar2.X(f10);
            } else {
                ColorStateList colorStateList = this.f7208k;
                if (colorStateList != null) {
                    v0.w0(v9, colorStateList);
                }
            }
            W0();
            if (v0.B(v9) == 0) {
                v0.B0(v9, 1);
            }
        }
        if (this.O == null) {
            this.O = d1.c.m(coordinatorLayout, this.f7205h0);
        }
        int top = v9.getTop();
        coordinatorLayout.C(v9, i10);
        this.U = coordinatorLayout.getWidth();
        this.V = coordinatorLayout.getHeight();
        int height = v9.getHeight();
        this.T = height;
        int i13 = this.V;
        int i14 = i13 - height;
        int i15 = this.f7221x;
        if (i14 < i15) {
            if (this.f7216s) {
                i12 = this.f7210m;
            } else {
                i13 -= i15;
                i12 = this.f7210m;
            }
        }
        this.E = Math.max(0, this.V - this.T);
        a0();
        Y();
        int i16 = this.M;
        if (i16 == 3) {
            i11 = m0();
        } else if (i16 == 6) {
            i11 = this.F;
        } else if (this.J && i16 == 5) {
            i11 = this.V;
        } else if (i16 != 4) {
            if (i16 == 1 || i16 == 2) {
                v0.c0(v9, top - v9.getTop());
            }
            Y0(this.M, false);
            this.Y = new WeakReference<>(k0(v9));
            for (int i17 = 0; i17 < this.Z.size(); i17++) {
                this.Z.get(i17).a(v9);
            }
            return true;
        } else {
            i11 = this.H;
        }
        v0.c0(v9, i11);
        Y0(this.M, false);
        this.Y = new WeakReference<>(k0(v9));
        while (i17 < this.Z.size()) {
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v9.getLayoutParams();
        v9.measure(l0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f7209l, marginLayoutParams.width), l0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f7210m, marginLayoutParams.height));
        return true;
    }

    public int m0() {
        if (this.f7192b) {
            return this.E;
        }
        return Math.max(this.D, this.f7216s ? 0 : this.f7221x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, V v9, View view, float f10, float f11) {
        WeakReference<View> weakReference;
        if (v0() && (weakReference = this.Y) != null && view == weakReference.get()) {
            return this.M != 3 || super.o(coordinatorLayout, v9, view, f10, f11);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        int i13;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.Y;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!v0() || view == view2) {
            int top = v9.getTop();
            int i14 = top - i11;
            if (i11 > 0) {
                if (i14 < m0()) {
                    int m02 = top - m0();
                    iArr[1] = m02;
                    v0.c0(v9, -m02);
                    i13 = 3;
                    O0(i13);
                } else if (!this.L) {
                    return;
                } else {
                    iArr[1] = i11;
                    v0.c0(v9, -i11);
                    O0(1);
                }
            } else if (i11 < 0 && !view.canScrollVertically(-1)) {
                if (i14 > this.H && !e0()) {
                    int i15 = top - this.H;
                    iArr[1] = i15;
                    v0.c0(v9, -i15);
                    i13 = 4;
                    O0(i13);
                } else if (!this.L) {
                    return;
                } else {
                    iArr[1] = i11;
                    v0.c0(v9, -i11);
                    O0(1);
                }
            }
            j0(v9.getTop());
            this.Q = i11;
            this.R = true;
        }
    }

    public boolean r0() {
        return this.f7212o;
    }

    public boolean s0() {
        return this.J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }

    public boolean t0() {
        return true;
    }

    public boolean v0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, v9, gVar.a());
        y0(gVar);
        int i10 = gVar.f7234g;
        i10 = (i10 == 1 || i10 == 2) ? 4 : 4;
        this.M = i10;
        this.N = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v9) {
        return new g(super.y(coordinatorLayout, v9), (BottomSheetBehavior<?>) this);
    }
}
