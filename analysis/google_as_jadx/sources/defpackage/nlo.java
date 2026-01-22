package defpackage;

import android.os.IBinder;
import java.util.List;
/* compiled from: PG */
/* renamed from: nlo  reason: default package */
/* loaded from: classes.dex */
public final class nlo extends nlp implements nxh {
    public final List a;
    private nxi b;

    public nlo(nud nudVar, nfs nfsVar, List list, IBinder iBinder) {
        super(nudVar, nfsVar, nho.a(nlo.class, "from ".concat(String.valueOf(String.valueOf(nfsVar.a(nhe.a))))));
        this.a = list;
        y(nmm.b(iBinder, this.i));
    }

    @Override // defpackage.nlp
    protected final nmc C(int i) {
        return new nlz(this, this.k, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized nkf b(nxf nxfVar, String str, niy niyVar) {
        if (x()) {
            return nkf.k.f("transport is shutdown");
        }
        ((nla) this.b).a.a(nxfVar, str, niyVar);
        return nkf.b;
    }

    public final synchronized void e(nxi nxiVar) {
        this.b = nxiVar;
        if (!x()) {
            nmm nmmVar = this.m;
            hgz.at(nmmVar);
            s(nmmVar);
            if (!x()) {
                z(3);
                nfs nfsVar = this.k;
                ((nla) nxiVar).a.c();
                this.k = nfsVar;
                return;
            }
            return;
        }
        z(5);
        j();
        n();
    }

    @Override // defpackage.nxh
    public final synchronized void f() {
        u(nkf.b, false);
    }

    @Override // defpackage.nlp
    public final void j() {
        Runnable b;
        nxi nxiVar = this.b;
        if (nxiVar != null) {
            nla nlaVar = (nla) nxiVar;
            nlaVar.a.b();
            nlb nlbVar = nlaVar.b;
            synchronized (nlbVar) {
                nlbVar.c--;
                b = nlbVar.b();
            }
            if (b != null) {
                b.run();
            }
        }
    }

    @Override // defpackage.nxh
    public final synchronized void p(nkf nkfVar) {
        u(nkfVar, true);
    }

    @Override // defpackage.nlp
    public final void i(nkf nkfVar) {
    }
}
