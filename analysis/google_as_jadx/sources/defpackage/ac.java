package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: ac  reason: default package */
/* loaded from: classes.dex */
public class ac implements ComponentCallbacks, View.OnCreateContextMenuListener, abc, ack, aat, ajg {
    static final Object e = new Object();
    bd A;
    am B;
    public bd C;
    public ac D;
    int E;
    int F;
    String G;
    boolean H;
    boolean I;
    public boolean J;
    public boolean K;
    boolean L;
    boolean M;
    public boolean N;
    public ViewGroup O;
    public View P;
    boolean Q;
    public boolean R;
    public aa S;
    boolean T;
    public LayoutInflater U;
    boolean V;
    public String W;
    aay X;
    bs Y;
    abl Z;
    private int a;
    acg aa;
    public final ArrayList ab;
    public aaz ac;
    public csx ad;
    private final pac b;
    int f;
    public Bundle g;
    SparseArray h;
    Bundle i;
    Boolean j;
    public String k;
    public Bundle l;
    ac m;
    String n;
    int o;
    public Boolean p;
    public boolean q;
    boolean r;
    boolean s;
    boolean t;
    boolean u;
    boolean v;
    boolean w;
    boolean x;
    boolean y;
    int z;

    public ac() {
        this.f = -1;
        this.k = UUID.randomUUID().toString();
        this.n = null;
        this.p = null;
        this.C = new bd();
        this.M = true;
        this.R = true;
        this.X = aay.RESUMED;
        this.Z = new abl();
        new AtomicInteger();
        this.ab = new ArrayList();
        this.b = new pac(this, null);
        b();
    }

    @Deprecated
    public static ac B(Context context, String str, Bundle bundle) {
        try {
            ClassLoader classLoader = context.getClassLoader();
            int i = al.a;
            try {
                ac acVar = (ac) al.a(classLoader, str).getConstructor(null).newInstance(null);
                if (bundle != null) {
                    bundle.setClassLoader(acVar.getClass().getClassLoader());
                    acVar.aa(bundle);
                }
                return acVar;
            } catch (ClassCastException e2) {
                throw new ab("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e2);
            } catch (ClassNotFoundException e3) {
                throw new ab("Unable to instantiate fragment " + str + ": make sure class name exists", e3);
            }
        } catch (IllegalAccessException e4) {
            throw new ab(a.am(str, "Unable to instantiate fragment ", ": make sure class name exists, is public, and has an empty constructor that is public"), e4);
        } catch (InstantiationException e5) {
            throw new ab(a.am(str, "Unable to instantiate fragment ", ": make sure class name exists, is public, and has an empty constructor that is public"), e5);
        } catch (NoSuchMethodException e6) {
            throw new ab(a.am(str, "Unable to instantiate fragment ", ": could not find Fragment constructor"), e6);
        } catch (InvocationTargetException e7) {
            throw new ab(a.am(str, "Unable to instantiate fragment ", ": calling Fragment constructor caused an exception"), e7);
        }
    }

    private final int aQ() {
        aay aayVar = this.X;
        if (aayVar != aay.INITIALIZED && this.D != null) {
            return Math.min(aayVar.ordinal(), this.D.aQ());
        }
        return aayVar.ordinal();
    }

    private final void b() {
        this.ac = new aaz(this);
        this.ad = wp.y(this);
        this.aa = null;
        if (!this.ab.contains(this.b)) {
            pac pacVar = this.b;
            if (this.f >= 0) {
                pacVar.P();
            } else {
                this.ab.add(pacVar);
            }
        }
    }

    public final ac A(boolean z) {
        String str;
        if (z) {
            int i = zz.a;
            aab aabVar = new aab(this);
            zz.d(aabVar);
            zy b = zz.b(this);
            if (b.b.contains(zx.DETECT_TARGET_FRAGMENT_USAGE) && zz.e(b, getClass(), aabVar.getClass())) {
                zz.c(b, aabVar);
            }
        }
        ac acVar = this.m;
        if (acVar != null) {
            return acVar;
        }
        bd bdVar = this.A;
        if (bdVar != null && (str = this.n) != null) {
            return bdVar.c(str);
        }
        return null;
    }

    public final ah C() {
        am amVar = this.B;
        if (amVar == null) {
            return null;
        }
        return (ah) amVar.b;
    }

    public final ah D() {
        ah C = C();
        if (C != null) {
            return C;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " not attached to an activity."));
    }

    public final bd E() {
        if (this.B != null) {
            return this.C;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " has not been attached yet."));
    }

    public final bd F() {
        bd bdVar = this.A;
        if (bdVar != null) {
            return bdVar;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " not associated with a fragment manager."));
    }

    public final LayoutInflater G(Bundle bundle) {
        LayoutInflater d = d(bundle);
        this.U = d;
        return d;
    }

    public View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.a;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public final View I() {
        View view = this.P;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    @Override // defpackage.abc
    public final aaz J() {
        return this.ac;
    }

    @Override // defpackage.aat
    public acg K() {
        Application application;
        if (this.A != null) {
            if (this.aa == null) {
                Context applicationContext = v().getApplicationContext();
                while (true) {
                    if (applicationContext instanceof ContextWrapper) {
                        if (applicationContext instanceof Application) {
                            application = (Application) applicationContext;
                            break;
                        }
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    } else {
                        application = null;
                        break;
                    }
                }
                if (application == null && bd.V(3)) {
                    Objects.toString(v().getApplicationContext());
                }
                this.aa = new aca(application, this, this.l);
            }
            return this.aa;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.aat
    public final aco L() {
        Application application;
        Context applicationContext = v().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        if (application == null && bd.V(3)) {
            Objects.toString(v().getApplicationContext());
        }
        acp acpVar = new acp();
        if (application != null) {
            acpVar.b(acf.b, application);
        }
        acpVar.b(abw.a, this);
        acpVar.b(abw.b, this);
        Bundle bundle = this.l;
        if (bundle != null) {
            acpVar.b(abw.c, bundle);
        }
        return acpVar;
    }

    public final Object M() {
        am amVar = this.B;
        if (amVar == null) {
            return null;
        }
        return ((ag) amVar).a;
    }

    public final String N(int i) {
        return w().getString(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void O() {
        b();
        this.W = this.k;
        this.k = UUID.randomUUID().toString();
        this.q = false;
        this.r = false;
        this.u = false;
        this.v = false;
        this.x = false;
        this.z = 0;
        this.A = null;
        this.C = new bd();
        this.B = null;
        this.E = 0;
        this.F = 0;
        this.G = null;
        this.H = false;
        this.I = false;
    }

    @Deprecated
    public void P(Bundle bundle) {
        this.N = true;
    }

    @Deprecated
    public void Q(int i, int i2, Intent intent) {
        if (bd.V(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    @Deprecated
    public void R(Activity activity) {
        this.N = true;
    }

    public void T() {
        this.N = true;
    }

    public void U() {
        this.N = true;
    }

    public void V() {
        this.N = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void X() {
        Bundle bundle;
        Bundle bundle2 = this.g;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        W(this.P, bundle);
        this.C.C(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void Y() {
        Bundle bundle;
        Bundle bundle2 = this.g;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.C.M(bundle);
            this.C.r();
        }
    }

    public final void Z(int i, int i2, int i3, int i4) {
        if (this.S == null && i == 0) {
            i = 0;
            if (i2 == 0) {
                if (i3 == 0) {
                    if (i4 != 0) {
                        i2 = 0;
                        i3 = 0;
                    } else {
                        return;
                    }
                } else {
                    i2 = 0;
                }
            }
        }
        y().b = i;
        y().c = i2;
        y().d = i3;
        y().e = i4;
    }

    public aj aW() {
        return new y(this);
    }

    public final void aa(Bundle bundle) {
        bd bdVar = this.A;
        if (bdVar != null && bdVar.Y()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.l = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ab(View view) {
        y().m = view;
    }

    public final void ac(boolean z) {
        if (this.M != z) {
            this.M = z;
            if (this.L && aj() && !ak()) {
                this.B.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ad(int i) {
        if (this.S == null && i == 0) {
            return;
        }
        y();
        this.S.f = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ae(boolean z) {
        if (this.S == null) {
            return;
        }
        y().a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void af(ArrayList arrayList, ArrayList arrayList2) {
        y();
        aa aaVar = this.S;
        aaVar.g = arrayList;
        aaVar.h = arrayList2;
    }

    @Deprecated
    public void ag(boolean z) {
        bd bdVar;
        int i = zz.a;
        aad aadVar = new aad(this, z);
        zz.d(aadVar);
        zy b = zz.b(this);
        if (b.b.contains(zx.DETECT_SET_USER_VISIBLE_HINT) && zz.e(b, getClass(), aadVar.getClass())) {
            zz.c(b, aadVar);
        }
        if (!this.R && z && this.f < 5 && (bdVar = this.A) != null && aj() && this.V) {
            bdVar.K(bdVar.i(this));
        }
        this.R = z;
        boolean z2 = false;
        if (this.f < 5 && !z) {
            z2 = true;
        }
        this.Q = z2;
        if (this.g != null) {
            this.j = Boolean.valueOf(z);
        }
    }

    public final void ah(Intent intent) {
        am amVar = this.B;
        if (amVar != null) {
            ogo.e(intent, "intent");
            amVar.c.startActivity(intent, null);
            return;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " not attached to Activity"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean ai() {
        aa aaVar = this.S;
        if (aaVar == null) {
            return false;
        }
        return aaVar.a;
    }

    public final boolean aj() {
        if (this.B != null && this.q) {
            return true;
        }
        return false;
    }

    public final boolean ak() {
        ac acVar;
        if (this.H) {
            return true;
        }
        if (this.A != null && (acVar = this.D) != null && acVar.ak()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean al() {
        if (this.z > 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public final LayoutInflater am() {
        am amVar = this.B;
        if (amVar != null) {
            ah ahVar = ((ag) amVar).a;
            LayoutInflater cloneInContext = ahVar.getLayoutInflater().cloneInContext(ahVar);
            cloneInContext.setFactory2(this.C.c);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public final void an() {
        this.N = true;
    }

    @Deprecated
    public final void ao() {
        if (!this.L) {
            this.L = true;
            if (aj() && !ak()) {
                this.B.c();
            }
        }
    }

    @Deprecated
    public final void ap(ac acVar) {
        int i = zz.a;
        aac aacVar = new aac(this, acVar);
        zz.d(aacVar);
        zy b = zz.b(this);
        if (b.b.contains(zx.DETECT_TARGET_FRAGMENT_USAGE) && zz.e(b, getClass(), aacVar.getClass())) {
            zz.c(b, aacVar);
        }
        bd bdVar = this.A;
        bd bdVar2 = acVar.A;
        if (bdVar != null && bdVar2 != null && bdVar != bdVar2) {
            throw new IllegalArgumentException(a.al(acVar, "Fragment ", " must share the same FragmentManager to be set as a target fragment"));
        }
        for (ac acVar2 = acVar; acVar2 != null; acVar2 = acVar2.A(false)) {
            if (acVar2.equals(this)) {
                throw new IllegalArgumentException("Setting " + acVar + " as the target of " + this + " would create a target cycle");
            }
        }
        if (this.A != null && acVar.A != null) {
            this.n = acVar.k;
            this.m = null;
        } else {
            this.n = null;
            this.m = acVar;
        }
        this.o = 0;
    }

    public boolean aq() {
        return false;
    }

    @Deprecated
    public boolean ar() {
        return false;
    }

    @Override // defpackage.ajg
    public final chy au() {
        return (chy) this.ad.a;
    }

    @Override // defpackage.ack
    public final bdx av() {
        if (this.A != null) {
            if (aQ() != aay.INITIALIZED.ordinal()) {
                bh bhVar = this.A.u;
                bdx bdxVar = (bdx) bhVar.d.get(this.k);
                if (bdxVar == null) {
                    bdx bdxVar2 = new bdx((char[]) null);
                    bhVar.d.put(this.k, bdxVar2);
                    return bdxVar2;
                }
                return bdxVar;
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public LayoutInflater d(Bundle bundle) {
        return am();
    }

    public void f(Context context) {
        Activity activity;
        this.N = true;
        am amVar = this.B;
        if (amVar == null) {
            activity = null;
        } else {
            activity = amVar.b;
        }
        if (activity != null) {
            this.N = false;
            R(activity);
        }
    }

    public void g(Bundle bundle) {
        this.N = true;
        Y();
        bd bdVar = this.C;
        if (bdVar.k > 0) {
            return;
        }
        bdVar.r();
    }

    public final Bundle getArguments() {
        return this.l;
    }

    public void h() {
        this.N = true;
    }

    public void i() {
        this.N = true;
    }

    public void k() {
        this.N = true;
    }

    public void l() {
        this.N = true;
    }

    public void m(Bundle bundle) {
        this.N = true;
    }

    public void n(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.C.noteStateNotSaved();
        this.y = true;
        this.Y = new bs(this, av(), new Runnable() { // from class: x
            @Override // java.lang.Runnable
            public final void run() {
                ac acVar = ac.this;
                bs bsVar = acVar.Y;
                bsVar.b.c(acVar.i);
                acVar.i = null;
            }
        });
        View H = H(layoutInflater, viewGroup, bundle);
        this.P = H;
        if (H != null) {
            this.Y.b();
            if (bd.V(3)) {
                Objects.toString(this.P);
                toString();
            }
            wo.d(this.P, this.Y);
            wp.d(this.P, this.Y);
            wp.f(this.P, this.Y);
            this.Z.h(this.Y);
        } else if (this.Y.a == null) {
            this.Y = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.N = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        D().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.N = true;
    }

    public final int q() {
        aa aaVar = this.S;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.b;
    }

    public final int r() {
        aa aaVar = this.S;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.c;
    }

    public final int s() {
        aa aaVar = this.S;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.d;
    }

    public final int t() {
        aa aaVar = this.S;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.k);
        if (this.E != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.E));
        }
        if (this.G != null) {
            sb.append(" tag=");
            sb.append(this.G);
        }
        sb.append(")");
        return sb.toString();
    }

    public Context u() {
        am amVar = this.B;
        if (amVar == null) {
            return null;
        }
        return amVar.c;
    }

    public final Context v() {
        Context u = u();
        if (u != null) {
            return u;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " not attached to a context."));
    }

    public final Resources w() {
        return v().getResources();
    }

    public final Bundle x() {
        Bundle bundle = this.l;
        if (bundle != null) {
            return bundle;
        }
        throw new IllegalStateException(a.al(this, "Fragment ", " does not have any arguments."));
    }

    public final aa y() {
        if (this.S == null) {
            this.S = new aa();
        }
        return this.S;
    }

    @Deprecated
    public final ac z() {
        return A(true);
    }

    public ac(int i) {
        this();
        this.a = i;
    }

    @Deprecated
    public void as() {
    }

    @Deprecated
    public void at() {
    }

    public void j(Bundle bundle) {
    }

    @Deprecated
    public void S(Menu menu, MenuInflater menuInflater) {
    }

    public void W(View view, Bundle bundle) {
    }
}
