package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: esn  reason: default package */
/* loaded from: classes.dex */
public final class esn extends esc {
    final /* synthetic */ eum a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esn(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar, eum eumVar) {
        super(set, famVar, lxuVar, okhVar, hdyVar);
        this.a = eumVar;
    }

    @Override // defpackage.esc
    public final Object c(oft oftVar, oei oeiVar) {
        Object a = this.a.a(new esg(oftVar, 2), oeiVar);
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[LOOP:0: B:17:0x004b->B:19:0x0051, LOOP_END] */
    @Override // defpackage.esc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(oei oeiVar) {
        esm esmVar;
        int i;
        if (oeiVar instanceof esm) {
            esmVar = (esm) oeiVar;
            int i2 = esmVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                esmVar.c = i2 - Integer.MIN_VALUE;
                Object obj = esmVar.a;
                oeq oeqVar = oeq.a;
                i = esmVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    eum eumVar = this.a;
                    esmVar.c = 1;
                    obj = eumVar.b(esmVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                Iterable<eur> iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(obr.aC(iterable));
                for (eur eurVar : iterable) {
                    arrayList.add(eurVar.a());
                }
                return arrayList;
            }
        }
        esmVar = new esm(this, oeiVar);
        Object obj2 = esmVar.a;
        oeq oeqVar2 = oeq.a;
        i = esmVar.c;
        if (i == 0) {
        }
        Iterable<eur> iterable2 = (Iterable) obj2;
        ArrayList arrayList2 = new ArrayList(obr.aC(iterable2));
        while (r5.hasNext()) {
        }
        return arrayList2;
    }
}
