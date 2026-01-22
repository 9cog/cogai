package q2;
/* loaded from: classes.dex */
public final class g implements m2.b<r2.f> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<u2.a> f12786a;

    public g(n7.a<u2.a> aVar) {
        this.f12786a = aVar;
    }

    public static r2.f a(u2.a aVar) {
        return (r2.f) m2.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(n7.a<u2.a> aVar) {
        return new g(aVar);
    }

    @Override // n7.a
    /* renamed from: c */
    public r2.f get() {
        return a(this.f12786a.get());
    }
}
