package defpackage;

import android.content.Context;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: nle  reason: default package */
/* loaded from: classes.dex */
public final class nle implements npg {
    final Context a;
    final Executor b;
    final nud c;
    final nud d;
    final nkz e;
    final nkq f;
    final nkv g;
    ScheduledExecutorService h;
    Executor i;
    private boolean j;

    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    public nle(nld nldVar) {
        Context context = nldVar.a;
        hgz.at(context);
        this.a = context;
        hgz.at(nldVar.i);
        Executor executor = nldVar.c;
        this.b = executor == null ? context.getMainExecutor() : executor;
        nud nudVar = nldVar.d;
        hgz.at(nudVar);
        this.c = nudVar;
        nud nudVar2 = nldVar.b;
        hgz.at(nudVar2);
        this.d = nudVar2;
        nkz nkzVar = nldVar.e;
        hgz.at(nkzVar);
        this.e = nkzVar;
        nkq nkqVar = nldVar.f;
        hgz.at(nkqVar);
        this.f = nkqVar;
        nkv nkvVar = nldVar.g;
        hgz.at(nkvVar);
        this.g = nkvVar;
        hgz.at(nldVar.h);
        this.h = (ScheduledExecutorService) nudVar.a();
        this.i = nudVar2.a();
    }

    @Override // defpackage.npg
    public final /* bridge */ /* synthetic */ npn a(SocketAddress socketAddress, npf npfVar, nfy nfyVar) {
        if (!this.j) {
            return new nln(this, (nko) socketAddress, npfVar);
        }
        throw new IllegalStateException("The transport factory is closed.");
    }

    @Override // defpackage.npg
    public final Collection b() {
        return Collections.singleton(nko.class);
    }

    @Override // defpackage.npg
    public final ScheduledExecutorService c() {
        return this.h;
    }

    @Override // defpackage.npg, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.j = true;
        this.c.b(this.h);
        this.h = null;
        this.d.b(this.i);
        this.i = null;
    }
}
