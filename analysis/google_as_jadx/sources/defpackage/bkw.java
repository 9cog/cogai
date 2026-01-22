package defpackage;

import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: bkw  reason: default package */
/* loaded from: classes.dex */
public final class bkw implements ned {
    public static bky b(ggp ggpVar, Executor executor) {
        final bky bkyVar = new bky(ggpVar.e(hej.DEVICE_PERSONALIZATION_SERVICES, executor));
        hei heiVar = bkyVar.a;
        ((hen) heiVar).d.x(new hea() { // from class: bkx
            @Override // defpackage.hea
            public final void a(List list) {
                if (hfc.h(list, "ActionRanking__")) {
                    bky.this.d();
                }
            }
        });
        return bkyVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
