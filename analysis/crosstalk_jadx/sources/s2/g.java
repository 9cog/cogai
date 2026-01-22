package s2;
/* loaded from: classes.dex */
public final class g implements m2.b<String> {

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final g f15310a = new g();
    }

    public static g a() {
        return a.f15310a;
    }

    public static String b() {
        return (String) m2.d.c(f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: c */
    public String get() {
        return b();
    }
}
