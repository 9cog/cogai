package k2;
/* loaded from: classes.dex */
public final class v implements m2.b<t> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<u2.a> f11171a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<u2.a> f11172b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<q2.e> f11173c;

    /* renamed from: d  reason: collision with root package name */
    private final n7.a<r2.r> f11174d;

    /* renamed from: e  reason: collision with root package name */
    private final n7.a<r2.v> f11175e;

    public v(n7.a<u2.a> aVar, n7.a<u2.a> aVar2, n7.a<q2.e> aVar3, n7.a<r2.r> aVar4, n7.a<r2.v> aVar5) {
        this.f11171a = aVar;
        this.f11172b = aVar2;
        this.f11173c = aVar3;
        this.f11174d = aVar4;
        this.f11175e = aVar5;
    }

    public static v a(n7.a<u2.a> aVar, n7.a<u2.a> aVar2, n7.a<q2.e> aVar3, n7.a<r2.r> aVar4, n7.a<r2.v> aVar5) {
        return new v(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static t c(u2.a aVar, u2.a aVar2, q2.e eVar, r2.r rVar, r2.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // n7.a
    /* renamed from: b */
    public t get() {
        return c(this.f11171a.get(), this.f11172b.get(), this.f11173c.get(), this.f11174d.get(), this.f11175e.get());
    }
}
