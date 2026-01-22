package h0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.x0;
import androidx.concurrent.futures.c;
import h0.o0;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import x.l1;
/* loaded from: classes.dex */
public class o0 {

    /* renamed from: a */
    private final int f9467a;

    /* renamed from: b */
    private final Matrix f9468b;

    /* renamed from: c */
    private final boolean f9469c;

    /* renamed from: d */
    private final Rect f9470d;

    /* renamed from: e */
    private final boolean f9471e;

    /* renamed from: f */
    private final int f9472f;

    /* renamed from: g */
    private final k2 f9473g;

    /* renamed from: h */
    private int f9474h;

    /* renamed from: i */
    private int f9475i;

    /* renamed from: j */
    private r0 f9476j;

    /* renamed from: l */
    private l1 f9478l;

    /* renamed from: m */
    private a f9479m;

    /* renamed from: k */
    private boolean f9477k = false;

    /* renamed from: n */
    private final Set<Runnable> f9480n = new HashSet();

    /* renamed from: o */
    private boolean f9481o = false;

    /* loaded from: classes.dex */
    public static class a extends androidx.camera.core.impl.x0 {

        /* renamed from: o */
        final b5.a<Surface> f9482o;

        /* renamed from: p */
        c.a<Surface> f9483p;

        /* renamed from: q */
        private androidx.camera.core.impl.x0 f9484q;

        a(Size size, int i10) {
            super(size, i10);
            this.f9482o = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: h0.m0
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar) {
                    Object n10;
                    n10 = o0.a.this.n(aVar);
                    return n10;
                }
            });
        }

        public /* synthetic */ Object n(c.a aVar) {
            this.f9483p = aVar;
            return "SettableFuture hashCode: " + hashCode();
        }

        @Override // androidx.camera.core.impl.x0
        protected b5.a<Surface> r() {
            return this.f9482o;
        }

        boolean u() {
            androidx.camera.core.impl.utils.q.a();
            return this.f9484q == null && !m();
        }

        public boolean v(final androidx.camera.core.impl.x0 x0Var, Runnable runnable) {
            androidx.camera.core.impl.utils.q.a();
            w0.h.k(x0Var);
            androidx.camera.core.impl.x0 x0Var2 = this.f9484q;
            if (x0Var2 == x0Var) {
                return false;
            }
            w0.h.n(x0Var2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            w0.h.b(h().equals(x0Var.h()), "The provider's size must match the parent");
            w0.h.b(i() == x0Var.i(), "The provider's format must match the parent");
            w0.h.n(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f9484q = x0Var;
            b0.f.k(x0Var.j(), this.f9483p);
            x0Var.l();
            k().g(new Runnable() { // from class: h0.n0
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.camera.core.impl.x0.this.e();
                }
            }, a0.a.a());
            x0Var.f().g(runnable, a0.a.d());
            return true;
        }
    }

    public o0(int i10, int i11, k2 k2Var, Matrix matrix, boolean z9, Rect rect, int i12, int i13, boolean z10) {
        this.f9472f = i10;
        this.f9467a = i11;
        this.f9473g = k2Var;
        this.f9468b = matrix;
        this.f9469c = z9;
        this.f9470d = rect;
        this.f9475i = i12;
        this.f9474h = i13;
        this.f9471e = z10;
        this.f9479m = new a(k2Var.e(), i11);
    }

    public /* synthetic */ void A(int i10, int i11) {
        boolean z9;
        boolean z10 = true;
        if (this.f9475i != i10) {
            this.f9475i = i10;
            z9 = true;
        } else {
            z9 = false;
        }
        if (this.f9474h != i11) {
            this.f9474h = i11;
        } else {
            z10 = z9;
        }
        if (z10) {
            B();
        }
    }

    private void B() {
        androidx.camera.core.impl.utils.q.a();
        l1 l1Var = this.f9478l;
        if (l1Var != null) {
            l1Var.x(l1.h.g(this.f9470d, this.f9475i, this.f9474h, v(), this.f9468b, this.f9471e));
        }
    }

    private void g() {
        w0.h.n(!this.f9477k, "Consumer can only be linked once.");
        this.f9477k = true;
    }

    private void h() {
        w0.h.n(!this.f9481o, "Edge is already closed.");
    }

    public void m() {
        androidx.camera.core.impl.utils.q.a();
        this.f9479m.d();
        r0 r0Var = this.f9476j;
        if (r0Var != null) {
            r0Var.n();
            this.f9476j = null;
        }
    }

    public /* synthetic */ b5.a x(final a aVar, int i10, Size size, Rect rect, int i11, boolean z9, androidx.camera.core.impl.h0 h0Var, Surface surface) {
        w0.h.k(surface);
        try {
            aVar.l();
            r0 r0Var = new r0(surface, u(), i10, this.f9473g.e(), size, rect, i11, z9, h0Var, this.f9468b);
            r0Var.h().g(new Runnable() { // from class: h0.l0
                @Override // java.lang.Runnable
                public final void run() {
                    o0.a.this.e();
                }
            }, a0.a.a());
            this.f9476j = r0Var;
            return b0.f.h(r0Var);
        } catch (x0.a e10) {
            return b0.f.f(e10);
        }
    }

    public /* synthetic */ void y() {
        if (this.f9481o) {
            return;
        }
        w();
    }

    public /* synthetic */ void z() {
        a0.a.d().execute(new Runnable() { // from class: h0.j0
            @Override // java.lang.Runnable
            public final void run() {
                o0.this.y();
            }
        });
    }

    public void C(androidx.camera.core.impl.x0 x0Var) {
        androidx.camera.core.impl.utils.q.a();
        h();
        this.f9479m.v(x0Var, new h0(this));
    }

    public void D(final int i10, final int i11) {
        androidx.camera.core.impl.utils.q.d(new Runnable() { // from class: h0.f0
            @Override // java.lang.Runnable
            public final void run() {
                o0.this.A(i10, i11);
            }
        });
    }

    public void f(Runnable runnable) {
        androidx.camera.core.impl.utils.q.a();
        h();
        this.f9480n.add(runnable);
    }

    public final void i() {
        androidx.camera.core.impl.utils.q.a();
        m();
        this.f9481o = true;
    }

    public b5.a<x.a1> j(final Size size, final int i10, final Rect rect, final int i11, final boolean z9, final androidx.camera.core.impl.h0 h0Var) {
        androidx.camera.core.impl.utils.q.a();
        h();
        g();
        final a aVar = this.f9479m;
        return b0.f.p(aVar.j(), new b0.a() { // from class: h0.k0
            @Override // b0.a
            public final b5.a apply(Object obj) {
                b5.a x9;
                x9 = o0.this.x(aVar, i10, size, rect, i11, z9, h0Var, (Surface) obj);
                return x9;
            }
        }, a0.a.d());
    }

    public l1 k(androidx.camera.core.impl.h0 h0Var) {
        androidx.camera.core.impl.utils.q.a();
        h();
        l1 l1Var = new l1(this.f9473g.e(), h0Var, this.f9473g.b(), this.f9473g.c(), new Runnable() { // from class: h0.g0
            @Override // java.lang.Runnable
            public final void run() {
                o0.this.z();
            }
        });
        try {
            final androidx.camera.core.impl.x0 j10 = l1Var.j();
            if (this.f9479m.v(j10, new h0(this))) {
                b5.a<Void> k10 = this.f9479m.k();
                Objects.requireNonNull(j10);
                k10.g(new Runnable() { // from class: h0.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.camera.core.impl.x0.this.d();
                    }
                }, a0.a.a());
            }
            this.f9478l = l1Var;
            B();
            return l1Var;
        } catch (x0.a e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            l1Var.y();
            throw e11;
        }
    }

    public final void l() {
        androidx.camera.core.impl.utils.q.a();
        h();
        m();
    }

    public Rect n() {
        return this.f9470d;
    }

    public androidx.camera.core.impl.x0 o() {
        androidx.camera.core.impl.utils.q.a();
        h();
        g();
        return this.f9479m;
    }

    public int p() {
        return this.f9467a;
    }

    public boolean q() {
        return this.f9471e;
    }

    public int r() {
        return this.f9475i;
    }

    public Matrix s() {
        return this.f9468b;
    }

    public k2 t() {
        return this.f9473g;
    }

    public int u() {
        return this.f9472f;
    }

    public boolean v() {
        return this.f9469c;
    }

    public void w() {
        androidx.camera.core.impl.utils.q.a();
        h();
        if (this.f9479m.u()) {
            return;
        }
        m();
        this.f9477k = false;
        this.f9479m = new a(this.f9473g.e(), this.f9467a);
        for (Runnable runnable : this.f9480n) {
            runnable.run();
        }
    }
}
