package t6;

import f7.c;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import t6.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements f7.c, t6.f {

    /* renamed from: e  reason: collision with root package name */
    private final FlutterJNI f15556e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, f> f15557f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, List<b>> f15558g;

    /* renamed from: h  reason: collision with root package name */
    private final Object f15559h;

    /* renamed from: i  reason: collision with root package name */
    private final AtomicBoolean f15560i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<Integer, c.b> f15561j;

    /* renamed from: k  reason: collision with root package name */
    private int f15562k;

    /* renamed from: l  reason: collision with root package name */
    private final d f15563l;

    /* renamed from: m  reason: collision with root package name */
    private WeakHashMap<c.InterfaceC0125c, d> f15564m;

    /* renamed from: n  reason: collision with root package name */
    private i f15565n;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f15566a;

        /* renamed from: b  reason: collision with root package name */
        int f15567b;

        /* renamed from: c  reason: collision with root package name */
        long f15568c;

        b(ByteBuffer byteBuffer, int i10, long j10) {
            this.f15566a = byteBuffer;
            this.f15567b = i10;
            this.f15568c = j10;
        }
    }

    /* renamed from: t6.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0215c implements d {

        /* renamed from: a  reason: collision with root package name */
        private final ExecutorService f15569a;

        C0215c(ExecutorService executorService) {
            this.f15569a = executorService;
        }

        @Override // t6.c.d
        public void a(Runnable runnable) {
            this.f15569a.execute(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d {
        void a(Runnable runnable);
    }

    /* loaded from: classes.dex */
    private static class e implements i {

        /* renamed from: a  reason: collision with root package name */
        ExecutorService f15570a = r6.a.e().b();

        e() {
        }

        @Override // t6.c.i
        public d a(c.d dVar) {
            return dVar.a() ? new h(this.f15570a) : new C0215c(this.f15570a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public final c.a f15571a;

        /* renamed from: b  reason: collision with root package name */
        public final d f15572b;

        f(c.a aVar, d dVar) {
            this.f15571a = aVar;
            this.f15572b = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private final FlutterJNI f15573a;

        /* renamed from: b  reason: collision with root package name */
        private final int f15574b;

        /* renamed from: c  reason: collision with root package name */
        private final AtomicBoolean f15575c = new AtomicBoolean(false);

        g(FlutterJNI flutterJNI, int i10) {
            this.f15573a = flutterJNI;
            this.f15574b = i10;
        }

        @Override // f7.c.b
        public void a(ByteBuffer byteBuffer) {
            if (this.f15575c.getAndSet(true)) {
                throw new IllegalStateException("Reply already submitted");
            }
            if (byteBuffer == null) {
                this.f15573a.invokePlatformMessageEmptyResponseCallback(this.f15574b);
            } else {
                this.f15573a.invokePlatformMessageResponseCallback(this.f15574b, byteBuffer, byteBuffer.position());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h implements d {

        /* renamed from: a  reason: collision with root package name */
        private final ExecutorService f15576a;

        /* renamed from: b  reason: collision with root package name */
        private final ConcurrentLinkedQueue<Runnable> f15577b = new ConcurrentLinkedQueue<>();

        /* renamed from: c  reason: collision with root package name */
        private final AtomicBoolean f15578c = new AtomicBoolean(false);

        h(ExecutorService executorService) {
            this.f15576a = executorService;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void f() {
            if (this.f15578c.compareAndSet(false, true)) {
                try {
                    Runnable poll = this.f15577b.poll();
                    if (poll != null) {
                        poll.run();
                    }
                } finally {
                    this.f15578c.set(false);
                    if (!this.f15577b.isEmpty()) {
                        this.f15576a.execute(new Runnable() { // from class: t6.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                c.h.this.f();
                            }
                        });
                    }
                }
            }
        }

        @Override // t6.c.d
        public void a(Runnable runnable) {
            this.f15577b.add(runnable);
            this.f15576a.execute(new Runnable() { // from class: t6.d
                @Override // java.lang.Runnable
                public final void run() {
                    c.h.this.e();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface i {
        d a(c.d dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class j implements c.InterfaceC0125c {
        private j() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(FlutterJNI flutterJNI) {
        this(flutterJNI, new e());
    }

    c(FlutterJNI flutterJNI, i iVar) {
        this.f15557f = new HashMap();
        this.f15558g = new HashMap();
        this.f15559h = new Object();
        this.f15560i = new AtomicBoolean(false);
        this.f15561j = new HashMap();
        this.f15562k = 1;
        this.f15563l = new t6.g();
        this.f15564m = new WeakHashMap<>();
        this.f15556e = flutterJNI;
        this.f15565n = iVar;
    }

    private void j(final String str, final f fVar, final ByteBuffer byteBuffer, final int i10, final long j10) {
        d dVar = fVar != null ? fVar.f15572b : null;
        m7.e.b("PlatformChannel ScheduleHandler on " + str, i10);
        Runnable runnable = new Runnable() { // from class: t6.b
            @Override // java.lang.Runnable
            public final void run() {
                c.this.m(str, i10, fVar, byteBuffer, j10);
            }
        };
        if (dVar == null) {
            dVar = this.f15563l;
        }
        dVar.a(runnable);
    }

    private static void k(Error error) {
        Thread currentThread = Thread.currentThread();
        if (currentThread.getUncaughtExceptionHandler() == null) {
            throw error;
        }
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, error);
    }

    private void l(f fVar, ByteBuffer byteBuffer, int i10) {
        if (fVar != null) {
            try {
                r6.b.f("DartMessenger", "Deferring to registered handler to process message.");
                fVar.f15571a.a(byteBuffer, new g(this.f15556e, i10));
                return;
            } catch (Error e10) {
                k(e10);
                return;
            } catch (Exception e11) {
                r6.b.c("DartMessenger", "Uncaught exception in binary message listener", e11);
            }
        } else {
            r6.b.f("DartMessenger", "No registered handler for message. Responding to Dart with empty reply message.");
        }
        this.f15556e.invokePlatformMessageEmptyResponseCallback(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str, int i10, f fVar, ByteBuffer byteBuffer, long j10) {
        m7.e.h("PlatformChannel ScheduleHandler on " + str, i10);
        try {
            m7.e i11 = m7.e.i("DartMessenger#handleMessageFromDart on " + str);
            l(fVar, byteBuffer, i10);
            if (byteBuffer != null && byteBuffer.isDirect()) {
                byteBuffer.limit(0);
            }
            if (i11 != null) {
                i11.close();
            }
        } finally {
            this.f15556e.cleanupMessageData(j10);
        }
    }

    @Override // f7.c
    public c.InterfaceC0125c a(c.d dVar) {
        d a10 = this.f15565n.a(dVar);
        j jVar = new j();
        this.f15564m.put(jVar, a10);
        return jVar;
    }

    @Override // f7.c
    public /* synthetic */ c.InterfaceC0125c b() {
        return f7.b.a(this);
    }

    @Override // t6.f
    public void c(int i10, ByteBuffer byteBuffer) {
        r6.b.f("DartMessenger", "Received message reply from Dart.");
        c.b remove = this.f15561j.remove(Integer.valueOf(i10));
        if (remove != null) {
            try {
                r6.b.f("DartMessenger", "Invoking registered callback for reply from Dart.");
                remove.a(byteBuffer);
                if (byteBuffer == null || !byteBuffer.isDirect()) {
                    return;
                }
                byteBuffer.limit(0);
            } catch (Error e10) {
                k(e10);
            } catch (Exception e11) {
                r6.b.c("DartMessenger", "Uncaught exception in binary message reply handler", e11);
            }
        }
    }

    @Override // f7.c
    public void d(String str, ByteBuffer byteBuffer, c.b bVar) {
        m7.e i10 = m7.e.i("DartMessenger#send on " + str);
        try {
            r6.b.f("DartMessenger", "Sending message with callback over channel '" + str + "'");
            int i11 = this.f15562k;
            this.f15562k = i11 + 1;
            if (bVar != null) {
                this.f15561j.put(Integer.valueOf(i11), bVar);
            }
            if (byteBuffer == null) {
                this.f15556e.dispatchEmptyPlatformMessage(str, i11);
            } else {
                this.f15556e.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i11);
            }
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // f7.c
    public void e(String str, ByteBuffer byteBuffer) {
        r6.b.f("DartMessenger", "Sending message over channel '" + str + "'");
        d(str, byteBuffer, null);
    }

    @Override // t6.f
    public void f(String str, ByteBuffer byteBuffer, int i10, long j10) {
        f fVar;
        boolean z9;
        r6.b.f("DartMessenger", "Received message from Dart over channel '" + str + "'");
        synchronized (this.f15559h) {
            fVar = this.f15557f.get(str);
            z9 = this.f15560i.get() && fVar == null;
            if (z9) {
                if (!this.f15558g.containsKey(str)) {
                    this.f15558g.put(str, new LinkedList());
                }
                this.f15558g.get(str).add(new b(byteBuffer, i10, j10));
            }
        }
        if (z9) {
            return;
        }
        j(str, fVar, byteBuffer, i10, j10);
    }

    @Override // f7.c
    public void h(String str, c.a aVar, c.InterfaceC0125c interfaceC0125c) {
        if (aVar == null) {
            r6.b.f("DartMessenger", "Removing handler for channel '" + str + "'");
            synchronized (this.f15559h) {
                this.f15557f.remove(str);
            }
            return;
        }
        d dVar = null;
        if (interfaceC0125c != null && (dVar = this.f15564m.get(interfaceC0125c)) == null) {
            throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
        }
        r6.b.f("DartMessenger", "Setting handler for channel '" + str + "'");
        synchronized (this.f15559h) {
            this.f15557f.put(str, new f(aVar, dVar));
            List<b> remove = this.f15558g.remove(str);
            if (remove == null) {
                return;
            }
            for (b bVar : remove) {
                j(str, this.f15557f.get(str), bVar.f15566a, bVar.f15567b, bVar.f15568c);
            }
        }
    }

    @Override // f7.c
    public void i(String str, c.a aVar) {
        h(str, aVar, null);
    }
}
