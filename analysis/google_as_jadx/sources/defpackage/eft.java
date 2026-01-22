package defpackage;
/* compiled from: PG */
/* renamed from: eft  reason: default package */
/* loaded from: classes.dex */
public final class eft extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ ofx c;
    final /* synthetic */ okn d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eft(ofx ofxVar, okn oknVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = ofxVar;
        this.d = oknVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((eft) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        ofx ofxVar;
        oeq oeqVar = oeq.a;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                obr.k(obj);
                return obj;
            }
            Object obj2 = this.a;
            obr.k(obj);
            ofxVar = obj2;
        } else {
            obr.k(obj);
            ofx ofxVar2 = this.c;
            okn oknVar = this.d;
            this.a = ofxVar2;
            this.b = 1;
            obj = ((olt) oknVar).y(this);
            ofxVar = ofxVar2;
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        this.a = null;
        this.b = 2;
        obj = ofxVar.a(obj, this);
        if (obj == oeqVar) {
            return oeqVar;
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new eft(this.c, this.d, oeiVar);
    }
}
