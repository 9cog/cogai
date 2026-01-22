package defpackage;

import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: gfd  reason: default package */
/* loaded from: classes.dex */
public final class gfd implements ned {
    public static hdy b(ggp ggpVar, Executor executor) {
        final gff gffVar = new gff(ggpVar.e(hej.DEVICE_PERSONALIZATION_SERVICES, executor));
        hei heiVar = gffVar.a;
        ((hen) heiVar).d.x(new hea() { // from class: gfe
            @Override // defpackage.hea
            public final void a(List list) {
                if (hfc.h(list, "Settings__")) {
                    gff.this.d();
                }
            }
        });
        return gffVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
