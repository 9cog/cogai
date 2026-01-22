package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: fdi  reason: default package */
/* loaded from: classes.dex */
public final class fdi implements fdc {
    private final fhy a;

    public fdi(fhy fhyVar) {
        ogo.e(fhyVar, "sessionManager");
        this.a = fhyVar;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        Object obj;
        int indexOf;
        ogo.e(ewxVar, "predictionUpdate");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : ewxVar.b) {
            if (obj2 instanceof ewi) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (ogo.i(((ewi) obj).b, "com.google.android.GoogleCamera")) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        ewi ewiVar = (ewi) obj;
        int a = this.a.a(ewxVar.a);
        if (ewiVar != null && a == 5 && (indexOf = ewxVar.b.indexOf(ewiVar)) < 5) {
            ewxVar.b.remove(indexOf);
            ewxVar.b.add(Math.min(ewxVar.b.size(), 5) - 1, ewiVar);
        }
        return ewxVar;
    }
}
