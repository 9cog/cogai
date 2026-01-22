package h0;

import androidx.concurrent.futures.c;
import java.util.Objects;
import java.util.concurrent.Executor;
import x.n0;
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f9550a;

    /* renamed from: b  reason: collision with root package name */
    private final x.n0 f9551b;

    /* renamed from: c  reason: collision with root package name */
    private final w0.a<Throwable> f9552c;

    public z(x.k kVar) {
        w0.h.a(kVar.f() == 4);
        this.f9550a = kVar.c();
        x.n0 d10 = kVar.d();
        Objects.requireNonNull(d10);
        this.f9551b = d10;
        this.f9552c = kVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(n0.a aVar, c.a aVar2) {
        aVar2.c(this.f9551b.a(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(final n0.a aVar, final c.a aVar2) {
        this.f9550a.execute(new Runnable() { // from class: h0.y
            @Override // java.lang.Runnable
            public final void run() {
                z.this.c(aVar, aVar2);
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public n0.b e(final n0.a aVar) {
        try {
            return (n0.b) androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: h0.x
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar2) {
                    Object d10;
                    d10 = z.this.d(aVar, aVar2);
                    return d10;
                }
            }).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new x.j0(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
