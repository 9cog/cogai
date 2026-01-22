package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bwp  reason: default package */
/* loaded from: classes.dex */
public final class bwp implements ned {
    public static ecy b(iwp iwpVar, ggp ggpVar, final hee heeVar, bqt bqtVar, mar marVar) {
        heg hegVar = bwo.a;
        final hei e = ggpVar.e(hej.DEVICE_PERSONALIZATION_SERVICES, marVar);
        nzn nznVar = ((hen) e).d;
        final eea g = eea.g(iwpVar, bqtVar);
        nznVar.x(new hea() { // from class: bwn
            @Override // defpackage.hea
            public final void a(List list) {
                boolean contains = list.contains(bwo.a.a);
                hee heeVar2 = hee.this;
                if (!contains && !list.contains(heeVar2.a)) {
                    return;
                }
                hei heiVar = e;
                ecy ecyVar = g;
                ecyVar.b(hfc.g(heiVar, bwo.a));
                ecyVar.c(hfc.e(heiVar, heeVar2).intValue());
            }
        });
        g.b(hfc.g(e, bwo.a));
        g.c(hfc.e(e, heeVar).intValue());
        return g;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
