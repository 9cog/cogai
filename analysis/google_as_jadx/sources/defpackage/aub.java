package defpackage;

import android.net.NetworkRequest;
/* compiled from: PG */
/* renamed from: aub  reason: default package */
/* loaded from: classes.dex */
final class aub extends ofb implements ofx {
    int a;
    final /* synthetic */ aow b;
    final /* synthetic */ auc c;
    private /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aub(aow aowVar, auc aucVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = aowVar;
        this.c = aucVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aub) c((onn) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            onn onnVar = (onn) this.d;
            NetworkRequest a = this.b.a();
            if (a == null) {
                onnVar.o(null);
                return ocn.a;
            }
            aua auaVar = new aua(ogl.s(onnVar, null, null, new atz(this.c, onnVar, null), 3), onnVar);
            apt.b();
            long j = aul.a;
            this.c.a.registerNetworkCallback(a, auaVar);
            aty atyVar = new aty(this.c, auaVar);
            this.a = 1;
            if (ogo.z(onnVar, atyVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        aub aubVar = new aub(this.b, this.c, oeiVar);
        aubVar.d = obj;
        return aubVar;
    }
}
