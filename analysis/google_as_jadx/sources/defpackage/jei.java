package defpackage;
/* compiled from: PG */
/* renamed from: jei  reason: default package */
/* loaded from: classes.dex */
public final class jei implements oob {
    final /* synthetic */ oob a;

    public jei(oob oobVar) {
        this.a = oobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        jeh jehVar;
        int i;
        if (oeiVar instanceof jeh) {
            jehVar = (jeh) oeiVar;
            int i2 = jehVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jehVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = jehVar.a;
                oeq oeqVar = oeq.a;
                i = jehVar.b;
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
                    jehVar.b = 1;
                    if (oobVar.a(obj3, jehVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
        }
        jehVar = new jeh(this, oeiVar);
        Object obj22 = jehVar.a;
        oeq oeqVar2 = oeq.a;
        i = jehVar.b;
        if (i == 0) {
        }
        return ocn.a;
    }
}
