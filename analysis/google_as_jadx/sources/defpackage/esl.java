package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: esl  reason: default package */
/* loaded from: classes.dex */
public final class esl extends esc {
    final /* synthetic */ etu a;
    final /* synthetic */ fau b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esl(Set set, fam famVar, lxu lxuVar, okh okhVar, hdy hdyVar, etu etuVar, fau fauVar) {
        super(set, famVar, lxuVar, okhVar, hdyVar);
        this.a = etuVar;
        this.b = fauVar;
    }

    @Override // defpackage.esc
    public final Object c(oft oftVar, oei oeiVar) {
        Object a = this.a.a(new esj(oftVar, this.b, 0), oeiVar);
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[LOOP:0: B:17:0x0051->B:19:0x0057, LOOP_END] */
    @Override // defpackage.esc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(oei oeiVar) {
        esk eskVar;
        int i;
        if (oeiVar instanceof esk) {
            eskVar = (esk) oeiVar;
            int i2 = eskVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eskVar.c = i2 - Integer.MIN_VALUE;
                Object obj = eskVar.a;
                oeq oeqVar = oeq.a;
                i = eskVar.c;
                if (i == 0) {
                    if (i == 1) {
                        this = eskVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    etu etuVar = this.a;
                    eskVar.d = this;
                    eskVar.c = 1;
                    obj = etuVar.b(eskVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                Iterable<etz> iterable = (Iterable) obj;
                fau fauVar = this.b;
                ArrayList arrayList = new ArrayList(obr.aC(iterable));
                for (etz etzVar : iterable) {
                    arrayList.add(etzVar.a(fauVar));
                }
                return arrayList;
            }
        }
        eskVar = new esk(this, oeiVar);
        Object obj2 = eskVar.a;
        oeq oeqVar2 = oeq.a;
        i = eskVar.c;
        if (i == 0) {
        }
        Iterable<etz> iterable2 = (Iterable) obj2;
        fau fauVar2 = this.b;
        ArrayList arrayList2 = new ArrayList(obr.aC(iterable2));
        while (r5.hasNext()) {
        }
        return arrayList2;
    }
}
