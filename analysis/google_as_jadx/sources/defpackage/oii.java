package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oii  reason: default package */
/* loaded from: classes.dex */
public final class oii implements oib {
    final /* synthetic */ oib a;
    final /* synthetic */ Comparator b;

    public oii(oib oibVar, Comparator comparator) {
        this.a = oibVar;
        this.b = comparator;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        ArrayList arrayList = new ArrayList();
        ohx ohxVar = new ohx((ohy) this.a);
        while (ohxVar.hasNext()) {
            arrayList.add(ohxVar.next());
        }
        obr.W(arrayList, this.b);
        return arrayList.iterator();
    }
}
