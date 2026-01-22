package r2;

import android.content.Context;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class s implements m2.b<r> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Context> f14157a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<l2.e> f14158b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<s2.d> f14159c;

    /* renamed from: d  reason: collision with root package name */
    private final n7.a<x> f14160d;

    /* renamed from: e  reason: collision with root package name */
    private final n7.a<Executor> f14161e;

    /* renamed from: f  reason: collision with root package name */
    private final n7.a<t2.b> f14162f;

    /* renamed from: g  reason: collision with root package name */
    private final n7.a<u2.a> f14163g;

    /* renamed from: h  reason: collision with root package name */
    private final n7.a<u2.a> f14164h;

    /* renamed from: i  reason: collision with root package name */
    private final n7.a<s2.c> f14165i;

    public s(n7.a<Context> aVar, n7.a<l2.e> aVar2, n7.a<s2.d> aVar3, n7.a<x> aVar4, n7.a<Executor> aVar5, n7.a<t2.b> aVar6, n7.a<u2.a> aVar7, n7.a<u2.a> aVar8, n7.a<s2.c> aVar9) {
        this.f14157a = aVar;
        this.f14158b = aVar2;
        this.f14159c = aVar3;
        this.f14160d = aVar4;
        this.f14161e = aVar5;
        this.f14162f = aVar6;
        this.f14163g = aVar7;
        this.f14164h = aVar8;
        this.f14165i = aVar9;
    }

    public static s a(n7.a<Context> aVar, n7.a<l2.e> aVar2, n7.a<s2.d> aVar3, n7.a<x> aVar4, n7.a<Executor> aVar5, n7.a<t2.b> aVar6, n7.a<u2.a> aVar7, n7.a<u2.a> aVar8, n7.a<s2.c> aVar9) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static r c(Context context, l2.e eVar, s2.d dVar, x xVar, Executor executor, t2.b bVar, u2.a aVar, u2.a aVar2, s2.c cVar) {
        return new r(context, eVar, dVar, xVar, executor, bVar, aVar, aVar2, cVar);
    }

    @Override // n7.a
    /* renamed from: b */
    public r get() {
        return c(this.f14157a.get(), this.f14158b.get(), this.f14159c.get(), this.f14160d.get(), this.f14161e.get(), this.f14162f.get(), this.f14163g.get(), this.f14164h.get(), this.f14165i.get());
    }
}
