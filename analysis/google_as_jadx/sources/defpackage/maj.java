package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: maj  reason: default package */
/* loaded from: classes.dex */
public final class maj extends AbstractOwnableSynchronizer implements Runnable {
    private final mal a;

    public maj(mal malVar) {
        this.a = malVar;
    }

    public final void a(Thread thread) {
        super.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
