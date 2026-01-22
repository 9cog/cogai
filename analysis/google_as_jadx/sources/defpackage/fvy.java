package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fvy  reason: default package */
/* loaded from: classes.dex */
public final class fvy implements edk {
    private final Set a;

    public fvy(Set set) {
        ogo.e(set, "featureFlagConfigs");
        this.a = set;
    }

    @Override // defpackage.edk
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        Set set;
        nfd nfdVar = (nfd) obj2;
        ogo.e((fzw) obj, "settings");
        ogo.e(nfdVar, "flags");
        boolean z = nfdVar.i;
        boolean z2 = nfdVar.n;
        long k = ogl.k(nfdVar.p, 100L);
        if (z) {
            Set set2 = this.a;
            ArrayList arrayList = new ArrayList();
            lnq it = ((lmi) set2).iterator();
            while (it.hasNext()) {
                obr.aA(arrayList, ((fvx) it.next()).a());
            }
            set = obr.ax(arrayList);
        } else {
            set = ode.a;
        }
        return new fvw(z, z2, ogl.l(k, 900L), set, nfdVar.j, nfdVar.k, nfdVar.l, nfdVar.o, nfdVar.a);
    }
}
