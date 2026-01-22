package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ony  reason: default package */
/* loaded from: classes.dex */
public final class ony implements oob {
    final /* synthetic */ onz a;
    final /* synthetic */ ogw b;
    final /* synthetic */ oob c;

    public ony(onz onzVar, ogw ogwVar, oob oobVar) {
        this.a = onzVar;
        this.b = ogwVar;
        this.c = oobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        onx onxVar;
        int i;
        if (oeiVar instanceof onx) {
            onxVar = (onx) oeiVar;
            int i2 = onxVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onxVar.c = i2 - Integer.MIN_VALUE;
                Object obj2 = onxVar.a;
                oeq oeqVar = oeq.a;
                i = onxVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj2);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj2);
                    Object obj3 = this.b.a;
                    if (obj3 == oqb.a || !((Boolean) this.a.b.a(obj3, obj)).booleanValue()) {
                        this.b.a = obj;
                        oob oobVar = this.c;
                        onxVar.c = 1;
                        if (oobVar.a(obj, onxVar) == oeqVar) {
                            return oeqVar;
                        }
                    }
                }
                return ocn.a;
            }
        }
        onxVar = new onx(this, oeiVar);
        Object obj22 = onxVar.a;
        oeq oeqVar2 = oeq.a;
        i = onxVar.c;
        if (i == 0) {
        }
        return ocn.a;
    }
}
