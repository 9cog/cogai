package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: esp  reason: default package */
/* loaded from: classes.dex */
public final class esp extends esc {
    final /* synthetic */ euw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esp(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar, euw euwVar) {
        super(set, famVar, lxuVar, okhVar, hdyVar);
        this.a = euwVar;
    }

    @Override // defpackage.esc
    public final Object c(oft oftVar, oei oeiVar) {
        Object a = this.a.a(new esg(oftVar, 3), oeiVar);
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
        eso esoVar;
        int i;
        if (oeiVar instanceof eso) {
            esoVar = (eso) oeiVar;
            int i2 = esoVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                esoVar.c = i2 - Integer.MIN_VALUE;
                Object obj = esoVar.a;
                oeq oeqVar = oeq.a;
                i = esoVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    euw euwVar = this.a;
                    esoVar.c = 1;
                    obj = euwVar.b(esoVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                Iterable<evb> iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(obr.aC(iterable));
                for (evb evbVar : iterable) {
                    arrayList.add(evbVar.a());
                }
                return arrayList;
            }
        }
        esoVar = new eso(this, oeiVar);
        Object obj2 = esoVar.a;
        oeq oeqVar2 = oeq.a;
        i = esoVar.c;
        if (i == 0) {
        }
        Iterable<evb> iterable2 = (Iterable) obj2;
        ArrayList arrayList2 = new ArrayList(obr.aC(iterable2));
        while (r5.hasNext()) {
        }
        return arrayList2;
    }
}
