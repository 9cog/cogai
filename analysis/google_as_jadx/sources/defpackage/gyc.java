package defpackage;

import j$.util.Optional;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: gyc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gyc implements Comparator {
    private final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return gyl.b((gvs) obj, (gvs) obj2, true);
                    }
                    gvs gvsVar = (gvs) obj;
                    Optional optional = gvsVar.d.b;
                    gvs gvsVar2 = (gvs) obj2;
                    lph lphVar = gyl.a;
                    if (optional.isPresent() && gvsVar2.d.b.isPresent()) {
                        long a = ((hdg) gvsVar.d.b.get()).a();
                        long a2 = ((hdg) gvsVar2.d.b.get()).a();
                        if (a == a2) {
                            return gyl.c(gvsVar, gvsVar2);
                        }
                        return Long.compare(a, a2);
                    }
                    return gyl.c(gvsVar, gvsVar2);
                }
                return gyl.c((gvs) obj, (gvs) obj2);
            }
            return gyl.b((gvs) obj, (gvs) obj2, false);
        }
        gvs gvsVar3 = (gvs) obj;
        Optional optional2 = gvsVar3.d.b;
        gvs gvsVar4 = (gvs) obj2;
        lph lphVar2 = gyl.a;
        if (optional2.isPresent() && gvsVar4.d.b.isPresent()) {
            long a3 = ((hdg) gvsVar3.d.b.get()).a();
            long a4 = ((hdg) gvsVar4.d.b.get()).a();
            if (a3 == a4) {
                return gyl.c(gvsVar3, gvsVar4);
            }
            return Long.compare(a4, a3);
        }
        return gyl.c(gvsVar3, gvsVar4);
    }
}
