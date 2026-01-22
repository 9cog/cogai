package x5;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class j extends p3.c0 {

    /* renamed from: f  reason: collision with root package name */
    private static final ThreadLocal f16358f = new ThreadLocal();

    /* renamed from: e  reason: collision with root package name */
    private final ThreadPoolExecutor f16359e;

    public j() {
        final ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: x5.w
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return defaultThreadFactory.newThread(new Runnable() { // from class: x5.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.d(runnable);
                    }
                });
            }
        });
        this.f16359e = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void d(Runnable runnable) {
        f16358f.set(new ArrayDeque());
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Deque deque, Runnable runnable) {
        b3.r.k(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // p3.h
    protected final /* synthetic */ Object a() {
        return this.f16359e;
    }

    @Override // p3.c0
    protected final ExecutorService b() {
        return this.f16359e;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque deque = (Deque) f16358f.get();
        if (deque == null || deque.size() > 1) {
            this.f16359e.execute(new Runnable() { // from class: x5.x
                @Override // java.lang.Runnable
                public final void run() {
                    j.e((Deque) j.f16358f.get(), runnable);
                }
            });
        } else {
            e(deque, runnable);
        }
    }
}
