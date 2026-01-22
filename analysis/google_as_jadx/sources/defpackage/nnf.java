package defpackage;

import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: nnf  reason: default package */
/* loaded from: classes.dex */
final class nnf implements npg {
    private final ScheduledExecutorService a;
    private final boolean b;
    private boolean c;
    private final boolean d;

    public nnf(ScheduledExecutorService scheduledExecutorService, boolean z) {
        boolean z2;
        if (scheduledExecutorService == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        this.a = z2 ? (ScheduledExecutorService) nxp.a(nrh.o) : scheduledExecutorService;
        this.d = z;
    }

    @Override // defpackage.npg
    public final npn a(SocketAddress socketAddress, npf npfVar, nfy nfyVar) {
        if (!this.c) {
            return new nnv(socketAddress, npfVar.a, npfVar.b, this.d);
        }
        throw new IllegalStateException("The transport factory is closed.");
    }

    @Override // defpackage.npg
    public final Collection b() {
        return Arrays.asList(nnk.class, nnd.class);
    }

    @Override // defpackage.npg
    public final ScheduledExecutorService c() {
        return this.a;
    }

    @Override // defpackage.npg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.c) {
            this.c = true;
            if (this.b) {
                nxp.d(nrh.o, this.a);
            }
        }
    }
}
