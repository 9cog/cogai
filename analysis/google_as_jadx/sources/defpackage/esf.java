package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: esf  reason: default package */
/* loaded from: classes.dex */
public final class esf extends esc {
    final /* synthetic */ etg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esf(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar, etg etgVar) {
        super(set, famVar, lxuVar, okhVar, hdyVar);
        this.a = etgVar;
    }

    @Override // defpackage.esc
    public final Object c(oft oftVar, oei oeiVar) {
        Object a = this.a.a(new esg(oftVar, 1), oeiVar);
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
        ese eseVar;
        int i;
        if (oeiVar instanceof ese) {
            eseVar = (ese) oeiVar;
            int i2 = eseVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eseVar.c = i2 - Integer.MIN_VALUE;
                Object obj = eseVar.a;
                oeq oeqVar = oeq.a;
                i = eseVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    etg etgVar = this.a;
                    eseVar.c = 1;
                    obj = etgVar.b(eseVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                Iterable<etl> iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(obr.aC(iterable));
                for (etl etlVar : iterable) {
                    arrayList.add(etlVar.a());
                }
                return arrayList;
            }
        }
        eseVar = new ese(this, oeiVar);
        Object obj2 = eseVar.a;
        oeq oeqVar2 = oeq.a;
        i = eseVar.c;
        if (i == 0) {
        }
        Iterable<etl> iterable2 = (Iterable) obj2;
        ArrayList arrayList2 = new ArrayList(obr.aC(iterable2));
        while (r5.hasNext()) {
        }
        return arrayList2;
    }
}
