package androidx.core.os;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* loaded from: classes.dex */
public final class g {

    /* loaded from: classes.dex */
    private static class a implements Executor {

        /* renamed from: e  reason: collision with root package name */
        private final Handler f3479e;

        a(Handler handler) {
            this.f3479e = (Handler) w0.h.k(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f3479e.post((Runnable) w0.h.k(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f3479e + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
