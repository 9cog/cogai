package defpackage;

import java.net.SocketTimeoutException;
/* compiled from: PG */
/* renamed from: owp  reason: default package */
/* loaded from: classes.dex */
public final class owp extends oyh {
    final /* synthetic */ owq a;

    public owp(owq owqVar) {
        this.a = owqVar;
    }

    @Override // defpackage.oyh
    protected final void a() {
        this.a.h(ovo.i);
        owj owjVar = this.a.b;
        synchronized (owjVar) {
            long j = owjVar.n;
            long j2 = owjVar.m;
            if (j >= j2) {
                owjVar.m = j2 + 1;
                owjVar.p = System.nanoTime() + 1000000000;
                owjVar.i.e(new owg(String.valueOf(owjVar.d).concat(" ping"), owjVar));
            }
        }
    }

    public final void b() {
        if (!f()) {
            return;
        }
        throw new SocketTimeoutException("timeout");
    }
}
