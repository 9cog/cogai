package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oba  reason: default package */
/* loaded from: classes.dex */
final class oba extends oaq {
    final njv a;
    volatile boolean b;
    private boolean c;
    private boolean d = false;
    private boolean e = false;

    public oba(njv njvVar) {
        this.a = njvVar;
    }

    @Override // defpackage.obe
    public final void b() {
        this.a.a(nkf.b, new niy());
        this.e = true;
    }

    @Override // defpackage.obe
    public final void c(Throwable th) {
        niy a = nkf.a(th);
        if (a == null) {
            a = new niy();
        }
        this.a.a(nkf.d(th), a);
        this.d = true;
    }

    @Override // defpackage.obe
    public final void d(Object obj) {
        hgz.an(!this.d, "Stream was terminated by error, no further calls are allowed");
        hgz.an(!this.e, "Stream is already completed, no further calls are allowed");
        if (!this.c) {
            njv njvVar = this.a;
            niy niyVar = new niy();
            int i = obq.a;
            hgz.an(!((nwl) njvVar).g, "sendHeaders has already been called");
            hgz.an(!((nwl) njvVar).h, "call is closed");
            niyVar.d(nrh.g);
            niyVar.d(nrh.c);
            if (((nwl) njvVar).i == null) {
                ((nwl) njvVar).i = ngd.a;
            } else {
                byte[] bArr = ((nwl) njvVar).d;
                if (bArr != null) {
                    Iterator it = nrh.q.a(new String(bArr, nrh.a)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (a.m(it.next(), "identity")) {
                                break;
                            }
                        } else {
                            ((nwl) njvVar).i = ngd.a;
                            break;
                        }
                    }
                } else {
                    ((nwl) njvVar).i = ngd.a;
                }
            }
            niyVar.f(nrh.c, "identity");
            ((nwl) njvVar).a.h(((nwl) njvVar).i);
            niyVar.d(nrh.d);
            byte[] bArr2 = ((nwl) njvVar).e.c;
            if (bArr2.length != 0) {
                niyVar.f(nrh.d, bArr2);
            }
            ((nwl) njvVar).g = true;
            nxf nxfVar = ((nwl) njvVar).a;
            njb njbVar = ((nwl) njvVar).b.a;
            nxfVar.l(niyVar);
            this.c = true;
        }
        njv njvVar2 = this.a;
        int i2 = obq.a;
        ((nwl) njvVar2).b(obj);
    }
}
