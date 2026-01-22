package defpackage;

import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nsx  reason: default package */
/* loaded from: classes.dex */
public final class nsx extends nia {
    nog a;
    final /* synthetic */ ntg b;

    public nsx(ntg ntgVar) {
        this.b = ntgVar;
    }

    @Override // defpackage.nia
    public final nfy a() {
        return this.b.F;
    }

    @Override // defpackage.nia
    public final /* bridge */ /* synthetic */ nif b(nhx nhxVar) {
        this.b.m.c();
        hgz.an(!this.b.A, "Channel is being terminated");
        return new noc(this.b, nhxVar);
    }

    @Override // defpackage.nia
    public final nkl c() {
        return this.b.m;
    }

    @Override // defpackage.nia
    public final ScheduledExecutorService d() {
        return this.b.j;
    }

    @Override // defpackage.nia
    public final void e() {
        this.b.m.c();
        this.b.m.execute(new nsn(this, 3));
    }

    @Override // defpackage.nia
    public final void f(ngi ngiVar, nig nigVar) {
        this.b.m.c();
        a.x(ngiVar, "newState");
        this.b.m.execute(new nsw(this, nigVar, ngiVar));
    }
}
