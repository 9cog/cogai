package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: apo  reason: default package */
/* loaded from: classes.dex */
final class apo extends ofb implements ofx {
    int a;
    final /* synthetic */ ofx b;
    final /* synthetic */ qo c;
    private /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public apo(ofx ofxVar, qo qoVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ofxVar;
        this.c = qoVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((apo) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        try {
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                okh okhVar = (okh) this.d;
                ofx ofxVar = this.b;
                this.a = 1;
                obj = ofxVar.a(okhVar, this);
                if (obj == oeqVar) {
                    return oeqVar;
                }
            }
            this.c.c(obj);
        } catch (CancellationException unused) {
            qo qoVar = this.c;
            qoVar.d = true;
            qs qsVar = qoVar.b;
            if (qsVar != null && qsVar.b.cancel(true)) {
                qoVar.b();
            }
        } catch (Throwable th) {
            this.c.d(th);
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        apo apoVar = new apo(this.b, this.c, oeiVar);
        apoVar.d = obj;
        return apoVar;
    }
}
