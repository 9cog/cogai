package defpackage;

import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: qw  reason: default package */
/* loaded from: classes.dex */
public final class qw implements Runnable {
    private final man a;
    private final CancellableContinuationImpl b;

    public qw(man manVar, CancellableContinuationImpl cancellableContinuationImpl) {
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
            CancellableContinuationImpl cancellableContinuationImpl = this.b;
            man manVar = this.a;
            int i = qn.c;
            cancellableContinuationImpl.bN(a.i(manVar));
        } catch (ExecutionException e) {
            this.b.bN(obr.j(kr.x(e)));
        }
    }
}
