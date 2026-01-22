package defpackage;
/* compiled from: PG */
/* renamed from: onv  reason: default package */
/* loaded from: classes.dex */
public final class onv extends onw {
    private final ofx d;

    public onv(ofx ofxVar, oeo oeoVar, int i, int i2) {
        super(ofxVar, oeoVar, i, i2);
        this.d = ofxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // defpackage.onw, defpackage.opp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final Object b(onn onnVar, oei oeiVar) {
        onu onuVar;
        int i;
        if (oeiVar instanceof onu) {
            onuVar = (onu) oeiVar;
            int i2 = onuVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onuVar.c = i2 - Integer.MIN_VALUE;
                Object obj = onuVar.a;
                oeq oeqVar = oeq.a;
                i = onuVar.c;
                if (i == 0) {
                    if (i == 1) {
                        onnVar = onuVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    onuVar.d = onnVar;
                    onuVar.c = 1;
                    if (onw.d(this, onnVar, onuVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                if (!onnVar.b.r()) {
                    return ocn.a;
                }
                throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
            }
        }
        onuVar = new onu(this, oeiVar);
        Object obj2 = onuVar.a;
        oeq oeqVar2 = oeq.a;
        i = onuVar.c;
        if (i == 0) {
        }
        if (!onnVar.b.r()) {
        }
    }

    @Override // defpackage.onw, defpackage.opp
    protected final opp c(oeo oeoVar, int i, int i2) {
        return new onv(this.d, oeoVar, 0, 2);
    }

    public /* synthetic */ onv(ofx ofxVar) {
        this(ofxVar, oep.a, -2, 1);
    }
}
