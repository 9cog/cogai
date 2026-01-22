package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: nvf  reason: default package */
/* loaded from: classes.dex */
final class nvf implements Runnable {
    final /* synthetic */ Collection a;
    final /* synthetic */ nvw b;
    final /* synthetic */ Future c;
    final /* synthetic */ boolean d;
    final /* synthetic */ Future e;
    final /* synthetic */ nvy f;

    public nvf(nvy nvyVar, Collection collection, nvw nvwVar, Future future, boolean z, Future future2) {
        this.a = collection;
        this.b = nvwVar;
        this.c = future;
        this.d = z;
        this.e = future2;
        this.f = nvyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nkf nkfVar;
        for (nvw nvwVar : this.a) {
            if (nvwVar != this.b) {
                nvwVar.a.c(nvy.c);
            }
        }
        Future future = this.c;
        if (future != null) {
            future.cancel(false);
            if (!this.d && this.f.t.decrementAndGet() == Integer.MIN_VALUE) {
                nvy nvyVar = this.f;
                nvyVar.g.execute(new nvl(this, 1));
            }
        }
        Future future2 = this.e;
        if (future2 != null) {
            future2.cancel(false);
        }
        nvy nvyVar2 = this.f;
        ntf ntfVar = nvyVar2.D.b.y;
        synchronized (ntfVar.a) {
            ntfVar.b.remove(nvyVar2);
            if (ntfVar.b.isEmpty()) {
                nkfVar = ntfVar.c;
                ntfVar.b = new HashSet();
            } else {
                nkfVar = null;
            }
        }
        if (nkfVar != null) {
            ntfVar.d.x.o(nkfVar);
        }
    }
}
