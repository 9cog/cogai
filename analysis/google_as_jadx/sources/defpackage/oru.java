package defpackage;
/* compiled from: PG */
/* renamed from: oru  reason: default package */
/* loaded from: classes.dex */
public final class oru {
    public static final orr a = new orr("NO_THREAD_ELEMENTS");
    private static final ofx b = ort.b;
    private static final ofx c = ort.a;
    private static final ofx d = ort.c;

    public static final Object a(oeo oeoVar) {
        Object fold = oeoVar.fold(0, b);
        ogo.b(fold);
        return fold;
    }

    public static final Object b(oeo oeoVar, Object obj) {
        if (obj == null) {
            obj = a(oeoVar);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return oeoVar.fold(new orz(oeoVar, ((Number) obj).intValue()), d);
        }
        ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((omg) obj).bG(oeoVar);
    }

    public static final void c(oeo oeoVar, Object obj) {
        if (obj != a) {
            if (obj instanceof orz) {
                orz orzVar = (orz) obj;
                int length = orzVar.c.length - 1;
                if (length < 0) {
                    return;
                }
                while (true) {
                    int i = length - 1;
                    omg omgVar = orzVar.c[length];
                    ogo.b(omgVar);
                    omgVar.bH(orzVar.b[length]);
                    if (i >= 0) {
                        length = i;
                    } else {
                        return;
                    }
                }
            } else {
                Object fold = oeoVar.fold(null, c);
                ogo.c(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
                ((omg) fold).bH(obj);
            }
        }
    }
}
