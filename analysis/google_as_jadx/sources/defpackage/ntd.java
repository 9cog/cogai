package defpackage;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ntd  reason: default package */
/* loaded from: classes.dex */
public final class ntd extends nfx {
    public final String b;
    final /* synthetic */ ntg c;
    public final AtomicReference a = new AtomicReference(ntg.e);
    private final nfx d = new nta(this);

    public ntd(ntg ntgVar, String str) {
        this.c = ntgVar;
        a.x(str, "authority");
        this.b = str;
    }

    @Override // defpackage.nfx
    public final nfz a(njc njcVar, nfw nfwVar) {
        if (this.a.get() != ntg.e) {
            return c(njcVar, nfwVar);
        }
        ntg ntgVar = this.c;
        ntgVar.m.execute(new nsn(this, 5));
        if (this.a.get() != ntg.e) {
            return c(njcVar, nfwVar);
        }
        if (this.c.z.get()) {
            return new ntb();
        }
        ntc ntcVar = new ntc(this, ngt.k(), njcVar, nfwVar);
        ntg ntgVar2 = this.c;
        ntgVar2.m.execute(new nsy(this, ntcVar, 2));
        return ntcVar;
    }

    @Override // defpackage.nfx
    public final String b() {
        return this.b;
    }

    public final nfz c(njc njcVar, nfw nfwVar) {
        nhm nhmVar = (nhm) this.a.get();
        if (nhmVar == null) {
            return this.d.a(njcVar, nfwVar);
        }
        if (nhmVar instanceof ntq) {
            ntp b = ((ntq) nhmVar).b.b(njcVar);
            if (b != null) {
                nfwVar = nfwVar.d(ntp.a, b);
            }
            return this.d.a(njcVar, nfwVar);
        }
        return new nss(nhmVar, this.d, this.c.k, njcVar, nfwVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(nhm nhmVar) {
        Collection<ntc> collection;
        nhm nhmVar2 = (nhm) this.a.get();
        this.a.set(nhmVar);
        if (nhmVar2 == ntg.e && (collection = this.c.v) != null) {
            for (ntc ntcVar : collection) {
                ntcVar.j();
            }
        }
    }
}
