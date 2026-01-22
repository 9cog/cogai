package defpackage;
/* compiled from: PG */
/* renamed from: ont  reason: default package */
/* loaded from: classes.dex */
public final class ont implements ooa {
    private final ofx a;

    public ont() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // defpackage.ooa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bU(oob oobVar, oei oeiVar) {
        ons onsVar;
        int i;
        Throwable th;
        oqd oqdVar;
        if (oeiVar instanceof ons) {
            onsVar = (ons) oeiVar;
            int i2 = onsVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onsVar.c = i2 - Integer.MIN_VALUE;
                Object obj = onsVar.a;
                oeq oeqVar = oeq.a;
                i = onsVar.c;
                if (i == 0) {
                    if (i == 1) {
                        oqdVar = onsVar.d;
                        try {
                            obr.k(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            oqdVar.g();
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    oqd oqdVar2 = new oqd(oobVar, onsVar.e());
                    try {
                        onsVar.d = oqdVar2;
                        onsVar.c = 1;
                        Object a = this.a.a(oqdVar2, onsVar);
                        if (a != oeq.a) {
                            a = ocn.a;
                        }
                        if (a != oeqVar) {
                            oqdVar = oqdVar2;
                        } else {
                            return oeqVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        oqdVar = oqdVar2;
                        oqdVar.g();
                        throw th;
                    }
                }
                oqdVar.g();
                return ocn.a;
            }
        }
        onsVar = new ons(this, oeiVar);
        Object obj2 = onsVar.a;
        oeq oeqVar2 = oeq.a;
        i = onsVar.c;
        if (i == 0) {
        }
        oqdVar.g();
        return ocn.a;
    }

    public ont(ofx ofxVar) {
        this.a = ofxVar;
    }
}
