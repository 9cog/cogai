package s2;
/* loaded from: classes.dex */
public final class j implements m2.b<e> {

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final j f15317a = new j();
    }

    public static j a() {
        return a.f15317a;
    }

    public static e c() {
        return (e) m2.d.c(f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: b */
    public e get() {
        return c();
    }
}
