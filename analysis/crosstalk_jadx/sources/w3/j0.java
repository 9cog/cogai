package w3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class j0 implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
