package q2;

import java.util.concurrent.Executor;
import r2.x;
/* loaded from: classes.dex */
public final class d implements m2.b<c> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Executor> f12781a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<l2.e> f12782b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<x> f12783c;

    /* renamed from: d  reason: collision with root package name */
    private final n7.a<s2.d> f12784d;

    /* renamed from: e  reason: collision with root package name */
    private final n7.a<t2.b> f12785e;

    public d(n7.a<Executor> aVar, n7.a<l2.e> aVar2, n7.a<x> aVar3, n7.a<s2.d> aVar4, n7.a<t2.b> aVar5) {
        this.f12781a = aVar;
        this.f12782b = aVar2;
        this.f12783c = aVar3;
        this.f12784d = aVar4;
        this.f12785e = aVar5;
    }

    public static d a(n7.a<Executor> aVar, n7.a<l2.e> aVar2, n7.a<x> aVar3, n7.a<s2.d> aVar4, n7.a<t2.b> aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, l2.e eVar, x xVar, s2.d dVar, t2.b bVar) {
        return new c(executor, eVar, xVar, dVar, bVar);
    }

    @Override // n7.a
    /* renamed from: b */
    public c get() {
        return c(this.f12781a.get(), this.f12782b.get(), this.f12783c.get(), this.f12784d.get(), this.f12785e.get());
    }
}
