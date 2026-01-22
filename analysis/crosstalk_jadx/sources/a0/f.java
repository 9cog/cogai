package a0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile ScheduledExecutorService f21a;

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ScheduledExecutorService a() {
        if (f21a != null) {
            return f21a;
        }
        synchronized (f.class) {
            if (f21a == null) {
                f21a = new c(new Handler(Looper.getMainLooper()));
            }
        }
        return f21a;
    }
}
