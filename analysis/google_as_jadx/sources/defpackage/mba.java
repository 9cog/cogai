package defpackage;
/* compiled from: PG */
/* renamed from: mba  reason: default package */
/* loaded from: classes.dex */
final class mba implements Runnable {
    Runnable a;
    final /* synthetic */ mbb b;

    public mba(mbb mbbVar) {
        this.b = mbbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
        if (r1 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
        r1 = r1 | java.lang.Thread.interrupted();
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
        r11.a.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0058, code lost:
        defpackage.mbb.a.a().logp(java.util.logging.Level.SEVERE, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", "Exception while executing runnable " + java.lang.String.valueOf(r11.a), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
        r11.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
        r11.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (this.b.b) {
                    if (!z) {
                        mbb mbbVar = this.b;
                        if (mbbVar.d != 4) {
                            mbbVar.c++;
                            mbbVar.d = 4;
                        }
                    }
                    Runnable runnable = (Runnable) this.b.b.poll();
                    this.a = runnable;
                    if (runnable == null) {
                        this.b.d = 1;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                    return;
                }
                return;
                z = true;
            } catch (Error e) {
                synchronized (this.b.b) {
                    this.b.d = 1;
                    throw e;
                }
            }
        }
    }

    public final String toString() {
        String str;
        Runnable runnable = this.a;
        if (runnable != null) {
            return bfn.c(runnable, "SequentialExecutorWorker{running=", "}");
        }
        int i = this.b.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "null";
                    } else {
                        str = "RUNNING";
                    }
                } else {
                    str = "QUEUED";
                }
            } else {
                str = "QUEUING";
            }
        } else {
            str = "IDLE";
        }
        return a.am(str, "SequentialExecutorWorker{state=", "}");
    }
}
