package defpackage;

import java.io.InputStream;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bwm  reason: default package */
/* loaded from: classes.dex */
public final class bwm implements ned {
    public static ecw b(ecy ecyVar, ecx ecxVar, final Set set) {
        ecr g = ecr.g("autofill", ecyVar, ecxVar, new eco() { // from class: bwk
            @Override // defpackage.eco
            public final Object a(InputStream inputStream) {
                mnl mnlVar = mnl.a;
                mpt mptVar = mpt.a;
                return (gav) mnz.parseFrom(gav.a, inputStream, mnl.a);
            }
        });
        g.d(new hel() { // from class: bwl
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gav gavVar = (gav) obj;
                gav gavVar2 = (gav) obj2;
                lnq it = ((lmi) set).iterator();
                while (it.hasNext()) {
                    ((buh) it.next()).a();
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
