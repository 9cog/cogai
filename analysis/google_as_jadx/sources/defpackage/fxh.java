package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fxh  reason: default package */
/* loaded from: classes.dex */
public final class fxh {
    public final Object a;
    private final fxf b;

    public fxh(Object obj, fxf fxfVar) {
        ogo.e(fxfVar, "labelSet");
        this.a = obj;
        this.b = fxfVar;
    }

    public final fxh a(Set set, fxf fxfVar) {
        fxf fxfVar2;
        ogo.e(set, "clsSet");
        ogo.e(fxfVar, "replaceLabels");
        ogw ogwVar = new ogw();
        ogwVar.a = this.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            ogo.e(cls, "cls");
            if (fxfVar == null) {
                ogo.g("<this>");
            }
            ogo.e(cls, "klass");
            ArrayList arrayList = new ArrayList();
            if (fxfVar == null) {
                ogo.g("<this>");
            }
            ogo.e(cls, "klass");
            for (Object obj : fxfVar) {
                if (cls.isInstance(obj)) {
                    arrayList.add(obj);
                }
            }
            fvr fvrVar = (fvr) obr.ai(arrayList);
            if (fvrVar != null) {
                fxfVar2 = new fxf(obr.E(((fxf) ogwVar.a).a, new ocb(fvrVar.getClass(), fvrVar)));
            } else {
                ogo.e(cls, "cls");
                Map map = ((fxf) ogwVar.a).a;
                ogo.e(map, "<this>");
                Map H = obr.H(map);
                H.remove(cls);
                int size = H.size();
                if (size != 0) {
                    if (size == 1) {
                        H = obr.C(H);
                    }
                } else {
                    H = odd.a;
                }
                fxfVar2 = new fxf(H);
            }
            ogwVar.a = fxfVar2;
        }
        return new fxh(this.a, (fxf) ogwVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxh)) {
            return false;
        }
        fxh fxhVar = (fxh) obj;
        if (ogo.i(this.a, fxhVar.a) && ogo.i(this.b, fxhVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return (hashCode * 31) + this.b.hashCode();
    }

    public final String toString() {
        return obr.aE(obr.P(String.valueOf(this.a), obr.aE(this.b, null, null, null, 0, null, fxg.a, 31)), "\n|", null, null, 0, null, null, 62);
    }
}
