package q3;
/* loaded from: classes.dex */
public final class di {

    /* renamed from: a  reason: collision with root package name */
    private static ci f12965a;

    public static synchronized rh a(jh jhVar) {
        rh rhVar;
        synchronized (di.class) {
            if (f12965a == null) {
                f12965a = new ci(null);
            }
            rhVar = (rh) f12965a.b(jhVar);
        }
        return rhVar;
    }

    public static synchronized rh b(String str) {
        rh a10;
        synchronized (di.class) {
            a10 = a(jh.d(str).c());
        }
        return a10;
    }
}
