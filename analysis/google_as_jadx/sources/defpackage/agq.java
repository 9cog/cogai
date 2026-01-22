package defpackage;

import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: agq  reason: default package */
/* loaded from: classes.dex */
final class agq extends ofb implements ofx {
    int a;
    final /* synthetic */ agp b;
    final /* synthetic */ ofx c;
    final /* synthetic */ CancellableContinuationImpl d;
    private /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agq(agp agpVar, CancellableContinuationImpl cancellableContinuationImpl, ofx ofxVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = agpVar;
        this.d = cancellableContinuationImpl;
        this.c = ofxVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agq) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oei oeiVar;
        oeq oeqVar = oeq.a;
        if (this.a != 0) {
            oeiVar = (oei) this.e;
            obr.k(obj);
        } else {
            obr.k(obj);
            oel oelVar = ((okh) this.e).bJ().get(oek.b);
            ogo.b(oelVar);
            oek oekVar = (oek) oelVar;
            agp agpVar = this.b;
            aha ahaVar = new aha(oekVar);
            oeo plus = oekVar.plus(ahaVar).plus(new orv(Integer.valueOf(System.identityHashCode(ahaVar)), agpVar.h));
            CancellableContinuationImpl cancellableContinuationImpl = this.d;
            ofx ofxVar = this.c;
            this.e = cancellableContinuationImpl;
            this.a = 1;
            obj = ogo.u(plus, ofxVar, this);
            if (obj != oeqVar) {
                oeiVar = cancellableContinuationImpl;
            } else {
                return oeqVar;
            }
        }
        oeiVar.bN(obj);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        agq agqVar = new agq(this.b, this.d, this.c, oeiVar);
        agqVar.e = obj;
        return agqVar;
    }
}
