package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bkf  reason: default package */
/* loaded from: classes.dex */
public final class bkf implements neh {
    private final int a;
    private final bkc b;
    private final bjx c;

    public bkf(bkc bkcVar, bjx bjxVar, int i) {
        this.b = bkcVar;
        this.c = bjxVar;
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r3v21, types: [kzi] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                Object obj = this.c.a;
                try {
                    if (obj == 0) {
                        obj = kyi.a;
                    } else {
                        obj = kzi.h(obj);
                    }
                    if (obj.e()) {
                        return new kve((ah) obj.b());
                    }
                    throw null;
                } catch (ClassCastException e) {
                    throw new IllegalStateException("Expected activity to be a FragmentActivity: ".concat(String.valueOf(String.valueOf(obj))), e);
                }
            }
            kve kveVar = (kve) this.c.c.a();
            bjx bjxVar = this.c;
            kzi a = bjxVar.a();
            kve kveVar2 = (kve) bjxVar.c.a();
            kjt kjtVar = (kjt) bjxVar.d.ek.a();
            kzi a2 = bjxVar.a();
            kve kveVar3 = (kve) bjxVar.c.a();
            if (a2.e()) {
                hgz.am(a2.b() instanceof ni);
            }
            return new kjt(new pac(a, null));
        }
        return jrp.b((nfx) this.b.ej.a());
    }
}
