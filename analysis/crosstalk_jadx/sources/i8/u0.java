package i8;

import o7.k;
/* loaded from: classes.dex */
public final class u0 {
    public static final <T> void a(t0<? super T> t0Var, int i10) {
        q7.d<? super T> b10 = t0Var.b();
        boolean z9 = i10 == 4;
        if (z9 || !(b10 instanceof n8.j) || b(i10) != b(t0Var.f9761g)) {
            d(t0Var, b10, z9);
            return;
        }
        g0 g0Var = ((n8.j) b10).f12126h;
        q7.g context = b10.getContext();
        if (g0Var.Q(context)) {
            g0Var.P(context, t0Var);
        } else {
            e(t0Var);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final <T> void d(t0<? super T> t0Var, q7.d<? super T> dVar, boolean z9) {
        Object f10;
        Object i10 = t0Var.i();
        Throwable c10 = t0Var.c(i10);
        if (c10 != null) {
            k.a aVar = o7.k.f12370e;
            f10 = o7.l.a(c10);
        } else {
            k.a aVar2 = o7.k.f12370e;
            f10 = t0Var.f(i10);
        }
        Object a10 = o7.k.a(f10);
        if (!z9) {
            dVar.resumeWith(a10);
            return;
        }
        kotlin.jvm.internal.k.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        n8.j jVar = (n8.j) dVar;
        q7.d<T> dVar2 = jVar.f12127i;
        Object obj = jVar.f12129k;
        q7.g context = dVar2.getContext();
        Object c11 = n8.l0.c(context, obj);
        m2<?> g10 = c11 != n8.l0.f12134a ? f0.g(dVar2, context, c11) : null;
        try {
            jVar.f12127i.resumeWith(a10);
            o7.r rVar = o7.r.f12379a;
        } finally {
            if (g10 == null || g10.J0()) {
                n8.l0.a(context, c11);
            }
        }
    }

    private static final void e(t0<?> t0Var) {
        a1 b10 = k2.f9731a.b();
        if (b10.Z()) {
            b10.V(t0Var);
            return;
        }
        b10.X(true);
        try {
            d(t0Var, t0Var.b(), true);
            do {
            } while (b10.c0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
