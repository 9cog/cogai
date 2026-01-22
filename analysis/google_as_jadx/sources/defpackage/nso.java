package defpackage;

import java.lang.Thread;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nso  reason: default package */
/* loaded from: classes.dex */
public final class nso implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ ntg a;

    public nso(ntg ntgVar) {
        this.a = ntgVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Logger logger = ntg.a;
        Level level = Level.SEVERE;
        String valueOf = String.valueOf(this.a.h);
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", "[" + valueOf + "] Uncaught exception in the SynchronizationContext. Panic!", th);
        ntg ntgVar = this.a;
        if (ntgVar.t) {
            return;
        }
        ntgVar.t = true;
        try {
            ntgVar.f(true);
            ntgVar.j(false);
        } finally {
            ntgVar.k(new nhz(nic.a(nkf.j.f("Panic! This is a bug!").e(th))));
            ntgVar.H.d(null);
            ntgVar.F.a(4, "PANIC! Entering TRANSIENT_FAILURE");
            ntgVar.o.a(ngi.TRANSIENT_FAILURE);
        }
    }
}
