package kotlinx.coroutines;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ResumeUndispatchedRunnable implements Runnable {
    private final okd a;
    private final CancellableContinuationImpl b;

    public ResumeUndispatchedRunnable(okd okdVar, CancellableContinuationImpl cancellableContinuationImpl) {
        this.a = okdVar;
        this.b = cancellableContinuationImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.u(this.a, ocn.a);
    }
}
