package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.f;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.l1;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.x0;
import androidx.camera.core.impl.x1;
import i0.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import x.z;
/* loaded from: classes.dex */
public final class f extends w {

    /* renamed from: s  reason: collision with root package name */
    public static final d f2208s = new d();

    /* renamed from: t  reason: collision with root package name */
    private static final Boolean f2209t = null;

    /* renamed from: n  reason: collision with root package name */
    final i f2210n;

    /* renamed from: o  reason: collision with root package name */
    private final Object f2211o;

    /* renamed from: p  reason: collision with root package name */
    private a f2212p;

    /* renamed from: q  reason: collision with root package name */
    h2.b f2213q;

    /* renamed from: r  reason: collision with root package name */
    private x0 f2214r;

    /* loaded from: classes.dex */
    public interface a {
        Size a();

        void b(o oVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface b {
    }

    /* loaded from: classes.dex */
    public static final class c implements u2.a<f, i1, c> {

        /* renamed from: a  reason: collision with root package name */
        private final u1 f2215a;

        public c() {
            this(u1.V());
        }

        private c(u1 u1Var) {
            this.f2215a = u1Var;
            Class cls = (Class) u1Var.d(c0.k.D, null);
            if (cls == null || cls.equals(f.class)) {
                m(f.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }

        static c d(t0 t0Var) {
            return new c(u1.W(t0Var));
        }

        @Override // x.a0
        public t1 a() {
            return this.f2215a;
        }

        public f c() {
            i1 b10 = b();
            m1.m(b10);
            return new f(b10);
        }

        @Override // androidx.camera.core.impl.u2.a
        /* renamed from: e */
        public i1 b() {
            return new i1(x1.T(this.f2215a));
        }

        public c f(int i10) {
            a().v(i1.H, Integer.valueOf(i10));
            return this;
        }

        public c g(v2.b bVar) {
            a().v(u2.A, bVar);
            return this;
        }

        public c h(Size size) {
            a().v(n1.f2366m, size);
            return this;
        }

        public c i(z zVar) {
            if (Objects.equals(z.f16056d, zVar)) {
                a().v(l1.f2348g, zVar);
                return this;
            }
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }

        public c j(i0.c cVar) {
            a().v(n1.f2369p, cVar);
            return this;
        }

        public c k(int i10) {
            a().v(u2.f2410v, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public c l(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().v(n1.f2361h, Integer.valueOf(i10));
            return this;
        }

        public c m(Class<f> cls) {
            a().v(c0.k.D, cls);
            if (a().d(c0.k.C, null) == null) {
                n(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c n(String str) {
            a().v(c0.k.C, str);
            return this;
        }

        @Deprecated
        public c o(Size size) {
            a().v(n1.f2365l, size);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private static final Size f2216a;

        /* renamed from: b  reason: collision with root package name */
        private static final z f2217b;

        /* renamed from: c  reason: collision with root package name */
        private static final i0.c f2218c;

        /* renamed from: d  reason: collision with root package name */
        private static final i1 f2219d;

        static {
            Size size = new Size(640, 480);
            f2216a = size;
            z zVar = z.f16056d;
            f2217b = zVar;
            i0.c a10 = new c.a().d(i0.a.f9650c).f(new i0.d(g0.d.f8957c, 1)).a();
            f2218c = a10;
            f2219d = new c().h(size).k(1).l(0).j(a10).g(v2.b.IMAGE_ANALYSIS).i(zVar).b();
        }

        public i1 a() {
            return f2219d;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface e {
    }

    f(i1 i1Var) {
        super(i1Var);
        this.f2211o = new Object();
        if (((i1) j()).S(0) == 1) {
            this.f2210n = new j();
        } else {
            this.f2210n = new k(i1Var.R(a0.a.b()));
        }
        this.f2210n.t(f0());
        this.f2210n.u(i0());
    }

    private boolean h0(h0 h0Var) {
        return i0() && p(h0Var) % 180 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j0(t tVar, t tVar2) {
        tVar.k();
        if (tVar2 != null) {
            tVar2.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(String str, i1 i1Var, k2 k2Var, h2 h2Var, h2.f fVar) {
        a0();
        this.f2210n.g();
        if (y(str)) {
            T(b0(str, i1Var, k2Var).o());
            E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List l0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private void o0() {
        h0 g10 = g();
        if (g10 != null) {
            this.f2210n.w(p(g10));
        }
    }

    @Override // androidx.camera.core.w
    public void G() {
        this.f2210n.f();
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.camera.core.impl.u2, androidx.camera.core.impl.d2] */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.camera.core.impl.u2, androidx.camera.core.impl.d2] */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    @Override // androidx.camera.core.w
    protected u2<?> I(f0 f0Var, u2.a<?, ?, ?> aVar) {
        final Size a10;
        Boolean e02 = e0();
        boolean a11 = f0Var.j().a(e0.h.class);
        i iVar = this.f2210n;
        if (e02 != null) {
            a11 = e02.booleanValue();
        }
        iVar.s(a11);
        synchronized (this.f2211o) {
            a aVar2 = this.f2212p;
            a10 = aVar2 != null ? aVar2.a() : null;
        }
        if (a10 == null) {
            return aVar.b();
        }
        if (f0Var.h(((Integer) aVar.a().d(n1.f2362i, 0)).intValue()) % 180 == 90) {
            a10 = new Size(a10.getHeight(), a10.getWidth());
        }
        ?? b10 = aVar.b();
        t0.a<Size> aVar3 = n1.f2365l;
        if (!b10.b(aVar3)) {
            aVar.a().v(aVar3, a10);
        }
        ?? b11 = aVar.b();
        t0.a aVar4 = n1.f2369p;
        if (b11.b(aVar4)) {
            i0.c cVar = (i0.c) c().d(aVar4, null);
            c.a aVar5 = cVar == null ? new c.a() : c.a.b(cVar);
            if (cVar == null || cVar.d() == null) {
                aVar5.f(new i0.d(a10, 1));
            }
            if (cVar == null) {
                aVar5.e(new i0.b() { // from class: x.e0
                    @Override // i0.b
                    public final List a(List list, int i10) {
                        List l02;
                        l02 = androidx.camera.core.f.l0(a10, list, i10);
                        return l02;
                    }
                });
            }
            aVar.a().v(aVar4, aVar5.a());
        }
        return aVar.b();
    }

    @Override // androidx.camera.core.w
    protected k2 L(t0 t0Var) {
        this.f2213q.g(t0Var);
        T(this.f2213q.o());
        return e().f().d(t0Var).a();
    }

    @Override // androidx.camera.core.w
    protected k2 M(k2 k2Var) {
        h2.b b02 = b0(i(), (i1) j(), k2Var);
        this.f2213q = b02;
        T(b02.o());
        return k2Var;
    }

    @Override // androidx.camera.core.w
    public void N() {
        a0();
        this.f2210n.j();
    }

    @Override // androidx.camera.core.w
    public void Q(Matrix matrix) {
        super.Q(matrix);
        this.f2210n.x(matrix);
    }

    @Override // androidx.camera.core.w
    public void R(Rect rect) {
        super.R(rect);
        this.f2210n.y(rect);
    }

    void a0() {
        androidx.camera.core.impl.utils.q.a();
        x0 x0Var = this.f2214r;
        if (x0Var != null) {
            x0Var.d();
            this.f2214r = null;
        }
    }

    h2.b b0(final String str, final i1 i1Var, final k2 k2Var) {
        androidx.camera.core.impl.utils.q.a();
        Size e10 = k2Var.e();
        Executor executor = (Executor) w0.h.k(i1Var.R(a0.a.b()));
        boolean z9 = true;
        int d02 = c0() == 1 ? d0() : 4;
        final t tVar = i1Var.U() != null ? new t(i1Var.U().a(e10.getWidth(), e10.getHeight(), m(), d02, 0L)) : new t(p.a(e10.getWidth(), e10.getHeight(), m(), d02));
        boolean h02 = g() != null ? h0(g()) : false;
        int height = h02 ? e10.getHeight() : e10.getWidth();
        int width = h02 ? e10.getWidth() : e10.getHeight();
        int i10 = f0() == 2 ? 1 : 35;
        boolean z10 = m() == 35 && f0() == 2;
        if (m() != 35 || ((g() == null || p(g()) == 0) && !Boolean.TRUE.equals(e0()))) {
            z9 = false;
        }
        final t tVar2 = (z10 || z9) ? new t(p.a(height, width, i10, tVar.d())) : null;
        if (tVar2 != null) {
            this.f2210n.v(tVar2);
        }
        o0();
        tVar.f(this.f2210n, executor);
        h2.b p10 = h2.b.p(i1Var, k2Var.e());
        if (k2Var.d() != null) {
            p10.g(k2Var.d());
        }
        x0 x0Var = this.f2214r;
        if (x0Var != null) {
            x0Var.d();
        }
        p1 p1Var = new p1(tVar.getSurface(), e10, m());
        this.f2214r = p1Var;
        p1Var.k().g(new Runnable() { // from class: x.b0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.camera.core.f.j0(androidx.camera.core.t.this, tVar2);
            }
        }, a0.a.d());
        p10.q(k2Var.c());
        p10.m(this.f2214r, k2Var.b());
        p10.f(new h2.c() { // from class: x.c0
            @Override // androidx.camera.core.impl.h2.c
            public final void a(h2 h2Var, h2.f fVar) {
                androidx.camera.core.f.this.k0(str, i1Var, k2Var, h2Var, fVar);
            }
        });
        return p10;
    }

    public int c0() {
        return ((i1) j()).S(0);
    }

    public int d0() {
        return ((i1) j()).T(6);
    }

    public Boolean e0() {
        return ((i1) j()).V(f2209t);
    }

    public int f0() {
        return ((i1) j()).W(1);
    }

    public x.x0 g0() {
        return r();
    }

    public boolean i0() {
        return ((i1) j()).X(Boolean.FALSE).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    @Override // androidx.camera.core.w
    public u2<?> k(boolean z9, v2 v2Var) {
        d dVar = f2208s;
        t0 a10 = v2Var.a(dVar.a().D(), 1);
        if (z9) {
            a10 = s0.b(a10, dVar.a());
        }
        if (a10 == null) {
            return null;
        }
        return w(a10).b();
    }

    public void n0(Executor executor, final a aVar) {
        synchronized (this.f2211o) {
            this.f2210n.r(executor, new a() { // from class: x.d0
                @Override // androidx.camera.core.f.a
                public /* synthetic */ Size a() {
                    return f0.a(this);
                }

                @Override // androidx.camera.core.f.a
                public final void b(androidx.camera.core.o oVar) {
                    f.a.this.b(oVar);
                }
            });
            if (this.f2212p == null) {
                C();
            }
            this.f2212p = aVar;
        }
    }

    public String toString() {
        return "ImageAnalysis:" + o();
    }

    @Override // androidx.camera.core.w
    public u2.a<?, ?, ?> w(t0 t0Var) {
        return c.d(t0Var);
    }
}
