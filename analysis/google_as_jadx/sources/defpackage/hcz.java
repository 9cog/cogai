package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: hcz  reason: default package */
/* loaded from: classes.dex */
public final class hcz implements bqq {
    private static final hdh g = hdh.r(bqu.a, "", null, hdo.a, null);
    public final dyy a = new dyy();
    public final hcy b = new hcy();
    public hda c;
    public bqx d;
    public String e;
    public hck f;

    private final dyy j() {
        if (m()) {
            return this.b;
        }
        return null;
    }

    private final dyy k(brc brcVar) {
        hda hdaVar = this.c;
        if (hdaVar != null && brcVar != null && hdaVar.d().equals(brcVar.d())) {
            return hdaVar.n();
        }
        return null;
    }

    private final void l(dyy dyyVar, dyt dytVar, dyw dywVar) {
        if (dyyVar != null) {
            dyyVar.c(dytVar, dywVar);
            hck hckVar = this.f;
            if (hckVar != null) {
                hckVar.c++;
            }
        }
    }

    private final boolean m() {
        if (this.e != null && this.d != null) {
            return true;
        }
        return false;
    }

    private final dyy n(hdg hdgVar) {
        if (m() && (hdgVar instanceof hdg)) {
            return hdgVar.c;
        }
        return null;
    }

    private static final dyw o(dyy dyyVar, dyt dytVar) {
        if (dyyVar != null) {
            return dyyVar.a(dytVar);
        }
        return null;
    }

    @Override // defpackage.bqq
    public final brc a() {
        hda hdaVar = this.c;
        if (hdaVar == null) {
            return g;
        }
        return hdaVar;
    }

    @Override // defpackage.bqq
    public final dyw b(dyt dytVar) {
        return o(j(), dytVar);
    }

    @Override // defpackage.bqq
    public final dyw c(brc brcVar, dyt dytVar) {
        boolean z = false;
        if (this.c != null) {
            bqu d = brcVar.d();
            hda hdaVar = this.c;
            hgz.at(hdaVar);
            if (d.equals(hdaVar.d())) {
                z = true;
            }
        }
        hgz.ab(z, "Only allowed to access active task.");
        return o(k(brcVar), dytVar);
    }

    @Override // defpackage.bqq
    public final void d(dyt dytVar, dyw dywVar) {
        l(j(), dytVar, dywVar);
        hda hdaVar = this.c;
        if (hdaVar != null) {
            brd g2 = hdaVar.g();
            g2.a();
            ((hdo) g2).r++;
        }
    }

    @Override // defpackage.bqq
    public final void e(dyt dytVar, dyw dywVar) {
        l(k(this.c), dytVar, dywVar);
        hda hdaVar = this.c;
        if (hdaVar != null) {
            brd g2 = hdaVar.g();
            g2.a();
            ((hdo) g2).p++;
        }
    }

    @Override // defpackage.bqq
    public final dyw f(hdg hdgVar, dyt dytVar) {
        return o(n(hdgVar), dytVar);
    }

    @Override // defpackage.bqq
    public final void g(hdg hdgVar, dyt dytVar, dyw dywVar) {
        l(n(hdgVar), dytVar, dywVar);
        hda hdaVar = this.c;
        if (hdaVar != null) {
            brd g2 = hdaVar.g();
            g2.a();
            ((hdo) g2).q++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List h() {
        hcy hcyVar = this.b;
        List list = hcyVar.a;
        hcyVar.b.clear();
        hcyVar.a = hcyVar.b;
        hcyVar.b = list;
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(hda hdaVar, String str) {
        if (this.c != hdaVar) {
            this.c = hdaVar;
            this.b.b();
        }
        this.e = str;
    }
}
