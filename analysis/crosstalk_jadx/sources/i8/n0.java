package i8;

import o7.k;
/* loaded from: classes.dex */
public final class n0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(q7.d<?> dVar) {
        String a10;
        if (dVar instanceof n8.j) {
            return dVar.toString();
        }
        try {
            k.a aVar = o7.k.f12370e;
            a10 = o7.k.a(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            k.a aVar2 = o7.k.f12370e;
            a10 = o7.k.a(o7.l.a(th));
        }
        if (o7.k.b(a10) != null) {
            a10 = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) a10;
    }
}
