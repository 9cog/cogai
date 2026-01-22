package defpackage;

import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: nng  reason: default package */
/* loaded from: classes.dex */
public final class nng extends ngz {
    public final ntm a;
    public ScheduledExecutorService b;
    public boolean c = false;

    public nng() {
        ntm ntmVar = new ntm("inprocess:", new nne(this), (nth) null);
        this.a = ntmVar;
        ntmVar.t = false;
        ntmVar.u = false;
        ntmVar.v = false;
        if (!nnv.b) {
            ntmVar.q = false;
        }
    }

    @Override // defpackage.ngz
    public final nio b() {
        return this.a;
    }
}
