package defpackage;

import com.google.android.apps.miphone.aiai.chronicle.data.storage.datacache.workmanager.UpdateDataCacheStorageWorker;
/* compiled from: PG */
/* renamed from: dqv  reason: default package */
/* loaded from: classes.dex */
public final class dqv extends oex {
    public /* synthetic */ Object a;
    final /* synthetic */ UpdateDataCacheStorageWorker b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqv(UpdateDataCacheStorageWorker updateDataCacheStorageWorker, oei oeiVar) {
        super(oeiVar);
        this.b = updateDataCacheStorageWorker;
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
