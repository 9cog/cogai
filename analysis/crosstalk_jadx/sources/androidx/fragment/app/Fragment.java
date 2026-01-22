package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.x1;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.g;
import androidx.lifecycle.g0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.l, androidx.lifecycle.k0, androidx.lifecycle.f, v1.d {

    /* renamed from: g0  reason: collision with root package name */
    static final Object f4195g0 = new Object();
    Fragment A;
    int B;
    int C;
    String D;
    boolean E;
    boolean F;
    boolean G;
    boolean H;
    boolean I;
    private boolean K;
    ViewGroup L;
    View M;
    boolean N;
    f P;
    Handler Q;
    boolean S;
    LayoutInflater T;
    boolean U;
    public String V;
    androidx.lifecycle.m X;
    s0 Y;

    /* renamed from: a0  reason: collision with root package name */
    g0.b f4196a0;

    /* renamed from: b0  reason: collision with root package name */
    v1.c f4197b0;

    /* renamed from: c0  reason: collision with root package name */
    private int f4198c0;

    /* renamed from: f  reason: collision with root package name */
    Bundle f4202f;

    /* renamed from: g  reason: collision with root package name */
    SparseArray<Parcelable> f4204g;

    /* renamed from: h  reason: collision with root package name */
    Bundle f4205h;

    /* renamed from: i  reason: collision with root package name */
    Boolean f4206i;

    /* renamed from: k  reason: collision with root package name */
    Bundle f4208k;

    /* renamed from: l  reason: collision with root package name */
    Fragment f4209l;

    /* renamed from: n  reason: collision with root package name */
    int f4211n;

    /* renamed from: p  reason: collision with root package name */
    boolean f4213p;

    /* renamed from: q  reason: collision with root package name */
    boolean f4214q;

    /* renamed from: r  reason: collision with root package name */
    boolean f4215r;

    /* renamed from: s  reason: collision with root package name */
    boolean f4216s;

    /* renamed from: t  reason: collision with root package name */
    boolean f4217t;

    /* renamed from: u  reason: collision with root package name */
    boolean f4218u;

    /* renamed from: v  reason: collision with root package name */
    boolean f4219v;

    /* renamed from: w  reason: collision with root package name */
    int f4220w;

    /* renamed from: x  reason: collision with root package name */
    f0 f4221x;

    /* renamed from: y  reason: collision with root package name */
    x<?> f4222y;

    /* renamed from: e  reason: collision with root package name */
    int f4200e = -1;

    /* renamed from: j  reason: collision with root package name */
    String f4207j = UUID.randomUUID().toString();

    /* renamed from: m  reason: collision with root package name */
    String f4210m = null;

    /* renamed from: o  reason: collision with root package name */
    private Boolean f4212o = null;

    /* renamed from: z  reason: collision with root package name */
    f0 f4223z = new g0();
    boolean J = true;
    boolean O = true;
    Runnable R = new a();
    g.b W = g.b.RESUMED;
    androidx.lifecycle.r<androidx.lifecycle.l> Z = new androidx.lifecycle.r<>();

    /* renamed from: d0  reason: collision with root package name */
    private final AtomicInteger f4199d0 = new AtomicInteger();

    /* renamed from: e0  reason: collision with root package name */
    private final ArrayList<i> f4201e0 = new ArrayList<>();

    /* renamed from: f0  reason: collision with root package name */
    private final i f4203f0 = new b();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.a2();
        }
    }

    /* loaded from: classes.dex */
    class b extends i {
        b() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.i
        void a() {
            Fragment.this.f4197b0.c();
            androidx.lifecycle.a0.c(Fragment.this);
            Bundle bundle = Fragment.this.f4202f;
            Fragment.this.f4197b0.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.G(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ w0 f4228e;

        d(w0 w0Var) {
            this.f4228e = w0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4228e.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends u {
        e() {
        }

        @Override // androidx.fragment.app.u
        public View c(int i10) {
            View view = Fragment.this.M;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.u
        public boolean d() {
            return Fragment.this.M != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        View f4231a;

        /* renamed from: b  reason: collision with root package name */
        boolean f4232b;

        /* renamed from: c  reason: collision with root package name */
        int f4233c;

        /* renamed from: d  reason: collision with root package name */
        int f4234d;

        /* renamed from: e  reason: collision with root package name */
        int f4235e;

        /* renamed from: f  reason: collision with root package name */
        int f4236f;

        /* renamed from: g  reason: collision with root package name */
        int f4237g;

        /* renamed from: h  reason: collision with root package name */
        ArrayList<String> f4238h;

        /* renamed from: i  reason: collision with root package name */
        ArrayList<String> f4239i;

        /* renamed from: j  reason: collision with root package name */
        Object f4240j = null;

        /* renamed from: k  reason: collision with root package name */
        Object f4241k;

        /* renamed from: l  reason: collision with root package name */
        Object f4242l;

        /* renamed from: m  reason: collision with root package name */
        Object f4243m;

        /* renamed from: n  reason: collision with root package name */
        Object f4244n;

        /* renamed from: o  reason: collision with root package name */
        Object f4245o;

        /* renamed from: p  reason: collision with root package name */
        Boolean f4246p;

        /* renamed from: q  reason: collision with root package name */
        Boolean f4247q;

        /* renamed from: r  reason: collision with root package name */
        x1 f4248r;

        /* renamed from: s  reason: collision with root package name */
        x1 f4249s;

        /* renamed from: t  reason: collision with root package name */
        float f4250t;

        /* renamed from: u  reason: collision with root package name */
        View f4251u;

        /* renamed from: v  reason: collision with root package name */
        boolean f4252v;

        f() {
            Object obj = Fragment.f4195g0;
            this.f4241k = obj;
            this.f4242l = null;
            this.f4243m = obj;
            this.f4244n = null;
            this.f4245o = obj;
            this.f4248r = null;
            this.f4249s = null;
            this.f4250t = 1.0f;
            this.f4251u = null;
        }
    }

    /* loaded from: classes.dex */
    static class g {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* loaded from: classes.dex */
    public static class h extends RuntimeException {
        public h(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class i {
        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }

        abstract void a();
    }

    public Fragment() {
        t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0() {
        this.Y.d(this.f4205h);
        this.f4205h = null;
    }

    private f J() {
        if (this.P == null) {
            this.P = new f();
        }
        return this.P;
    }

    private void K1(i iVar) {
        if (this.f4200e >= 0) {
            iVar.a();
        } else {
            this.f4201e0.add(iVar);
        }
    }

    private void P1() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.M != null) {
            Bundle bundle = this.f4202f;
            Q1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f4202f = null;
    }

    private int a0() {
        g.b bVar = this.W;
        return (bVar == g.b.INITIALIZED || this.A == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.A.a0());
    }

    private Fragment q0(boolean z9) {
        String str;
        if (z9) {
            m1.d.j(this);
        }
        Fragment fragment = this.f4209l;
        if (fragment != null) {
            return fragment;
        }
        f0 f0Var = this.f4221x;
        if (f0Var == null || (str = this.f4210m) == null) {
            return null;
        }
        return f0Var.g0(str);
    }

    private void t0() {
        this.X = new androidx.lifecycle.m(this);
        this.f4197b0 = v1.c.a(this);
        this.f4196a0 = null;
        if (this.f4201e0.contains(this.f4203f0)) {
            return;
        }
        K1(this.f4203f0);
    }

    @Deprecated
    public static Fragment v0(Context context, String str, Bundle bundle) {
        try {
            Fragment newInstance = w.d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(newInstance.getClass().getClassLoader());
                newInstance.S1(bundle);
            }
            return newInstance;
        } catch (IllegalAccessException e10) {
            throw new h("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new h("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new h("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new h("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A0() {
        f fVar = this.P;
        if (fVar == null) {
            return false;
        }
        return fVar.f4252v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A1(Menu menu) {
        if (this.E) {
            return;
        }
        if (this.I && this.J) {
            a1(menu);
        }
        this.f4223z.L(menu);
    }

    public final boolean B0() {
        return this.f4214q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B1() {
        this.f4223z.N();
        if (this.M != null) {
            this.Y.a(g.a.ON_PAUSE);
        }
        this.X.h(g.a.ON_PAUSE);
        this.f4200e = 6;
        this.K = false;
        b1();
        if (this.K) {
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onPause()");
    }

    public final boolean C0() {
        f0 f0Var = this.f4221x;
        if (f0Var == null) {
            return false;
        }
        return f0Var.Q0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C1(boolean z9) {
        c1(z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D1(Menu menu) {
        boolean z9 = false;
        if (this.E) {
            return false;
        }
        if (this.I && this.J) {
            z9 = true;
            d1(menu);
        }
        return z9 | this.f4223z.P(menu);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E0() {
        this.f4223z.Z0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E1() {
        boolean O0 = this.f4221x.O0(this);
        Boolean bool = this.f4212o;
        if (bool == null || bool.booleanValue() != O0) {
            this.f4212o = Boolean.valueOf(O0);
            e1(O0);
            this.f4223z.Q();
        }
    }

    @Deprecated
    public void F0(Bundle bundle) {
        this.K = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F1() {
        this.f4223z.Z0();
        this.f4223z.b0(true);
        this.f4200e = 7;
        this.K = false;
        g1();
        if (!this.K) {
            throw new z0("Fragment " + this + " did not call through to super.onResume()");
        }
        androidx.lifecycle.m mVar = this.X;
        g.a aVar = g.a.ON_RESUME;
        mVar.h(aVar);
        if (this.M != null) {
            this.Y.a(aVar);
        }
        this.f4223z.R();
    }

    void G(boolean z9) {
        ViewGroup viewGroup;
        f0 f0Var;
        f fVar = this.P;
        if (fVar != null) {
            fVar.f4252v = false;
        }
        if (this.M == null || (viewGroup = this.L) == null || (f0Var = this.f4221x) == null) {
            return;
        }
        w0 r9 = w0.r(viewGroup, f0Var);
        r9.t();
        if (z9) {
            this.f4222y.g().post(new d(r9));
        } else {
            r9.k();
        }
        Handler handler = this.Q;
        if (handler != null) {
            handler.removeCallbacks(this.R);
            this.Q = null;
        }
    }

    @Deprecated
    public void G0(int i10, int i11, Intent intent) {
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G1(Bundle bundle) {
        h1(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u H() {
        return new e();
    }

    @Deprecated
    public void H0(Activity activity) {
        this.K = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H1() {
        this.f4223z.Z0();
        this.f4223z.b0(true);
        this.f4200e = 5;
        this.K = false;
        i1();
        if (!this.K) {
            throw new z0("Fragment " + this + " did not call through to super.onStart()");
        }
        androidx.lifecycle.m mVar = this.X;
        g.a aVar = g.a.ON_START;
        mVar.h(aVar);
        if (this.M != null) {
            this.Y.a(aVar);
        }
        this.f4223z.S();
    }

    public void I(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.B));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.C));
        printWriter.print(" mTag=");
        printWriter.println(this.D);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f4200e);
        printWriter.print(" mWho=");
        printWriter.print(this.f4207j);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f4220w);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f4213p);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f4214q);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f4216s);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f4217t);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.E);
        printWriter.print(" mDetached=");
        printWriter.print(this.F);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.J);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.I);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.G);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.O);
        if (this.f4221x != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f4221x);
        }
        if (this.f4222y != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f4222y);
        }
        if (this.A != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.A);
        }
        if (this.f4208k != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f4208k);
        }
        if (this.f4202f != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f4202f);
        }
        if (this.f4204g != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f4204g);
        }
        if (this.f4205h != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f4205h);
        }
        Fragment q02 = q0(false);
        if (q02 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(q02);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f4211n);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(e0());
        if (R() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(R());
        }
        if (U() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(U());
        }
        if (f0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(f0());
        }
        if (g0() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(g0());
        }
        if (this.L != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.L);
        }
        if (this.M != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.M);
        }
        if (O() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(O());
        }
        if (getContext() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f4223z + ":");
        f0 f0Var = this.f4223z;
        f0Var.X(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public void I0(Context context) {
        this.K = true;
        x<?> xVar = this.f4222y;
        Activity e10 = xVar == null ? null : xVar.e();
        if (e10 != null) {
            this.K = false;
            H0(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I1() {
        this.f4223z.U();
        if (this.M != null) {
            this.Y.a(g.a.ON_STOP);
        }
        this.X.h(g.a.ON_STOP);
        this.f4200e = 4;
        this.K = false;
        j1();
        if (this.K) {
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onStop()");
    }

    @Deprecated
    public void J0(Fragment fragment) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J1() {
        Bundle bundle = this.f4202f;
        k1(this.M, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f4223z.V();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment K(String str) {
        return str.equals(this.f4207j) ? this : this.f4223z.k0(str);
    }

    public boolean K0(MenuItem menuItem) {
        return false;
    }

    public final s L() {
        x<?> xVar = this.f4222y;
        if (xVar == null) {
            return null;
        }
        return (s) xVar.e();
    }

    public void L0(Bundle bundle) {
        this.K = true;
        O1();
        if (this.f4223z.P0(1)) {
            return;
        }
        this.f4223z.C();
    }

    public final s L1() {
        s L = L();
        if (L != null) {
            return L;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public boolean M() {
        Boolean bool;
        f fVar = this.P;
        if (fVar == null || (bool = fVar.f4247q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public Animation M0(int i10, boolean z9, int i11) {
        return null;
    }

    public final Context M1() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public boolean N() {
        Boolean bool;
        f fVar = this.P;
        if (fVar == null || (bool = fVar.f4246p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public Animator N0(int i10, boolean z9, int i11) {
        return null;
    }

    public final View N1() {
        View r02 = r0();
        if (r02 != null) {
            return r02;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    View O() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4231a;
    }

    @Deprecated
    public void O0(Menu menu, MenuInflater menuInflater) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O1() {
        Bundle bundle;
        Bundle bundle2 = this.f4202f;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f4223z.k1(bundle);
        this.f4223z.C();
    }

    public final Bundle P() {
        return this.f4208k;
    }

    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.f4198c0;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public final f0 Q() {
        if (this.f4222y != null) {
            return this.f4223z;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public void Q0() {
        this.K = true;
    }

    final void Q1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f4204g;
        if (sparseArray != null) {
            this.M.restoreHierarchyState(sparseArray);
            this.f4204g = null;
        }
        this.K = false;
        l1(bundle);
        if (this.K) {
            if (this.M != null) {
                this.Y.a(g.a.ON_CREATE);
                return;
            }
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onViewStateRestored()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int R() {
        f fVar = this.P;
        if (fVar == null) {
            return 0;
        }
        return fVar.f4233c;
    }

    @Deprecated
    public void R0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R1(int i10, int i11, int i12, int i13) {
        if (this.P == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        J().f4233c = i10;
        J().f4234d = i11;
        J().f4235e = i12;
        J().f4236f = i13;
    }

    public Object S() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4240j;
    }

    public void S0() {
        this.K = true;
    }

    public void S1(Bundle bundle) {
        if (this.f4221x != null && C0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f4208k = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x1 T() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4248r;
    }

    public void T0() {
        this.K = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T1(View view) {
        J().f4251u = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int U() {
        f fVar = this.P;
        if (fVar == null) {
            return 0;
        }
        return fVar.f4234d;
    }

    public LayoutInflater U0(Bundle bundle) {
        return Z(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U1(int i10) {
        if (this.P == null && i10 == 0) {
            return;
        }
        J();
        this.P.f4237g = i10;
    }

    public Object V() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4242l;
    }

    public void V0(boolean z9) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V1(boolean z9) {
        if (this.P == null) {
            return;
        }
        J().f4232b = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x1 W() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4249s;
    }

    @Deprecated
    public void W0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.K = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W1(float f10) {
        J().f4250t = f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View X() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4251u;
    }

    public void X0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.K = true;
        x<?> xVar = this.f4222y;
        Activity e10 = xVar == null ? null : xVar.e();
        if (e10 != null) {
            this.K = false;
            W0(e10, attributeSet, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X1(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        J();
        f fVar = this.P;
        fVar.f4238h = arrayList;
        fVar.f4239i = arrayList2;
    }

    public final Object Y() {
        x<?> xVar = this.f4222y;
        if (xVar == null) {
            return null;
        }
        return xVar.i();
    }

    public void Y0(boolean z9) {
    }

    @Deprecated
    public void Y1(Intent intent, int i10, Bundle bundle) {
        if (this.f4222y != null) {
            d0().W0(this, intent, i10, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public LayoutInflater Z(Bundle bundle) {
        x<?> xVar = this.f4222y;
        if (xVar != null) {
            LayoutInflater j10 = xVar.j();
            androidx.core.view.k.a(j10, this.f4223z.x0());
            return j10;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public boolean Z0(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void Z1(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (this.f4222y == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i10 + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        d0().X0(this, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    @Deprecated
    public void a1(Menu menu) {
    }

    public void a2() {
        if (this.P == null || !J().f4252v) {
            return;
        }
        if (this.f4222y == null) {
            J().f4252v = false;
        } else if (Looper.myLooper() != this.f4222y.g().getLooper()) {
            this.f4222y.g().postAtFrontOfQueue(new c());
        } else {
            G(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b0() {
        f fVar = this.P;
        if (fVar == null) {
            return 0;
        }
        return fVar.f4237g;
    }

    public void b1() {
        this.K = true;
    }

    public final Fragment c0() {
        return this.A;
    }

    public void c1(boolean z9) {
    }

    public final f0 d0() {
        f0 f0Var = this.f4221x;
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Deprecated
    public void d1(Menu menu) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e0() {
        f fVar = this.P;
        if (fVar == null) {
            return false;
        }
        return fVar.f4232b;
    }

    public void e1(boolean z9) {
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f0() {
        f fVar = this.P;
        if (fVar == null) {
            return 0;
        }
        return fVar.f4235e;
    }

    @Deprecated
    public void f1(int i10, String[] strArr, int[] iArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g0() {
        f fVar = this.P;
        if (fVar == null) {
            return 0;
        }
        return fVar.f4236f;
    }

    public void g1() {
        this.K = true;
    }

    public Context getContext() {
        x<?> xVar = this.f4222y;
        if (xVar == null) {
            return null;
        }
        return xVar.f();
    }

    @Override // androidx.lifecycle.f
    public p1.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = M1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        if (application == null && f0.J0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + M1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        p1.d dVar = new p1.d();
        if (application != null) {
            dVar.c(g0.a.f4612g, application);
        }
        dVar.c(androidx.lifecycle.a0.f4577a, this);
        dVar.c(androidx.lifecycle.a0.f4578b, this);
        if (P() != null) {
            dVar.c(androidx.lifecycle.a0.f4579c, P());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.f
    public g0.b getDefaultViewModelProviderFactory() {
        if (this.f4221x != null) {
            if (this.f4196a0 == null) {
                Application application = null;
                Context applicationContext = M1().getApplicationContext();
                while (true) {
                    if (!(applicationContext instanceof ContextWrapper)) {
                        break;
                    } else if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    } else {
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    }
                }
                if (application == null && f0.J0(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + M1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                this.f4196a0 = new androidx.lifecycle.d0(application, this, P());
            }
            return this.f4196a0;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.l
    public androidx.lifecycle.g getLifecycle() {
        return this.X;
    }

    @Override // v1.d
    public final androidx.savedstate.a getSavedStateRegistry() {
        return this.f4197b0.b();
    }

    @Override // androidx.lifecycle.k0
    public androidx.lifecycle.j0 getViewModelStore() {
        if (this.f4221x != null) {
            if (a0() != g.b.INITIALIZED.ordinal()) {
                return this.f4221x.E0(this);
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float h0() {
        f fVar = this.P;
        if (fVar == null) {
            return 1.0f;
        }
        return fVar.f4250t;
    }

    public void h1(Bundle bundle) {
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public Object i0() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.f4243m;
        return obj == f4195g0 ? V() : obj;
    }

    public void i1() {
        this.K = true;
    }

    public final Resources j0() {
        return M1().getResources();
    }

    public void j1() {
        this.K = true;
    }

    public Object k0() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.f4241k;
        return obj == f4195g0 ? S() : obj;
    }

    public void k1(View view, Bundle bundle) {
    }

    public Object l0() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        return fVar.f4244n;
    }

    public void l1(Bundle bundle) {
        this.K = true;
    }

    public Object m0() {
        f fVar = this.P;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.f4245o;
        return obj == f4195g0 ? l0() : obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m1(Bundle bundle) {
        this.f4223z.Z0();
        this.f4200e = 3;
        this.K = false;
        F0(bundle);
        if (this.K) {
            P1();
            this.f4223z.y();
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> n0() {
        ArrayList<String> arrayList;
        f fVar = this.P;
        return (fVar == null || (arrayList = fVar.f4238h) == null) ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n1() {
        Iterator<i> it = this.f4201e0.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f4201e0.clear();
        this.f4223z.m(this.f4222y, H(), this);
        this.f4200e = 0;
        this.K = false;
        I0(this.f4222y.f());
        if (this.K) {
            this.f4221x.I(this);
            this.f4223z.z();
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onAttach()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> o0() {
        ArrayList<String> arrayList;
        f fVar = this.P;
        return (fVar == null || (arrayList = fVar.f4239i) == null) ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.K = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        L1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.K = true;
    }

    public final String p0(int i10) {
        return j0().getString(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p1(MenuItem menuItem) {
        if (this.E) {
            return false;
        }
        if (K0(menuItem)) {
            return true;
        }
        return this.f4223z.B(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q1(Bundle bundle) {
        this.f4223z.Z0();
        this.f4200e = 1;
        this.K = false;
        this.X.a(new androidx.lifecycle.j() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.j
            public void g(androidx.lifecycle.l lVar, g.a aVar) {
                View view;
                if (aVar != g.a.ON_STOP || (view = Fragment.this.M) == null) {
                    return;
                }
                g.a(view);
            }
        });
        L0(bundle);
        this.U = true;
        if (this.K) {
            this.X.h(g.a.ON_CREATE);
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onCreate()");
    }

    public View r0() {
        return this.M;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r1(Menu menu, MenuInflater menuInflater) {
        boolean z9 = false;
        if (this.E) {
            return false;
        }
        if (this.I && this.J) {
            z9 = true;
            O0(menu, menuInflater);
        }
        return z9 | this.f4223z.D(menu, menuInflater);
    }

    public LiveData<androidx.lifecycle.l> s0() {
        return this.Z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f4223z.Z0();
        this.f4219v = true;
        this.Y = new s0(this, getViewModelStore(), new Runnable() { // from class: androidx.fragment.app.n
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.this.D0();
            }
        });
        View P0 = P0(layoutInflater, viewGroup, bundle);
        this.M = P0;
        if (P0 == null) {
            if (this.Y.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.Y = null;
            return;
        }
        this.Y.b();
        if (f0.J0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.M + " for Fragment " + this);
        }
        androidx.lifecycle.l0.a(this.M, this.Y);
        androidx.lifecycle.m0.a(this.M, this.Y);
        v1.e.a(this.M, this.Y);
        this.Z.o(this.Y);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        Y1(intent, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t1() {
        this.f4223z.E();
        this.X.h(g.a.ON_DESTROY);
        this.f4200e = 0;
        this.K = false;
        this.U = false;
        Q0();
        if (this.K) {
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecognitionOptions.ITF);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f4207j);
        if (this.B != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.B));
        }
        if (this.D != null) {
            sb.append(" tag=");
            sb.append(this.D);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u0() {
        t0();
        this.V = this.f4207j;
        this.f4207j = UUID.randomUUID().toString();
        this.f4213p = false;
        this.f4214q = false;
        this.f4216s = false;
        this.f4217t = false;
        this.f4218u = false;
        this.f4220w = 0;
        this.f4221x = null;
        this.f4223z = new g0();
        this.f4222y = null;
        this.B = 0;
        this.C = 0;
        this.D = null;
        this.E = false;
        this.F = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u1() {
        this.f4223z.F();
        if (this.M != null && this.Y.getLifecycle().b().i(g.b.CREATED)) {
            this.Y.a(g.a.ON_DESTROY);
        }
        this.f4200e = 1;
        this.K = false;
        S0();
        if (this.K) {
            androidx.loader.app.a.b(this).c();
            this.f4219v = false;
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v1() {
        this.f4200e = -1;
        this.K = false;
        T0();
        this.T = null;
        if (this.K) {
            if (this.f4223z.I0()) {
                return;
            }
            this.f4223z.E();
            this.f4223z = new g0();
            return;
        }
        throw new z0("Fragment " + this + " did not call through to super.onDetach()");
    }

    public final boolean w0() {
        return this.f4222y != null && this.f4213p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater w1(Bundle bundle) {
        LayoutInflater U0 = U0(bundle);
        this.T = U0;
        return U0;
    }

    public final boolean x0() {
        f0 f0Var;
        return this.E || ((f0Var = this.f4221x) != null && f0Var.M0(this.A));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x1() {
        onLowMemory();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean y0() {
        return this.f4220w > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y1(boolean z9) {
        Y0(z9);
    }

    public final boolean z0() {
        f0 f0Var;
        return this.J && ((f0Var = this.f4221x) == null || f0Var.N0(this.A));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z1(MenuItem menuItem) {
        if (this.E) {
            return false;
        }
        if (this.I && this.J && Z0(menuItem)) {
            return true;
        }
        return this.f4223z.K(menuItem);
    }
}
