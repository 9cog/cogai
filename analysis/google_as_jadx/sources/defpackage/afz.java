package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: afz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class afz extends ogn implements oft {
    public afz(Object obj) {
        super(1, obj, agc.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V");
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ogo.e((Set) obj, "p0");
        agc agcVar = (agc) this.c;
        ReentrantLock reentrantLock = agcVar.d;
        reentrantLock.lock();
        try {
            List as = obr.as(agcVar.c.values());
            reentrantLock.unlock();
            Iterator it = as.iterator();
            if (!it.hasNext()) {
                return ocn.a;
            }
            xf xfVar = (xf) it.next();
            throw null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
