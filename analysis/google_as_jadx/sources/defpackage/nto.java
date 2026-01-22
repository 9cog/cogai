package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nto  reason: default package */
/* loaded from: classes.dex */
public final class nto extends nqy {
    private final ntn e;
    private static final ReferenceQueue c = new ReferenceQueue();
    private static final ConcurrentMap d = new ConcurrentHashMap();
    public static final Logger b = Logger.getLogger(nto.class.getName());

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nto(nim nimVar) {
        super(nimVar);
        ReferenceQueue referenceQueue = c;
        ConcurrentMap concurrentMap = d;
        this.e = new ntn(this, nimVar, referenceQueue, concurrentMap);
    }

    @Override // defpackage.nqy, defpackage.nim
    public final void d() {
        int i = ntn.b;
        ntn ntnVar = this.e;
        if (!ntnVar.a.getAndSet(true)) {
            ntnVar.clear();
        }
        nim nimVar = this.a;
        ntg ntgVar = (ntg) nimVar;
        ntgVar.F.a(1, "shutdown() called");
        if (!ntgVar.z.compareAndSet(false, true)) {
            return;
        }
        ntgVar.m.execute(new nsn(nimVar, 0));
        ntd ntdVar = ntgVar.H;
        ntdVar.c.m.execute(new nsn(ntdVar, 4));
        ntgVar.m.execute(new nsn(nimVar, 1));
    }
}
