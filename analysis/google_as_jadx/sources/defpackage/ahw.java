package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: ahw  reason: default package */
/* loaded from: classes.dex */
public final class ahw implements oob {
    final /* synthetic */ oob a;
    final /* synthetic */ agp b;
    final /* synthetic */ oft c;

    public ahw(oob oobVar, agp agpVar, oft oftVar) {
        this.a = oobVar;
        this.b = agpVar;
        this.c = oftVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        if (r6.a(r8, r0) != r1) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        ahv ahvVar;
        int i;
        oob oobVar;
        if (oeiVar instanceof ahv) {
            ahvVar = (ahv) oeiVar;
            int i2 = ahvVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ahvVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = ahvVar.a;
                oeq oeqVar = oeq.a;
                i = ahvVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj2);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = ahvVar.c;
                    obr.k(obj2);
                    oobVar = obj3;
                } else {
                    obr.k(obj2);
                    oob oobVar2 = this.a;
                    Set set = (Set) obj;
                    agp agpVar = this.b;
                    oft oftVar = this.c;
                    ahvVar.c = oobVar2;
                    ahvVar.b = 1;
                    Object o = wl.o(agpVar, true, false, oftVar, ahvVar);
                    if (o != oeqVar) {
                        obj2 = o;
                        oobVar = oobVar2;
                    }
                    return oeqVar;
                }
                ahvVar.c = null;
                ahvVar.b = 2;
            }
        }
        ahvVar = new ahv(this, oeiVar);
        Object obj22 = ahvVar.a;
        oeq oeqVar2 = oeq.a;
        i = ahvVar.b;
        if (i == 0) {
        }
        ahvVar.c = null;
        ahvVar.b = 2;
    }
}
