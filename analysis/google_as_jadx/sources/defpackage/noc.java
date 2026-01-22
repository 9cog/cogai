package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: noc  reason: default package */
/* loaded from: classes.dex */
public final class noc extends nif {
    final nhx a;
    final nho b;
    final nor c;
    final nos d;
    List e;
    nse f;
    boolean g;
    boolean h;
    final /* synthetic */ ntg i;
    par j;

    public noc() {
        throw null;
    }

    @Override // defpackage.nif
    public final void a() {
        this.i.m.c();
        hgz.an(this.g, "not started");
        this.f.a();
    }

    @Override // defpackage.nif
    public final void b() {
        par parVar;
        this.i.m.c();
        if (this.f == null) {
            this.h = true;
            return;
        }
        if (this.h) {
            if (this.i.A && (parVar = this.j) != null) {
                parVar.h();
                this.j = null;
            } else {
                return;
            }
        } else {
            this.h = true;
        }
        ntg ntgVar = this.i;
        if (!ntgVar.A) {
            this.j = ntgVar.m.d(new nsj(new nsn(this, 7)), 5L, TimeUnit.SECONDS, this.i.i.c());
        } else {
            this.f.h(ntg.b);
        }
    }

    @Override // defpackage.nif
    public final void c(nih nihVar) {
        this.i.m.c();
        hgz.an(!this.g, "already started");
        hgz.an(!this.h, "already shutdown");
        hgz.an(!this.i.A, "Channel is being terminated");
        this.g = true;
        ntg ntgVar = this.i;
        String b = ntgVar.b();
        npg npgVar = ntgVar.i;
        ScheduledExecutorService c = npgVar.c();
        nsa nsaVar = new nsa(this, nihVar);
        ntg ntgVar2 = this.i;
        nse nseVar = new nse(this.a, b, npgVar, c, ntgVar2.m, nsaVar, ntgVar2.G, ntgVar2.C.a(), this.b, this.c, ntgVar2.p);
        nhh nhhVar = new nhh();
        nhhVar.a = "Child Subchannel started";
        nhhVar.b = nhi.CT_INFO;
        nhhVar.b(this.i.l.a());
        nhhVar.c = nseVar;
        this.i.E.b(nhhVar.a());
        this.f = nseVar;
        nhl.b(this.i.G.e, nseVar);
        this.i.u.add(nseVar);
    }

    @Override // defpackage.nif
    public final void d(List list) {
        this.i.m.c();
        this.e = list;
        nse nseVar = this.f;
        a.x(list, "newAddressGroups");
        nse.b(list, "newAddressGroups contains null entry");
        hgz.ab(!list.isEmpty(), "newAddressGroups is empty");
        nseVar.g.execute(new nrv(nseVar, DesugarCollections.unmodifiableList(new ArrayList(list)), 1));
    }

    public final String toString() {
        return this.b.toString();
    }

    public noc(ntg ntgVar, nhx nhxVar) {
        this.i = ntgVar;
        this.e = nhxVar.a;
        this.a = nhxVar;
        nho b = nho.b("Subchannel", ntgVar.b());
        this.b = b;
        nos nosVar = new nos(b, ntgVar.l.a(), "Subchannel for ".concat(nhxVar.a.toString()));
        this.d = nosVar;
        this.c = new nor(nosVar, ntgVar.l);
    }
}
