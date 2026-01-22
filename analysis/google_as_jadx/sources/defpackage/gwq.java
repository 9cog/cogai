package defpackage;
/* compiled from: PG */
/* renamed from: gwq  reason: default package */
/* loaded from: classes.dex */
public final class gwq implements ned {
    public static ecy b(iwp iwpVar, hdy hdyVar, bqt bqtVar) {
        lph lphVar = gwp.a;
        final eea g = eea.g(iwpVar, bqtVar);
        g.b("https://www.gstatic.com/device_personalization_services/models/manifest_viewsemantics_%d.json");
        ((lpe) gwp.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/config/impl/ViewSemanticsModelSynchronizerModule", "provideModelSynchronizer", 51, "ViewSemanticsModelSynchronizerModule.java")).t("VS modelVersion: %s", ((gvy) hdyVar.f()).b);
        g.c(((gvy) hdyVar.f()).b);
        hdyVar.g(new hel() { // from class: gwo
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gvy gvyVar = (gvy) obj;
                int i = gvyVar.b;
                int i2 = ((gvy) obj2).b;
                lph lphVar2 = gwp.a;
                if (i != i2) {
                    ecy ecyVar = ecy.this;
                    ((lpe) gwp.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/config/impl/ViewSemanticsModelSynchronizerModule", "provideModelSynchronizer", 57, "ViewSemanticsModelSynchronizerModule.java")).t("VS modelVersion: %s", gvyVar.b);
                    ecyVar.c(gvyVar.b);
                }
            }
        });
        return g;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
