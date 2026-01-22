package defpackage;
/* compiled from: PG */
/* renamed from: jda  reason: default package */
/* loaded from: classes.dex */
public final class jda implements oob {
    final /* synthetic */ oob a;

    public jda(oob oobVar) {
        this.a = oobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        jcz jczVar;
        int i;
        if (oeiVar instanceof jcz) {
            jczVar = (jcz) oeiVar;
            int i2 = jczVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jczVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = jczVar.a;
                oeq oeqVar = oeq.a;
                i = jczVar.b;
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
                    jczVar.b = 1;
                    if (oobVar.a(obj3, jczVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
        }
        jczVar = new jcz(this, oeiVar);
        Object obj22 = jczVar.a;
        oeq oeqVar2 = oeq.a;
        i = jczVar.b;
        if (i == 0) {
        }
        return ocn.a;
    }
}
