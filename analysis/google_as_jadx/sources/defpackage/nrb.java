package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: nrb  reason: default package */
/* loaded from: classes.dex */
final class nrb implements nxo {
    @Override // defpackage.nxo
    public final /* bridge */ /* synthetic */ Object a() {
        return Executors.newCachedThreadPool(nrh.k("grpc-default-executor-%d"));
    }

    @Override // defpackage.nxo
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    public final String toString() {
        return "grpc-default-executor";
    }
}
