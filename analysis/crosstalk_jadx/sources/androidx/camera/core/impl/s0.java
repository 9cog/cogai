package androidx.camera.core.impl;

import androidx.camera.core.impl.t0;
import java.util.Objects;
/* loaded from: classes.dex */
public final /* synthetic */ class s0 {
    public static boolean a(t0.c cVar, t0.c cVar2) {
        t0.c cVar3 = t0.c.ALWAYS_OVERRIDE;
        if (cVar == cVar3 && cVar2 == cVar3) {
            return true;
        }
        t0.c cVar4 = t0.c.REQUIRED;
        return cVar == cVar4 && cVar2 == cVar4;
    }

    public static t0 b(t0 t0Var, t0 t0Var2) {
        if (t0Var == null && t0Var2 == null) {
            return x1.S();
        }
        u1 W = t0Var2 != null ? u1.W(t0Var2) : u1.V();
        if (t0Var != null) {
            for (t0.a<?> aVar : t0Var.c()) {
                c(W, t0Var2, t0Var, aVar);
            }
        }
        return x1.T(W);
    }

    public static void c(u1 u1Var, t0 t0Var, t0 t0Var2, t0.a<?> aVar) {
        if (!Objects.equals(aVar, n1.f2369p)) {
            u1Var.o(aVar, t0Var2.B(aVar), t0Var2.a(aVar));
            return;
        }
        u1Var.o(aVar, t0Var2.B(aVar), androidx.camera.core.impl.utils.p.a((i0.c) t0Var.d(aVar, null), (i0.c) t0Var2.d(aVar, null)));
    }
}
