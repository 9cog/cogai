package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ngp  reason: default package */
/* loaded from: classes.dex */
public final class ngp implements Runnable {
    final ngn a;
    public final ngt b;
    private final Executor c;

    public ngp(Executor executor, ngn ngnVar, ngt ngtVar) {
        this.c = executor;
        this.a = ngnVar;
        this.b = ngtVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        try {
            this.c.execute(this);
        } catch (Throwable th) {
            ngt.c.logp(Level.INFO, "io.grpc.Context$ExecutableListener", "deliver", "Exception notifying context listener", th);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
