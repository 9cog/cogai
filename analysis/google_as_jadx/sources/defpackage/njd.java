package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: njd  reason: default package */
/* loaded from: classes.dex */
public final class njd {
    public final int a;
    public final njs b;
    public final nkl c;
    public final nji d;
    public final ScheduledExecutorService e;
    public final Executor f;
    private final nfy g;

    public njd(Integer num, njs njsVar, nkl nklVar, nji njiVar, ScheduledExecutorService scheduledExecutorService, nfy nfyVar, Executor executor) {
        num.intValue();
        this.a = 443;
        this.b = njsVar;
        this.c = nklVar;
        this.d = njiVar;
        this.e = scheduledExecutorService;
        this.g = nfyVar;
        this.f = executor;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.e("defaultPort", this.a);
        aA.b("proxyDetector", this.b);
        aA.b("syncContext", this.c);
        aA.b("serviceConfigParser", this.d);
        aA.b("scheduledExecutorService", this.e);
        aA.b("channelLogger", this.g);
        aA.b("executor", this.f);
        aA.b("overrideAuthority", null);
        return aA.toString();
    }
}
