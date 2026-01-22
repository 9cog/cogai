package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: auo  reason: default package */
/* loaded from: classes.dex */
final class auo extends ofb implements ofx {
    int a;
    final /* synthetic */ aup b;
    private /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auo(aup aupVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = aupVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((auo) c((onn) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            onn onnVar = (onn) this.c;
            aun aunVar = new aun(this.b, onnVar);
            avg avgVar = this.b.a;
            synchronized (avgVar.b) {
                if (avgVar.c.add(aunVar)) {
                    if (avgVar.c.size() == 1) {
                        avgVar.d = avgVar.b();
                        apt.b();
                        int i2 = avh.a;
                        avgVar.getClass().getSimpleName();
                        Objects.toString(avgVar.d);
                        avgVar.d();
                    }
                    aunVar.a(avgVar.d);
                }
            }
            aum aumVar = new aum(this.b, aunVar);
            this.a = 1;
            if (ogo.z(onnVar, aumVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        auo auoVar = new auo(this.b, oeiVar);
        auoVar.c = obj;
        return auoVar;
    }
}
