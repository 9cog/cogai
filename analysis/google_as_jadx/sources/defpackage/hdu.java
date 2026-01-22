package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: hdu  reason: default package */
/* loaded from: classes.dex */
public final class hdu {
    public static final Executor a;

    static {
        Executors.newCachedThreadPool();
        a = Executors.newSingleThreadExecutor();
        Executors.newCachedThreadPool();
        Executors.newSingleThreadExecutor();
        Executors.newSingleThreadExecutor();
        nhh nhhVar = new nhh(null, null);
        nhhVar.h("pcs-fl-%d");
        mgb.C(Executors.newScheduledThreadPool(1, nhh.j(nhhVar)));
        mgb.C(Executors.newScheduledThreadPool(1));
        mgb.C(Executors.newScheduledThreadPool(1));
        mgb.C(Executors.newScheduledThreadPool(1));
        nhh nhhVar2 = new nhh(null, null);
        nhhVar2.h("pcs-pd-%d");
        mgb.C(Executors.newScheduledThreadPool(1, nhh.j(nhhVar2)));
        nhh nhhVar3 = new nhh(null, null);
        nhhVar3.h("pcs-aic-%d");
        mgb.C(Executors.newScheduledThreadPool(1, nhh.j(nhhVar3)));
        nhh nhhVar4 = new nhh(null, null);
        nhhVar4.h("pcs-pcb-%d");
        mgb.C(Executors.newScheduledThreadPool(1, nhh.j(nhhVar4)));
    }
}
