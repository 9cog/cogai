package z;

import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.z3;
import androidx.camera.core.e;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.x0;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Integer> f16595a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    f0 f16596b = null;

    /* renamed from: c  reason: collision with root package name */
    androidx.camera.core.t f16597c;

    /* renamed from: d  reason: collision with root package name */
    private c f16598d;

    /* renamed from: e  reason: collision with root package name */
    private b f16599e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f16600a;

        a(f0 f0Var) {
            this.f16600a = f0Var;
        }

        @Override // b0.c
        public void b(Throwable th) {
            androidx.camera.core.impl.utils.q.a();
            f0 f0Var = this.f16600a;
            o oVar = o.this;
            if (f0Var == oVar.f16596b) {
                oVar.f16596b = null;
            }
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        private androidx.camera.core.impl.k f16602a = new a();

        /* renamed from: b  reason: collision with root package name */
        private x0 f16603b;

        /* loaded from: classes.dex */
        class a extends androidx.camera.core.impl.k {
            a() {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static b j(Size size, int i10, int i11, boolean z9, x.o0 o0Var) {
            return new z.b(size, i10, i11, z9, o0Var, new h0.v(), new h0.v());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.camera.core.impl.k a() {
            return this.f16602a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract h0.v<x.j0> b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract x.o0 c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int d();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int e();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract h0.v<f0> f();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Size g();

        /* JADX INFO: Access modifiers changed from: package-private */
        public x0 h() {
            x0 x0Var = this.f16603b;
            Objects.requireNonNull(x0Var);
            return x0Var;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract boolean i();

        void k(androidx.camera.core.impl.k kVar) {
            this.f16602a = kVar;
        }

        void l(Surface surface) {
            w0.h.n(this.f16603b == null, "The surface is already set.");
            this.f16603b = new p1(surface, g(), d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class c {
        static c e(int i10, int i11) {
            return new z.c(new h0.v(), new h0.v(), i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract h0.v<androidx.camera.core.o> a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract h0.v<f0> d();
    }

    private static o1 c(x.o0 o0Var, int i10, int i11, int i12) {
        return o0Var != null ? o0Var.a(i10, i11, i12, 4, 0L) : androidx.camera.core.p.a(i10, i11, i12, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(x xVar, f0 f0Var) {
        i(f0Var);
        xVar.g(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(o1 o1Var) {
        try {
            androidx.camera.core.o acquireLatestImage = o1Var.acquireLatestImage();
            if (acquireLatestImage != null) {
                h(acquireLatestImage);
            } else {
                l(new x.j0(2, "Failed to acquire latest image", null));
            }
        } catch (IllegalStateException e10) {
            l(new x.j0(2, "Failed to acquire latest image", e10));
        }
    }

    private void g(androidx.camera.core.o oVar) {
        Object d10 = oVar.x().a().d(this.f16596b.h());
        Objects.requireNonNull(d10);
        int intValue = ((Integer) d10).intValue();
        boolean contains = this.f16595a.contains(Integer.valueOf(intValue));
        w0.h.n(contains, "Received an unexpected stage id" + intValue);
        this.f16595a.remove(Integer.valueOf(intValue));
        c cVar = this.f16598d;
        Objects.requireNonNull(cVar);
        cVar.a().accept(oVar);
        if (this.f16595a.isEmpty()) {
            f0 f0Var = this.f16596b;
            this.f16596b = null;
            f0Var.n();
        }
    }

    private void k(b bVar, androidx.camera.core.t tVar) {
        bVar.h().d();
        b5.a<Void> k10 = bVar.h().k();
        Objects.requireNonNull(tVar);
        k10.g(new z3(tVar), a0.a.d());
    }

    public int d() {
        androidx.camera.core.impl.utils.q.a();
        w0.h.n(this.f16597c != null, "The ImageReader is not initialized.");
        return this.f16597c.h();
    }

    void h(androidx.camera.core.o oVar) {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16596b != null) {
            g(oVar);
            return;
        }
        x.r0.a("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + oVar);
        oVar.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(f0 f0Var) {
        androidx.camera.core.impl.utils.q.a();
        boolean z9 = true;
        w0.h.n(d() > 0, "Too many acquire images. Close image to be able to process next.");
        if (this.f16596b != null && !this.f16595a.isEmpty()) {
            z9 = false;
        }
        w0.h.n(z9, "The previous request is not complete");
        this.f16596b = f0Var;
        this.f16595a.addAll(f0Var.g());
        c cVar = this.f16598d;
        Objects.requireNonNull(cVar);
        cVar.d().accept(f0Var);
        b0.f.b(f0Var.a(), new a(f0Var), a0.a.a());
    }

    public void j() {
        androidx.camera.core.impl.utils.q.a();
        b bVar = this.f16599e;
        Objects.requireNonNull(bVar);
        androidx.camera.core.t tVar = this.f16597c;
        Objects.requireNonNull(tVar);
        k(bVar, tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        f0 f0Var = this.f16596b;
        if (f0Var != null) {
            f0Var.k(j0Var);
        }
    }

    public void m(e.a aVar) {
        androidx.camera.core.impl.utils.q.a();
        w0.h.n(this.f16597c != null, "The ImageReader is not initialized.");
        this.f16597c.l(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c n(b bVar) {
        w0.a<f0> aVar;
        x xVar;
        w0.h.n(this.f16599e == null && this.f16597c == null, "CaptureNode does not support recreation yet.");
        this.f16599e = bVar;
        Size g10 = bVar.g();
        int d10 = bVar.d();
        if ((true ^ bVar.i()) && bVar.c() == null) {
            androidx.camera.core.q qVar = new androidx.camera.core.q(g10.getWidth(), g10.getHeight(), d10, 4);
            bVar.k(qVar.l());
            aVar = new w0.a() { // from class: z.k
                @Override // w0.a
                public final void accept(Object obj) {
                    o.this.i((f0) obj);
                }
            };
            xVar = qVar;
        } else {
            final x xVar2 = new x(c(bVar.c(), g10.getWidth(), g10.getHeight(), d10));
            aVar = new w0.a() { // from class: z.l
                @Override // w0.a
                public final void accept(Object obj) {
                    o.this.e(xVar2, (f0) obj);
                }
            };
            xVar = xVar2;
        }
        Surface surface = xVar.getSurface();
        Objects.requireNonNull(surface);
        bVar.l(surface);
        this.f16597c = new androidx.camera.core.t(xVar);
        xVar.f(new o1.a() { // from class: z.m
            @Override // androidx.camera.core.impl.o1.a
            public final void a(o1 o1Var) {
                o.this.f(o1Var);
            }
        }, a0.a.d());
        bVar.f().a(aVar);
        bVar.b().a(new w0.a() { // from class: z.n
            @Override // w0.a
            public final void accept(Object obj) {
                o.this.l((x.j0) obj);
            }
        });
        c e10 = c.e(bVar.d(), bVar.e());
        this.f16598d = e10;
        return e10;
    }
}
