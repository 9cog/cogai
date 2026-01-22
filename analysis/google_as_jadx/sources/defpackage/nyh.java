package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: nyh  reason: default package */
/* loaded from: classes.dex */
final class nyh implements nxo {
    @Override // defpackage.nxo
    public final /* bridge */ /* synthetic */ Object a() {
        return Executors.newCachedThreadPool(nrh.k("grpc-okhttp-%d"));
    }

    @Override // defpackage.nxo
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        ((ExecutorService) obj).shutdown();
    }
}
