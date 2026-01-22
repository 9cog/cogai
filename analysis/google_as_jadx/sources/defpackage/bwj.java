package defpackage;
/* compiled from: PG */
/* renamed from: bwj  reason: default package */
/* loaded from: classes.dex */
public final class bwj implements ned {
    public static hdy b(ekz ekzVar, final bqt bqtVar, ggp ggpVar, efw efwVar, edc edcVar) {
        hej hejVar = hej.DEVICE_PERSONALIZATION_SERVICES;
        lph lphVar = dwy.a;
        ecu b = ecu.b(ekzVar, ggpVar.e(hejVar, dvc.a), new bvz());
        b.g(new hel() { // from class: bwg
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                if (((bvh) obj).a != ((bvh) obj2).a) {
                    bqt.this.b();
                }
            }
        });
        efwVar.c(new efv() { // from class: bwh
            @Override // defpackage.efv
            public final void a(efu efuVar) {
                bqt.this.b();
            }

            @Override // defpackage.efv
            public final /* synthetic */ void b() {
            }
        });
        edcVar.c(new edb() { // from class: bwi
            @Override // defpackage.edb
            public final void a() {
                bqt.this.b();
            }
        });
        return b;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
