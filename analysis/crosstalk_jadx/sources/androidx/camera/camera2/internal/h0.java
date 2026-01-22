package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.h0;
import androidx.camera.camera2.internal.i3;
import androidx.camera.camera2.internal.m2;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.x0;
import androidx.concurrent.futures.c;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import x.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h0 implements androidx.camera.core.impl.h0 {
    private final z1 A;
    private final i3.a B;
    private final Set<String> C;
    private androidx.camera.core.impl.w D;
    final Object E;
    private androidx.camera.core.impl.i2 F;
    boolean G;
    private final b2 H;
    private final androidx.camera.camera2.internal.compat.f0 I;
    private final s.b J;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.camera.core.impl.s2 f1835e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.x0 f1836f;

    /* renamed from: g  reason: collision with root package name */
    private final Executor f1837g;

    /* renamed from: h  reason: collision with root package name */
    private final ScheduledExecutorService f1838h;

    /* renamed from: i  reason: collision with root package name */
    volatile g f1839i = g.INITIALIZED;

    /* renamed from: j  reason: collision with root package name */
    private final androidx.camera.core.impl.r1<h0.a> f1840j;

    /* renamed from: k  reason: collision with root package name */
    private final o1 f1841k;

    /* renamed from: l  reason: collision with root package name */
    private final s f1842l;

    /* renamed from: m  reason: collision with root package name */
    private final h f1843m;

    /* renamed from: n  reason: collision with root package name */
    final l0 f1844n;

    /* renamed from: o  reason: collision with root package name */
    CameraDevice f1845o;

    /* renamed from: p  reason: collision with root package name */
    int f1846p;

    /* renamed from: q  reason: collision with root package name */
    x1 f1847q;

    /* renamed from: r  reason: collision with root package name */
    final AtomicInteger f1848r;

    /* renamed from: s  reason: collision with root package name */
    c.a<Void> f1849s;

    /* renamed from: t  reason: collision with root package name */
    final Map<x1, b5.a<Void>> f1850t;

    /* renamed from: u  reason: collision with root package name */
    final d f1851u;

    /* renamed from: v  reason: collision with root package name */
    final e f1852v;

    /* renamed from: w  reason: collision with root package name */
    final y.a f1853w;

    /* renamed from: x  reason: collision with root package name */
    final androidx.camera.core.impl.m0 f1854x;

    /* renamed from: y  reason: collision with root package name */
    final Set<w1> f1855y;

    /* renamed from: z  reason: collision with root package name */
    private m2 f1856z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x1 f1857a;

        a(x1 x1Var) {
            this.f1857a = x1Var;
        }

        @Override // b0.c
        public void b(Throwable th) {
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r22) {
            CameraDevice cameraDevice;
            h0.this.f1850t.remove(this.f1857a);
            int i10 = c.f1860a[h0.this.f1839i.ordinal()];
            if (i10 != 3) {
                if (i10 != 7) {
                    if (i10 != 8) {
                        return;
                    }
                } else if (h0.this.f1846p == 0) {
                    return;
                }
            }
            if (!h0.this.Q() || (cameraDevice = h0.this.f1845o) == null) {
                return;
            }
            androidx.camera.camera2.internal.compat.a.a(cameraDevice);
            h0.this.f1845o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements b0.c<Void> {
        b() {
        }

        @Override // b0.c
        public void b(Throwable th) {
            if (th instanceof x0.a) {
                androidx.camera.core.impl.h2 J = h0.this.J(((x0.a) th).a());
                if (J != null) {
                    h0.this.j0(J);
                }
            } else if (th instanceof CancellationException) {
                h0.this.H("Unable to configure camera cancelled");
            } else {
                g gVar = h0.this.f1839i;
                g gVar2 = g.OPENED;
                if (gVar == gVar2) {
                    h0.this.q0(gVar2, r.a.b(4, th));
                }
                if (th instanceof CameraAccessException) {
                    h0 h0Var = h0.this;
                    h0Var.H("Unable to configure camera due to " + th.getMessage());
                } else if (th instanceof TimeoutException) {
                    x.r0.c("Camera2CameraImpl", "Unable to configure camera " + h0.this.f1844n.b() + ", timeout!");
                }
            }
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r22) {
            if (h0.this.f1853w.a() == 2 && h0.this.f1839i == g.OPENED) {
                h0.this.p0(g.CONFIGURED);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1860a;

        static {
            int[] iArr = new int[g.values().length];
            f1860a = iArr;
            try {
                iArr[g.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1860a[g.PENDING_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1860a[g.CLOSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1860a[g.OPENED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1860a[g.CONFIGURED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1860a[g.OPENING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1860a[g.REOPENING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1860a[g.RELEASING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1860a[g.RELEASED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class d extends CameraManager.AvailabilityCallback implements m0.c {

        /* renamed from: a  reason: collision with root package name */
        private final String f1861a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f1862b = true;

        d(String str) {
            this.f1861a = str;
        }

        @Override // androidx.camera.core.impl.m0.c
        public void a() {
            if (h0.this.f1839i == g.PENDING_OPEN) {
                h0.this.x0(false);
            }
        }

        boolean b() {
            return this.f1862b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f1861a.equals(str)) {
                this.f1862b = true;
                if (h0.this.f1839i == g.PENDING_OPEN) {
                    h0.this.x0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f1861a.equals(str)) {
                this.f1862b = false;
            }
        }
    }

    /* loaded from: classes.dex */
    final class e implements m0.b {
        e() {
        }

        @Override // androidx.camera.core.impl.m0.b
        public void a() {
            if (h0.this.f1839i == g.OPENED) {
                h0.this.h0();
            }
        }
    }

    /* loaded from: classes.dex */
    final class f implements b0.c {
        f() {
        }

        @Override // androidx.camera.core.impl.b0.c
        public void a() {
            h0.this.y0();
        }

        @Override // androidx.camera.core.impl.b0.c
        public void b(List<androidx.camera.core.impl.q0> list) {
            h0.this.s0((List) w0.h.k(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum g {
        INITIALIZED,
        PENDING_OPEN,
        OPENING,
        OPENED,
        CONFIGURED,
        CLOSING,
        REOPENING,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class h extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f1866a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f1867b;

        /* renamed from: c  reason: collision with root package name */
        private b f1868c;

        /* renamed from: d  reason: collision with root package name */
        ScheduledFuture<?> f1869d;

        /* renamed from: e  reason: collision with root package name */
        private final a f1870e = new a();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a {

            /* renamed from: a  reason: collision with root package name */
            private long f1872a = -1;

            a() {
            }

            boolean a() {
                if (b() >= ((long) d())) {
                    e();
                    return false;
                }
                return true;
            }

            long b() {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (this.f1872a == -1) {
                    this.f1872a = uptimeMillis;
                }
                return uptimeMillis - this.f1872a;
            }

            int c() {
                if (h.this.f()) {
                    long b10 = b();
                    if (b10 <= 120000) {
                        return 1000;
                    }
                    return b10 <= 300000 ? 2000 : 4000;
                }
                return 700;
            }

            int d() {
                if (h.this.f()) {
                    return 1800000;
                }
                return ModuleDescriptor.MODULE_VERSION;
            }

            void e() {
                this.f1872a = -1L;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            private Executor f1874e;

            /* renamed from: f  reason: collision with root package name */
            private boolean f1875f = false;

            b(Executor executor) {
                this.f1874e = executor;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void c() {
                if (this.f1875f) {
                    return;
                }
                w0.h.m(h0.this.f1839i == g.REOPENING);
                if (h.this.f()) {
                    h0.this.w0(true);
                } else {
                    h0.this.x0(true);
                }
            }

            void b() {
                this.f1875f = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f1874e.execute(new Runnable() { // from class: androidx.camera.camera2.internal.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        h0.h.b.this.c();
                    }
                });
            }
        }

        h(Executor executor, ScheduledExecutorService scheduledExecutorService) {
            this.f1866a = executor;
            this.f1867b = scheduledExecutorService;
        }

        private void b(CameraDevice cameraDevice, int i10) {
            boolean z9 = h0.this.f1839i == g.OPENING || h0.this.f1839i == g.OPENED || h0.this.f1839i == g.CONFIGURED || h0.this.f1839i == g.REOPENING;
            w0.h.n(z9, "Attempt to handle open error from non open state: " + h0.this.f1839i);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                x.r0.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), h0.L(i10)));
                c(i10);
                return;
            }
            x.r0.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + h0.L(i10) + " closing camera.");
            h0.this.q0(g.CLOSING, r.a.a(i10 == 3 ? 5 : 6));
            h0.this.D(false);
        }

        private void c(int i10) {
            int i11 = 1;
            w0.h.n(h0.this.f1846p != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            h0.this.q0(g.REOPENING, r.a.a(i11));
            h0.this.D(false);
        }

        boolean a() {
            if (this.f1869d != null) {
                h0 h0Var = h0.this;
                h0Var.H("Cancelling scheduled re-open: " + this.f1868c);
                this.f1868c.b();
                this.f1868c = null;
                this.f1869d.cancel(false);
                this.f1869d = null;
                return true;
            }
            return false;
        }

        void d() {
            this.f1870e.e();
        }

        void e() {
            w0.h.m(this.f1868c == null);
            w0.h.m(this.f1869d == null);
            if (!this.f1870e.a()) {
                x.r0.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f1870e.d() + "ms without success.");
                h0.this.r0(g.PENDING_OPEN, null, false);
                return;
            }
            this.f1868c = new b(this.f1866a);
            h0 h0Var = h0.this;
            h0Var.H("Attempting camera re-open in " + this.f1870e.c() + "ms: " + this.f1868c + " activeResuming = " + h0.this.G);
            this.f1869d = this.f1867b.schedule(this.f1868c, (long) this.f1870e.c(), TimeUnit.MILLISECONDS);
        }

        boolean f() {
            int i10;
            h0 h0Var = h0.this;
            return h0Var.G && ((i10 = h0Var.f1846p) == 1 || i10 == 2);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            h0.this.H("CameraDevice.onClosed()");
            boolean z9 = h0.this.f1845o == null;
            w0.h.n(z9, "Unexpected onClose callback on camera device: " + cameraDevice);
            int i10 = c.f1860a[h0.this.f1839i.ordinal()];
            if (i10 != 3) {
                if (i10 == 7) {
                    h0 h0Var = h0.this;
                    if (h0Var.f1846p == 0) {
                        h0Var.x0(false);
                        return;
                    }
                    h0Var.H("Camera closed due to error: " + h0.L(h0.this.f1846p));
                    e();
                    return;
                } else if (i10 != 8) {
                    throw new IllegalStateException("Camera closed while in state: " + h0.this.f1839i);
                }
            }
            w0.h.m(h0.this.Q());
            h0.this.K();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            h0.this.H("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            h0 h0Var = h0.this;
            h0Var.f1845o = cameraDevice;
            h0Var.f1846p = i10;
            switch (c.f1860a[h0Var.f1839i.ordinal()]) {
                case 3:
                case 8:
                    x.r0.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), h0.L(i10), h0.this.f1839i.name()));
                    h0.this.D(false);
                    return;
                case 4:
                case 5:
                case 6:
                case 7:
                    x.r0.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), h0.L(i10), h0.this.f1839i.name()));
                    b(cameraDevice, i10);
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: " + h0.this.f1839i);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            h0.this.H("CameraDevice.onOpened()");
            h0 h0Var = h0.this;
            h0Var.f1845o = cameraDevice;
            h0Var.f1846p = 0;
            d();
            int i10 = c.f1860a[h0.this.f1839i.ordinal()];
            if (i10 != 3) {
                if (i10 == 6 || i10 == 7) {
                    h0.this.p0(g.OPENED);
                    androidx.camera.core.impl.m0 m0Var = h0.this.f1854x;
                    String id = cameraDevice.getId();
                    h0 h0Var2 = h0.this;
                    if (m0Var.i(id, h0Var2.f1853w.c(h0Var2.f1845o.getId()))) {
                        h0.this.h0();
                        return;
                    }
                    return;
                } else if (i10 != 8) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + h0.this.f1839i);
                }
            }
            w0.h.m(h0.this.Q());
            h0.this.f1845o.close();
            h0.this.f1845o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class i {
        static i a(String str, Class<?> cls, androidx.camera.core.impl.h2 h2Var, androidx.camera.core.impl.u2<?> u2Var, Size size) {
            return new androidx.camera.camera2.internal.b(str, cls, h2Var, u2Var, size);
        }

        static i b(androidx.camera.core.w wVar) {
            return a(h0.N(wVar), wVar.getClass(), wVar.t(), wVar.j(), wVar.f());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract androidx.camera.core.impl.h2 c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Size d();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract androidx.camera.core.impl.u2<?> e();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String f();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Class<?> g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(androidx.camera.camera2.internal.compat.x0 x0Var, String str, l0 l0Var, y.a aVar, androidx.camera.core.impl.m0 m0Var, Executor executor, Handler handler, b2 b2Var) {
        androidx.camera.core.impl.r1<h0.a> r1Var = new androidx.camera.core.impl.r1<>();
        this.f1840j = r1Var;
        this.f1846p = 0;
        this.f1848r = new AtomicInteger(0);
        this.f1850t = new LinkedHashMap();
        this.f1855y = new HashSet();
        this.C = new HashSet();
        this.D = androidx.camera.core.impl.a0.a();
        this.E = new Object();
        this.G = false;
        this.f1836f = x0Var;
        this.f1853w = aVar;
        this.f1854x = m0Var;
        ScheduledExecutorService e10 = a0.a.e(handler);
        this.f1838h = e10;
        Executor f10 = a0.a.f(executor);
        this.f1837g = f10;
        this.f1843m = new h(f10, e10);
        this.f1835e = new androidx.camera.core.impl.s2(str);
        r1Var.a(h0.a.CLOSED);
        o1 o1Var = new o1(m0Var);
        this.f1841k = o1Var;
        z1 z1Var = new z1(f10);
        this.A = z1Var;
        this.H = b2Var;
        try {
            androidx.camera.camera2.internal.compat.f0 c10 = x0Var.c(str);
            this.I = c10;
            s sVar = new s(c10, e10, f10, new f(), l0Var.j());
            this.f1842l = sVar;
            this.f1844n = l0Var;
            l0Var.q(sVar);
            l0Var.t(o1Var.a());
            this.J = s.b.a(c10);
            this.f1847q = d0();
            this.B = new i3.a(f10, e10, handler, z1Var, l0Var.j(), t.l.b());
            d dVar = new d(str);
            this.f1851u = dVar;
            e eVar = new e();
            this.f1852v = eVar;
            m0Var.g(this, f10, eVar, dVar);
            x0Var.g(f10, dVar);
        } catch (androidx.camera.camera2.internal.compat.j e11) {
            throw p1.a(e11);
        }
    }

    private void A() {
        m2 m2Var = this.f1856z;
        if (m2Var != null) {
            String M = M(m2Var);
            this.f1835e.r(M, this.f1856z.g(), this.f1856z.h());
            this.f1835e.q(M, this.f1856z.g(), this.f1856z.h());
        }
    }

    private void B() {
        androidx.camera.core.impl.h2 b10 = this.f1835e.f().b();
        androidx.camera.core.impl.q0 h10 = b10.h();
        int size = h10.f().size();
        int size2 = b10.k().size();
        if (b10.k().isEmpty()) {
            return;
        }
        if (h10.f().isEmpty()) {
            if (this.f1856z == null) {
                this.f1856z = new m2(this.f1844n.n(), this.H, new m2.c() { // from class: androidx.camera.camera2.internal.x
                    @Override // androidx.camera.camera2.internal.m2.c
                    public final void a() {
                        h0.this.R();
                    }
                });
            }
            A();
        } else if ((size2 == 1 && size == 1) || size >= 2) {
            m0();
        } else {
            x.r0.a("Camera2CameraImpl", "mMeteringRepeating is ATTACHED, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
        }
    }

    private boolean C(q0.a aVar) {
        String str;
        if (aVar.m().isEmpty()) {
            for (androidx.camera.core.impl.h2 h2Var : this.f1835e.e()) {
                List<androidx.camera.core.impl.x0> f10 = h2Var.h().f();
                if (!f10.isEmpty()) {
                    for (androidx.camera.core.impl.x0 x0Var : f10) {
                        aVar.f(x0Var);
                    }
                }
            }
            if (!aVar.m().isEmpty()) {
                return true;
            }
            str = "Unable to find a repeating surface to attach to CaptureConfig";
        } else {
            str = "The capture config builder already has surface inside.";
        }
        x.r0.k("Camera2CameraImpl", str);
        return false;
    }

    private void E() {
        H("Closing camera.");
        int i10 = c.f1860a[this.f1839i.ordinal()];
        if (i10 == 2) {
            w0.h.m(this.f1845o == null);
            p0(g.INITIALIZED);
        } else if (i10 == 4 || i10 == 5) {
            p0(g.CLOSING);
            D(false);
        } else if (i10 != 6 && i10 != 7) {
            H("close() ignored due to being in state: " + this.f1839i);
        } else {
            boolean a10 = this.f1843m.a();
            p0(g.CLOSING);
            if (a10) {
                w0.h.m(Q());
                K();
            }
        }
    }

    private void F(boolean z9) {
        final w1 w1Var = new w1(this.J);
        this.f1855y.add(w1Var);
        n0(z9);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final Runnable runnable = new Runnable() { // from class: androidx.camera.camera2.internal.g0
            @Override // java.lang.Runnable
            public final void run() {
                h0.T(surface, surfaceTexture);
            }
        };
        h2.b bVar = new h2.b();
        final androidx.camera.core.impl.p1 p1Var = new androidx.camera.core.impl.p1(surface);
        bVar.h(p1Var);
        bVar.t(1);
        H("Start configAndClose.");
        w1Var.g(bVar.o(), (CameraDevice) w0.h.k(this.f1845o), this.B.a()).g(new Runnable() { // from class: androidx.camera.camera2.internal.w
            @Override // java.lang.Runnable
            public final void run() {
                h0.this.U(w1Var, p1Var, runnable);
            }
        }, this.f1837g);
    }

    private CameraDevice.StateCallback G() {
        ArrayList arrayList = new ArrayList(this.f1835e.f().b().b());
        arrayList.add(this.A.c());
        arrayList.add(this.f1843m);
        return m1.a(arrayList);
    }

    private void I(String str, Throwable th) {
        x.r0.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    static String L(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    static String M(m2 m2Var) {
        return m2Var.e() + m2Var.hashCode();
    }

    static String N(androidx.camera.core.w wVar) {
        return wVar.o() + wVar.hashCode();
    }

    private boolean O() {
        return ((l0) n()).p() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() {
        if (P()) {
            o0(M(this.f1856z), this.f1856z.g(), this.f1856z.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(List list) {
        try {
            u0(list);
        } finally {
            this.f1842l.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(c.a aVar) {
        Boolean valueOf;
        m2 m2Var = this.f1856z;
        if (m2Var == null) {
            valueOf = Boolean.FALSE;
        } else {
            valueOf = Boolean.valueOf(this.f1835e.l(M(m2Var)));
        }
        aVar.c(valueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object X(final c.a aVar) {
        try {
            this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.y
                @Override // java.lang.Runnable
                public final void run() {
                    h0.this.W(aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(String str, androidx.camera.core.impl.h2 h2Var, androidx.camera.core.impl.u2 u2Var) {
        H("Use case " + str + " ACTIVE");
        this.f1835e.q(str, h2Var, u2Var);
        this.f1835e.u(str, h2Var, u2Var);
        y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(String str) {
        H("Use case " + str + " INACTIVE");
        this.f1835e.t(str);
        y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a0(h2.c cVar, androidx.camera.core.impl.h2 h2Var) {
        cVar.a(h2Var, h2.f.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(String str, androidx.camera.core.impl.h2 h2Var, androidx.camera.core.impl.u2 u2Var) {
        H("Use case " + str + " RESET");
        this.f1835e.u(str, h2Var, u2Var);
        B();
        n0(false);
        y0();
        if (this.f1839i == g.OPENED) {
            h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(boolean z9) {
        this.G = z9;
        if (z9 && this.f1839i == g.PENDING_OPEN) {
            w0(false);
        }
    }

    private x1 d0() {
        synchronized (this.E) {
            if (this.F == null) {
                return new w1(this.J);
            }
            return new s2(this.F, this.f1844n, this.J, this.f1837g, this.f1838h);
        }
    }

    private void e0(List<androidx.camera.core.w> list) {
        for (androidx.camera.core.w wVar : list) {
            String N = N(wVar);
            if (!this.C.contains(N)) {
                this.C.add(N);
                wVar.J();
                wVar.H();
            }
        }
    }

    private void f0(List<androidx.camera.core.w> list) {
        for (androidx.camera.core.w wVar : list) {
            String N = N(wVar);
            if (this.C.contains(N)) {
                wVar.K();
                this.C.remove(N);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private void g0(boolean z9) {
        if (!z9) {
            this.f1843m.d();
        }
        this.f1843m.a();
        H("Opening camera.");
        p0(g.OPENING);
        try {
            this.f1836f.f(this.f1844n.b(), this.f1837g, G());
        } catch (androidx.camera.camera2.internal.compat.j e10) {
            H("Unable to open camera due to " + e10.getMessage());
            if (e10.d() != 10001) {
                return;
            }
            q0(g.INITIALIZED, r.a.b(7, e10));
        } catch (SecurityException e11) {
            H("Unable to open camera due to " + e11.getMessage());
            p0(g.REOPENING);
            this.f1843m.e();
        }
    }

    private void i0() {
        int i10 = c.f1860a[this.f1839i.ordinal()];
        if (i10 == 1 || i10 == 2) {
            w0(false);
        } else if (i10 != 3) {
            H("open() ignored due to being in state: " + this.f1839i);
        } else {
            p0(g.REOPENING);
            if (Q() || this.f1846p != 0) {
                return;
            }
            w0.h.n(this.f1845o != null, "Camera Device should be open if session close is not complete");
            p0(g.OPENED);
            h0();
        }
    }

    private void m0() {
        if (this.f1856z != null) {
            androidx.camera.core.impl.s2 s2Var = this.f1835e;
            s2Var.s(this.f1856z.e() + this.f1856z.hashCode());
            androidx.camera.core.impl.s2 s2Var2 = this.f1835e;
            s2Var2.t(this.f1856z.e() + this.f1856z.hashCode());
            this.f1856z.c();
            this.f1856z = null;
        }
    }

    private void o0(final String str, final androidx.camera.core.impl.h2 h2Var, final androidx.camera.core.impl.u2<?> u2Var) {
        this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.d0
            @Override // java.lang.Runnable
            public final void run() {
                h0.this.b0(str, h2Var, u2Var);
            }
        });
    }

    private Collection<i> t0(Collection<androidx.camera.core.w> collection) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.w wVar : collection) {
            arrayList.add(i.b(wVar));
        }
        return arrayList;
    }

    private void u0(Collection<i> collection) {
        Size d10;
        boolean isEmpty = this.f1835e.g().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (i iVar : collection) {
            if (!this.f1835e.l(iVar.f())) {
                this.f1835e.r(iVar.f(), iVar.c(), iVar.e());
                arrayList.add(iVar.f());
                if (iVar.g() == androidx.camera.core.s.class && (d10 = iVar.d()) != null) {
                    rational = new Rational(d10.getWidth(), d10.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        H("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (isEmpty) {
            this.f1842l.Y(true);
            this.f1842l.I();
        }
        B();
        z0();
        y0();
        n0(false);
        if (this.f1839i == g.OPENED) {
            h0();
        } else {
            i0();
        }
        if (rational != null) {
            this.f1842l.Z(rational);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v0 */
    public void V(Collection<i> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z9 = false;
        for (i iVar : collection) {
            if (this.f1835e.l(iVar.f())) {
                this.f1835e.p(iVar.f());
                arrayList.add(iVar.f());
                if (iVar.g() == androidx.camera.core.s.class) {
                    z9 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        H("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z9) {
            this.f1842l.Z(null);
        }
        B();
        if (this.f1835e.h().isEmpty()) {
            this.f1842l.b0(false);
        } else {
            z0();
        }
        if (this.f1835e.g().isEmpty()) {
            this.f1842l.v();
            n0(false);
            this.f1842l.Y(false);
            this.f1847q = d0();
            E();
            return;
        }
        y0();
        n0(false);
        if (this.f1839i == g.OPENED) {
            h0();
        }
    }

    private void z0() {
        boolean z9 = false;
        for (androidx.camera.core.impl.u2<?> u2Var : this.f1835e.h()) {
            z9 |= u2Var.t(false);
        }
        this.f1842l.b0(z9);
    }

    void D(boolean z9) {
        boolean z10 = this.f1839i == g.CLOSING || this.f1839i == g.RELEASING || (this.f1839i == g.REOPENING && this.f1846p != 0);
        w0.h.n(z10, "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f1839i + " (error: " + L(this.f1846p) + ")");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 23 || i10 >= 29 || !O() || this.f1846p != 0) {
            n0(z9);
        } else {
            F(z9);
        }
        this.f1847q.a();
    }

    void H(String str) {
        I(str, null);
    }

    androidx.camera.core.impl.h2 J(androidx.camera.core.impl.x0 x0Var) {
        for (androidx.camera.core.impl.h2 h2Var : this.f1835e.g()) {
            if (h2Var.k().contains(x0Var)) {
                return h2Var;
            }
        }
        return null;
    }

    void K() {
        w0.h.m(this.f1839i == g.RELEASING || this.f1839i == g.CLOSING);
        w0.h.m(this.f1850t.isEmpty());
        this.f1845o = null;
        if (this.f1839i == g.CLOSING) {
            p0(g.INITIALIZED);
            return;
        }
        this.f1836f.h(this.f1851u);
        p0(g.RELEASED);
        c.a<Void> aVar = this.f1849s;
        if (aVar != null) {
            aVar.c(null);
            this.f1849s = null;
        }
    }

    boolean P() {
        try {
            return ((Boolean) androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.v
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar) {
                    Object X;
                    X = h0.this.X(aVar);
                    return X;
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    boolean Q() {
        return this.f1850t.isEmpty() && this.f1855y.isEmpty();
    }

    @Override // androidx.camera.core.impl.h0, x.i
    public /* synthetic */ x.p a() {
        return androidx.camera.core.impl.g0.b(this);
    }

    @Override // androidx.camera.core.w.d
    public void b(androidx.camera.core.w wVar) {
        w0.h.k(wVar);
        final String N = N(wVar);
        final androidx.camera.core.impl.h2 t9 = wVar.t();
        final androidx.camera.core.impl.u2<?> j10 = wVar.j();
        this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.b0
            @Override // java.lang.Runnable
            public final void run() {
                h0.this.Y(N, t9, j10);
            }
        });
    }

    @Override // x.i
    public /* synthetic */ x.j c() {
        return androidx.camera.core.impl.g0.a(this);
    }

    @Override // androidx.camera.core.impl.h0
    public /* synthetic */ boolean d() {
        return androidx.camera.core.impl.g0.e(this);
    }

    @Override // androidx.camera.core.w.d
    public void e(androidx.camera.core.w wVar) {
        w0.h.k(wVar);
        o0(N(wVar), wVar.t(), wVar.j());
    }

    @Override // androidx.camera.core.impl.h0
    public void f(androidx.camera.core.impl.w wVar) {
        if (wVar == null) {
            wVar = androidx.camera.core.impl.a0.a();
        }
        androidx.camera.core.impl.i2 Q = wVar.Q(null);
        this.D = wVar;
        synchronized (this.E) {
            this.F = Q;
        }
    }

    @Override // androidx.camera.core.w.d
    public void g(androidx.camera.core.w wVar) {
        w0.h.k(wVar);
        final String N = N(wVar);
        this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.z
            @Override // java.lang.Runnable
            public final void run() {
                h0.this.Z(N);
            }
        });
    }

    @Override // androidx.camera.core.impl.h0
    public androidx.camera.core.impl.b0 h() {
        return this.f1842l;
    }

    void h0() {
        w0.h.m(this.f1839i == g.OPENED);
        h2.g f10 = this.f1835e.f();
        if (!f10.e()) {
            H("Unable to create capture session due to conflicting configurations");
        } else if (this.f1854x.i(this.f1845o.getId(), this.f1853w.c(this.f1845o.getId()))) {
            HashMap hashMap = new HashMap();
            t2.m(this.f1835e.g(), this.f1835e.h(), hashMap);
            this.f1847q.h(hashMap);
            b0.f.b(this.f1847q.g(f10.b(), (CameraDevice) w0.h.k(this.f1845o), this.B.a()), new b(), this.f1837g);
        } else {
            H("Unable to create capture session in camera operating mode = " + this.f1853w.a());
        }
    }

    @Override // androidx.camera.core.impl.h0
    public androidx.camera.core.impl.w i() {
        return this.D;
    }

    @Override // androidx.camera.core.impl.h0
    public void j(final boolean z9) {
        this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.a0
            @Override // java.lang.Runnable
            public final void run() {
                h0.this.c0(z9);
            }
        });
    }

    void j0(final androidx.camera.core.impl.h2 h2Var) {
        ScheduledExecutorService d10 = a0.a.d();
        List<h2.c> c10 = h2Var.c();
        if (c10.isEmpty()) {
            return;
        }
        final h2.c cVar = c10.get(0);
        I("Posting surface closed", new Throwable());
        d10.execute(new Runnable() { // from class: androidx.camera.camera2.internal.c0
            @Override // java.lang.Runnable
            public final void run() {
                h0.a0(h2.c.this, h2Var);
            }
        });
    }

    @Override // androidx.camera.core.impl.h0
    public void k(Collection<androidx.camera.core.w> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f1842l.I();
        e0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(t0(arrayList));
        try {
            this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.f0
                @Override // java.lang.Runnable
                public final void run() {
                    h0.this.S(arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            I("Unable to attach use cases.", e10);
            this.f1842l.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k0 */
    public void U(w1 w1Var, androidx.camera.core.impl.x0 x0Var, Runnable runnable) {
        this.f1855y.remove(w1Var);
        b5.a<Void> l02 = l0(w1Var, false);
        x0Var.d();
        b0.f.n(Arrays.asList(l02, x0Var.k())).g(runnable, a0.a.a());
    }

    @Override // androidx.camera.core.impl.h0
    public void l(Collection<androidx.camera.core.w> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(t0(arrayList));
        f0(new ArrayList(arrayList));
        this.f1837g.execute(new Runnable() { // from class: androidx.camera.camera2.internal.e0
            @Override // java.lang.Runnable
            public final void run() {
                h0.this.V(arrayList2);
            }
        });
    }

    b5.a<Void> l0(x1 x1Var, boolean z9) {
        x1Var.close();
        b5.a<Void> b10 = x1Var.b(z9);
        H("Releasing session in state " + this.f1839i.name());
        this.f1850t.put(x1Var, b10);
        b0.f.b(b10, new a(x1Var), a0.a.a());
        return b10;
    }

    @Override // androidx.camera.core.impl.h0
    public /* synthetic */ boolean m() {
        return androidx.camera.core.impl.g0.d(this);
    }

    @Override // androidx.camera.core.impl.h0
    public androidx.camera.core.impl.f0 n() {
        return this.f1844n;
    }

    void n0(boolean z9) {
        w0.h.m(this.f1847q != null);
        H("Resetting Capture Session");
        x1 x1Var = this.f1847q;
        androidx.camera.core.impl.h2 e10 = x1Var.e();
        List<androidx.camera.core.impl.q0> c10 = x1Var.c();
        x1 d02 = d0();
        this.f1847q = d02;
        d02.f(e10);
        this.f1847q.d(c10);
        l0(x1Var, z9);
    }

    void p0(g gVar) {
        q0(gVar, null);
    }

    void q0(g gVar, r.a aVar) {
        r0(gVar, aVar, true);
    }

    void r0(g gVar, r.a aVar, boolean z9) {
        h0.a aVar2;
        H("Transitioning camera internal state: " + this.f1839i + " --> " + gVar);
        this.f1839i = gVar;
        switch (c.f1860a[gVar.ordinal()]) {
            case 1:
                aVar2 = h0.a.CLOSED;
                break;
            case 2:
                aVar2 = h0.a.PENDING_OPEN;
                break;
            case 3:
                aVar2 = h0.a.CLOSING;
                break;
            case 4:
                aVar2 = h0.a.OPEN;
                break;
            case 5:
                aVar2 = h0.a.CONFIGURED;
                break;
            case 6:
            case 7:
                aVar2 = h0.a.OPENING;
                break;
            case 8:
                aVar2 = h0.a.RELEASING;
                break;
            case 9:
                aVar2 = h0.a.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + gVar);
        }
        this.f1854x.e(this, aVar2, z9);
        this.f1840j.a(aVar2);
        this.f1841k.c(aVar2, aVar);
    }

    void s0(List<androidx.camera.core.impl.q0> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.q0 q0Var : list) {
            q0.a k10 = q0.a.k(q0Var);
            if (q0Var.h() == 5 && q0Var.c() != null) {
                k10.o(q0Var.c());
            }
            if (!q0Var.f().isEmpty() || !q0Var.i() || C(k10)) {
                arrayList.add(k10.h());
            }
        }
        H("Issue capture request");
        this.f1847q.d(arrayList);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f1844n.b());
    }

    void w0(boolean z9) {
        H("Attempting to force open the camera.");
        if (this.f1854x.h(this)) {
            g0(z9);
            return;
        }
        H("No cameras available. Waiting for available camera before opening camera.");
        p0(g.PENDING_OPEN);
    }

    void x0(boolean z9) {
        H("Attempting to open the camera.");
        if (this.f1851u.b() && this.f1854x.h(this)) {
            g0(z9);
            return;
        }
        H("No cameras available. Waiting for available camera before opening camera.");
        p0(g.PENDING_OPEN);
    }

    void y0() {
        h2.g d10 = this.f1835e.d();
        if (!d10.e()) {
            this.f1842l.X();
            this.f1847q.f(this.f1842l.z());
            return;
        }
        this.f1842l.a0(d10.b().l());
        d10.a(this.f1842l.z());
        this.f1847q.f(d10.b());
    }
}
