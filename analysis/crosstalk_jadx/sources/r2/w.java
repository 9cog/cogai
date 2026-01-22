package r2;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class w implements m2.b<v> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Executor> f14172a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<s2.d> f14173b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<x> f14174c;

    /* renamed from: d  reason: collision with root package name */
    private final n7.a<t2.b> f14175d;

    public w(n7.a<Executor> aVar, n7.a<s2.d> aVar2, n7.a<x> aVar3, n7.a<t2.b> aVar4) {
        this.f14172a = aVar;
        this.f14173b = aVar2;
        this.f14174c = aVar3;
        this.f14175d = aVar4;
    }

    public static w a(n7.a<Executor> aVar, n7.a<s2.d> aVar2, n7.a<x> aVar3, n7.a<t2.b> aVar4) {
        return new w(aVar, aVar2, aVar3, aVar4);
    }

    public static v c(Executor executor, s2.d dVar, x xVar, t2.b bVar) {
        return new v(executor, dVar, xVar, bVar);
    }

    @Override // n7.a
    /* renamed from: b */
    public v get() {
        return c(this.f14172a.get(), this.f14173b.get(), this.f14174c.get(), this.f14175d.get());
    }
}
