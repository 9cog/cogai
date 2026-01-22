package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: mbg  reason: default package */
/* loaded from: classes.dex */
public final class mbg extends lzu {
    public man a;
    public ScheduledFuture b;

    public mbg(man manVar) {
        this.a = manVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.lyo
    public final String a() {
        man manVar = this.a;
        ScheduledFuture scheduledFuture = this.b;
        if (manVar != null) {
            String c = bfn.c(manVar, "inputFuture=[", "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return c + ", remaining delay=[" + delay + " ms]";
                }
            }
            return c;
        }
        return null;
    }

    @Override // defpackage.lyo
    protected final void b() {
        m(this.a);
        ScheduledFuture scheduledFuture = this.b;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.a = null;
        this.b = null;
    }
}
