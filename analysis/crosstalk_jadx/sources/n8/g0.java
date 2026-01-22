package n8;

import o7.k;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static final StackTraceElement f12120a = new a.a().a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f12121b;

    /* renamed from: c  reason: collision with root package name */
    private static final String f12122c;

    static {
        Object a10;
        Object a11;
        try {
            k.a aVar = o7.k.f12370e;
            a10 = o7.k.a(Class.forName("kotlin.coroutines.jvm.internal.a").getCanonicalName());
        } catch (Throwable th) {
            k.a aVar2 = o7.k.f12370e;
            a10 = o7.k.a(o7.l.a(th));
        }
        if (o7.k.b(a10) != null) {
            a10 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f12121b = (String) a10;
        try {
            a11 = o7.k.a(g0.class.getCanonicalName());
        } catch (Throwable th2) {
            k.a aVar3 = o7.k.f12370e;
            a11 = o7.k.a(o7.l.a(th2));
        }
        if (o7.k.b(a11) != null) {
            a11 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f12122c = (String) a11;
    }

    public static final <E extends Throwable> E a(E e10) {
        return e10;
    }
}
