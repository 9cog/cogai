package n8;

import i8.a2;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public static final w f12172a;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f12173b;

    /* renamed from: c  reason: collision with root package name */
    public static final a2 f12174c;

    static {
        w wVar = new w();
        f12172a = wVar;
        f12173b = i0.f("kotlinx.coroutines.fast.service.loader", true);
        f12174c = wVar.a();
    }

    private w() {
    }

    private final a2 a() {
        g8.c a10;
        List<v> e10;
        Object next;
        a2 e11;
        try {
            if (f12173b) {
                e10 = l.f12133a.c();
            } else {
                a10 = g8.g.a(ServiceLoader.load(v.class, v.class.getClassLoader()).iterator());
                e10 = g8.i.e(a10);
            }
            Iterator<T> it = e10.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int c10 = ((v) next).c();
                    do {
                        Object next2 = it.next();
                        int c11 = ((v) next2).c();
                        if (c10 < c11) {
                            next = next2;
                            c10 = c11;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            v vVar = (v) next;
            return (vVar == null || (e11 = x.e(vVar, e10)) == null) ? x.b(null, null, 3, null) : e11;
        } catch (Throwable th) {
            return x.b(th, null, 2, null);
        }
    }
}
