package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.c;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public abstract class x0 {

    /* renamed from: k  reason: collision with root package name */
    public static final Size f2490k = new Size(0, 0);

    /* renamed from: l  reason: collision with root package name */
    private static final boolean f2491l = x.r0.f("DeferrableSurface");

    /* renamed from: m  reason: collision with root package name */
    private static final AtomicInteger f2492m = new AtomicInteger(0);

    /* renamed from: n  reason: collision with root package name */
    private static final AtomicInteger f2493n = new AtomicInteger(0);

    /* renamed from: a  reason: collision with root package name */
    private final Object f2494a;

    /* renamed from: b  reason: collision with root package name */
    private int f2495b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2496c;

    /* renamed from: d  reason: collision with root package name */
    private c.a<Void> f2497d;

    /* renamed from: e  reason: collision with root package name */
    private final b5.a<Void> f2498e;

    /* renamed from: f  reason: collision with root package name */
    private c.a<Void> f2499f;

    /* renamed from: g  reason: collision with root package name */
    private final b5.a<Void> f2500g;

    /* renamed from: h  reason: collision with root package name */
    private final Size f2501h;

    /* renamed from: i  reason: collision with root package name */
    private final int f2502i;

    /* renamed from: j  reason: collision with root package name */
    Class<?> f2503j;

    /* loaded from: classes.dex */
    public static final class a extends Exception {

        /* renamed from: e  reason: collision with root package name */
        x0 f2504e;

        public a(String str, x0 x0Var) {
            super(str);
            this.f2504e = x0Var;
        }

        public x0 a() {
            return this.f2504e;
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public x0() {
        this(f2490k, 0);
    }

    public x0(Size size, int i10) {
        this.f2494a = new Object();
        this.f2495b = 0;
        this.f2496c = false;
        this.f2501h = size;
        this.f2502i = i10;
        b5.a<Void> a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.core.impl.u0
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object n10;
                n10 = x0.this.n(aVar);
                return n10;
            }
        });
        this.f2498e = a10;
        this.f2500g = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.core.impl.v0
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object o10;
                o10 = x0.this.o(aVar);
                return o10;
            }
        });
        if (x.r0.f("DeferrableSurface")) {
            q("Surface created", f2493n.incrementAndGet(), f2492m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            a10.g(new Runnable() { // from class: androidx.camera.core.impl.w0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.this.p(stackTraceString);
                }
            }, a0.a.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(c.a aVar) {
        synchronized (this.f2494a) {
            this.f2497d = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(c.a aVar) {
        synchronized (this.f2494a) {
            this.f2499f = aVar;
        }
        return "DeferrableSurface-close(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        try {
            this.f2498e.get();
            q("Surface terminated", f2493n.decrementAndGet(), f2492m.get());
        } catch (Exception e10) {
            x.r0.c("DeferrableSurface", "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.f2494a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", this, Boolean.valueOf(this.f2496c), Integer.valueOf(this.f2495b)), e10);
            }
        }
    }

    private void q(String str, int i10, int i11) {
        if (!f2491l && x.r0.f("DeferrableSurface")) {
            x.r0.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        x.r0.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void d() {
        c.a<Void> aVar;
        synchronized (this.f2494a) {
            if (this.f2496c) {
                aVar = null;
            } else {
                this.f2496c = true;
                this.f2499f.c(null);
                if (this.f2495b == 0) {
                    aVar = this.f2497d;
                    this.f2497d = null;
                } else {
                    aVar = null;
                }
                if (x.r0.f("DeferrableSurface")) {
                    x.r0.a("DeferrableSurface", "surface closed,  useCount=" + this.f2495b + " closed=true " + this);
                }
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        c.a<Void> aVar;
        synchronized (this.f2494a) {
            int i10 = this.f2495b;
            if (i10 == 0) {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
            int i11 = i10 - 1;
            this.f2495b = i11;
            if (i11 == 0 && this.f2496c) {
                aVar = this.f2497d;
                this.f2497d = null;
            } else {
                aVar = null;
            }
            if (x.r0.f("DeferrableSurface")) {
                x.r0.a("DeferrableSurface", "use count-1,  useCount=" + this.f2495b + " closed=" + this.f2496c + " " + this);
                if (this.f2495b == 0) {
                    q("Surface no longer in use", f2493n.get(), f2492m.decrementAndGet());
                }
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public b5.a<Void> f() {
        return b0.f.j(this.f2500g);
    }

    public Class<?> g() {
        return this.f2503j;
    }

    public Size h() {
        return this.f2501h;
    }

    public int i() {
        return this.f2502i;
    }

    public final b5.a<Surface> j() {
        synchronized (this.f2494a) {
            if (this.f2496c) {
                return b0.f.f(new a("DeferrableSurface already closed.", this));
            }
            return r();
        }
    }

    public b5.a<Void> k() {
        return b0.f.j(this.f2498e);
    }

    public void l() {
        synchronized (this.f2494a) {
            int i10 = this.f2495b;
            if (i10 == 0 && this.f2496c) {
                throw new a("Cannot begin use on a closed surface.", this);
            }
            this.f2495b = i10 + 1;
            if (x.r0.f("DeferrableSurface")) {
                if (this.f2495b == 1) {
                    q("New surface in use", f2493n.get(), f2492m.incrementAndGet());
                }
                x.r0.a("DeferrableSurface", "use count+1, useCount=" + this.f2495b + " " + this);
            }
        }
    }

    public boolean m() {
        boolean z9;
        synchronized (this.f2494a) {
            z9 = this.f2496c;
        }
        return z9;
    }

    protected abstract b5.a<Surface> r();

    public void s(Class<?> cls) {
        this.f2503j = cls;
    }
}
