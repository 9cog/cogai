package defpackage;

import androidx.work.CoroutineWorker;
/* compiled from: PG */
/* renamed from: aoy  reason: default package */
/* loaded from: classes.dex */
public final class aoy extends ofb implements ofx {
    int a;
    final /* synthetic */ CoroutineWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoy(CoroutineWorker coroutineWorker, oei oeiVar) {
        super(2, oeiVar);
        this.b = coroutineWorker;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aoy) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            CoroutineWorker coroutineWorker = this.b;
            this.a = 1;
            obj = coroutineWorker.b(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new aoy(this.b, oeiVar);
    }
}
