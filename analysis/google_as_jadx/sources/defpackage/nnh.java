package defpackage;

import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nnh  reason: default package */
/* loaded from: classes.dex */
public final class nnh implements nrs {
    public static final /* synthetic */ int c = 0;
    public final List a;
    public final nud b;
    private final SocketAddress d;
    private nxe e;
    private boolean f;
    private ScheduledExecutorService g;

    static {
        new ConcurrentHashMap();
    }

    public nnh(nnj nnjVar, List list) {
        this.d = nnjVar.a;
        this.b = nnjVar.b;
        a.x(list, "streamTracerFactories");
        this.a = DesugarCollections.unmodifiableList(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized nxi a(nnv nnvVar) {
        if (this.f) {
            return null;
        }
        return this.e.a(nnvVar);
    }

    @Override // defpackage.nrs
    public final List b() {
        return Collections.singletonList(this.d);
    }

    @Override // defpackage.nrs
    public final void d() {
        ((nnd) this.d).b(this);
        this.b.b(this.g);
        this.g = null;
        synchronized (this) {
            this.f = true;
            this.e.c();
        }
    }

    @Override // defpackage.nrs
    public final void e(nxe nxeVar) {
        this.e = nxeVar;
        this.g = (ScheduledExecutorService) this.b.a();
        ((nnd) this.d).c(this);
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("listenAddress", this.d);
        return aA.toString();
    }
}
