package i8;

import java.util.concurrent.CancellationException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class v1 {
    public static final x a(q1 q1Var) {
        return new t1(q1Var);
    }

    public static /* synthetic */ x b(q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q1Var = null;
        }
        return u1.a(q1Var);
    }

    public static final void c(q7.g gVar, CancellationException cancellationException) {
        q1 q1Var = (q1) gVar.b(q1.f9756b);
        if (q1Var != null) {
            q1Var.K(cancellationException);
        }
    }

    public static /* synthetic */ void d(q7.g gVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        u1.c(gVar, cancellationException);
    }

    public static final void e(q1 q1Var) {
        if (!q1Var.a()) {
            throw q1Var.n();
        }
    }

    public static final void f(q7.g gVar) {
        q1 q1Var = (q1) gVar.b(q1.f9756b);
        if (q1Var != null) {
            u1.e(q1Var);
        }
    }
}
