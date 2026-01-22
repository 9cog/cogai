package o8;

import o7.k;
import o7.l;
import o7.r;
import q7.d;
import r7.c;
import y7.p;
/* loaded from: classes.dex */
public final class a {
    private static final void a(d<?> dVar, Throwable th) {
        k.a aVar = k.f12370e;
        dVar.resumeWith(k.a(l.a(th)));
        throw th;
    }

    public static final void b(d<? super r> dVar, d<?> dVar2) {
        d b10;
        try {
            b10 = c.b(dVar);
            k.a aVar = k.f12370e;
            n8.k.c(b10, k.a(r.f12379a), null, 2, null);
        } catch (Throwable th) {
            a(dVar2, th);
        }
    }

    public static final <R, T> void c(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r9, d<? super T> dVar, y7.l<? super Throwable, r> lVar) {
        d a10;
        d b10;
        try {
            a10 = c.a(pVar, r9, dVar);
            b10 = c.b(a10);
            k.a aVar = k.f12370e;
            n8.k.b(b10, k.a(r.f12379a), lVar);
        } catch (Throwable th) {
            a(dVar, th);
        }
    }

    public static /* synthetic */ void d(p pVar, Object obj, d dVar, y7.l lVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            lVar = null;
        }
        c(pVar, obj, dVar, lVar);
    }
}
