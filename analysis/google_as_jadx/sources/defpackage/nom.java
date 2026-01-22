package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nom  reason: default package */
/* loaded from: classes.dex */
public final class nom implements nwa {
    private static final Logger c = Logger.getLogger(nom.class.getName());
    public nqr a;
    public par b;
    private final ScheduledExecutorService d;
    private final nkl e;

    public nom(ScheduledExecutorService scheduledExecutorService, nkl nklVar) {
        this.d = scheduledExecutorService;
        this.e = nklVar;
    }

    @Override // defpackage.nwa
    public final void a() {
        this.e.c();
        this.e.execute(new Runnable() { // from class: nol
            @Override // java.lang.Runnable
            public final void run() {
                nom nomVar = nom.this;
                par parVar = nomVar.b;
                if (parVar != null && parVar.i()) {
                    parVar.h();
                }
                nomVar.a = null;
            }
        });
    }

    @Override // defpackage.nwa
    public final void b(Runnable runnable) {
        this.e.c();
        if (this.a == null) {
            this.a = new nqr();
        }
        par parVar = this.b;
        if (parVar != null && parVar.i()) {
            return;
        }
        long a = this.a.a();
        this.b = this.e.d(runnable, a, TimeUnit.NANOSECONDS, this.d);
        c.logp(Level.FINE, "io.grpc.internal.BackoffPolicyRetryScheduler", "schedule", "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(a));
    }
}
