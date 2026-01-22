package kotlinx.coroutines.guava;

import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ToContinuation implements Runnable {
    private final man a;
    private final CancellableContinuationImpl b;

    public ToContinuation(man manVar, CancellableContinuationImpl cancellableContinuationImpl) {
        this.a = manVar;
        this.b = cancellableContinuationImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.isCancelled()) {
            this.b.A(null);
            return;
        }
        try {
            this.b.bN(a.i(this.a));
        } catch (ExecutionException e) {
            this.b.bN(obr.j(ogy.ai(e)));
        }
    }
}
