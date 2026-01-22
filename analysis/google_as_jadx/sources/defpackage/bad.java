package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
/* compiled from: PG */
/* renamed from: bad  reason: default package */
/* loaded from: classes.dex */
final class bad extends FutureTask {
    final /* synthetic */ bae a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bad(bae baeVar, Callable callable) {
        super(callable);
        this.a = baeVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        if (isCancelled()) {
            return;
        }
        try {
            this.a.c((bab) get());
        } catch (InterruptedException | ExecutionException e) {
            this.a.c(new bab(e));
        }
    }
}
