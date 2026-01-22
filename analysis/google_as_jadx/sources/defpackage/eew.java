package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: eew  reason: default package */
/* loaded from: classes.dex */
public final class eew implements lqs {
    private final Set a;
    private final hdy b;

    public eew(Set set, hdy hdyVar) {
        ogo.e(hdyVar, "configReader");
        this.a = set;
        this.b = hdyVar;
    }

    @Override // defpackage.lqs
    public final lpp a(String str) {
        ogo.e(str, "loggingClassName");
        Set set = this.a;
        ArrayList arrayList = new ArrayList(obr.aC(set));
        lnq it = ((lmy) set).iterator();
        while (it.hasNext()) {
            arrayList.add(((lqs) it.next()).a(str));
        }
        return new eev(arrayList, lrd.c.a(str), this.b, str);
    }
}
