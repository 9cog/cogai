package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: nyk  reason: default package */
/* loaded from: classes.dex */
final class nyk implements Runnable {
    final /* synthetic */ nod a;

    public nyk(nod nodVar) {
        this.a = nodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nod nodVar = this.a;
        AtomicLong atomicLong = nodVar.b.c;
        long j = nodVar.a;
        long max = Math.max(j + j, j);
        if (atomicLong.compareAndSet(j, max)) {
            noe.a.logp(Level.WARNING, "io.grpc.internal.AtomicBackoff$State", "backoff", "Increased {0} to {1}", new Object[]{nodVar.b.b, Long.valueOf(max)});
        }
    }
}
