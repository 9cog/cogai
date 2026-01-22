package i8;

import o7.k;
/* loaded from: classes.dex */
public final class d0 {
    public static final <T> Object a(Object obj, q7.d<? super T> dVar) {
        if (obj instanceof z) {
            k.a aVar = o7.k.f12370e;
            obj = o7.l.a(((z) obj).f9796a);
        }
        return o7.k.a(obj);
    }

    public static final <T> Object b(Object obj, l<?> lVar) {
        Throwable b10 = o7.k.b(obj);
        return b10 == null ? obj : new z(b10, false, 2, null);
    }

    public static final <T> Object c(Object obj, y7.l<? super Throwable, o7.r> lVar) {
        Throwable b10 = o7.k.b(obj);
        return b10 == null ? lVar != null ? new a0(obj, lVar) : obj : new z(b10, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, y7.l lVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        return c(obj, lVar);
    }
}
