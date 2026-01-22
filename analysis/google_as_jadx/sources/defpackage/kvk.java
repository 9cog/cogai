package defpackage;

import java.util.UUID;
/* compiled from: PG */
/* renamed from: kvk  reason: default package */
/* loaded from: classes.dex */
abstract class kvk extends kvf {
    private final kwg a;

    public kvk(String str, kwl kwlVar, kwg kwgVar, nvp nvpVar) {
        super(str, kwlVar, nvpVar);
        hgz.aa(kwgVar.d);
        this.a = kwgVar;
    }

    @Override // defpackage.kwl
    public final kwg g() {
        return kwg.d(this.a, i());
    }

    @Override // defpackage.kwl
    public kwd h(knj knjVar) {
        int i;
        kwg g = g();
        hgz.at(kxa.a);
        if (g.g(knjVar) == null) {
            if (g.c.containsKey(kwg.e)) {
                i = 2;
            } else {
                i = 3;
            }
            return kwd.a(i);
        }
        return new kwd(1);
    }

    public kvk(String str, UUID uuid, kwg kwgVar, nvp nvpVar) {
        super(str, uuid, nvpVar);
        hgz.aa(kwgVar.d);
        this.a = kwgVar;
    }
}
