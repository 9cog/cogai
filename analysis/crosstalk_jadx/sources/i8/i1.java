package i8;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class i1 {
    public static final g0 a(Executor executor) {
        g0 g0Var;
        v0 v0Var = executor instanceof v0 ? (v0) executor : null;
        return (v0Var == null || (g0Var = v0Var.f9763e) == null) ? new h1(executor) : g0Var;
    }
}
