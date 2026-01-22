package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: esi  reason: default package */
/* loaded from: classes.dex */
public final class esi extends esc {
    final /* synthetic */ etn a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esi(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar, etn etnVar) {
        super(set, famVar, lxuVar, okhVar, hdyVar);
        this.a = etnVar;
    }

    @Override // defpackage.esc
    public final Object c(oft oftVar, oei oeiVar) {
        Object a = this.a.a(new esg(oftVar, 0), oeiVar);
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
        esh eshVar;
        int i;
        if (oeiVar instanceof esh) {
            eshVar = (esh) oeiVar;
            int i2 = eshVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eshVar.c = i2 - Integer.MIN_VALUE;
                Object obj = eshVar.a;
                oeq oeqVar = oeq.a;
                i = eshVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    etn etnVar = this.a;
                    eshVar.c = 1;
                    obj = etnVar.b(eshVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                Iterable<ets> iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(obr.aC(iterable));
                for (ets etsVar : iterable) {
                    arrayList.add(etsVar.a());
                }
                return arrayList;
            }
        }
        eshVar = new esh(this, oeiVar);
        Object obj2 = eshVar.a;
        oeq oeqVar2 = oeq.a;
        i = eshVar.c;
        if (i == 0) {
        }
        Iterable<ets> iterable2 = (Iterable) obj2;
        ArrayList arrayList2 = new ArrayList(obr.aC(iterable2));
        while (r5.hasNext()) {
        }
        return arrayList2;
    }
}
