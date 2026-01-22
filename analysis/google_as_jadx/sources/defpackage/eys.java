package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: eys  reason: default package */
/* loaded from: classes.dex */
public final class eys implements eyp {
    private final eyu a;
    private final nco b;

    public eys(eyu eyuVar, nco ncoVar) {
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(ncoVar, "predictionTrigger");
        this.a = eyuVar;
        this.b = ncoVar;
    }

    private static final eyo d(ewk ewkVar) {
        return new eyo(ewi.e(ewkVar.c, "", null, 0.0f, 59), ewkVar.e);
    }

    @Override // defpackage.eyp
    public final Set a() {
        List c = this.a.c();
        ArrayList<eyo> arrayList = new ArrayList();
        for (Object obj : c) {
            if (obj instanceof eyo) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (eyo eyoVar : arrayList) {
            arrayList2.add(eyoVar.b);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            ewi ewiVar = (ewi) obj2;
            if (hashSet.add(obr.P(ewiVar.b, Integer.valueOf(ewiVar.d)))) {
                arrayList3.add(obj2);
            }
        }
        return obr.ax(arrayList3);
    }

    @Override // defpackage.eyp
    public final void b(ewk ewkVar) {
        if (ewkVar.b != 2) {
            return;
        }
        this.a.e(d(ewkVar));
        ((ofi) this.b.a()).a();
    }

    @Override // defpackage.eyp
    public final void c(ewk ewkVar) {
        this.a.k(d(ewkVar));
        ((ofi) this.b.a()).a();
    }
}
