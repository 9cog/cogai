package defpackage;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nxp  reason: default package */
/* loaded from: classes.dex */
public final class nxp {
    private static final nxp c = new nxp();
    public final IdentityHashMap a = new IdentityHashMap();
    public ScheduledExecutorService b;

    public static Object a(nxo nxoVar) {
        return c.b(nxoVar);
    }

    public static void d(nxo nxoVar, Object obj) {
        c.e(nxoVar, obj);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.ScheduledFuture, java.lang.Object] */
    final synchronized Object b(nxo nxoVar) {
        nxn nxnVar;
        nxnVar = (nxn) this.a.get(nxoVar);
        if (nxnVar == null) {
            nxnVar = new nxn(nxoVar.a());
            this.a.put(nxoVar, nxnVar);
        }
        ?? r3 = nxnVar.c;
        if (r3 != 0) {
            r3.cancel(false);
            nxnVar.c = null;
        }
        nxnVar.b++;
        return nxnVar.a;
    }

    final synchronized void e(nxo nxoVar, Object obj) {
        boolean z;
        boolean z2;
        nxn nxnVar = (nxn) this.a.get(nxoVar);
        if (nxnVar != null) {
            boolean z3 = true;
            if (obj == nxnVar.a) {
                z = true;
            } else {
                z = false;
            }
            hgz.ab(z, "Releasing the wrong instance");
            if (nxnVar.b > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hgz.an(z2, "Refcount has already reached zero");
            int i = nxnVar.b - 1;
            nxnVar.b = i;
            if (i == 0) {
                if (nxnVar.c != null) {
                    z3 = false;
                }
                hgz.an(z3, "Destroy task already scheduled");
                if (this.b == null) {
                    this.b = Executors.newSingleThreadScheduledExecutor(nrh.k("grpc-shared-destroyer-%d"));
                }
                nxnVar.c = this.b.schedule(new nsj(new nxm(this, nxnVar, nxoVar, obj)), 1L, TimeUnit.SECONDS);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("No cached instance found for ".concat(String.valueOf(String.valueOf(nxoVar))));
    }
}
