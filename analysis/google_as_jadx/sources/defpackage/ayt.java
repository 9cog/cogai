package defpackage;
/* compiled from: PG */
/* renamed from: ayt  reason: default package */
/* loaded from: classes.dex */
public final class ayt implements oob {
    final /* synthetic */ oob a;

    public ayt(oob oobVar) {
        this.a = oobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        ays aysVar;
        int i;
        if (oeiVar instanceof ays) {
            aysVar = (ays) oeiVar;
            int i2 = aysVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aysVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = aysVar.a;
                oeq oeqVar = oeq.a;
                i = aysVar.b;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj2);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    oob oobVar = this.a;
                    if (obj instanceof atx) {
                        aysVar.b = 1;
                        if (oobVar.a(obj, aysVar) == oeqVar) {
                            return oeqVar;
                        }
                    }
                }
                return ocn.a;
            }
        }
        aysVar = new ays(this, oeiVar);
        Object obj22 = aysVar.a;
        oeq oeqVar2 = oeq.a;
        i = aysVar.b;
        if (i == 0) {
        }
        return ocn.a;
    }
}
