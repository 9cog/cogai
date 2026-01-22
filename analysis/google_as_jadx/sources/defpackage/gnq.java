package defpackage;

import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: gnq  reason: default package */
/* loaded from: classes.dex */
public final class gnq implements ned {
    public static gns b(ggp ggpVar, Executor executor) {
        final gns gnsVar = new gns(ggpVar.e(hej.DEVICE_PERSONALIZATION_SERVICES, executor));
        hei heiVar = gnsVar.a;
        ((hen) heiVar).d.x(new hea() { // from class: gnr
            @Override // defpackage.hea
            public final void a(List list) {
                if (!hfc.h(list, "TextClassifierParams__") && !hfc.h(list, "TextClassifierWebrefDeploy__") && !hfc.h(list, "Overview__enable_superpacks_pir_protocol") && !hfc.h(list, "Overview__enable_pir_download_constraints") && !hfc.h(list, "Overview__enable_pir_clearcut_logging") && !hfc.h(list, "Overview__enable_pir_westworld_logging") && !hfc.h(list, "Overview__enable_superpacks_download") && !hfc.h(list, "TextClassifierWebrefUrl__")) {
                    return;
                }
                gns.this.d();
            }
        });
        return gnsVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
