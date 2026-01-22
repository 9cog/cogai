package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fzg  reason: default package */
/* loaded from: classes.dex */
public final class fzg implements fym {
    private final Set a;
    private final fvz b;

    public fzg(fvz fvzVar, Set set) {
        ogo.e(fvzVar, "configReader");
        ogo.e(set, "labelers");
        this.b = fvzVar;
        this.a = set;
        ArrayList arrayList = new ArrayList();
        lnq it = ((lmi) set).iterator();
        while (it.hasNext()) {
            obr.aA(arrayList, ((fxi) it.next()).c());
        }
        Map L = obr.L(new fzf(arrayList));
        if (!L.isEmpty()) {
            for (Map.Entry entry : L.entrySet()) {
                if (((Number) entry.getValue()).intValue() != 1) {
                    throw new IllegalArgumentException("Multiple registered Labelers produce the same label type");
                }
            }
        }
    }

    @Override // defpackage.fym
    public final List a() {
        fvw fvwVar = (fvw) this.b.f();
        if (!fvwVar.a) {
            return odc.a;
        }
        Set set = this.a;
        ArrayList arrayList = new ArrayList();
        lnq it = ((lmi) set).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (fvwVar.d.contains(((fxi) next).getClass())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
