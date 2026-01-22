package defpackage;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nss  reason: default package */
/* loaded from: classes.dex */
public final class nss extends nhc {
    public final ngt a;
    private final nhm b;
    private final nfx c;
    private final Executor d;
    private final njc e;
    private nfw f;
    private nfz g;

    public nss(nhm nhmVar, nfx nfxVar, Executor executor, njc njcVar, nfw nfwVar) {
        this.b = nhmVar;
        this.c = nfxVar;
        this.e = njcVar;
        Executor executor2 = nfwVar.c;
        executor = executor2 != null ? executor2 : executor;
        this.d = executor;
        nfu a = nfw.a(nfwVar);
        a.b = executor;
        this.f = new nfw(a);
        this.a = ngt.k();
    }

    @Override // defpackage.njn, defpackage.nfz
    public final void a(String str, Throwable th) {
        nfz nfzVar = this.g;
        if (nfzVar != null) {
            nfzVar.a(str, th);
        }
    }

    @Override // defpackage.nhc, defpackage.nfz
    public final void e(ogl oglVar, niy niyVar) {
        new nid(this.e, niyVar, this.f, ntg.f);
        par a = this.b.a();
        nkf nkfVar = (nkf) a.b;
        if (nkfVar.h()) {
            ntp b = ((ntr) a.a).b(this.e);
            if (b != null) {
                this.f = this.f.d(ntp.a, b);
            }
            nfz a2 = this.c.a(this.e, this.f);
            this.g = a2;
            a2.e(oglVar, niyVar);
            return;
        }
        this.d.execute(new nsr(this, oglVar, nrh.b(nkfVar)));
        this.g = ntg.g;
    }

    @Override // defpackage.nhc, defpackage.njn
    protected final nfz f() {
        return this.g;
    }
}
