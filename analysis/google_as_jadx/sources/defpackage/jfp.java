package defpackage;

import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jfp  reason: default package */
/* loaded from: classes.dex */
public final class jfp implements oob {
    final /* synthetic */ oob a;

    public jfp(oob oobVar) {
        this.a = oobVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    @Override // defpackage.oob
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, oei oeiVar) {
        jfo jfoVar;
        int i;
        oob oobVar;
        Iterator it;
        if (oeiVar instanceof jfo) {
            jfoVar = (jfo) oeiVar;
            int i2 = jfoVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jfoVar.e = i2 - Integer.MIN_VALUE;
                Object obj = jfoVar.c;
                oeq oeqVar = oeq.a;
                i = jfoVar.e;
                if (i == 0) {
                    if (i == 1) {
                        Object obj2 = jfoVar.b;
                        Object obj3 = jfoVar.a;
                        obr.k(obj);
                        it = obj2;
                        oobVar = obj3;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    oob oobVar2 = this.a;
                    Iterator it2 = list.iterator();
                    oobVar = oobVar2;
                    it = it2;
                }
                while (it.hasNext()) {
                    jfoVar.a = oobVar;
                    jfoVar.b = it;
                    jfoVar.e = 1;
                    if (oobVar.a((jbn) it.next(), jfoVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
        }
        jfoVar = new jfo(this, oeiVar);
        Object obj4 = jfoVar.c;
        oeq oeqVar2 = oeq.a;
        i = jfoVar.e;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        return ocn.a;
    }
}
