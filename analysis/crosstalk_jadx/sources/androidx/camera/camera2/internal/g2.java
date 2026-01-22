package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Rational;
import androidx.camera.camera2.internal.s;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.q0;
import androidx.concurrent.futures.c;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import r.a;
import x.j;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g2 {

    /* renamed from: v  reason: collision with root package name */
    private static final MeteringRectangle[] f1806v = new MeteringRectangle[0];

    /* renamed from: a  reason: collision with root package name */
    private final s f1807a;

    /* renamed from: b  reason: collision with root package name */
    final Executor f1808b;

    /* renamed from: c  reason: collision with root package name */
    private final ScheduledExecutorService f1809c;

    /* renamed from: f  reason: collision with root package name */
    private final u.l f1812f;

    /* renamed from: i  reason: collision with root package name */
    private ScheduledFuture<?> f1815i;

    /* renamed from: j  reason: collision with root package name */
    private ScheduledFuture<?> f1816j;

    /* renamed from: q  reason: collision with root package name */
    private MeteringRectangle[] f1823q;

    /* renamed from: r  reason: collision with root package name */
    private MeteringRectangle[] f1824r;

    /* renamed from: s  reason: collision with root package name */
    private MeteringRectangle[] f1825s;

    /* renamed from: t  reason: collision with root package name */
    c.a<Object> f1826t;

    /* renamed from: u  reason: collision with root package name */
    c.a<Void> f1827u;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f1810d = false;

    /* renamed from: e  reason: collision with root package name */
    private volatile Rational f1811e = null;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1813g = false;

    /* renamed from: h  reason: collision with root package name */
    Integer f1814h = 0;

    /* renamed from: k  reason: collision with root package name */
    long f1817k = 0;

    /* renamed from: l  reason: collision with root package name */
    boolean f1818l = false;

    /* renamed from: m  reason: collision with root package name */
    boolean f1819m = false;

    /* renamed from: n  reason: collision with root package name */
    private int f1820n = 1;

    /* renamed from: o  reason: collision with root package name */
    private s.c f1821o = null;

    /* renamed from: p  reason: collision with root package name */
    private s.c f1822p = null;

    /* loaded from: classes.dex */
    class a extends androidx.camera.core.impl.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f1828a;

        a(c.a aVar) {
            this.f1828a = aVar;
        }

        @Override // androidx.camera.core.impl.k
        public void a() {
            c.a aVar = this.f1828a;
            if (aVar != null) {
                aVar.f(new j.a("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.k
        public void b(androidx.camera.core.impl.t tVar) {
            c.a aVar = this.f1828a;
            if (aVar != null) {
                aVar.c(tVar);
            }
        }

        @Override // androidx.camera.core.impl.k
        public void c(androidx.camera.core.impl.m mVar) {
            c.a aVar = this.f1828a;
            if (aVar != null) {
                aVar.f(new b0.b(mVar));
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.camera.core.impl.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f1830a;

        b(c.a aVar) {
            this.f1830a = aVar;
        }

        @Override // androidx.camera.core.impl.k
        public void a() {
            c.a aVar = this.f1830a;
            if (aVar != null) {
                aVar.f(new j.a("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.k
        public void b(androidx.camera.core.impl.t tVar) {
            c.a aVar = this.f1830a;
            if (aVar != null) {
                aVar.c(null);
            }
        }

        @Override // androidx.camera.core.impl.k
        public void c(androidx.camera.core.impl.m mVar) {
            c.a aVar = this.f1830a;
            if (aVar != null) {
                aVar.f(new b0.b(mVar));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g2(s sVar, ScheduledExecutorService scheduledExecutorService, Executor executor, androidx.camera.core.impl.b2 b2Var) {
        MeteringRectangle[] meteringRectangleArr = f1806v;
        this.f1823q = meteringRectangleArr;
        this.f1824r = meteringRectangleArr;
        this.f1825s = meteringRectangleArr;
        this.f1826t = null;
        this.f1827u = null;
        this.f1807a = sVar;
        this.f1808b = executor;
        this.f1809c = scheduledExecutorService;
        this.f1812f = new u.l(b2Var);
    }

    private void f() {
        ScheduledFuture<?> scheduledFuture = this.f1816j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f1816j = null;
        }
    }

    private void g() {
        c.a<Void> aVar = this.f1827u;
        if (aVar != null) {
            aVar.c(null);
            this.f1827u = null;
        }
    }

    private void h() {
        ScheduledFuture<?> scheduledFuture = this.f1815i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f1815i = null;
        }
    }

    private void i(String str) {
        this.f1807a.W(this.f1821o);
        c.a<Object> aVar = this.f1826t;
        if (aVar != null) {
            aVar.f(new j.a(str));
            this.f1826t = null;
        }
    }

    private void j(String str) {
        this.f1807a.W(this.f1822p);
        c.a<Void> aVar = this.f1827u;
        if (aVar != null) {
            aVar.f(new j.a(str));
            this.f1827u = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean l(int i10, long j10, TotalCaptureResult totalCaptureResult) {
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() == i10 && s.L(totalCaptureResult, j10)) {
            g();
            return true;
        }
        return false;
    }

    private boolean p() {
        return this.f1823q.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a.C0202a c0202a) {
        c0202a.e(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.f1807a.C(this.f1813g ? 1 : k())));
        MeteringRectangle[] meteringRectangleArr = this.f1823q;
        if (meteringRectangleArr.length != 0) {
            c0202a.e(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f1824r;
        if (meteringRectangleArr2.length != 0) {
            c0202a.e(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f1825s;
        if (meteringRectangleArr3.length != 0) {
            c0202a.e(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(boolean z9, boolean z10) {
        if (this.f1810d) {
            q0.a aVar = new q0.a();
            aVar.s(true);
            aVar.r(this.f1820n);
            a.C0202a c0202a = new a.C0202a();
            if (z9) {
                c0202a.e(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (Build.VERSION.SDK_INT >= 23 && z10) {
                c0202a.e(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(c0202a.c());
            this.f1807a.c0(Collections.singletonList(aVar.h()));
        }
    }

    void d(c.a<Void> aVar) {
        j("Cancelled by another cancelFocusAndMetering()");
        i("Cancelled by cancelFocusAndMetering()");
        this.f1827u = aVar;
        h();
        f();
        if (p()) {
            c(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f1806v;
        this.f1823q = meteringRectangleArr;
        this.f1824r = meteringRectangleArr;
        this.f1825s = meteringRectangleArr;
        this.f1813g = false;
        final long f02 = this.f1807a.f0();
        if (this.f1827u != null) {
            final int C = this.f1807a.C(k());
            s.c cVar = new s.c() { // from class: androidx.camera.camera2.internal.f2
                @Override // androidx.camera.camera2.internal.s.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    boolean l10;
                    l10 = g2.this.l(C, f02, totalCaptureResult);
                    return l10;
                }
            };
            this.f1822p = cVar;
            this.f1807a.t(cVar);
        }
    }

    void e() {
        d(null);
    }

    int k() {
        return this.f1820n != 3 ? 4 : 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(boolean z9) {
        if (z9 == this.f1810d) {
            return;
        }
        this.f1810d = z9;
        if (this.f1810d) {
            return;
        }
        e();
    }

    public void n(Rational rational) {
        this.f1811e = rational;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(int i10) {
        this.f1820n = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(c.a<Void> aVar) {
        if (!this.f1810d) {
            if (aVar != null) {
                aVar.f(new j.a("Camera is not active."));
                return;
            }
            return;
        }
        q0.a aVar2 = new q0.a();
        aVar2.r(this.f1820n);
        aVar2.s(true);
        a.C0202a c0202a = new a.C0202a();
        c0202a.e(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c0202a.c());
        aVar2.c(new b(aVar));
        this.f1807a.c0(Collections.singletonList(aVar2.h()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(c.a<androidx.camera.core.impl.t> aVar, boolean z9) {
        if (!this.f1810d) {
            if (aVar != null) {
                aVar.f(new j.a("Camera is not active."));
                return;
            }
            return;
        }
        q0.a aVar2 = new q0.a();
        aVar2.r(this.f1820n);
        aVar2.s(true);
        a.C0202a c0202a = new a.C0202a();
        c0202a.e(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z9) {
            c0202a.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f1807a.B(1)));
        }
        aVar2.e(c0202a.c());
        aVar2.c(new a(aVar));
        this.f1807a.c0(Collections.singletonList(aVar2.h()));
    }
}
