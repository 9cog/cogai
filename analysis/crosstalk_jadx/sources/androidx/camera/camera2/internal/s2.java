package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import r.a;
import w.j;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s2 implements x1 {

    /* renamed from: q  reason: collision with root package name */
    private static List<androidx.camera.core.impl.x0> f2056q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private static int f2057r = 0;

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.i2 f2058a;

    /* renamed from: b  reason: collision with root package name */
    private final l0 f2059b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f2060c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f2061d;

    /* renamed from: e  reason: collision with root package name */
    private final w1 f2062e;

    /* renamed from: g  reason: collision with root package name */
    private androidx.camera.core.impl.h2 f2064g;

    /* renamed from: h  reason: collision with root package name */
    private h1 f2065h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.camera.core.impl.h2 f2066i;

    /* renamed from: p  reason: collision with root package name */
    private int f2073p;

    /* renamed from: f  reason: collision with root package name */
    private List<androidx.camera.core.impl.x0> f2063f = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private volatile List<androidx.camera.core.impl.q0> f2068k = null;

    /* renamed from: l  reason: collision with root package name */
    volatile boolean f2069l = false;

    /* renamed from: n  reason: collision with root package name */
    private w.j f2071n = new j.a().d();

    /* renamed from: o  reason: collision with root package name */
    private w.j f2072o = new j.a().d();

    /* renamed from: j  reason: collision with root package name */
    private e f2067j = e.UNINITIALIZED;

    /* renamed from: m  reason: collision with root package name */
    private final f f2070m = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {
        a() {
        }

        @Override // b0.c
        public void b(Throwable th) {
            x.r0.d("ProcessingCaptureSession", "open session failed ", th);
            s2.this.close();
            s2.this.b(false);
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements i2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.camera.core.impl.q0 f2075a;

        b(androidx.camera.core.impl.q0 q0Var) {
            this.f2075a = q0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements i2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.camera.core.impl.q0 f2077a;

        c(androidx.camera.core.impl.q0 q0Var) {
            this.f2077a = q0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2079a;

        static {
            int[] iArr = new int[e.values().length];
            f2079a = iArr;
            try {
                iArr[e.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2079a[e.SESSION_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2079a[e.ON_CAPTURE_SESSION_STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2079a[e.ON_CAPTURE_SESSION_ENDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2079a[e.DE_INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum e {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f implements i2.a {
        f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s2(androidx.camera.core.impl.i2 i2Var, l0 l0Var, s.b bVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f2073p = 0;
        this.f2062e = new w1(bVar);
        this.f2058a = i2Var;
        this.f2059b = l0Var;
        this.f2060c = executor;
        this.f2061d = scheduledExecutorService;
        int i10 = f2057r;
        f2057r = i10 + 1;
        this.f2073p = i10;
        x.r0.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f2073p + ")");
    }

    private static void n(List<androidx.camera.core.impl.q0> list) {
        for (androidx.camera.core.impl.q0 q0Var : list) {
            for (androidx.camera.core.impl.k kVar : q0Var.b()) {
                kVar.a();
            }
        }
    }

    private static List<androidx.camera.core.impl.j2> o(List<androidx.camera.core.impl.x0> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.x0 x0Var : list) {
            w0.h.b(x0Var instanceof androidx.camera.core.impl.j2, "Surface must be SessionProcessorSurface");
            arrayList.add((androidx.camera.core.impl.j2) x0Var);
        }
        return arrayList;
    }

    private boolean p(androidx.camera.core.impl.q0 q0Var) {
        for (androidx.camera.core.impl.x0 x0Var : q0Var.f()) {
            if (Objects.equals(x0Var.g(), androidx.camera.core.s.class)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        androidx.camera.core.impl.c1.e(this.f2063f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(androidx.camera.core.impl.x0 x0Var) {
        f2056q.remove(x0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b5.a u(androidx.camera.core.impl.h2 h2Var, CameraDevice cameraDevice, i3 i3Var, List list) {
        x.r0.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + this.f2073p + ")");
        if (this.f2067j == e.DE_INITIALIZED) {
            return b0.f.f(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        androidx.camera.core.impl.y1 y1Var = null;
        if (list.contains(null)) {
            return b0.f.f(new x0.a("Surface closed", h2Var.k().get(list.indexOf(null))));
        }
        androidx.camera.core.impl.y1 y1Var2 = null;
        androidx.camera.core.impl.y1 y1Var3 = null;
        for (int i10 = 0; i10 < h2Var.k().size(); i10++) {
            androidx.camera.core.impl.x0 x0Var = h2Var.k().get(i10);
            if (Objects.equals(x0Var.g(), androidx.camera.core.s.class)) {
                y1Var = androidx.camera.core.impl.y1.a(x0Var.j().get(), new Size(x0Var.h().getWidth(), x0Var.h().getHeight()), x0Var.i());
            } else if (Objects.equals(x0Var.g(), androidx.camera.core.n.class)) {
                y1Var2 = androidx.camera.core.impl.y1.a(x0Var.j().get(), new Size(x0Var.h().getWidth(), x0Var.h().getHeight()), x0Var.i());
            } else if (Objects.equals(x0Var.g(), androidx.camera.core.f.class)) {
                y1Var3 = androidx.camera.core.impl.y1.a(x0Var.j().get(), new Size(x0Var.h().getWidth(), x0Var.h().getHeight()), x0Var.i());
            }
        }
        this.f2067j = e.SESSION_INITIALIZED;
        try {
            androidx.camera.core.impl.c1.f(this.f2063f);
            x.r0.k("ProcessingCaptureSession", "== initSession (id=" + this.f2073p + ")");
            try {
                androidx.camera.core.impl.h2 g10 = this.f2058a.g(this.f2059b, y1Var, y1Var2, y1Var3);
                this.f2066i = g10;
                g10.k().get(0).k().g(new Runnable() { // from class: androidx.camera.camera2.internal.q2
                    @Override // java.lang.Runnable
                    public final void run() {
                        s2.this.s();
                    }
                }, a0.a.a());
                for (final androidx.camera.core.impl.x0 x0Var2 : this.f2066i.k()) {
                    f2056q.add(x0Var2);
                    x0Var2.k().g(new Runnable() { // from class: androidx.camera.camera2.internal.r2
                        @Override // java.lang.Runnable
                        public final void run() {
                            s2.t(androidx.camera.core.impl.x0.this);
                        }
                    }, this.f2060c);
                }
                h2.g gVar = new h2.g();
                gVar.a(h2Var);
                gVar.c();
                gVar.a(this.f2066i);
                w0.h.b(gVar.e(), "Cannot transform the SessionConfig");
                b5.a<Void> g11 = this.f2062e.g(gVar.b(), (CameraDevice) w0.h.k(cameraDevice), i3Var);
                b0.f.b(g11, new a(), this.f2060c);
                return g11;
            } catch (Throwable th) {
                androidx.camera.core.impl.c1.e(this.f2063f);
                throw th;
            }
        } catch (x0.a e10) {
            return b0.f.f(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void v(Void r12) {
        x(this.f2062e);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        x.r0.a("ProcessingCaptureSession", "== deInitSession (id=" + this.f2073p + ")");
        this.f2058a.f();
    }

    private void y(w.j jVar, w.j jVar2) {
        a.C0202a c0202a = new a.C0202a();
        c0202a.d(jVar);
        c0202a.d(jVar2);
        this.f2058a.b(c0202a.c());
    }

    @Override // androidx.camera.camera2.internal.x1
    public void a() {
        x.r0.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f2073p + ")");
        if (this.f2068k != null) {
            for (androidx.camera.core.impl.q0 q0Var : this.f2068k) {
                for (androidx.camera.core.impl.k kVar : q0Var.b()) {
                    kVar.a();
                }
            }
            this.f2068k = null;
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public b5.a<Void> b(boolean z9) {
        x.r0.a("ProcessingCaptureSession", "release (id=" + this.f2073p + ") mProcessorState=" + this.f2067j);
        b5.a<Void> b10 = this.f2062e.b(z9);
        int i10 = d.f2079a[this.f2067j.ordinal()];
        if (i10 == 2 || i10 == 4) {
            b10.g(new Runnable() { // from class: androidx.camera.camera2.internal.n2
                @Override // java.lang.Runnable
                public final void run() {
                    s2.this.w();
                }
            }, a0.a.a());
        }
        this.f2067j = e.DE_INITIALIZED;
        return b10;
    }

    @Override // androidx.camera.camera2.internal.x1
    public List<androidx.camera.core.impl.q0> c() {
        return this.f2068k != null ? this.f2068k : Collections.emptyList();
    }

    @Override // androidx.camera.camera2.internal.x1
    public void close() {
        x.r0.a("ProcessingCaptureSession", "close (id=" + this.f2073p + ") state=" + this.f2067j);
        if (this.f2067j == e.ON_CAPTURE_SESSION_STARTED) {
            x.r0.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f2073p + ")");
            this.f2058a.e();
            h1 h1Var = this.f2065h;
            if (h1Var != null) {
                h1Var.a();
            }
            this.f2067j = e.ON_CAPTURE_SESSION_ENDED;
        }
        this.f2062e.close();
    }

    @Override // androidx.camera.camera2.internal.x1
    public void d(List<androidx.camera.core.impl.q0> list) {
        if (list.isEmpty()) {
            return;
        }
        x.r0.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f2073p + ") + state =" + this.f2067j);
        int i10 = d.f2079a[this.f2067j.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f2068k = list;
        } else if (i10 == 3) {
            for (androidx.camera.core.impl.q0 q0Var : list) {
                if (q0Var.h() == 2) {
                    q(q0Var);
                } else {
                    r(q0Var);
                }
            }
        } else if (i10 == 4 || i10 == 5) {
            x.r0.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f2067j);
            n(list);
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public androidx.camera.core.impl.h2 e() {
        return this.f2064g;
    }

    @Override // androidx.camera.camera2.internal.x1
    public void f(androidx.camera.core.impl.h2 h2Var) {
        x.r0.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f2073p + ")");
        this.f2064g = h2Var;
        if (h2Var == null) {
            return;
        }
        h1 h1Var = this.f2065h;
        if (h1Var != null) {
            h1Var.b(h2Var);
        }
        if (this.f2067j == e.ON_CAPTURE_SESSION_STARTED) {
            w.j d10 = j.a.e(h2Var.d()).d();
            this.f2071n = d10;
            y(d10, this.f2072o);
            if (p(h2Var.h())) {
                this.f2058a.j(this.f2070m);
            } else {
                this.f2058a.d();
            }
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public b5.a<Void> g(final androidx.camera.core.impl.h2 h2Var, final CameraDevice cameraDevice, final i3 i3Var) {
        boolean z9 = this.f2067j == e.UNINITIALIZED;
        w0.h.b(z9, "Invalid state state:" + this.f2067j);
        w0.h.b(h2Var.k().isEmpty() ^ true, "SessionConfig contains no surfaces");
        x.r0.a("ProcessingCaptureSession", "open (id=" + this.f2073p + ")");
        List<androidx.camera.core.impl.x0> k10 = h2Var.k();
        this.f2063f = k10;
        return b0.d.a(androidx.camera.core.impl.c1.k(k10, false, 5000L, this.f2060c, this.f2061d)).e(new b0.a() { // from class: androidx.camera.camera2.internal.o2
            @Override // b0.a
            public final b5.a apply(Object obj) {
                b5.a u9;
                u9 = s2.this.u(h2Var, cameraDevice, i3Var, (List) obj);
                return u9;
            }
        }, this.f2060c).d(new n.a() { // from class: androidx.camera.camera2.internal.p2
            @Override // n.a
            public final Object apply(Object obj) {
                Void v9;
                v9 = s2.this.v((Void) obj);
                return v9;
            }
        }, this.f2060c);
    }

    @Override // androidx.camera.camera2.internal.x1
    public void h(Map<androidx.camera.core.impl.x0, Long> map) {
    }

    void q(androidx.camera.core.impl.q0 q0Var) {
        j.a e10 = j.a.e(q0Var.e());
        androidx.camera.core.impl.t0 e11 = q0Var.e();
        t0.a<Integer> aVar = androidx.camera.core.impl.q0.f2374i;
        if (e11.b(aVar)) {
            e10.g(CaptureRequest.JPEG_ORIENTATION, (Integer) q0Var.e().a(aVar));
        }
        androidx.camera.core.impl.t0 e12 = q0Var.e();
        t0.a<Integer> aVar2 = androidx.camera.core.impl.q0.f2375j;
        if (e12.b(aVar2)) {
            e10.g(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) q0Var.e().a(aVar2)).byteValue()));
        }
        w.j d10 = e10.d();
        this.f2072o = d10;
        y(this.f2071n, d10);
        this.f2058a.c(new c(q0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void r(androidx.camera.core.impl.q0 q0Var) {
        boolean z9;
        x.r0.a("ProcessingCaptureSession", "issueTriggerRequest");
        w.j d10 = j.a.e(q0Var.e()).d();
        for (t0.a aVar : d10.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                z9 = true;
                break;
            }
            while (r1.hasNext()) {
            }
        }
        z9 = false;
        if (z9) {
            this.f2058a.i(d10, new b(q0Var));
        } else {
            n(Arrays.asList(q0Var));
        }
    }

    void x(w1 w1Var) {
        boolean z9 = this.f2067j == e.SESSION_INITIALIZED;
        w0.h.b(z9, "Invalid state state:" + this.f2067j);
        this.f2065h = new h1(w1Var, o(this.f2066i.k()));
        x.r0.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f2073p + ")");
        this.f2058a.a(this.f2065h);
        this.f2067j = e.ON_CAPTURE_SESSION_STARTED;
        androidx.camera.core.impl.h2 h2Var = this.f2064g;
        if (h2Var != null) {
            f(h2Var);
        }
        if (this.f2068k != null) {
            d(this.f2068k);
            this.f2068k = null;
        }
    }
}
