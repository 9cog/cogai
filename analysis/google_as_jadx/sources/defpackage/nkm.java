package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nkm  reason: default package */
/* loaded from: classes.dex */
final class nkm extends ngs {
    private static final Logger b = Logger.getLogger(nkm.class.getName());
    static final ThreadLocal a = new ThreadLocal();

    @Override // defpackage.ngs
    public final ngt a() {
        ngt ngtVar = (ngt) a.get();
        if (ngtVar == null) {
            return ngt.d;
        }
        return ngtVar;
    }

    @Override // defpackage.ngs
    public final ngt b(ngt ngtVar) {
        ngt a2 = a();
        a.set(ngtVar);
        return a2;
    }

    @Override // defpackage.ngs
    public final void c(ngt ngtVar, ngt ngtVar2) {
        if (a() != ngtVar) {
            b.logp(Level.SEVERE, "io.grpc.ThreadLocalContextStorage", "detach", "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (ngtVar2 != ngt.d) {
            a.set(ngtVar2);
        } else {
            a.set(null);
        }
    }
}
