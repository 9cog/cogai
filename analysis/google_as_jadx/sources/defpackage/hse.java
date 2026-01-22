package defpackage;

import android.os.Process;
/* compiled from: PG */
/* renamed from: hse  reason: default package */
/* loaded from: classes.dex */
public final class hse extends Thread {
    public Runnable a;
    public Runnable b;
    private final hsi c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hse(int i, Runnable runnable) {
        super(runnable);
        ogo.e(runnable, "r");
        hsi hsiVar = new hsi(this);
        this.c = hsiVar;
        while (true) {
            long j = hsiVar.b.get();
            long h = hsh.h(j, false, false, false, i, 119);
            if (hsh.f(j)) {
                if (hsiVar.b.compareAndSet(j, h)) {
                    return;
                }
            } else if (hsh.d(j) == hsh.d(h)) {
                if (hsiVar.b.compareAndSet(j, h)) {
                    return;
                }
            } else if (hsiVar.b.compareAndSet(j, hsh.h(h, false, true, false, 0, 125))) {
                hsiVar.a(hsh.d(j));
                return;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        hsi hsiVar = this.c;
        hsiVar.a = Process.myTid();
        do {
            j = hsiVar.b.get();
        } while (!hsiVar.b.compareAndSet(j, hsh.h(j, true, true, false, 0, 124)));
        if (!hsh.f(j)) {
            hsiVar.a(-21);
        }
        Runnable runnable = null;
        try {
            Runnable runnable2 = this.a;
            if (runnable2 == null) {
                ogo.h("startedCallback");
                runnable2 = null;
            }
            runnable2.run();
            super.run();
            Runnable runnable3 = this.b;
            if (runnable3 == null) {
                ogo.h("finishedCallback");
            } else {
                runnable = runnable3;
            }
            runnable.run();
            this.c.b();
        } catch (Throwable th) {
            this.c.b();
            throw th;
        }
    }
}
