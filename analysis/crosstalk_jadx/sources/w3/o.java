package w3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class o {
    public static <TResult> TResult a(l<TResult> lVar) {
        b3.r.i();
        b3.r.g();
        b3.r.l(lVar, "Task must not be null");
        if (lVar.l()) {
            return (TResult) e(lVar);
        }
        r rVar = new r(null);
        f(lVar, rVar);
        rVar.c();
        return (TResult) e(lVar);
    }

    public static <TResult> l<TResult> b() {
        l0 l0Var = new l0();
        l0Var.q();
        return l0Var;
    }

    public static <TResult> l<TResult> c(Exception exc) {
        l0 l0Var = new l0();
        l0Var.o(exc);
        return l0Var;
    }

    public static <TResult> l<TResult> d(TResult tresult) {
        l0 l0Var = new l0();
        l0Var.p(tresult);
        return l0Var;
    }

    private static Object e(l lVar) {
        if (lVar.m()) {
            return lVar.j();
        }
        if (lVar.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(lVar.i());
    }

    private static void f(l lVar, s sVar) {
        Executor executor = n.f15868b;
        lVar.f(executor, sVar);
        lVar.d(executor, sVar);
        lVar.a(executor, sVar);
    }
}
