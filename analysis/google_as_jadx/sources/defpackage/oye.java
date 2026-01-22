package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oye  reason: default package */
/* loaded from: classes.dex */
public final class oye extends Thread {
    public oye() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ReentrantLock reentrantLock;
        oyh oyhVar;
        while (true) {
            try {
                reentrantLock = oyh.b;
                reentrantLock.lock();
                oyh oyhVar2 = oyh.f;
                ogo.b(oyhVar2);
                oyhVar = oyhVar2.h;
            } catch (InterruptedException unused) {
            }
            if (oyhVar == null) {
                long nanoTime = System.nanoTime();
                oyh.c.await(oyh.d, TimeUnit.MILLISECONDS);
                oyh oyhVar3 = oyh.f;
                ogo.b(oyhVar3);
                if (oyhVar3.h == null && System.nanoTime() - nanoTime >= oyh.e) {
                    oyhVar = oyh.f;
                    if (oyhVar != oyh.f) {
                        oyh.f = null;
                        reentrantLock.unlock();
                        return;
                    }
                    reentrantLock.unlock();
                    if (oyhVar != null) {
                        oyhVar.a();
                    }
                }
                oyhVar = null;
                if (oyhVar != oyh.f) {
                }
            } else {
                long c = oyhVar.c(System.nanoTime());
                if (c > 0) {
                    oyh.c.await(c, TimeUnit.NANOSECONDS);
                    oyhVar = null;
                    if (oyhVar != oyh.f) {
                    }
                } else {
                    oyh oyhVar4 = oyh.f;
                    ogo.b(oyhVar4);
                    oyhVar4.h = oyhVar.h;
                    oyhVar.h = null;
                    oyhVar.g = 2;
                    if (oyhVar != oyh.f) {
                    }
                }
            }
        }
    }
}
