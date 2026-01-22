package i8;

import q7.e;
/* loaded from: classes.dex */
public final /* synthetic */ class i {
    public static final q1 a(j0 j0Var, q7.g gVar, l0 l0Var, y7.p<? super j0, ? super q7.d<? super o7.r>, ? extends Object> pVar) {
        q7.g d10 = f0.d(j0Var, gVar);
        a z1Var = l0Var.k() ? new z1(d10, pVar) : new g2(d10, true);
        z1Var.I0(l0Var, z1Var, pVar);
        return z1Var;
    }

    public static /* synthetic */ q1 b(j0 j0Var, q7.g gVar, l0 l0Var, y7.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = q7.h.f14064e;
        }
        if ((i10 & 2) != 0) {
            l0Var = l0.DEFAULT;
        }
        return g.a(j0Var, gVar, l0Var, pVar);
    }

    public static final <T> Object c(q7.g gVar, y7.p<? super j0, ? super q7.d<? super T>, ? extends Object> pVar, q7.d<? super T> dVar) {
        Object J0;
        Object c10;
        q7.g context = dVar.getContext();
        q7.g e10 = f0.e(context, gVar);
        u1.f(e10);
        if (e10 == context) {
            n8.d0 d0Var = new n8.d0(e10, dVar);
            J0 = o8.b.b(d0Var, d0Var, pVar);
        } else {
            e.b bVar = q7.e.f14061d;
            if (kotlin.jvm.internal.k.a(e10.b(bVar), context.b(bVar))) {
                m2 m2Var = new m2(e10, dVar);
                q7.g context2 = m2Var.getContext();
                Object c11 = n8.l0.c(context2, null);
                try {
                    Object b10 = o8.b.b(m2Var, m2Var, pVar);
                    n8.l0.a(context2, c11);
                    J0 = b10;
                } catch (Throwable th) {
                    n8.l0.a(context2, c11);
                    throw th;
                }
            } else {
                s0 s0Var = new s0(e10, dVar);
                o8.a.d(pVar, s0Var, s0Var, null, 4, null);
                J0 = s0Var.J0();
            }
        }
        c10 = r7.d.c();
        if (J0 == c10) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return J0;
    }
}
