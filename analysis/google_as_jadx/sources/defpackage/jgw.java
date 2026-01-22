package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* compiled from: PG */
/* renamed from: jgw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jgw implements lab {
    private final /* synthetic */ int a;

    @Override // defpackage.lab
    public final Object a() {
        if (this.a != 0) {
            lab labVar = jgz.a;
            return mgb.C(Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: jgv
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    lab labVar2 = jgz.a;
                    return new Thread(runnable, "ProcessStablePhenotypeFlag");
                }
            }));
        }
        return kzi.h(new hnd((short[]) null));
    }
}
