package defpackage;

import java.io.Serializable;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lgx  reason: default package */
/* loaded from: classes.dex */
public class lgx implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object a;
    private final Object b;

    public lgx(lgy lgyVar) {
        Object[] objArr = new Object[lgyVar.size()];
        Object[] objArr2 = new Object[lgyVar.size()];
        lnq it = lgyVar.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i] = entry.getKey();
            objArr2[i] = entry.getValue();
            i++;
        }
        this.a = objArr;
        this.b = objArr2;
    }

    public lgu a(int i) {
        return new lgu(i);
    }

    final Object readResolve() {
        Object obj = this.a;
        if (!(obj instanceof lhz)) {
            Object obj2 = this.b;
            Object[] objArr = (Object[]) obj;
            lgu a = a(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                a.h(objArr[i], ((Object[]) obj2)[i]);
            }
            return a.b();
        }
        lhz lhzVar = (lhz) obj;
        lgu a2 = a(lhzVar.size());
        lnq it = lhzVar.iterator();
        lnq it2 = ((lgh) this.b).iterator();
        while (it.hasNext()) {
            a2.h(it.next(), it2.next());
        }
        return a2.b();
    }
}
