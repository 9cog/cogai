package i8;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class v0 implements Executor {

    /* renamed from: e  reason: collision with root package name */
    public final g0 f9763e;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        g0 g0Var = this.f9763e;
        q7.h hVar = q7.h.f14064e;
        if (g0Var.Q(hVar)) {
            this.f9763e.P(hVar, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f9763e.toString();
    }
}
