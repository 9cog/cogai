package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;
/* compiled from: PG */
/* renamed from: ayn  reason: default package */
/* loaded from: classes.dex */
public final class ayn extends ofb implements ofx {
    int a;
    final /* synthetic */ ConstraintTrackingWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayn(ConstraintTrackingWorker constraintTrackingWorker, oei oeiVar) {
        super(2, oeiVar);
        this.b = constraintTrackingWorker;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ayn) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            ConstraintTrackingWorker constraintTrackingWorker = this.b;
            this.a = 1;
            obj = constraintTrackingWorker.g(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ayn(this.b, oeiVar);
    }
}
