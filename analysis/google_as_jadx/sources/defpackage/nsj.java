package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nsj  reason: default package */
/* loaded from: classes.dex */
public final class nsj implements Runnable {
    private static final Logger a = Logger.getLogger(nsj.class.getName());
    private final Runnable b;

    public nsj(Runnable runnable) {
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } catch (Throwable th) {
            a.logp(Level.SEVERE, "io.grpc.internal.LogExceptionRunnable", "run", "Exception while executing runnable ".concat(this.b.toString()), th);
            lag.b(th);
            throw new AssertionError(th);
        }
    }

    public final String toString() {
        String obj = this.b.toString();
        return "LogExceptionRunnable(" + obj + ")";
    }
}
