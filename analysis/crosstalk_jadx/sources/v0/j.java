package v0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes.dex */
class j {

    /* loaded from: classes.dex */
    private static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private String f15724a;

        /* renamed from: b  reason: collision with root package name */
        private int f15725b;

        /* renamed from: v0.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0222a extends Thread {

            /* renamed from: e  reason: collision with root package name */
            private final int f15726e;

            C0222a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f15726e = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f15726e);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f15724a = str;
            this.f15725b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0222a(runnable, this.f15724a, this.f15725b);
        }
    }

    /* loaded from: classes.dex */
    private static class b<T> implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private Callable<T> f15727e;

        /* renamed from: f  reason: collision with root package name */
        private w0.a<T> f15728f;

        /* renamed from: g  reason: collision with root package name */
        private Handler f15729g;

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ w0.a f15730e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Object f15731f;

            a(w0.a aVar, Object obj) {
                this.f15730e = aVar;
                this.f15731f = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f15730e.accept(this.f15731f);
            }
        }

        b(Handler handler, Callable<T> callable, w0.a<T> aVar) {
            this.f15727e = callable;
            this.f15728f = aVar;
            this.f15729g = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T t9;
            try {
                t9 = this.f15727e.call();
            } catch (Exception unused) {
                t9 = null;
            }
            this.f15729g.post(new a(this.f15728f, t9));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void b(Executor executor, Callable<T> callable, w0.a<T> aVar) {
        executor.execute(new b(v0.b.a(), callable, aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T c(ExecutorService executorService, Callable<T> callable, int i10) {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
