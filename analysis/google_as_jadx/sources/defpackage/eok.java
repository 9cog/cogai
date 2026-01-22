package defpackage;

import com.google.android.apps.miphone.aiai.common.storagestat.worker.StorageStatsReportWorker;
/* compiled from: PG */
/* renamed from: eok  reason: default package */
/* loaded from: classes.dex */
public final class eok extends oex {
    public /* synthetic */ Object a;
    final /* synthetic */ StorageStatsReportWorker b;
    public int c;
    public StorageStatsReportWorker d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eok(StorageStatsReportWorker storageStatsReportWorker, oei oeiVar) {
        super(oeiVar);
        this.b = storageStatsReportWorker;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
