package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: ouj  reason: default package */
/* loaded from: classes.dex */
public final class ouj implements Runnable {
    public volatile AtomicInteger a = new AtomicInteger(0);
    final /* synthetic */ oum b;
    private final oxw c;

    public ouj(oum oumVar, oxw oxwVar) {
        this.b = oumVar;
        this.c = oxwVar;
    }

    public final String a() {
        return this.b.b.a.c;
    }

    public final void b(ExecutorService executorService) {
        ogo.e(executorService, "executorService");
        byte[] bArr = oty.a;
        try {
            try {
                executorService.execute(this);
            } catch (RejectedExecutionException e) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(e);
                this.b.a(interruptedIOException);
                this.c.c(interruptedIOException);
                this.b.a.c.c(this);
            }
        } catch (Throwable th) {
            this.b.a.c.c(this);
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ota otaVar;
        String b = this.b.b();
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName("OkHttp ".concat(b));
        oum oumVar = this.b;
        try {
            oumVar.e.e();
            boolean z = false;
            try {
                try {
                    this.c.d(oumVar.d());
                    otaVar = oumVar.a.c;
                } catch (IOException e) {
                    e = e;
                    z = true;
                    if (z) {
                        oxc oxcVar = oxc.b;
                        String str = "canceled ";
                        if (true != oumVar.l) {
                            str = "";
                        }
                        oxcVar.l(a.aq(str + "call to " + oumVar.b(), "Callback failure for "), 4, e);
                    } else {
                        this.c.c(e);
                    }
                    otaVar = oumVar.a.c;
                    otaVar.c(this);
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    oumVar.g();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        obr.m(iOException, th);
                        this.c.c(iOException);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
            }
            otaVar.c(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
