package u2;
/* loaded from: classes.dex */
public final class c implements m2.b<u2.a> {

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f15644a = new c();
    }

    public static c a() {
        return a.f15644a;
    }

    public static u2.a b() {
        return (u2.a) m2.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: c */
    public u2.a get() {
        return b();
    }
}
