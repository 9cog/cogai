package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nta  reason: default package */
/* loaded from: classes.dex */
public final class nta extends nfx {
    final /* synthetic */ ntd a;

    public nta(ntd ntdVar) {
        this.a = ntdVar;
    }

    @Override // defpackage.nfx
    public final nfz a(njc njcVar, nfw nfwVar) {
        ScheduledExecutorService c;
        ntg ntgVar = this.a.c;
        Executor e = ntgVar.e(nfwVar);
        if (ntgVar.B) {
            c = null;
        } else {
            c = this.a.c.i.c();
        }
        npa npaVar = new npa(njcVar, e, nfwVar, ntgVar.P, c, this.a.c.D);
        npaVar.j = this.a.c.n;
        return npaVar;
    }

    @Override // defpackage.nfx
    public final String b() {
        return this.a.b;
    }
}
