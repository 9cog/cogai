package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;
/* compiled from: PG */
/* renamed from: ayq  reason: default package */
/* loaded from: classes.dex */
public final class ayq extends oex {
    public Object a;
    public /* synthetic */ Object b;
    final /* synthetic */ ConstraintTrackingWorker c;
    public int d;
    public ConstraintTrackingWorker e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayq(ConstraintTrackingWorker constraintTrackingWorker, oei oeiVar) {
        super(oeiVar);
        this.c = constraintTrackingWorker;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.g(this);
    }
}
