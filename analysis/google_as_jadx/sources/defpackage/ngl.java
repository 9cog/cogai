package defpackage;

import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: ngl  reason: default package */
/* loaded from: classes.dex */
public final class ngl implements Runnable {
    final /* synthetic */ ngm a;

    public ngl(ngm ngmVar) {
        this.a = ngmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.j(new TimeoutException("context timed out"));
        } catch (Throwable th) {
            ngt.c.logp(Level.SEVERE, "io.grpc.Context$CancellableContext$1CancelOnExpiration", "run", "Cancel threw an exception, which should not happen", th);
        }
    }
}
