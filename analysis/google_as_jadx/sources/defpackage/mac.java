package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: mac  reason: default package */
/* loaded from: classes.dex */
public final class mac implements Runnable {
    final Future a;
    final maa b;

    public mac(Future future, maa maaVar) {
        this.a = future;
        this.b = maaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable j;
        Future future = this.a;
        if ((future instanceof mbl) && (j = ((mbl) future).j()) != null) {
            this.b.a(j);
            return;
        }
        try {
            this.b.b(mgb.P(this.a));
        } catch (ExecutionException e) {
            this.b.a(e.getCause());
        } catch (Throwable th) {
            this.b.a(th);
        }
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.a(this.b);
        return aA.toString();
    }
}
