package x;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.x0;
import androidx.concurrent.futures.c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import x.l1;
/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: o  reason: collision with root package name */
    public static final Range<Integer> f15971o = k2.f2344a;

    /* renamed from: a  reason: collision with root package name */
    private final Object f15972a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Size f15973b;

    /* renamed from: c  reason: collision with root package name */
    private final z f15974c;

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f15975d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.camera.core.impl.h0 f15976e;

    /* renamed from: f  reason: collision with root package name */
    final b5.a<Surface> f15977f;

    /* renamed from: g  reason: collision with root package name */
    private final c.a<Surface> f15978g;

    /* renamed from: h  reason: collision with root package name */
    private final b5.a<Void> f15979h;

    /* renamed from: i  reason: collision with root package name */
    private final c.a<Void> f15980i;

    /* renamed from: j  reason: collision with root package name */
    private final c.a<Void> f15981j;

    /* renamed from: k  reason: collision with root package name */
    private final androidx.camera.core.impl.x0 f15982k;

    /* renamed from: l  reason: collision with root package name */
    private h f15983l;

    /* renamed from: m  reason: collision with root package name */
    private i f15984m;

    /* renamed from: n  reason: collision with root package name */
    private Executor f15985n;

    /* loaded from: classes.dex */
    class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f15986a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b5.a f15987b;

        a(c.a aVar, b5.a aVar2) {
            this.f15986a = aVar;
            this.f15987b = aVar2;
        }

        @Override // b0.c
        public void b(Throwable th) {
            w0.h.m(th instanceof f ? this.f15987b.cancel(false) : this.f15986a.c(null));
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r22) {
            w0.h.m(this.f15986a.c(null));
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.camera.core.impl.x0 {
        b(Size size, int i10) {
            super(size, i10);
        }

        @Override // androidx.camera.core.impl.x0
        protected b5.a<Surface> r() {
            return l1.this.f15977f;
        }
    }

    /* loaded from: classes.dex */
    class c implements b0.c<Surface> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b5.a f15990a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f15991b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f15992c;

        c(b5.a aVar, c.a aVar2, String str) {
            this.f15990a = aVar;
            this.f15991b = aVar2;
            this.f15992c = str;
        }

        @Override // b0.c
        public void b(Throwable th) {
            if (!(th instanceof CancellationException)) {
                this.f15991b.c(null);
                return;
            }
            c.a aVar = this.f15991b;
            w0.h.m(aVar.f(new f(this.f15992c + " cancelled.", th)));
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Surface surface) {
            b0.f.k(this.f15990a, this.f15991b);
        }
    }

    /* loaded from: classes.dex */
    class d implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w0.a f15994a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Surface f15995b;

        d(w0.a aVar, Surface surface) {
            this.f15994a = aVar;
            this.f15995b = surface;
        }

        @Override // b0.c
        public void b(Throwable th) {
            w0.h.n(th instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
            this.f15994a.accept(g.c(1, this.f15995b));
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r32) {
            this.f15994a.accept(g.c(0, this.f15995b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f15997a;

        e(Runnable runnable) {
            this.f15997a = runnable;
        }

        @Override // b0.c
        public void b(Throwable th) {
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
            this.f15997a.run();
        }
    }

    /* loaded from: classes.dex */
    private static final class f extends RuntimeException {
        f(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class g {
        static g c(int i10, Surface surface) {
            return new x.g(i10, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    /* loaded from: classes.dex */
    public static abstract class h {
        public static h g(Rect rect, int i10, int i11, boolean z9, Matrix matrix, boolean z10) {
            return new x.h(rect, i10, i11, z9, matrix, z10);
        }

        public abstract Rect a();

        public abstract boolean b();

        public abstract int c();

        public abstract Matrix d();

        public abstract int e();

        public abstract boolean f();
    }

    /* loaded from: classes.dex */
    public interface i {
        void a(h hVar);
    }

    public l1(Size size, androidx.camera.core.impl.h0 h0Var, z zVar, Range<Integer> range, Runnable runnable) {
        this.f15973b = size;
        this.f15976e = h0Var;
        this.f15974c = zVar;
        this.f15975d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        b5.a a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: x.c1
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object n10;
                n10 = l1.n(atomicReference, str, aVar);
                return n10;
            }
        });
        c.a<Void> aVar = (c.a) w0.h.k((c.a) atomicReference.get());
        this.f15981j = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        b5.a<Void> a11 = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: x.d1
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar2) {
                Object o10;
                o10 = l1.o(atomicReference2, str, aVar2);
                return o10;
            }
        });
        this.f15979h = a11;
        b0.f.b(a11, new a(aVar, a10), a0.a.a());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        b5.a<Surface> a12 = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: x.e1
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar2) {
                Object p10;
                p10 = l1.p(atomicReference3, str, aVar2);
                return p10;
            }
        });
        this.f15977f = a12;
        this.f15978g = (c.a) w0.h.k((c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f15982k = bVar;
        b5.a<Void> k10 = bVar.k();
        b0.f.b(a12, new c(k10, (c.a) w0.h.k((c.a) atomicReference2.get()), str), a0.a.a());
        k10.g(new Runnable() { // from class: x.f1
            @Override // java.lang.Runnable
            public final void run() {
                l1.this.q();
            }
        }, a0.a.a());
        this.f15980i = l(a0.a.a(), runnable);
    }

    private c.a<Void> l(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        b0.f.b(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: x.i1
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object m10;
                m10 = l1.this.m(atomicReference, aVar);
                return m10;
            }
        }), new e(runnable), executor);
        return (c.a) w0.h.k((c.a) atomicReference.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object m(AtomicReference atomicReference, c.a aVar) {
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + hashCode() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object n(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object o(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p(AtomicReference atomicReference, String str, c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f15977f.cancel(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(w0.a aVar, Surface surface) {
        aVar.accept(g.c(3, surface));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(w0.a aVar, Surface surface) {
        aVar.accept(g.c(4, surface));
    }

    public androidx.camera.core.impl.x0 j() {
        return this.f15982k;
    }

    public Size k() {
        return this.f15973b;
    }

    public void v(final Surface surface, Executor executor, final w0.a<g> aVar) {
        if (this.f15978g.c(surface) || this.f15977f.isCancelled()) {
            b0.f.b(this.f15979h, new d(aVar, surface), executor);
            return;
        }
        w0.h.m(this.f15977f.isDone());
        try {
            this.f15977f.get();
            executor.execute(new Runnable() { // from class: x.j1
                @Override // java.lang.Runnable
                public final void run() {
                    l1.r(w0.a.this, surface);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: x.k1
                @Override // java.lang.Runnable
                public final void run() {
                    l1.s(w0.a.this, surface);
                }
            });
        }
    }

    public void w(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f15972a) {
            this.f15984m = iVar;
            this.f15985n = executor;
            hVar = this.f15983l;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: x.g1
                @Override // java.lang.Runnable
                public final void run() {
                    l1.i.this.a(hVar);
                }
            });
        }
    }

    public void x(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f15972a) {
            this.f15983l = hVar;
            iVar = this.f15984m;
            executor = this.f15985n;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: x.h1
            @Override // java.lang.Runnable
            public final void run() {
                l1.i.this.a(hVar);
            }
        });
    }

    public boolean y() {
        return this.f15978g.f(new x0.b("Surface request will not complete."));
    }
}
