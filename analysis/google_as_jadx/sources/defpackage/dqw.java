package defpackage;

import com.google.android.apps.miphone.aiai.chronicle.data.storage.datacache.workmanager.UpdateDataCacheStorageWorker;
/* compiled from: PG */
/* renamed from: dqw  reason: default package */
/* loaded from: classes.dex */
public final class dqw extends ofb implements ofx {
    final /* synthetic */ UpdateDataCacheStorageWorker a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqw(UpdateDataCacheStorageWorker updateDataCacheStorageWorker, oei oeiVar) {
        super(2, oeiVar);
        this.a = updateDataCacheStorageWorker;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dqw) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        UpdateDataCacheStorageWorker.f.l().v("[%s]: Starting data cache expired entities purging job.", UpdateDataCacheStorageWorker.g);
        this.a.h.b();
        UpdateDataCacheStorageWorker.f.l().v("[%s]: Finished data cache expired entities purging job", UpdateDataCacheStorageWorker.g);
        return new apr();
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new dqw(this.a, oeiVar);
    }
}
