package o8;

import i8.y1;
import i8.z;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.w;
import n8.d0;
import n8.l0;
import o7.k;
import o7.l;
import q7.d;
import q7.g;
import y7.p;
/* loaded from: classes.dex */
public final class b {
    public static final <R, T> void a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r9, d<? super T> dVar) {
        Object a10;
        Object c10;
        d a11 = h.a(dVar);
        try {
            g context = dVar.getContext();
            Object c11 = l0.c(context, null);
            a10 = ((p) w.b(pVar, 2)).invoke(r9, a11);
            l0.a(context, c11);
            c10 = r7.d.c();
            if (a10 == c10) {
                return;
            }
        } catch (Throwable th) {
            k.a aVar = k.f12370e;
            a10 = l.a(th);
        }
        a11.resumeWith(k.a(a10));
    }

    public static final <T, R> Object b(d0<? super T> d0Var, R r9, p<? super R, ? super d<? super T>, ? extends Object> pVar) {
        Object zVar;
        Object c10;
        Object i02;
        Object c11;
        try {
            zVar = ((p) w.b(pVar, 2)).invoke(r9, d0Var);
        } catch (Throwable th) {
            zVar = new z(th, false, 2, null);
        }
        c10 = r7.d.c();
        if (zVar == c10 || (i02 = d0Var.i0(zVar)) == y1.f9789b) {
            c11 = r7.d.c();
            return c11;
        } else if (i02 instanceof z) {
            throw ((z) i02).f9796a;
        } else {
            return y1.h(i02);
        }
    }
}
