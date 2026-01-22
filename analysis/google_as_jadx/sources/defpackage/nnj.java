package defpackage;

import java.net.SocketAddress;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nnj  reason: default package */
/* loaded from: classes.dex */
public final class nnj extends nhd {
    final SocketAddress a;
    public nud b = new nxq(nrh.o);
    private final nxd c;

    public nnj(SocketAddress socketAddress) {
        this.a = socketAddress;
        nxd nxdVar = new nxd(new nni(this));
        this.c = nxdVar;
        nxdVar.n = false;
        nxdVar.o = false;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        hgz.ae(true, "handshake timeout is %s, but must be positive", Long.MAX_VALUE);
        a.x(timeUnit, "unit");
        nxdVar.l = timeUnit.toMillis(Long.MAX_VALUE);
    }

    @Override // defpackage.nhd
    public final ogl d() {
        return this.c;
    }
}
