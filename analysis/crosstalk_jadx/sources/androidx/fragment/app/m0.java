package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.w0;
import androidx.lifecycle.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m0 {

    /* renamed from: a  reason: collision with root package name */
    private final z f4421a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f4422b;

    /* renamed from: c  reason: collision with root package name */
    private final Fragment f4423c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4424d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f4425e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f4426e;

        a(View view) {
            this.f4426e = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f4426e.removeOnAttachStateChangeListener(this);
            androidx.core.view.v0.o0(this.f4426e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4428a;

        static {
            int[] iArr = new int[g.b.values().length];
            f4428a = iArr;
            try {
                iArr[g.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4428a[g.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4428a[g.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4428a[g.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(z zVar, n0 n0Var, Fragment fragment) {
        this.f4421a = zVar;
        this.f4422b = n0Var;
        this.f4423c = fragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(z zVar, n0 n0Var, Fragment fragment, Bundle bundle) {
        this.f4421a = zVar;
        this.f4422b = n0Var;
        this.f4423c = fragment;
        fragment.f4204g = null;
        fragment.f4205h = null;
        fragment.f4220w = 0;
        fragment.f4217t = false;
        fragment.f4213p = false;
        Fragment fragment2 = fragment.f4209l;
        fragment.f4210m = fragment2 != null ? fragment2.f4207j : null;
        fragment.f4209l = null;
        fragment.f4202f = bundle;
        fragment.f4208k = bundle.getBundle("arguments");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(z zVar, n0 n0Var, ClassLoader classLoader, w wVar, Bundle bundle) {
        this.f4421a = zVar;
        this.f4422b = n0Var;
        Fragment a10 = ((l0) bundle.getParcelable("state")).a(wVar, classLoader);
        this.f4423c = a10;
        a10.f4202f = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a10.S1(bundle2);
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a10);
        }
    }

    private boolean l(View view) {
        if (view == this.f4423c.M) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f4423c.M) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f4423c);
        }
        Bundle bundle = this.f4423c.f4202f;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f4423c.m1(bundle2);
        this.f4421a.a(this.f4423c, bundle2, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Fragment m02 = f0.m0(this.f4423c.L);
        Fragment c02 = this.f4423c.c0();
        if (m02 != null && !m02.equals(c02)) {
            Fragment fragment = this.f4423c;
            m1.d.l(fragment, m02, fragment.C);
        }
        int j10 = this.f4422b.j(this.f4423c);
        Fragment fragment2 = this.f4423c;
        fragment2.L.addView(fragment2.M, j10);
    }

    void c() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f4423c);
        }
        Fragment fragment = this.f4423c;
        Fragment fragment2 = fragment.f4209l;
        m0 m0Var = null;
        if (fragment2 != null) {
            m0 n10 = this.f4422b.n(fragment2.f4207j);
            if (n10 == null) {
                throw new IllegalStateException("Fragment " + this.f4423c + " declared target fragment " + this.f4423c.f4209l + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f4423c;
            fragment3.f4210m = fragment3.f4209l.f4207j;
            fragment3.f4209l = null;
            m0Var = n10;
        } else {
            String str = fragment.f4210m;
            if (str != null && (m0Var = this.f4422b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f4423c + " declared target fragment " + this.f4423c.f4210m + " that does not belong to this FragmentManager!");
            }
        }
        if (m0Var != null) {
            m0Var.m();
        }
        Fragment fragment4 = this.f4423c;
        fragment4.f4222y = fragment4.f4221x.w0();
        Fragment fragment5 = this.f4423c;
        fragment5.A = fragment5.f4221x.z0();
        this.f4421a.g(this.f4423c, false);
        this.f4423c.n1();
        this.f4421a.b(this.f4423c, false);
    }

    int d() {
        Fragment fragment = this.f4423c;
        if (fragment.f4221x == null) {
            return fragment.f4200e;
        }
        int i10 = this.f4425e;
        int i11 = b.f4428a[fragment.W.ordinal()];
        if (i11 != 1) {
            i10 = i11 != 2 ? i11 != 3 ? i11 != 4 ? Math.min(i10, -1) : Math.min(i10, 0) : Math.min(i10, 1) : Math.min(i10, 5);
        }
        Fragment fragment2 = this.f4423c;
        if (fragment2.f4216s) {
            if (fragment2.f4217t) {
                i10 = Math.max(this.f4425e, 2);
                View view = this.f4423c.M;
                if (view != null && view.getParent() == null) {
                    i10 = Math.min(i10, 2);
                }
            } else {
                i10 = this.f4425e < 4 ? Math.min(i10, fragment2.f4200e) : Math.min(i10, 1);
            }
        }
        if (!this.f4423c.f4213p) {
            i10 = Math.min(i10, 1);
        }
        Fragment fragment3 = this.f4423c;
        ViewGroup viewGroup = fragment3.L;
        w0.c.a p10 = viewGroup != null ? w0.r(viewGroup, fragment3.d0()).p(this) : null;
        if (p10 == w0.c.a.ADDING) {
            i10 = Math.min(i10, 6);
        } else if (p10 == w0.c.a.REMOVING) {
            i10 = Math.max(i10, 3);
        } else {
            Fragment fragment4 = this.f4423c;
            if (fragment4.f4214q) {
                i10 = fragment4.y0() ? Math.min(i10, 1) : Math.min(i10, -1);
            }
        }
        Fragment fragment5 = this.f4423c;
        if (fragment5.N && fragment5.f4200e < 5) {
            i10 = Math.min(i10, 4);
        }
        if (f0.J0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i10 + " for " + this.f4423c);
        }
        return i10;
    }

    void e() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f4423c);
        }
        Bundle bundle = this.f4423c.f4202f;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f4423c;
        if (fragment.U) {
            fragment.f4200e = 1;
            fragment.O1();
            return;
        }
        this.f4421a.h(fragment, bundle2, false);
        this.f4423c.q1(bundle2);
        this.f4421a.c(this.f4423c, bundle2, false);
    }

    void f() {
        String str;
        if (this.f4423c.f4216s) {
            return;
        }
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4423c);
        }
        Bundle bundle = this.f4423c.f4202f;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater w12 = this.f4423c.w1(bundle2);
        Fragment fragment = this.f4423c;
        ViewGroup viewGroup2 = fragment.L;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.C;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f4423c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.f4221x.s0().c(this.f4423c.C);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f4423c;
                    if (!fragment2.f4218u) {
                        try {
                            str = fragment2.j0().getResourceName(this.f4423c.C);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f4423c.C) + " (" + str + ") for fragment " + this.f4423c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    m1.d.k(this.f4423c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f4423c;
        fragment3.L = viewGroup;
        fragment3.s1(w12, viewGroup, bundle2);
        if (this.f4423c.M != null) {
            if (f0.J0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f4423c);
            }
            this.f4423c.M.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f4423c;
            fragment4.M.setTag(l1.b.f11541a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f4423c;
            if (fragment5.E) {
                fragment5.M.setVisibility(8);
            }
            if (androidx.core.view.v0.U(this.f4423c.M)) {
                androidx.core.view.v0.o0(this.f4423c.M);
            } else {
                View view = this.f4423c.M;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f4423c.J1();
            z zVar = this.f4421a;
            Fragment fragment6 = this.f4423c;
            zVar.m(fragment6, fragment6.M, bundle2, false);
            int visibility = this.f4423c.M.getVisibility();
            this.f4423c.W1(this.f4423c.M.getAlpha());
            Fragment fragment7 = this.f4423c;
            if (fragment7.L != null && visibility == 0) {
                View findFocus = fragment7.M.findFocus();
                if (findFocus != null) {
                    this.f4423c.T1(findFocus);
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f4423c);
                    }
                }
                this.f4423c.M.setAlpha(0.0f);
            }
        }
        this.f4423c.f4200e = 2;
    }

    void g() {
        Fragment f10;
        if (f0.J0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f4423c);
        }
        Fragment fragment = this.f4423c;
        boolean z9 = true;
        boolean z10 = fragment.f4214q && !fragment.y0();
        if (z10) {
            Fragment fragment2 = this.f4423c;
            if (!fragment2.f4215r) {
                this.f4422b.B(fragment2.f4207j, null);
            }
        }
        if (!(z10 || this.f4422b.p().r(this.f4423c))) {
            String str = this.f4423c.f4210m;
            if (str != null && (f10 = this.f4422b.f(str)) != null && f10.G) {
                this.f4423c.f4209l = f10;
            }
            this.f4423c.f4200e = 0;
            return;
        }
        x<?> xVar = this.f4423c.f4222y;
        if (xVar instanceof androidx.lifecycle.k0) {
            z9 = this.f4422b.p().o();
        } else if (xVar.f() instanceof Activity) {
            z9 = true ^ ((Activity) xVar.f()).isChangingConfigurations();
        }
        if ((z10 && !this.f4423c.f4215r) || z9) {
            this.f4422b.p().g(this.f4423c, false);
        }
        this.f4423c.t1();
        this.f4421a.d(this.f4423c, false);
        for (m0 m0Var : this.f4422b.k()) {
            if (m0Var != null) {
                Fragment k10 = m0Var.k();
                if (this.f4423c.f4207j.equals(k10.f4210m)) {
                    k10.f4209l = this.f4423c;
                    k10.f4210m = null;
                }
            }
        }
        Fragment fragment3 = this.f4423c;
        String str2 = fragment3.f4210m;
        if (str2 != null) {
            fragment3.f4209l = this.f4422b.f(str2);
        }
        this.f4422b.s(this);
    }

    void h() {
        View view;
        if (f0.J0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f4423c);
        }
        Fragment fragment = this.f4423c;
        ViewGroup viewGroup = fragment.L;
        if (viewGroup != null && (view = fragment.M) != null) {
            viewGroup.removeView(view);
        }
        this.f4423c.u1();
        this.f4421a.n(this.f4423c, false);
        Fragment fragment2 = this.f4423c;
        fragment2.L = null;
        fragment2.M = null;
        fragment2.Y = null;
        fragment2.Z.o(null);
        this.f4423c.f4217t = false;
    }

    void i() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f4423c);
        }
        this.f4423c.v1();
        boolean z9 = false;
        this.f4421a.e(this.f4423c, false);
        Fragment fragment = this.f4423c;
        fragment.f4200e = -1;
        fragment.f4222y = null;
        fragment.A = null;
        fragment.f4221x = null;
        if (fragment.f4214q && !fragment.y0()) {
            z9 = true;
        }
        if (z9 || this.f4422b.p().r(this.f4423c)) {
            if (f0.J0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f4423c);
            }
            this.f4423c.u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        Fragment fragment = this.f4423c;
        if (fragment.f4216s && fragment.f4217t && !fragment.f4219v) {
            if (f0.J0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4423c);
            }
            Bundle bundle = this.f4423c.f4202f;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f4423c;
            fragment2.s1(fragment2.w1(bundle2), null, bundle2);
            View view = this.f4423c.M;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f4423c;
                fragment3.M.setTag(l1.b.f11541a, fragment3);
                Fragment fragment4 = this.f4423c;
                if (fragment4.E) {
                    fragment4.M.setVisibility(8);
                }
                this.f4423c.J1();
                z zVar = this.f4421a;
                Fragment fragment5 = this.f4423c;
                zVar.m(fragment5, fragment5.M, bundle2, false);
                this.f4423c.f4200e = 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment k() {
        return this.f4423c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f4424d) {
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f4424d = true;
            boolean z9 = false;
            while (true) {
                int d10 = d();
                Fragment fragment = this.f4423c;
                int i10 = fragment.f4200e;
                if (d10 == i10) {
                    if (!z9 && i10 == -1 && fragment.f4214q && !fragment.y0() && !this.f4423c.f4215r) {
                        if (f0.J0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f4423c);
                        }
                        this.f4422b.p().g(this.f4423c, true);
                        this.f4422b.s(this);
                        if (f0.J0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f4423c);
                        }
                        this.f4423c.u0();
                    }
                    Fragment fragment2 = this.f4423c;
                    if (fragment2.S) {
                        if (fragment2.M != null && (viewGroup = fragment2.L) != null) {
                            w0 r9 = w0.r(viewGroup, fragment2.d0());
                            if (this.f4423c.E) {
                                r9.g(this);
                            } else {
                                r9.i(this);
                            }
                        }
                        Fragment fragment3 = this.f4423c;
                        f0 f0Var = fragment3.f4221x;
                        if (f0Var != null) {
                            f0Var.H0(fragment3);
                        }
                        Fragment fragment4 = this.f4423c;
                        fragment4.S = false;
                        fragment4.V0(fragment4.E);
                        this.f4423c.f4223z.J();
                    }
                    return;
                }
                if (d10 > i10) {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            continue;
                        case 1:
                            e();
                            continue;
                        case 2:
                            j();
                            f();
                            continue;
                        case 3:
                            a();
                            continue;
                        case 4:
                            if (fragment.M != null && (viewGroup3 = fragment.L) != null) {
                                w0.r(viewGroup3, fragment.d0()).f(w0.c.b.k(this.f4423c.M.getVisibility()), this);
                            }
                            this.f4423c.f4200e = 4;
                            continue;
                        case 5:
                            t();
                            continue;
                        case 6:
                            fragment.f4200e = 6;
                            continue;
                        case 7:
                            p();
                            continue;
                        default:
                            continue;
                    }
                } else {
                    switch (i10 - 1) {
                        case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                            i();
                            continue;
                        case 0:
                            if (fragment.f4215r && this.f4422b.q(fragment.f4207j) == null) {
                                this.f4422b.B(this.f4423c.f4207j, q());
                            }
                            g();
                            continue;
                        case 1:
                            h();
                            this.f4423c.f4200e = 1;
                            continue;
                        case 2:
                            fragment.f4217t = false;
                            fragment.f4200e = 2;
                            continue;
                        case 3:
                            if (f0.J0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f4423c);
                            }
                            Fragment fragment5 = this.f4423c;
                            if (fragment5.f4215r) {
                                this.f4422b.B(fragment5.f4207j, q());
                            } else if (fragment5.M != null && fragment5.f4204g == null) {
                                r();
                            }
                            Fragment fragment6 = this.f4423c;
                            if (fragment6.M != null && (viewGroup2 = fragment6.L) != null) {
                                w0.r(viewGroup2, fragment6.d0()).h(this);
                            }
                            this.f4423c.f4200e = 3;
                            continue;
                        case 4:
                            u();
                            continue;
                        case 5:
                            fragment.f4200e = 5;
                            continue;
                        case 6:
                            n();
                            continue;
                        default:
                            continue;
                    }
                }
                z9 = true;
            }
        } finally {
            this.f4424d = false;
        }
    }

    void n() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f4423c);
        }
        this.f4423c.B1();
        this.f4421a.f(this.f4423c, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ClassLoader classLoader) {
        Bundle bundle = this.f4423c.f4202f;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f4423c.f4202f.getBundle("savedInstanceState") == null) {
            this.f4423c.f4202f.putBundle("savedInstanceState", new Bundle());
        }
        Fragment fragment = this.f4423c;
        fragment.f4204g = fragment.f4202f.getSparseParcelableArray("viewState");
        Fragment fragment2 = this.f4423c;
        fragment2.f4205h = fragment2.f4202f.getBundle("viewRegistryState");
        l0 l0Var = (l0) this.f4423c.f4202f.getParcelable("state");
        if (l0Var != null) {
            Fragment fragment3 = this.f4423c;
            fragment3.f4210m = l0Var.f4396p;
            fragment3.f4211n = l0Var.f4397q;
            Boolean bool = fragment3.f4206i;
            if (bool != null) {
                fragment3.O = bool.booleanValue();
                this.f4423c.f4206i = null;
            } else {
                fragment3.O = l0Var.f4398r;
            }
        }
        Fragment fragment4 = this.f4423c;
        if (fragment4.O) {
            return;
        }
        fragment4.N = true;
    }

    void p() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f4423c);
        }
        View X = this.f4423c.X();
        if (X != null && l(X)) {
            boolean requestFocus = X.requestFocus();
            if (f0.J0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(X);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f4423c);
                sb.append(" resulting in focused view ");
                sb.append(this.f4423c.M.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f4423c.T1(null);
        this.f4423c.F1();
        this.f4421a.i(this.f4423c, false);
        this.f4422b.B(this.f4423c.f4207j, null);
        Fragment fragment = this.f4423c;
        fragment.f4202f = null;
        fragment.f4204g = null;
        fragment.f4205h = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f4423c;
        if (fragment.f4200e == -1 && (bundle = fragment.f4202f) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new l0(this.f4423c));
        if (this.f4423c.f4200e > -1) {
            Bundle bundle3 = new Bundle();
            this.f4423c.G1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f4421a.j(this.f4423c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f4423c.f4197b0.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle R0 = this.f4423c.f4223z.R0();
            if (!R0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", R0);
            }
            if (this.f4423c.M != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f4423c.f4204g;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f4423c.f4205h;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f4423c.f4208k;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f4423c.M == null) {
            return;
        }
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f4423c + " with view " + this.f4423c.M);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f4423c.M.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f4423c.f4204g = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f4423c.Y.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f4423c.f4205h = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i10) {
        this.f4425e = i10;
    }

    void t() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f4423c);
        }
        this.f4423c.H1();
        this.f4421a.k(this.f4423c, false);
    }

    void u() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f4423c);
        }
        this.f4423c.I1();
        this.f4421a.l(this.f4423c, false);
    }
}
