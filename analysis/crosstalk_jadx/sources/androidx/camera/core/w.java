package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.x0;
import h0.a1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: d  reason: collision with root package name */
    private u2<?> f2583d;

    /* renamed from: e  reason: collision with root package name */
    private u2<?> f2584e;

    /* renamed from: f  reason: collision with root package name */
    private u2<?> f2585f;

    /* renamed from: g  reason: collision with root package name */
    private k2 f2586g;

    /* renamed from: h  reason: collision with root package name */
    private u2<?> f2587h;

    /* renamed from: i  reason: collision with root package name */
    private Rect f2588i;

    /* renamed from: k  reason: collision with root package name */
    private h0 f2590k;

    /* renamed from: l  reason: collision with root package name */
    private x.k f2591l;

    /* renamed from: a  reason: collision with root package name */
    private final Set<d> f2580a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Object f2581b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private c f2582c = c.INACTIVE;

    /* renamed from: j  reason: collision with root package name */
    private Matrix f2589j = new Matrix();

    /* renamed from: m  reason: collision with root package name */
    private h2 f2592m = h2.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2593a;

        static {
            int[] iArr = new int[c.values().length];
            f2593a = iArr;
            try {
                iArr[c.INACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2593a[c.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        void b(x.p pVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum c {
        ACTIVE,
        INACTIVE
    }

    /* loaded from: classes.dex */
    public interface d {
        void b(w wVar);

        void e(w wVar);

        void g(w wVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public w(u2<?> u2Var) {
        this.f2584e = u2Var;
        this.f2585f = u2Var;
    }

    private void O(d dVar) {
        this.f2580a.remove(dVar);
    }

    private void a(d dVar) {
        this.f2580a.add(dVar);
    }

    public boolean A(h0 h0Var) {
        int n10 = n();
        if (n10 != 0) {
            if (n10 != 1) {
                if (n10 == 2) {
                    return h0Var.d();
                }
                throw new AssertionError("Unknown mirrorMode: " + n10);
            }
            return true;
        }
        return false;
    }

    public u2<?> B(f0 f0Var, u2<?> u2Var, u2<?> u2Var2) {
        u1 V;
        if (u2Var2 != null) {
            V = u1.W(u2Var2);
            V.X(c0.k.C);
        } else {
            V = u1.V();
        }
        if (this.f2584e.b(n1.f2361h) || this.f2584e.b(n1.f2365l)) {
            t0.a<i0.c> aVar = n1.f2369p;
            if (V.b(aVar)) {
                V.X(aVar);
            }
        }
        u2<?> u2Var3 = this.f2584e;
        t0.a<i0.c> aVar2 = n1.f2369p;
        if (u2Var3.b(aVar2)) {
            t0.a<Size> aVar3 = n1.f2367n;
            if (V.b(aVar3) && ((i0.c) this.f2584e.a(aVar2)).d() != null) {
                V.X(aVar3);
            }
        }
        for (t0.a<?> aVar4 : this.f2584e.c()) {
            s0.c(V, V, this.f2584e, aVar4);
        }
        if (u2Var != null) {
            for (t0.a<?> aVar5 : u2Var.c()) {
                if (!aVar5.c().equals(c0.k.C.c())) {
                    s0.c(V, V, u2Var, aVar5);
                }
            }
        }
        if (V.b(n1.f2365l)) {
            t0.a<Integer> aVar6 = n1.f2361h;
            if (V.b(aVar6)) {
                V.X(aVar6);
            }
        }
        t0.a<i0.c> aVar7 = n1.f2369p;
        if (V.b(aVar7) && ((i0.c) V.a(aVar7)).a() != 0) {
            V.v(u2.f2413y, Boolean.TRUE);
        }
        return I(f0Var, w(V));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void C() {
        this.f2582c = c.ACTIVE;
        F();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void D() {
        this.f2582c = c.INACTIVE;
        F();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void E() {
        for (d dVar : this.f2580a) {
            dVar.e(this);
        }
    }

    public final void F() {
        int i10 = a.f2593a[this.f2582c.ordinal()];
        if (i10 == 1) {
            for (d dVar : this.f2580a) {
                dVar.g(this);
            }
        } else if (i10 == 2) {
            for (d dVar2 : this.f2580a) {
                dVar2.b(this);
            }
        }
    }

    public void G() {
    }

    public void H() {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    protected u2<?> I(f0 f0Var, u2.a<?, ?, ?> aVar) {
        return aVar.b();
    }

    public void J() {
    }

    public void K() {
    }

    protected k2 L(t0 t0Var) {
        k2 k2Var = this.f2586g;
        if (k2Var != null) {
            return k2Var.f().d(t0Var).a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    protected k2 M(k2 k2Var) {
        return k2Var;
    }

    public void N() {
    }

    public void P(x.k kVar) {
        w0.h.a(kVar == null || z(kVar.f()));
        this.f2591l = kVar;
    }

    public void Q(Matrix matrix) {
        this.f2589j = new Matrix(matrix);
    }

    public void R(Rect rect) {
        this.f2588i = rect;
    }

    public final void S(h0 h0Var) {
        N();
        b M = this.f2585f.M(null);
        if (M != null) {
            M.a();
        }
        synchronized (this.f2581b) {
            w0.h.a(h0Var == this.f2590k);
            O(this.f2590k);
            this.f2590k = null;
        }
        this.f2586g = null;
        this.f2588i = null;
        this.f2585f = this.f2584e;
        this.f2583d = null;
        this.f2587h = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void T(h2 h2Var) {
        this.f2592m = h2Var;
        for (x0 x0Var : h2Var.k()) {
            if (x0Var.g() == null) {
                x0Var.s(getClass());
            }
        }
    }

    public void U(k2 k2Var) {
        this.f2586g = M(k2Var);
    }

    public void V(t0 t0Var) {
        this.f2586g = L(t0Var);
    }

    @SuppressLint({"WrongConstant"})
    public final void b(h0 h0Var, u2<?> u2Var, u2<?> u2Var2) {
        synchronized (this.f2581b) {
            this.f2590k = h0Var;
            a(h0Var);
        }
        this.f2583d = u2Var;
        this.f2587h = u2Var2;
        u2<?> B = B(h0Var.n(), this.f2583d, this.f2587h);
        this.f2585f = B;
        b M = B.M(null);
        if (M != null) {
            M.b(h0Var.n());
        }
        G();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public u2<?> c() {
        return this.f2584e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d() {
        return ((n1) this.f2585f).y(-1);
    }

    public k2 e() {
        return this.f2586g;
    }

    public Size f() {
        k2 k2Var = this.f2586g;
        if (k2Var != null) {
            return k2Var.e();
        }
        return null;
    }

    public h0 g() {
        h0 h0Var;
        synchronized (this.f2581b) {
            h0Var = this.f2590k;
        }
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b0 h() {
        synchronized (this.f2581b) {
            h0 h0Var = this.f2590k;
            if (h0Var == null) {
                return b0.f2264a;
            }
            return h0Var.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String i() {
        h0 g10 = g();
        return ((h0) w0.h.l(g10, "No camera attached to use case: " + this)).n().b();
    }

    public u2<?> j() {
        return this.f2585f;
    }

    public abstract u2<?> k(boolean z9, v2 v2Var);

    public x.k l() {
        return this.f2591l;
    }

    public int m() {
        return this.f2585f.l();
    }

    protected int n() {
        return ((n1) this.f2585f).P(0);
    }

    public String o() {
        u2<?> u2Var = this.f2585f;
        String z9 = u2Var.z("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(z9);
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int p(h0 h0Var) {
        return q(h0Var, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int q(h0 h0Var, boolean z9) {
        int h10 = h0Var.n().h(v());
        return !h0Var.m() && z9 ? androidx.camera.core.impl.utils.r.q(-h10) : h10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public x.x0 r() {
        h0 g10 = g();
        Size f10 = f();
        if (g10 == null || f10 == null) {
            return null;
        }
        Rect x9 = x();
        if (x9 == null) {
            x9 = new Rect(0, 0, f10.getWidth(), f10.getHeight());
        }
        return new x.x0(f10, x9, p(g10));
    }

    public Matrix s() {
        return this.f2589j;
    }

    public h2 t() {
        return this.f2592m;
    }

    protected Set<Integer> u() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"WrongConstant"})
    public int v() {
        return ((n1) this.f2585f).O(0);
    }

    public abstract u2.a<?, ?, ?> w(t0 t0Var);

    public Rect x() {
        return this.f2588i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean y(String str) {
        if (g() == null) {
            return false;
        }
        return Objects.equals(str, i());
    }

    public boolean z(int i10) {
        for (Integer num : u()) {
            if (a1.b(i10, num.intValue())) {
                return true;
            }
        }
        return false;
    }
}
