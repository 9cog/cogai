package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: dvw  reason: default package */
/* loaded from: classes.dex */
final class dvw implements Executor {
    private final Handler a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (!this.a.post(runnable)) {
            ((lpe) ((lpe) dwy.a.g()).j("com/google/android/apps/miphone/aiai/common/AiAiExecutors$MainThreadExecutorHolder$1", "execute", 692, "AiAiExecutors.java")).s("AiAiExecutor: failed to post job on main thread");
        }
    }
}
