package a0;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class b implements Executor {

    /* renamed from: e  reason: collision with root package name */
    private static volatile b f1e;

    b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor a() {
        if (f1e != null) {
            return f1e;
        }
        synchronized (b.class) {
            if (f1e == null) {
                f1e = new b();
            }
        }
        return f1e;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
