package defpackage;
/* compiled from: PG */
/* renamed from: oor  reason: default package */
/* loaded from: classes.dex */
public final class oor implements oob {
    final /* synthetic */ oob a;
    final /* synthetic */ ofx b;

    public oor(oob oobVar, ofx ofxVar) {
        this.a = oobVar;
        this.b = ofxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r5.a(r6, r0) != r1) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        ooq ooqVar;
        int i;
        oob oobVar;
        if (oeiVar instanceof ooq) {
            ooqVar = (ooq) oeiVar;
            int i2 = ooqVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ooqVar.b = i2 - Integer.MIN_VALUE;
                Object obj2 = ooqVar.a;
                oeq oeqVar = oeq.a;
                i = ooqVar.b;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj2);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = ooqVar.e;
                    obj = ooqVar.d;
                    obr.k(obj2);
                    oobVar = obj3;
                } else {
                    obr.k(obj2);
                    oob oobVar2 = this.a;
                    ofx ofxVar = this.b;
                    ooqVar.d = obj;
                    ooqVar.e = oobVar2;
                    ooqVar.b = 1;
                    if (ofxVar.a(obj, ooqVar) != oeqVar) {
                        oobVar = oobVar2;
                    }
                    return oeqVar;
                }
                ooqVar.d = null;
                ooqVar.e = null;
                ooqVar.b = 2;
            }
        }
        ooqVar = new ooq(this, oeiVar);
        Object obj22 = ooqVar.a;
        oeq oeqVar2 = oeq.a;
        i = ooqVar.b;
        if (i == 0) {
        }
        ooqVar.d = null;
        ooqVar.e = null;
        ooqVar.b = 2;
    }
}
