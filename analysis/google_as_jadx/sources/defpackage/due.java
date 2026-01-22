package defpackage;

import com.google.android.apps.miphone.aiai.chronicle.integration.BlobStoreMaintenanceWorker;
/* compiled from: PG */
/* renamed from: due  reason: default package */
/* loaded from: classes.dex */
public final class due extends oex {
    public /* synthetic */ Object a;
    final /* synthetic */ BlobStoreMaintenanceWorker b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public due(BlobStoreMaintenanceWorker blobStoreMaintenanceWorker, oei oeiVar) {
        super(oeiVar);
        this.b = blobStoreMaintenanceWorker;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
