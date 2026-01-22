package r2;

import java.util.concurrent.Executor;
import t2.b;
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f14168a;

    /* renamed from: b  reason: collision with root package name */
    private final s2.d f14169b;

    /* renamed from: c  reason: collision with root package name */
    private final x f14170c;

    /* renamed from: d  reason: collision with root package name */
    private final t2.b f14171d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(Executor executor, s2.d dVar, x xVar, t2.b bVar) {
        this.f14168a = executor;
        this.f14169b = dVar;
        this.f14170c = xVar;
        this.f14171d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d() {
        for (k2.o oVar : this.f14169b.k()) {
            this.f14170c.b(oVar, 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f14171d.g(new b.a() { // from class: r2.u
            @Override // t2.b.a
            public final Object a() {
                Object d10;
                d10 = v.this.d();
                return d10;
            }
        });
    }

    public void c() {
        this.f14168a.execute(new Runnable() { // from class: r2.t
            @Override // java.lang.Runnable
            public final void run() {
                v.this.e();
            }
        });
    }
}
