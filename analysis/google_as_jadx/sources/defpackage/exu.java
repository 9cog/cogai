package defpackage;

import android.app.prediction.AppTarget;
import android.os.UserHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: exu  reason: default package */
/* loaded from: classes.dex */
public final class exu extends ogp implements oft {
    final /* synthetic */ Consumer a;
    final /* synthetic */ eya b;
    final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exu(Consumer consumer, eya eyaVar, String str) {
        super(1);
        this.a = consumer;
        this.b = eyaVar;
        this.c = str;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        AppTarget a;
        ewx ewxVar = (ewx) obj;
        ogo.e(ewxVar, "sortedTargets");
        List list = ewxVar.b;
        ArrayList<ewi> arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof ewi) {
                arrayList.add(obj2);
            }
        }
        eya eyaVar = this.b;
        String str = this.c;
        ArrayList arrayList2 = new ArrayList();
        for (ewi ewiVar : arrayList) {
            UserHandle a2 = eyaVar.h.a(ewiVar.d);
            if (a2 == null) {
                a = null;
            } else if (ogo.i(str, "share")) {
                a = ewiVar.b(a2);
            } else {
                a = ewiVar.a(a2);
            }
            if (a != null) {
                arrayList2.add(a);
            }
        }
        this.a.accept(obr.au(arrayList2));
        return ocn.a;
    }
}
