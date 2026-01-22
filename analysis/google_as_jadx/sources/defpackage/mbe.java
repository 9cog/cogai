package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: mbe  reason: default package */
/* loaded from: classes.dex */
public final class mbe implements Runnable {
    mbg a;

    public mbe(mbg mbgVar) {
        this.a = mbgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        man manVar;
        mbg mbgVar = this.a;
        if (mbgVar != null && (manVar = mbgVar.a) != null) {
            this.a = null;
            if (!manVar.isDone()) {
                try {
                    ScheduledFuture scheduledFuture = mbgVar.b;
                    mbgVar.b = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                        if (abs > 10) {
                            str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                        }
                    }
                    mbgVar.n(new mbf(str + ": " + manVar.toString()));
                    return;
                } finally {
                    manVar.cancel(true);
                }
            }
            mbgVar.p(manVar);
        }
    }
}
