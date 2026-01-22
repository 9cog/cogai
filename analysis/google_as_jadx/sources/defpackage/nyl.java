package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nyl  reason: default package */
/* loaded from: classes.dex */
public final class nyl implements npg {
    final Executor a;
    final ScheduledExecutorService b;
    final SSLSocketFactory c;
    final nzj d;
    final int e;
    final nzl f;
    private final nud g;
    private final nud h;
    private final boolean i;
    private final noe j;
    private final long k;
    private boolean l;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public nyl(nud nudVar, nud nudVar2, SSLSocketFactory sSLSocketFactory, nzj nzjVar, int i, boolean z, long j, long j2, nzl nzlVar) {
        this.g = nudVar;
        this.a = nudVar.a();
        this.h = nudVar2;
        this.b = (ScheduledExecutorService) nudVar2.a();
        this.c = sSLSocketFactory;
        this.d = nzjVar;
        this.e = i;
        this.i = z;
        this.j = new noe(j);
        this.k = j2;
        a.x(nzlVar, "transportTracerFactory");
        this.f = nzlVar;
    }

    @Override // defpackage.npg
    public final npn a(SocketAddress socketAddress, npf npfVar, nfy nfyVar) {
        if (!this.l) {
            noe noeVar = this.j;
            nod nodVar = new nod(noeVar, noeVar.c.get());
            nyk nykVar = new nyk(nodVar);
            String str = npfVar.a;
            nfs nfsVar = npfVar.b;
            nhg nhgVar = npfVar.d;
            lab labVar = nrh.p;
            Logger logger = oag.a;
            nyu nyuVar = new nyu(this, (InetSocketAddress) socketAddress, str, nfsVar, labVar, nhgVar, nykVar);
            if (this.i) {
                long j = nodVar.a;
                long j2 = this.k;
                nyuVar.y = true;
                nyuVar.z = j;
                nyuVar.A = j2;
            }
            return nyuVar;
        }
        throw new IllegalStateException("The transport factory is closed.");
    }

    @Override // defpackage.npg
    public final Collection b() {
        long j = nym.b;
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // defpackage.npg
    public final ScheduledExecutorService c() {
        return this.b;
    }

    @Override // defpackage.npg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.g.b(this.a);
        this.h.b(this.b);
    }
}
