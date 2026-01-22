package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.camera2.internal.s;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.t0;
import androidx.concurrent.futures.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import r.a;
import w.j;
import x.j;
/* loaded from: classes.dex */
public class s implements androidx.camera.core.impl.b0 {

    /* renamed from: b  reason: collision with root package name */
    final b f2029b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f2030c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f2031d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f2032e;

    /* renamed from: f  reason: collision with root package name */
    private final b0.c f2033f;

    /* renamed from: g  reason: collision with root package name */
    private final h2.b f2034g;

    /* renamed from: h  reason: collision with root package name */
    private final g2 f2035h;

    /* renamed from: i  reason: collision with root package name */
    private final t3 f2036i;

    /* renamed from: j  reason: collision with root package name */
    private final o3 f2037j;

    /* renamed from: k  reason: collision with root package name */
    private final d2 f2038k;

    /* renamed from: l  reason: collision with root package name */
    v3 f2039l;

    /* renamed from: m  reason: collision with root package name */
    private final w.g f2040m;

    /* renamed from: n  reason: collision with root package name */
    private final q0 f2041n;

    /* renamed from: o  reason: collision with root package name */
    private int f2042o;

    /* renamed from: p  reason: collision with root package name */
    private volatile boolean f2043p;

    /* renamed from: q  reason: collision with root package name */
    private volatile int f2044q;

    /* renamed from: r  reason: collision with root package name */
    private final u.a f2045r;

    /* renamed from: s  reason: collision with root package name */
    private final u.b f2046s;

    /* renamed from: t  reason: collision with root package name */
    private final AtomicLong f2047t;

    /* renamed from: u  reason: collision with root package name */
    private volatile b5.a<Void> f2048u;

    /* renamed from: v  reason: collision with root package name */
    private int f2049v;

    /* renamed from: w  reason: collision with root package name */
    private long f2050w;

    /* renamed from: x  reason: collision with root package name */
    private final a f2051x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends androidx.camera.core.impl.k {

        /* renamed from: a  reason: collision with root package name */
        Set<androidx.camera.core.impl.k> f2052a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        Map<androidx.camera.core.impl.k, Executor> f2053b = new ArrayMap();

        a() {
        }

        @Override // androidx.camera.core.impl.k
        public void a() {
            for (final androidx.camera.core.impl.k kVar : this.f2052a) {
                try {
                    this.f2053b.get(kVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.camera.core.impl.k.this.a();
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    x.r0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.k
        public void b(final androidx.camera.core.impl.t tVar) {
            for (final androidx.camera.core.impl.k kVar : this.f2052a) {
                try {
                    this.f2053b.get(kVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.camera.core.impl.k.this.b(tVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    x.r0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.k
        public void c(final androidx.camera.core.impl.m mVar) {
            for (final androidx.camera.core.impl.k kVar : this.f2052a) {
                try {
                    this.f2053b.get(kVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.p
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.camera.core.impl.k.this.c(mVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    x.r0.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        void g(Executor executor, androidx.camera.core.impl.k kVar) {
            this.f2052a.add(kVar);
            this.f2053b.put(kVar, executor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        final Set<c> f2054a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2055b;

        b(Executor executor) {
            this.f2055b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c cVar : this.f2054a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            this.f2054a.removeAll(hashSet);
        }

        void b(c cVar) {
            this.f2054a.add(cVar);
        }

        void d(c cVar) {
            this.f2054a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f2055b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.t
                @Override // java.lang.Runnable
                public final void run() {
                    s.b.this.c(totalCaptureResult);
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(androidx.camera.camera2.internal.compat.f0 f0Var, ScheduledExecutorService scheduledExecutorService, Executor executor, b0.c cVar, androidx.camera.core.impl.b2 b2Var) {
        h2.b bVar = new h2.b();
        this.f2034g = bVar;
        this.f2042o = 0;
        this.f2043p = false;
        this.f2044q = 2;
        this.f2047t = new AtomicLong(0L);
        this.f2048u = b0.f.h(null);
        this.f2049v = 1;
        this.f2050w = 0L;
        a aVar = new a();
        this.f2051x = aVar;
        this.f2032e = f0Var;
        this.f2033f = cVar;
        this.f2030c = executor;
        b bVar2 = new b(executor);
        this.f2029b = bVar2;
        bVar.t(this.f2049v);
        bVar.j(r1.d(bVar2));
        bVar.j(aVar);
        this.f2038k = new d2(this, f0Var, executor);
        this.f2035h = new g2(this, scheduledExecutorService, executor, b2Var);
        this.f2036i = new t3(this, f0Var, executor);
        this.f2037j = new o3(this, f0Var, executor);
        this.f2039l = Build.VERSION.SDK_INT >= 23 ? new d4(f0Var) : new e4();
        this.f2045r = new u.a(b2Var);
        this.f2046s = new u.b(b2Var);
        this.f2040m = new w.g(this, executor);
        this.f2041n = new q0(this, f0Var, b2Var, executor);
        executor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m
            @Override // java.lang.Runnable
            public final void run() {
                s.this.Q();
            }
        });
    }

    private int D(int i10) {
        int[] iArr = (int[]) this.f2032e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return K(i10, iArr) ? i10 : K(1, iArr) ? 1 : 0;
    }

    private boolean J() {
        return F() > 0;
    }

    private boolean K(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean L(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof androidx.camera.core.impl.o2) && (l10 = (Long) ((androidx.camera.core.impl.o2) tag).d("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(Executor executor, androidx.camera.core.impl.k kVar) {
        this.f2051x.g(executor, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        t(this.f2040m.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b5.a R(List list, int i10, int i11, int i12, Void r52) {
        return this.f2041n.e(list, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(c.a aVar) {
        b0.f.k(g0(f0()), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object T(final c.a aVar) {
        this.f2030c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                s.this.S(aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean U(long j10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (L(totalCaptureResult, j10)) {
            aVar.c(null);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object V(final long j10, final c.a aVar) {
        t(new c() { // from class: androidx.camera.camera2.internal.h
            @Override // androidx.camera.camera2.internal.s.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean U;
                U = s.U(j10, aVar, totalCaptureResult);
                return U;
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    private b5.a<Void> g0(final long j10) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.g
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object V;
                V = s.this.V(j10, aVar);
                return V;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[LOOP:0: B:12:0x006a->B:14:0x0070, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    androidx.camera.core.impl.t0 A() {
        int a10;
        a.C0202a c0202a = new a.C0202a();
        c0202a.e(CaptureRequest.CONTROL_MODE, 1);
        this.f2035h.b(c0202a);
        this.f2045r.a(c0202a);
        this.f2036i.e(c0202a);
        if (!this.f2043p) {
            int i10 = this.f2044q;
            if (i10 == 0) {
                a10 = this.f2046s.a(2);
            } else if (i10 == 1) {
                a10 = 3;
            }
            c0202a.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(B(a10)));
            c0202a.e(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(D(1)));
            this.f2038k.c(c0202a);
            r.a k10 = this.f2040m.k();
            for (t0.a<?> aVar : k10.c()) {
                c0202a.a().o(aVar, t0.c.ALWAYS_OVERRIDE, k10.a(aVar));
            }
            return c0202a.c();
        }
        c0202a.e(CaptureRequest.FLASH_MODE, 2);
        a10 = 1;
        c0202a.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(B(a10)));
        c0202a.e(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(D(1)));
        this.f2038k.c(c0202a);
        r.a k102 = this.f2040m.k();
        while (r2.hasNext()) {
        }
        return c0202a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int B(int i10) {
        int[] iArr = (int[]) this.f2032e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return K(i10, iArr) ? i10 : K(1, iArr) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int C(int i10) {
        int[] iArr = (int[]) this.f2032e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (K(i10, iArr)) {
            return i10;
        }
        if (K(4, iArr)) {
            return 4;
        }
        return K(1, iArr) ? 1 : 0;
    }

    public o3 E() {
        return this.f2037j;
    }

    int F() {
        int i10;
        synchronized (this.f2031d) {
            i10 = this.f2042o;
        }
        return i10;
    }

    public t3 G() {
        return this.f2036i;
    }

    public v3 H() {
        return this.f2039l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        synchronized (this.f2031d) {
            this.f2042o++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean M() {
        return this.f2043p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(c cVar) {
        this.f2029b.d(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X() {
        a0(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(boolean z9) {
        this.f2035h.m(z9);
        this.f2036i.o(z9);
        this.f2037j.j(z9);
        this.f2038k.b(z9);
        this.f2040m.s(z9);
    }

    public void Z(Rational rational) {
        this.f2035h.n(rational);
    }

    @Override // androidx.camera.core.impl.b0
    public void a(h2.b bVar) {
        this.f2039l.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(int i10) {
        this.f2049v = i10;
        this.f2035h.o(i10);
        this.f2041n.d(this.f2049v);
    }

    @Override // x.j
    public b5.a<Void> b(float f10) {
        return !J() ? b0.f.f(new j.a("Camera is not active.")) : b0.f.j(this.f2036i.p(f10));
    }

    public void b0(boolean z9) {
        this.f2039l.e(z9);
    }

    @Override // androidx.camera.core.impl.b0
    public b5.a<List<Void>> c(final List<androidx.camera.core.impl.q0> list, final int i10, final int i11) {
        if (J()) {
            final int x9 = x();
            return b0.d.a(b0.f.j(this.f2048u)).e(new b0.a() { // from class: androidx.camera.camera2.internal.l
                @Override // b0.a
                public final b5.a apply(Object obj) {
                    b5.a R;
                    R = s.this.R(list, i10, x9, i11, (Void) obj);
                    return R;
                }
            }, this.f2030c);
        }
        x.r0.k("Camera2CameraControlImp", "Camera is not active.");
        return b0.f.f(new j.a("Camera is not active."));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(List<androidx.camera.core.impl.q0> list) {
        this.f2033f.b(list);
    }

    @Override // androidx.camera.core.impl.b0
    public void d(androidx.camera.core.impl.t0 t0Var) {
        this.f2040m.g(j.a.e(t0Var).d()).g(new Runnable() { // from class: androidx.camera.camera2.internal.n
            @Override // java.lang.Runnable
            public final void run() {
                s.N();
            }
        }, a0.a.a());
    }

    public void d0() {
        this.f2030c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.f
            @Override // java.lang.Runnable
            public final void run() {
                s.this.f0();
            }
        });
    }

    @Override // x.j
    public b5.a<Void> e(float f10) {
        return !J() ? b0.f.f(new j.a("Camera is not active.")) : b0.f.j(this.f2036i.q(f10));
    }

    b5.a<Void> e0() {
        return b0.f.j(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.i
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object T;
                T = s.this.T(aVar);
                return T;
            }
        }));
    }

    @Override // androidx.camera.core.impl.b0
    public Rect f() {
        return (Rect) w0.h.k((Rect) this.f2032e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long f0() {
        this.f2050w = this.f2047t.getAndIncrement();
        this.f2033f.a();
        return this.f2050w;
    }

    @Override // androidx.camera.core.impl.b0
    public void g(int i10) {
        if (!J()) {
            x.r0.k("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f2044q = i10;
        v3 v3Var = this.f2039l;
        boolean z9 = true;
        if (this.f2044q != 1 && this.f2044q != 0) {
            z9 = false;
        }
        v3Var.d(z9);
        this.f2048u = e0();
    }

    @Override // x.j
    public b5.a<Void> h(boolean z9) {
        return !J() ? b0.f.f(new j.a("Camera is not active.")) : b0.f.j(this.f2037j.d(z9));
    }

    @Override // androidx.camera.core.impl.b0
    public androidx.camera.core.impl.t0 i() {
        return this.f2040m.k();
    }

    @Override // androidx.camera.core.impl.b0
    public void j() {
        this.f2040m.i().g(new Runnable() { // from class: androidx.camera.camera2.internal.j
            @Override // java.lang.Runnable
            public final void run() {
                s.P();
            }
        }, a0.a.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(c cVar) {
        this.f2029b.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(final Executor executor, final androidx.camera.core.impl.k kVar) {
        this.f2030c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k
            @Override // java.lang.Runnable
            public final void run() {
                s.this.O(executor, kVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v() {
        synchronized (this.f2031d) {
            int i10 = this.f2042o;
            if (i10 == 0) {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
            this.f2042o = i10 - 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(boolean z9) {
        this.f2043p = z9;
        if (!z9) {
            q0.a aVar = new q0.a();
            aVar.r(this.f2049v);
            aVar.s(true);
            a.C0202a c0202a = new a.C0202a();
            c0202a.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(B(1)));
            c0202a.e(CaptureRequest.FLASH_MODE, 0);
            aVar.e(c0202a.c());
            c0(Collections.singletonList(aVar.h()));
        }
        f0();
    }

    public int x() {
        return this.f2044q;
    }

    public g2 y() {
        return this.f2035h;
    }

    public androidx.camera.core.impl.h2 z() {
        this.f2034g.t(this.f2049v);
        this.f2034g.r(A());
        Object U = this.f2040m.k().U(null);
        if (U != null && (U instanceof Integer)) {
            this.f2034g.n("Camera2CameraControl", U);
        }
        this.f2034g.n("CameraControlSessionUpdateId", Long.valueOf(this.f2050w));
        return this.f2034g.o();
    }
}
