package h0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import x.l1;
/* loaded from: classes.dex */
public class w0 {

    /* renamed from: a  reason: collision with root package name */
    final s0 f9536a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.camera.core.impl.h0 f9537b;

    /* renamed from: c  reason: collision with root package name */
    private c f9538c;

    /* renamed from: d  reason: collision with root package name */
    private b f9539d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<x.a1> {
        a() {
        }

        @Override // b0.c
        public void b(Throwable th) {
            x.r0.l("SurfaceProcessorNode", "Downstream node failed to provide Surface.", th);
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(x.a1 a1Var) {
            w0.h.k(a1Var);
            w0.this.f9536a.a(a1Var);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public static b c(o0 o0Var, List<d> list) {
            return new h0.d(o0Var, list);
        }

        public abstract List<d> a();

        public abstract o0 b();
    }

    /* loaded from: classes.dex */
    public static class c extends HashMap<d, o0> {
    }

    /* loaded from: classes.dex */
    public static abstract class d {
        public static d h(int i10, int i11, Rect rect, Size size, int i12, boolean z9) {
            return new e(UUID.randomUUID(), i10, i11, rect, size, i12, z9);
        }

        public static d i(o0 o0Var) {
            return h(o0Var.u(), o0Var.p(), o0Var.n(), androidx.camera.core.impl.utils.r.d(o0Var.n(), o0Var.r()), o0Var.r(), o0Var.q());
        }

        public abstract Rect a();

        public abstract int b();

        public abstract boolean c();

        public abstract int d();

        public abstract Size e();

        public abstract int f();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract UUID g();
    }

    public w0(androidx.camera.core.impl.h0 h0Var, s0 s0Var) {
        this.f9537b = h0Var;
        this.f9536a = s0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void g(o0 o0Var, Map.Entry<d, o0> entry) {
        b0.f.b(entry.getValue().j(o0Var.t().e(), entry.getKey().b(), entry.getKey().a(), entry.getKey().d(), entry.getKey().c(), o0Var.v() ? this.f9537b : null), new a(), a0.a.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        c cVar = this.f9538c;
        if (cVar != null) {
            for (o0 o0Var : cVar.values()) {
                o0Var.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Map map, l1.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int c10 = hVar.c() - ((d) entry.getKey()).d();
            if (((d) entry.getKey()).c()) {
                c10 = -c10;
            }
            ((o0) entry.getValue()).D(androidx.camera.core.impl.utils.r.q(c10), -1);
        }
    }

    private void j(final o0 o0Var, Map<d, o0> map) {
        for (final Map.Entry<d, o0> entry : map.entrySet()) {
            g(o0Var, entry);
            entry.getValue().f(new Runnable() { // from class: h0.u0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.this.g(o0Var, entry);
                }
            });
        }
    }

    private void k(o0 o0Var, Map<d, o0> map) {
        l1 k10 = o0Var.k(this.f9537b);
        l(k10, map);
        this.f9536a.b(k10);
    }

    private o0 n(o0 o0Var, d dVar) {
        Rect a10 = dVar.a();
        int d10 = dVar.d();
        boolean c10 = dVar.c();
        Matrix matrix = new Matrix(o0Var.s());
        matrix.postConcat(androidx.camera.core.impl.utils.r.c(new RectF(a10), androidx.camera.core.impl.utils.r.n(dVar.e()), d10, c10));
        w0.h.a(androidx.camera.core.impl.utils.r.g(androidx.camera.core.impl.utils.r.d(a10, d10), dVar.e()));
        return new o0(dVar.f(), dVar.b(), o0Var.t().f().e(dVar.e()).a(), matrix, false, androidx.camera.core.impl.utils.r.l(dVar.e()), o0Var.r() - d10, -1, o0Var.q() != c10);
    }

    public s0 e() {
        return this.f9536a;
    }

    public void i() {
        this.f9536a.release();
        a0.a.d().execute(new Runnable() { // from class: h0.v0
            @Override // java.lang.Runnable
            public final void run() {
                w0.this.f();
            }
        });
    }

    void l(l1 l1Var, final Map<d, o0> map) {
        l1Var.w(a0.a.d(), new l1.i() { // from class: h0.t0
            @Override // x.l1.i
            public final void a(l1.h hVar) {
                w0.h(map, hVar);
            }
        });
    }

    public c m(b bVar) {
        androidx.camera.core.impl.utils.q.a();
        this.f9539d = bVar;
        this.f9538c = new c();
        o0 b10 = bVar.b();
        for (d dVar : bVar.a()) {
            this.f9538c.put(dVar, n(b10, dVar));
        }
        k(b10, this.f9538c);
        j(b10, this.f9538c);
        return this.f9538c;
    }
}
