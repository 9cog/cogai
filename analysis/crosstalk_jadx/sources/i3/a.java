package i3;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import n3.e;
/* loaded from: classes.dex */
public class a implements Executor {

    /* renamed from: e  reason: collision with root package name */
    private final Handler f9687e;

    public a(Looper looper) {
        this.f9687e = new e(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f9687e.post(runnable);
    }
}
