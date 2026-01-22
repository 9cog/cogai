package defpackage;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: noo  reason: default package */
/* loaded from: classes.dex */
public final class noo implements npg {
    private final npg a;

    public noo(npg npgVar, Executor executor) {
        this.a = npgVar;
        a.x(executor, "appExecutor");
    }

    @Override // defpackage.npg
    public final npn a(SocketAddress socketAddress, npf npfVar, nfy nfyVar) {
        return new non(this.a.a(socketAddress, npfVar, nfyVar), npfVar.a);
    }

    @Override // defpackage.npg
    public final Collection b() {
        return this.a.b();
    }

    @Override // defpackage.npg
    public final ScheduledExecutorService c() {
        return this.a.c();
    }

    @Override // defpackage.npg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
