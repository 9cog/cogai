package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: ata  reason: default package */
/* loaded from: classes.dex */
public final class ata {
    public static final String a = apt.a("WorkerWrapper");

    public static final Object a(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final Throwable b(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        ogo.b(cause);
        return cause;
    }
}
