package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: nks  reason: default package */
/* loaded from: classes.dex */
public final class nks extends nhd {
    public final nxd a;
    public final nlg b;
    private boolean c;

    public nks(nko nkoVar, final nkt nktVar) {
        nlg nlgVar = new nlg();
        this.b = nlgVar;
        nlgVar.b = nkoVar;
        nxd nxdVar = new nxd(new nxb() { // from class: nkr
            @Override // defpackage.nxb
            public final nrs a(List list) {
                nlg nlgVar2 = nks.this.b;
                nlgVar2.a = list;
                nli nliVar = new nli(nlgVar2);
                nktVar.a = nliVar.b;
                return nliVar;
            }
        });
        this.a = nxdVar;
        nxdVar.m = false;
        nxdVar.p = false;
    }

    @Override // defpackage.nhd
    public final nju a() {
        hgz.an(!this.c, "BinderServerBuilder can only be used to build one server instance.");
        this.c = true;
        this.a.e.add(new nxl());
        nxd nxdVar = this.a;
        this.b.c = nxdVar.i;
        return super.a();
    }

    @Override // defpackage.nhd
    public final ogl d() {
        return this.a;
    }
}
