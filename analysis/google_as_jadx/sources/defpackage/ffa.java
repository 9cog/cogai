package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ffa  reason: default package */
/* loaded from: classes.dex */
public final class ffa implements ned {
    public static fez b(ofi ofiVar, fhy fhyVar, fau fauVar, Set set, Map map, hdy hdyVar, Optional optional, Optional optional2, hdy hdyVar2) {
        ogo.e(ofiVar, "numHotseatPrediction");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(fauVar, "predictorScorer");
        ogo.e(set, "predictorSet");
        ogo.e(hdyVar, "configReader");
        ogo.e(optional, "postureManager");
        ogo.e(optional2, "avatarIngressOptional");
        ogo.e(hdyVar2, "avatarConfigReader");
        ArrayList<ffr> arrayList = new ArrayList();
        for (Object obj : set) {
            if (obj instanceof ffr) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (ffr ffrVar : arrayList) {
            arrayList2.add(new ocb(ffrVar.d(), ffrVar));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (ffj.a.contains(((ocb) obj2).a)) {
                arrayList3.add(obj2);
            }
        }
        return new ffj(ofiVar, fhyVar, fauVar, obr.F(arrayList3), map, hdyVar, optional, optional2, hdyVar2);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
