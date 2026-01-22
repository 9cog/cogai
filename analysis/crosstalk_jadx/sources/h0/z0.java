package h0;

import java.util.Objects;
import java.util.concurrent.Executor;
import x.b1;
import x.l1;
/* loaded from: classes.dex */
public class z0 implements s0 {

    /* renamed from: a  reason: collision with root package name */
    private final b1 f9553a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f9554b;

    /* renamed from: c  reason: collision with root package name */
    private final w0.a<Throwable> f9555c;

    public z0(x.k kVar) {
        b1 e10 = kVar.e();
        Objects.requireNonNull(e10);
        this.f9553a = e10;
        this.f9554b = kVar.c();
        this.f9555c = kVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(l1 l1Var) {
        this.f9553a.b(l1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(x.a1 a1Var) {
        this.f9553a.a(a1Var);
    }

    @Override // x.b1
    public void a(final x.a1 a1Var) {
        this.f9554b.execute(new Runnable() { // from class: h0.y0
            @Override // java.lang.Runnable
            public final void run() {
                z0.this.g(a1Var);
            }
        });
    }

    @Override // x.b1
    public void b(final l1 l1Var) {
        this.f9554b.execute(new Runnable() { // from class: h0.x0
            @Override // java.lang.Runnable
            public final void run() {
                z0.this.f(l1Var);
            }
        });
    }

    @Override // h0.s0
    public b5.a<Void> c(int i10, int i11) {
        return b0.f.f(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // h0.s0
    public void release() {
    }
}
