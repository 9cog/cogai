package kotlin.jvm.internal;
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private static final v f11467a;

    /* renamed from: b  reason: collision with root package name */
    private static final f8.c[] f11468b;

    static {
        v vVar = null;
        try {
            vVar = (v) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (vVar == null) {
            vVar = new v();
        }
        f11467a = vVar;
        f11468b = new f8.c[0];
    }

    public static f8.e a(i iVar) {
        return f11467a.a(iVar);
    }

    public static f8.c b(Class cls) {
        return f11467a.b(cls);
    }

    public static f8.d c(Class cls) {
        return f11467a.c(cls, "");
    }

    public static f8.f d(n nVar) {
        return f11467a.d(nVar);
    }

    public static f8.g e(p pVar) {
        return f11467a.e(pVar);
    }

    public static String f(h hVar) {
        return f11467a.f(hVar);
    }

    public static String g(l lVar) {
        return f11467a.g(lVar);
    }
}
