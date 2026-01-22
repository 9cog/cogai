package defpackage;

import com.google.android.apps.miphone.aiai.chronicle.integration.BlobStoreMaintenanceWorker;
/* compiled from: PG */
/* renamed from: duf  reason: default package */
/* loaded from: classes.dex */
public final class duf extends ofb implements ofx {
    int a;
    final /* synthetic */ BlobStoreMaintenanceWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public duf(BlobStoreMaintenanceWorker blobStoreMaintenanceWorker, oei oeiVar) {
        super(2, oeiVar);
        this.b = blobStoreMaintenanceWorker;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((duf) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            BlobStoreMaintenanceWorker.f.l().v("[%s]: Starting BlobStore maintenance job.", BlobStoreMaintenanceWorker.g);
            BlobStoreMaintenanceWorker blobStoreMaintenanceWorker = this.b;
            this.a = 1;
            if (blobStoreMaintenanceWorker.h.c(this) == oeqVar) {
                return oeqVar;
            }
        }
        BlobStoreMaintenanceWorker.f.l().v("[%s]: Finished BlobStore maintenance job", BlobStoreMaintenanceWorker.g);
        return new apr();
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new duf(this.b, oeiVar);
    }
}
