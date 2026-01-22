package a0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* loaded from: classes.dex */
final class d implements Executor {

    /* renamed from: f  reason: collision with root package name */
    private static volatile Executor f14f;

    /* renamed from: e  reason: collision with root package name */
    private final ExecutorService f15e = Executors.newSingleThreadExecutor(new a());

    /* loaded from: classes.dex */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor a() {
        if (f14f != null) {
            return f14f;
        }
        synchronized (d.class) {
            if (f14f == null) {
                f14f = new d();
            }
        }
        return f14f;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f15e.execute(runnable);
    }
}
