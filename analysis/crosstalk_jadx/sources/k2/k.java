package k2;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class k implements m2.b<Executor> {

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final k f11154a = new k();
    }

    public static k a() {
        return a.f11154a;
    }

    public static Executor b() {
        return (Executor) m2.d.c(j.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: c */
    public Executor get() {
        return b();
    }
}
