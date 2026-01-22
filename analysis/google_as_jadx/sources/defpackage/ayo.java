package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;
/* compiled from: PG */
/* renamed from: ayo  reason: default package */
/* loaded from: classes.dex */
public final class ayo extends oex {
    public /* synthetic */ Object a;
    final /* synthetic */ ConstraintTrackingWorker b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayo(ConstraintTrackingWorker constraintTrackingWorker, oei oeiVar) {
        super(oeiVar);
        this.b = constraintTrackingWorker;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.h(null, null, null, this);
    }
}
