package defpackage;
/* compiled from: PG */
/* renamed from: jcq  reason: default package */
/* loaded from: classes.dex */
public final class jcq implements oob {
    final /* synthetic */ oob a;

    public jcq(oob oobVar) {
        this.a = oobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        jcp jcpVar;
        int i;
        if (oeiVar instanceof jcp) {
            jcpVar = (jcp) oeiVar;
            int i2 = jcpVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jcpVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = jcpVar.a;
                oeq oeqVar = oeq.a;
                i = jcpVar.b;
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
                    jcpVar.b = 1;
                    if (oobVar.a(obj3, jcpVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
        }
        jcpVar = new jcp(this, oeiVar);
        Object obj22 = jcpVar.a;
        oeq oeqVar2 = oeq.a;
        i = jcpVar.b;
        if (i == 0) {
        }
        return ocn.a;
    }
}
