package i8;
/* loaded from: classes.dex */
public final class k2 {

    /* renamed from: a  reason: collision with root package name */
    public static final k2 f9731a = new k2();

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<a1> f9732b = n8.m0.a(new n8.h0("ThreadLocalEventLoop"));

    private k2() {
    }

    public final a1 a() {
        return f9732b.get();
    }

    public final a1 b() {
        ThreadLocal<a1> threadLocal = f9732b;
        a1 a1Var = threadLocal.get();
        if (a1Var == null) {
            a1 a10 = d1.a();
            threadLocal.set(a10);
            return a10;
        }
        return a1Var;
    }

    public final void c() {
        f9732b.set(null);
    }

    public final void d(a1 a1Var) {
        f9732b.set(a1Var);
    }
}
