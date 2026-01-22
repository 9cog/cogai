package z;

import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import java.util.Objects;
import z.v0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i0 implements n0 {

    /* renamed from: a  reason: collision with root package name */
    private final v0 f16562a;

    /* renamed from: b  reason: collision with root package name */
    private final v0.a f16563b;

    /* renamed from: e  reason: collision with root package name */
    private c.a<Void> f16566e;

    /* renamed from: f  reason: collision with root package name */
    private c.a<Void> f16567f;

    /* renamed from: h  reason: collision with root package name */
    private b5.a<Void> f16569h;

    /* renamed from: g  reason: collision with root package name */
    private boolean f16568g = false;

    /* renamed from: c  reason: collision with root package name */
    private final b5.a<Void> f16564c = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: z.g0
        @Override // androidx.concurrent.futures.c.InterfaceC0024c
        public final Object a(c.a aVar) {
            Object o10;
            o10 = i0.this.o(aVar);
            return o10;
        }
    });

    /* renamed from: d  reason: collision with root package name */
    private final b5.a<Void> f16565d = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: z.h0
        @Override // androidx.concurrent.futures.c.InterfaceC0024c
        public final Object a(c.a aVar) {
            Object p10;
            p10 = i0.this.p(aVar);
            return p10;
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(v0 v0Var, v0.a aVar) {
        this.f16562a = v0Var;
        this.f16563b = aVar;
    }

    private void i(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        this.f16568g = true;
        b5.a<Void> aVar = this.f16569h;
        Objects.requireNonNull(aVar);
        aVar.cancel(true);
        this.f16566e.f(j0Var);
        this.f16567f.c(null);
    }

    private void l() {
        w0.h.n(this.f16564c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(c.a aVar) {
        this.f16566e = aVar;
        return "CaptureCompleteFuture";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(c.a aVar) {
        this.f16567f = aVar;
        return "RequestCompleteFuture";
    }

    private void q() {
        w0.h.n(!this.f16565d.isDone(), "The callback can only complete once.");
        this.f16567f.c(null);
    }

    private void r(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        this.f16562a.r(j0Var);
    }

    @Override // z.n0
    public boolean a() {
        return this.f16568g;
    }

    @Override // z.n0
    public void b(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16568g) {
            return;
        }
        boolean d10 = this.f16562a.d();
        if (!d10) {
            r(j0Var);
        }
        q();
        this.f16566e.f(j0Var);
        if (d10) {
            this.f16563b.b(this.f16562a);
        }
    }

    @Override // z.n0
    public void c(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16568g) {
            return;
        }
        l();
        q();
        r(j0Var);
    }

    @Override // z.n0
    public void d() {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16568g) {
            return;
        }
        this.f16566e.c(null);
    }

    @Override // z.n0
    public void e(n.h hVar) {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16568g) {
            return;
        }
        l();
        q();
        this.f16562a.s(hVar);
    }

    @Override // z.n0
    public void f(androidx.camera.core.o oVar) {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16568g) {
            return;
        }
        l();
        q();
        this.f16562a.t(oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16565d.isDone()) {
            return;
        }
        i(j0Var);
        r(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        androidx.camera.core.impl.utils.q.a();
        if (this.f16565d.isDone()) {
            return;
        }
        i(new x.j0(3, "The request is aborted silently and retried.", null));
        this.f16563b.b(this.f16562a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> m() {
        androidx.camera.core.impl.utils.q.a();
        return this.f16564c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> n() {
        androidx.camera.core.impl.utils.q.a();
        return this.f16565d;
    }

    public void s(b5.a<Void> aVar) {
        androidx.camera.core.impl.utils.q.a();
        w0.h.n(this.f16569h == null, "CaptureRequestFuture can only be set once.");
        this.f16569h = aVar;
    }
}
