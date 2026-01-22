package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: gwj  reason: default package */
/* loaded from: classes.dex */
public final class gwj implements ned {
    public static edg b(ecw ecwVar, final gwf gwfVar, final bqt bqtVar) {
        gwfVar.a.g(new hel() { // from class: gvz
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                if (!((gvy) obj).a.equals(((gvy) obj2).a)) {
                    bqt bqtVar2 = bqtVar;
                    gwf.this.c.incrementAndGet();
                    bqtVar2.b();
                }
            }
        });
        Objects.requireNonNull(bqtVar);
        gwfVar.b.c(new edb() { // from class: gwa
            @Override // defpackage.edb
            public final void a() {
                bqt.this.b();
            }
        });
        return ecwVar.a(gwfVar);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
