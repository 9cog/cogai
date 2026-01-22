package defpackage;

import java.lang.Thread;
import java.util.Map;
/* compiled from: PG */
/* renamed from: bke  reason: default package */
/* loaded from: classes.dex */
public final class bke implements Thread.UncaughtExceptionHandler {
    private static final lph a = fkx.a;
    private final Thread.UncaughtExceptionHandler b;
    private final nco c;
    private final hdy d;

    public bke(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, nco ncoVar, hdy hdyVar) {
        this.b = uncaughtExceptionHandler;
        this.c = ncoVar;
        this.d = hdyVar;
    }

    private static void a(String str, Throwable th) {
        StackTraceElement[] stackTraceElementArr;
        StringBuilder sb = new StringBuilder();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        for (Thread thread : allStackTraces.keySet()) {
            sb.append("**************************Thread: ");
            sb.append(thread.getName());
            sb.append("; Id: ");
            sb.append(thread.getId());
            sb.append("**********************\n");
            for (StackTraceElement stackTraceElement : allStackTraces.get(thread)) {
                sb.append("at ");
                sb.append(stackTraceElement);
                sb.append("\n");
            }
        }
        ((lpe) ((lpe) ((lpe) a.g()).i(th)).j("com/google/android/apps/miphone/aiai/AiaiUncaughtExceptionHandler", "logUncaughtException", 76, "AiaiUncaughtExceptionHandler.java")).G("AiaiUncaughtExceptionHandler: %s.\n\nDetailed stack trace: %s", str, sb.toString());
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            if (th instanceof eef) {
                a("app termination requested for logging", th.getCause());
            } else if (th instanceof OutOfMemoryError) {
                a("out of memory error", th);
            } else {
                a("found uncaught exception", th);
            }
            if (((ehv) this.d.f()).b) {
                ((egv) this.c.a()).b("Aiai.Exception.Uncaught");
                ((egv) this.c.a()).a();
            }
        } finally {
            this.b.uncaughtException(thread, th);
        }
    }
}
