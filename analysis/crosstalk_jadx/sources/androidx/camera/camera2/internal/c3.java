package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.i3;
import androidx.camera.camera2.internal.w2;
import androidx.camera.core.impl.x0;
import androidx.concurrent.futures.c;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c3 extends w2.a implements w2, i3.b {

    /* renamed from: b  reason: collision with root package name */
    final z1 f1647b;

    /* renamed from: c  reason: collision with root package name */
    final Handler f1648c;

    /* renamed from: d  reason: collision with root package name */
    final Executor f1649d;

    /* renamed from: e  reason: collision with root package name */
    private final ScheduledExecutorService f1650e;

    /* renamed from: f  reason: collision with root package name */
    w2.a f1651f;

    /* renamed from: g  reason: collision with root package name */
    androidx.camera.camera2.internal.compat.k f1652g;

    /* renamed from: h  reason: collision with root package name */
    b5.a<Void> f1653h;

    /* renamed from: i  reason: collision with root package name */
    c.a<Void> f1654i;

    /* renamed from: j  reason: collision with root package name */
    private b5.a<List<Surface>> f1655j;

    /* renamed from: a  reason: collision with root package name */
    final Object f1646a = new Object();

    /* renamed from: k  reason: collision with root package name */
    private List<androidx.camera.core.impl.x0> f1656k = null;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1657l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1658m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1659n = false;

    /* loaded from: classes.dex */
    class a implements b0.c<Void> {
        a() {
        }

        @Override // b0.c
        public void b(Throwable th) {
            c3.this.e();
            c3 c3Var = c3.this;
            c3Var.f1647b.j(c3Var);
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    /* loaded from: classes.dex */
    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            c3.this.A(cameraCaptureSession);
            c3 c3Var = c3.this;
            c3Var.a(c3Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            c3.this.A(cameraCaptureSession);
            c3 c3Var = c3.this;
            c3Var.o(c3Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            c3.this.A(cameraCaptureSession);
            c3 c3Var = c3.this;
            c3Var.p(c3Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                c3.this.A(cameraCaptureSession);
                c3 c3Var = c3.this;
                c3Var.q(c3Var);
                synchronized (c3.this.f1646a) {
                    w0.h.l(c3.this.f1654i, "OpenCaptureSession completer should not null");
                    c3 c3Var2 = c3.this;
                    aVar = c3Var2.f1654i;
                    c3Var2.f1654i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th) {
                synchronized (c3.this.f1646a) {
                    w0.h.l(c3.this.f1654i, "OpenCaptureSession completer should not null");
                    c3 c3Var3 = c3.this;
                    c.a<Void> aVar2 = c3Var3.f1654i;
                    c3Var3.f1654i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                c3.this.A(cameraCaptureSession);
                c3 c3Var = c3.this;
                c3Var.r(c3Var);
                synchronized (c3.this.f1646a) {
                    w0.h.l(c3.this.f1654i, "OpenCaptureSession completer should not null");
                    c3 c3Var2 = c3.this;
                    aVar = c3Var2.f1654i;
                    c3Var2.f1654i = null;
                }
                aVar.c(null);
            } catch (Throwable th) {
                synchronized (c3.this.f1646a) {
                    w0.h.l(c3.this.f1654i, "OpenCaptureSession completer should not null");
                    c3 c3Var3 = c3.this;
                    c.a<Void> aVar2 = c3Var3.f1654i;
                    c3Var3.f1654i = null;
                    aVar2.c(null);
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            c3.this.A(cameraCaptureSession);
            c3 c3Var = c3.this;
            c3Var.s(c3Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            c3.this.A(cameraCaptureSession);
            c3 c3Var = c3.this;
            c3Var.u(c3Var, surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c3(z1 z1Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f1647b = z1Var;
        this.f1648c = handler;
        this.f1649d = executor;
        this.f1650e = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        t(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(w2 w2Var) {
        this.f1647b.h(this);
        t(w2Var);
        Objects.requireNonNull(this.f1651f);
        this.f1651f.p(w2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(w2 w2Var) {
        Objects.requireNonNull(this.f1651f);
        this.f1651f.t(w2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object G(List list, androidx.camera.camera2.internal.compat.g0 g0Var, s.p pVar, c.a aVar) {
        String str;
        synchronized (this.f1646a) {
            B(list);
            w0.h.n(this.f1654i == null, "The openCaptureSessionCompleter can only set once!");
            this.f1654i = aVar;
            g0Var.a(pVar);
            str = "openCaptureSession[session=" + this + "]";
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b5.a H(List list, List list2) {
        x.r0.a("SyncCaptureSessionBase", "[" + this + "] getSurface...done");
        return list2.contains(null) ? b0.f.f(new x0.a("Surface closed", (androidx.camera.core.impl.x0) list.get(list2.indexOf(null)))) : list2.isEmpty() ? b0.f.f(new IllegalArgumentException("Unable to open capture session without surfaces")) : b0.f.h(list2);
    }

    void A(CameraCaptureSession cameraCaptureSession) {
        if (this.f1652g == null) {
            this.f1652g = androidx.camera.camera2.internal.compat.k.d(cameraCaptureSession, this.f1648c);
        }
    }

    void B(List<androidx.camera.core.impl.x0> list) {
        synchronized (this.f1646a) {
            I();
            androidx.camera.core.impl.c1.f(list);
            this.f1656k = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C() {
        boolean z9;
        synchronized (this.f1646a) {
            z9 = this.f1653h != null;
        }
        return z9;
    }

    void I() {
        synchronized (this.f1646a) {
            List<androidx.camera.core.impl.x0> list = this.f1656k;
            if (list != null) {
                androidx.camera.core.impl.c1.e(list);
                this.f1656k = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void a(w2 w2Var) {
        Objects.requireNonNull(this.f1651f);
        this.f1651f.a(w2Var);
    }

    @Override // androidx.camera.camera2.internal.i3.b
    public Executor b() {
        return this.f1649d;
    }

    @Override // androidx.camera.camera2.internal.w2
    public w2.a c() {
        return this;
    }

    @Override // androidx.camera.camera2.internal.w2
    public void close() {
        w0.h.l(this.f1652g, "Need to call openCaptureSession before using this API.");
        this.f1647b.i(this);
        this.f1652g.c().close();
        b().execute(new Runnable() { // from class: androidx.camera.camera2.internal.b3
            @Override // java.lang.Runnable
            public final void run() {
                c3.this.D();
            }
        });
    }

    @Override // androidx.camera.camera2.internal.w2
    public void d() {
        w0.h.l(this.f1652g, "Need to call openCaptureSession before using this API.");
        this.f1652g.c().stopRepeating();
    }

    @Override // androidx.camera.camera2.internal.w2
    public void e() {
        I();
    }

    @Override // androidx.camera.camera2.internal.w2
    public int f(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        w0.h.l(this.f1652g, "Need to call openCaptureSession before using this API.");
        return this.f1652g.a(list, b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.w2
    public androidx.camera.camera2.internal.compat.k g() {
        w0.h.k(this.f1652g);
        return this.f1652g;
    }

    @Override // androidx.camera.camera2.internal.w2
    public void h() {
        w0.h.l(this.f1652g, "Need to call openCaptureSession before using this API.");
        this.f1652g.c().abortCaptures();
    }

    @Override // androidx.camera.camera2.internal.w2
    public CameraDevice i() {
        w0.h.k(this.f1652g);
        return this.f1652g.c().getDevice();
    }

    @Override // androidx.camera.camera2.internal.w2
    public int j(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        w0.h.l(this.f1652g, "Need to call openCaptureSession before using this API.");
        return this.f1652g.b(captureRequest, b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.i3.b
    public s.p k(int i10, List<s.f> list, w2.a aVar) {
        this.f1651f = aVar;
        return new s.p(i10, list, b(), new b());
    }

    @Override // androidx.camera.camera2.internal.i3.b
    public b5.a<List<Surface>> l(final List<androidx.camera.core.impl.x0> list, long j10) {
        synchronized (this.f1646a) {
            if (this.f1658m) {
                return b0.f.f(new CancellationException("Opener is disabled"));
            }
            b0.d e10 = b0.d.a(androidx.camera.core.impl.c1.k(list, false, j10, b(), this.f1650e)).e(new b0.a() { // from class: androidx.camera.camera2.internal.y2
                @Override // b0.a
                public final b5.a apply(Object obj) {
                    b5.a H;
                    H = c3.this.H(list, (List) obj);
                    return H;
                }
            }, b());
            this.f1655j = e10;
            return b0.f.j(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.w2
    public b5.a<Void> m() {
        return b0.f.h(null);
    }

    @Override // androidx.camera.camera2.internal.i3.b
    public b5.a<Void> n(CameraDevice cameraDevice, final s.p pVar, final List<androidx.camera.core.impl.x0> list) {
        synchronized (this.f1646a) {
            if (this.f1658m) {
                return b0.f.f(new CancellationException("Opener is disabled"));
            }
            this.f1647b.l(this);
            final androidx.camera.camera2.internal.compat.g0 b10 = androidx.camera.camera2.internal.compat.g0.b(cameraDevice, this.f1648c);
            b5.a<Void> a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.z2
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar) {
                    Object G;
                    G = c3.this.G(list, b10, pVar, aVar);
                    return G;
                }
            });
            this.f1653h = a10;
            b0.f.b(a10, new a(), a0.a.a());
            return b0.f.j(this.f1653h);
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void o(w2 w2Var) {
        Objects.requireNonNull(this.f1651f);
        this.f1651f.o(w2Var);
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void p(final w2 w2Var) {
        b5.a<Void> aVar;
        synchronized (this.f1646a) {
            if (this.f1657l) {
                aVar = null;
            } else {
                this.f1657l = true;
                w0.h.l(this.f1653h, "Need to call openCaptureSession before using this API.");
                aVar = this.f1653h;
            }
        }
        e();
        if (aVar != null) {
            aVar.g(new Runnable() { // from class: androidx.camera.camera2.internal.a3
                @Override // java.lang.Runnable
                public final void run() {
                    c3.this.E(w2Var);
                }
            }, a0.a.a());
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void q(w2 w2Var) {
        Objects.requireNonNull(this.f1651f);
        e();
        this.f1647b.j(this);
        this.f1651f.q(w2Var);
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void r(w2 w2Var) {
        Objects.requireNonNull(this.f1651f);
        this.f1647b.k(this);
        this.f1651f.r(w2Var);
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void s(w2 w2Var) {
        Objects.requireNonNull(this.f1651f);
        this.f1651f.s(w2Var);
    }

    @Override // androidx.camera.camera2.internal.i3.b
    public boolean stop() {
        boolean z9;
        try {
            synchronized (this.f1646a) {
                if (!this.f1658m) {
                    b5.a<List<Surface>> aVar = this.f1655j;
                    r1 = aVar != null ? aVar : null;
                    this.f1658m = true;
                }
                z9 = !C();
            }
            return z9;
        } finally {
            if (r1 != null) {
                r1.cancel(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.w2.a
    public void t(final w2 w2Var) {
        b5.a<Void> aVar;
        synchronized (this.f1646a) {
            if (this.f1659n) {
                aVar = null;
            } else {
                this.f1659n = true;
                w0.h.l(this.f1653h, "Need to call openCaptureSession before using this API.");
                aVar = this.f1653h;
            }
        }
        if (aVar != null) {
            aVar.g(new Runnable() { // from class: androidx.camera.camera2.internal.x2
                @Override // java.lang.Runnable
                public final void run() {
                    c3.this.F(w2Var);
                }
            }, a0.a.a());
        }
    }

    @Override // androidx.camera.camera2.internal.w2.a
    public void u(w2 w2Var, Surface surface) {
        Objects.requireNonNull(this.f1651f);
        this.f1651f.u(w2Var, surface);
    }
}
