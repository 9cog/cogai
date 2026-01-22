package x5;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f16348b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static g f16349c;

    /* renamed from: a  reason: collision with root package name */
    private final Handler f16350a;

    private g(Looper looper) {
        this.f16350a = new p3.a(looper);
    }

    public static g a() {
        g gVar;
        synchronized (f16348b) {
            if (f16349c == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                f16349c = new g(handlerThread.getLooper());
            }
            gVar = f16349c;
        }
        return gVar;
    }

    public static Executor d() {
        return u.zza;
    }

    public <ResultT> w3.l<ResultT> b(final Callable<ResultT> callable) {
        final w3.m mVar = new w3.m();
        c(new Runnable() { // from class: x5.t
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                w3.m mVar2 = mVar;
                try {
                    mVar2.c(callable2.call());
                } catch (t5.a e10) {
                    mVar2.b(e10);
                } catch (Exception e11) {
                    mVar2.b(new t5.a("Internal error has occurred when executing ML Kit tasks", 13, e11));
                }
            }
        });
        return mVar.a();
    }

    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
