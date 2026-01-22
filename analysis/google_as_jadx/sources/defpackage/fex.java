package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
/* compiled from: PG */
/* renamed from: fex  reason: default package */
/* loaded from: classes.dex */
public final class fex implements fdc {
    private final fcv a;
    private final eyu b;
    private final fhy c;

    public fex(fcv fcvVar, eyu eyuVar, fhy fhyVar) {
        ogo.e(fcvVar, "pinnedAppsManager");
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(fhyVar, "sessionManager");
        this.a = fcvVar;
        this.b = eyuVar;
        this.c = fhyVar;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        int a;
        Collection subList;
        ogo.e(ewxVar, "predictionUpdate");
        String str = ewxVar.a;
        if (ogo.i(str, "hotseat")) {
            a = this.a.a();
        } else if (ogo.i(str, "home")) {
            a = this.c.a(str);
        } else {
            return ewxVar;
        }
        if (a > 0) {
            List list = ewxVar.b;
            if (a <= list.size()) {
                List subList2 = list.subList(0, a);
                if (a == list.size()) {
                    subList = new ArrayList();
                } else {
                    subList = list.subList(a, list.size());
                }
                HashMap hashMap = new HashMap();
                ArrayList<ewi> arrayList = new ArrayList();
                for (Object obj : subList2) {
                    if (obj instanceof ewi) {
                        arrayList.add(obj);
                    }
                }
                for (ewi ewiVar : arrayList) {
                    hashMap.put(ewiVar, 0);
                }
                List c = this.b.c();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : c) {
                    if (obj2 instanceof ewk) {
                        arrayList2.add(obj2);
                    }
                }
                for (ewk ewkVar : obr.ar(arrayList2, Math.min(arrayList2.size(), 200))) {
                    Integer num = (Integer) hashMap.get(ewkVar.c);
                    if (num != null) {
                        hashMap.put(ewkVar.c, Integer.valueOf(num.intValue() + 1));
                    }
                }
                List<ocb> ap = obr.ap(obr.K(hashMap), new few(new fev()));
                ArrayList arrayList3 = new ArrayList(obr.aC(ap));
                for (ocb ocbVar : ap) {
                    arrayList3.add((ewi) ocbVar.a);
                }
                List au = obr.au(arrayList3);
                au.addAll(subList);
                return new ewx(str, au);
            }
            return ewxVar;
        }
        return ewxVar;
    }
}
