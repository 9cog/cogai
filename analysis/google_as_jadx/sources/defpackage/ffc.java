package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ffc  reason: default package */
/* loaded from: classes.dex */
public final class ffc implements ned {
    public static fez b(Set set, hdy hdyVar) {
        ogo.e(set, "predictorSet");
        ogo.e(hdyVar, "configReader");
        ArrayList<fft> arrayList = new ArrayList();
        for (Object obj : set) {
            if (obj instanceof fft) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (fft fftVar : arrayList) {
            arrayList2.add(new ocb(fftVar.d(), fftVar));
        }
        return new ffq(obr.F(arrayList2), hdyVar);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
