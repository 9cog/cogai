package defpackage;

import android.app.prediction.AppPredictionSessionId;
/* compiled from: PG */
/* renamed from: exx  reason: default package */
/* loaded from: classes.dex */
final class exx extends ofb implements ofx {
    int a;
    final /* synthetic */ eya b;
    final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exx(eya eyaVar, String str, oei oeiVar) {
        super(2, oeiVar);
        this.b = eyaVar;
        this.c = str;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((exx) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            eya eyaVar = this.b;
            AppPredictionSessionId appPredictionSessionId = (AppPredictionSessionId) obr.ah(eyaVar.i.d(this.c));
            if (appPredictionSessionId != null) {
                eya eyaVar2 = this.b;
                this.a = 1;
                if (eyaVar2.e(appPredictionSessionId) == oeqVar) {
                    return oeqVar;
                }
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new exx(this.b, this.c, oeiVar);
    }
}
