package defpackage;

import j$.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: feu  reason: default package */
/* loaded from: classes.dex */
public final class feu implements fdc {
    private final fcv a;
    private final Map b;
    private final fhy c;

    public feu(fcv fcvVar, fhy fhyVar) {
        ogo.e(fcvVar, "pinnedAppsManager");
        ogo.e(fhyVar, "sessionManager");
        this.a = fcvVar;
        this.c = fhyVar;
        this.b = new LinkedHashMap();
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        List list;
        ogo.e(ewxVar, "predictionUpdate");
        String str = ewxVar.a;
        if (ogo.i(str, "hotseat")) {
            Set<ewt> b = this.a.b();
            list = new ArrayList(obr.aC(b));
            for (ewt ewtVar : b) {
                list.add(Integer.valueOf(ewtVar.c));
            }
        } else {
            if (ogo.i(str, "home")) {
                list = odc.a;
            }
            return ewxVar;
        }
        if (list.size() == obr.ak(list).size()) {
            List list2 = ewxVar.b;
            Map map = (Map) Map.EL.getOrDefault(this.b, str, new LinkedHashMap());
            ArrayList arrayList = new ArrayList();
            int size = list2.size() + list.size();
            ewi[] ewiVarArr = new ewi[size];
            int a = this.c.a(str);
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    obr.T();
                }
                ewi ewiVar = (ewi) obj;
                Integer num = (Integer) map.get(ewiVar);
                if (i < a - list.size() && num != null && num.intValue() < a && !list.contains(num) && num.intValue() < size && ewiVarArr[num.intValue()] == null) {
                    ewiVarArr[num.intValue()] = ewiVar;
                } else {
                    arrayList.add(ewiVar);
                }
                i = i2;
            }
            map.clear();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                if (ewiVarArr[i4] == null && !list.contains(Integer.valueOf(i4)) && i3 < arrayList.size()) {
                    ewiVarArr[i4] = (ewi) arrayList.get(i3);
                    i3++;
                }
                ewi ewiVar2 = ewiVarArr[i4];
                if (ewiVar2 != null && i4 < a) {
                    map.put(ewiVar2, Integer.valueOf(i4));
                }
            }
            this.b.put(str, map);
            return new ewx(str, obr.aT(ewiVarArr));
        }
        return ewxVar;
    }
}
