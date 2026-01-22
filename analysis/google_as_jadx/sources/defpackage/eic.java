package defpackage;

import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: eic  reason: default package */
/* loaded from: classes.dex */
public final class eic implements ned {
    public static hdy b(ggp ggpVar, Executor executor) {
        final eib eibVar = new eib(ggpVar.e(hej.DEVICE_PERSONALIZATION_SERVICES, executor));
        hei heiVar = eibVar.i;
        ((hen) heiVar).d.x(new hea() { // from class: eia
            @Override // defpackage.hea
            public final void a(List list) {
                if (hfc.h(list, "StatsLog__")) {
                    eib.this.d();
                }
            }
        });
        return eibVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
