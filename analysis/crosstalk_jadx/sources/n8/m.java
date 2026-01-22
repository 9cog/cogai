package n8;

import o7.k;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f12141a;

    static {
        Object a10;
        try {
            k.a aVar = o7.k.f12370e;
            a10 = o7.k.a(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            k.a aVar2 = o7.k.f12370e;
            a10 = o7.k.a(o7.l.a(th));
        }
        f12141a = o7.k.d(a10);
    }

    public static final boolean a() {
        return f12141a;
    }
}
