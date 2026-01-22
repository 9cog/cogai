package l;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class c extends f {

    /* renamed from: c  reason: collision with root package name */
    private static volatile c f11469c;

    /* renamed from: d  reason: collision with root package name */
    private static final Executor f11470d = new Executor() { // from class: l.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g(runnable);
        }
    };

    /* renamed from: e  reason: collision with root package name */
    private static final Executor f11471e = new Executor() { // from class: l.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h(runnable);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private f f11472a;

    /* renamed from: b  reason: collision with root package name */
    private final f f11473b;

    private c() {
        d dVar = new d();
        this.f11473b = dVar;
        this.f11472a = dVar;
    }

    public static c f() {
        if (f11469c != null) {
            return f11469c;
        }
        synchronized (c.class) {
            if (f11469c == null) {
                f11469c = new c();
            }
        }
        return f11469c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Runnable runnable) {
        f().c(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Runnable runnable) {
        f().a(runnable);
    }

    @Override // l.f
    public void a(Runnable runnable) {
        this.f11472a.a(runnable);
    }

    @Override // l.f
    public boolean b() {
        return this.f11472a.b();
    }

    @Override // l.f
    public void c(Runnable runnable) {
        this.f11472a.c(runnable);
    }
}
