package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ffb  reason: default package */
/* loaded from: classes.dex */
public final class ffb implements ned {
    public static fez b(ofi ofiVar, fau fauVar, Set set, Map map, hdy hdyVar, ebm ebmVar, fjp fjpVar, Optional optional, fhy fhyVar, Optional optional2) {
        ogo.e(ofiVar, "numHotseatPrediction");
        ogo.e(fauVar, "predictorScorer");
        ogo.e(set, "predictorSet");
        ogo.e(hdyVar, "configReader");
        ogo.e(ebmVar, "buildInfo");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(optional, "postureManager");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(optional2, "avatarIngressOptional");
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
            if (ffo.a.contains(((ocb) obj2).a)) {
                arrayList3.add(obj2);
            }
        }
        return new ffo(ofiVar, fauVar, obr.F(arrayList3), map, hdyVar, ebmVar, fjpVar, optional, fhyVar, optional2);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
