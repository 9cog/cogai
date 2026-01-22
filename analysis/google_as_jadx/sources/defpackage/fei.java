package defpackage;

import android.os.Process;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fei  reason: default package */
/* loaded from: classes.dex */
public final class fei implements fdc {
    public final fjp a;
    private final eyu b;
    private final obx c;
    private final Map d;

    public fei(fjp fjpVar, eyu eyuVar) {
        ogo.e(fjpVar, "systemRequest");
        ogo.e(eyuVar, "eventBuffer");
        this.a = fjpVar;
        this.b = eyuVar;
        this.c = new ocf(new feh(this));
        this.d = new LinkedHashMap();
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        ewi c;
        ogo.e(ewxVar, "predictionUpdate");
        List c2 = this.b.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : c2) {
            if (obj instanceof ewk) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (((Boolean) this.b.d().c()).booleanValue() && size <= 30) {
            ArrayList<ewi> arrayList2 = new ArrayList();
            ocg[] ocgVarArr = ewd.m;
            int length = ocgVarArr.length;
            for (int i = 0; i < 20; i++) {
                ocg ocgVar = ocgVarArr[i];
                double doubleValue = size - ((Number) ocgVar.b).doubleValue();
                double doubleValue2 = ((Number) ocgVar.c).doubleValue();
                if (doubleValue2 <= 0.0d) {
                    doubleValue2 = 1.0E-6d;
                }
                float exp = (float) (Math.exp((-Math.abs(doubleValue)) / doubleValue2) * 0.01d * Math.exp((-doubleValue2) / 50.0d));
                if (this.d.containsKey(ocgVar.a)) {
                    ewi ewiVar = (ewi) this.d.get(ocgVar.a);
                    c = ewiVar != null ? new ewi(ewiVar.a, ewiVar.b, ewiVar.c, ewiVar.d, ewiVar.e, exp) : null;
                } else {
                    c = this.a.c((String) ocgVar.a, Process.myUserHandle().getIdentifier(), exp);
                    if (c != null) {
                        this.d.put(ocgVar.a, c);
                    }
                }
                if (c != null) {
                    arrayList2.add(c);
                }
            }
            for (ewi ewiVar2 : arrayList2) {
                if (!ewxVar.b.contains(ewiVar2)) {
                    ewxVar.b.add(ewiVar2);
                }
            }
        }
        ArrayList<ewi> arrayList3 = new ArrayList();
        for (Object obj2 : (List) this.c.a()) {
            if (!ewxVar.b.contains((ewi) obj2)) {
                arrayList3.add(obj2);
            }
        }
        for (ewi ewiVar3 : arrayList3) {
            ewxVar.b.add(ewiVar3);
        }
        return ewxVar;
    }
}
