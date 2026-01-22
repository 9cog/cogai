package r6;

import io.flutter.embedding.engine.FlutterJNI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import v6.f;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static a f15147e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f15148f;

    /* renamed from: a  reason: collision with root package name */
    private f f15149a;

    /* renamed from: b  reason: collision with root package name */
    private u6.a f15150b;

    /* renamed from: c  reason: collision with root package name */
    private FlutterJNI.c f15151c;

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f15152d;

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private f f15153a;

        /* renamed from: b  reason: collision with root package name */
        private u6.a f15154b;

        /* renamed from: c  reason: collision with root package name */
        private FlutterJNI.c f15155c;

        /* renamed from: d  reason: collision with root package name */
        private ExecutorService f15156d;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: r6.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class ThreadFactoryC0204a implements ThreadFactory {

            /* renamed from: a  reason: collision with root package name */
            private int f15157a;

            private ThreadFactoryC0204a() {
                this.f15157a = 0;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                StringBuilder sb = new StringBuilder();
                sb.append("flutter-worker-");
                int i10 = this.f15157a;
                this.f15157a = i10 + 1;
                sb.append(i10);
                thread.setName(sb.toString());
                return thread;
            }
        }

        private void b() {
            if (this.f15155c == null) {
                this.f15155c = new FlutterJNI.c();
            }
            if (this.f15156d == null) {
                this.f15156d = Executors.newCachedThreadPool(new ThreadFactoryC0204a());
            }
            if (this.f15153a == null) {
                this.f15153a = new f(this.f15155c.a(), this.f15156d);
            }
        }

        public a a() {
            b();
            return new a(this.f15153a, this.f15154b, this.f15155c, this.f15156d);
        }
    }

    private a(f fVar, u6.a aVar, FlutterJNI.c cVar, ExecutorService executorService) {
        this.f15149a = fVar;
        this.f15150b = aVar;
        this.f15151c = cVar;
        this.f15152d = executorService;
    }

    public static a e() {
        f15148f = true;
        if (f15147e == null) {
            f15147e = new b().a();
        }
        return f15147e;
    }

    public u6.a a() {
        return this.f15150b;
    }

    public ExecutorService b() {
        return this.f15152d;
    }

    public f c() {
        return this.f15149a;
    }

    public FlutterJNI.c d() {
        return this.f15151c;
    }
}
