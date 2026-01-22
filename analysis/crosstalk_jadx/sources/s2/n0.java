package s2;
/* loaded from: classes.dex */
public final class n0 implements m2.b<m0> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<u2.a> f15335a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<u2.a> f15336b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<e> f15337c;

    /* renamed from: d  reason: collision with root package name */
    private final n7.a<t0> f15338d;

    /* renamed from: e  reason: collision with root package name */
    private final n7.a<String> f15339e;

    public n0(n7.a<u2.a> aVar, n7.a<u2.a> aVar2, n7.a<e> aVar3, n7.a<t0> aVar4, n7.a<String> aVar5) {
        this.f15335a = aVar;
        this.f15336b = aVar2;
        this.f15337c = aVar3;
        this.f15338d = aVar4;
        this.f15339e = aVar5;
    }

    public static n0 a(n7.a<u2.a> aVar, n7.a<u2.a> aVar2, n7.a<e> aVar3, n7.a<t0> aVar4, n7.a<String> aVar5) {
        return new n0(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static m0 c(u2.a aVar, u2.a aVar2, Object obj, Object obj2, n7.a<String> aVar3) {
        return new m0(aVar, aVar2, (e) obj, (t0) obj2, aVar3);
    }

    @Override // n7.a
    /* renamed from: b */
    public m0 get() {
        return c(this.f15335a.get(), this.f15336b.get(), this.f15337c.get(), this.f15338d.get(), this.f15339e);
    }
}
