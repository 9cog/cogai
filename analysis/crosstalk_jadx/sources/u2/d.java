package u2;
/* loaded from: classes.dex */
public final class d implements m2.b<u2.a> {

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final d f15645a = new d();
    }

    public static d a() {
        return a.f15645a;
    }

    public static u2.a c() {
        return (u2.a) m2.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: b */
    public u2.a get() {
        return c();
    }
}
