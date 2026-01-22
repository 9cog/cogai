package w3;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class k0 implements Executor {

    /* renamed from: e  reason: collision with root package name */
    private final Handler f15859e = new s3.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f15859e.post(runnable);
    }
}
