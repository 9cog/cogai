package defpackage;

import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: arq  reason: default package */
/* loaded from: classes.dex */
public final class arq implements Runnable {
    private final man a;
    private final CancellableContinuationImpl b;

    public arq(man manVar, CancellableContinuationImpl cancellableContinuationImpl) {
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
            this.b.bN(ata.a(this.a));
        } catch (ExecutionException e) {
            this.b.bN(obr.j(ata.b(e)));
        }
    }
}
