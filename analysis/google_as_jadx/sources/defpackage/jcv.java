package defpackage;
/* compiled from: PG */
/* renamed from: jcv  reason: default package */
/* loaded from: classes.dex */
public final class jcv implements oob {
    final /* synthetic */ oob a;

    public jcv(oob oobVar) {
        this.a = oobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        jcu jcuVar;
        int i;
        if (oeiVar instanceof jcu) {
            jcuVar = (jcu) oeiVar;
            int i2 = jcuVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jcuVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = jcuVar.a;
                oeq oeqVar = oeq.a;
                i = jcuVar.b;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj2);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    oob oobVar = this.a;
                    Object obj3 = ((jbn) obj).b;
                    jcuVar.b = 1;
                    if (oobVar.a(obj3, jcuVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
        }
        jcuVar = new jcu(this, oeiVar);
        Object obj22 = jcuVar.a;
        oeq oeqVar2 = oeq.a;
        i = jcuVar.b;
        if (i == 0) {
        }
        return ocn.a;
    }
}
