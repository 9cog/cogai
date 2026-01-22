package defpackage;

import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: lvd  reason: default package */
/* loaded from: classes.dex */
final class lvd implements Runnable {
    final /* synthetic */ mbc a;
    final /* synthetic */ lvf b;

    public lvd(lvf lvfVar, mbc mbcVar) {
        this.a = mbcVar;
        this.b = lvfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!this.a.isCancelled()) {
                if (mgb.P(this.a) == lvf.a) {
                    return;
                }
            }
        } catch (ExecutionException unused) {
        }
        this.b.p(this.a);
    }
}
