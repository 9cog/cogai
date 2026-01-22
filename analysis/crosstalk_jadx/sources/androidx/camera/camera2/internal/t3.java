package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.camera.camera2.internal.s;
import androidx.concurrent.futures.c;
import androidx.lifecycle.LiveData;
import java.util.concurrent.Executor;
import r.a;
import x.j;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class t3 {

    /* renamed from: a  reason: collision with root package name */
    private final s f2090a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f2091b;

    /* renamed from: c  reason: collision with root package name */
    private final u3 f2092c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.lifecycle.r<x.n1> f2093d;

    /* renamed from: e  reason: collision with root package name */
    final b f2094e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2095f = false;

    /* renamed from: g  reason: collision with root package name */
    private s.c f2096g = new a();

    /* loaded from: classes.dex */
    class a implements s.c {
        a() {
        }

        @Override // androidx.camera.camera2.internal.s.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            t3.this.f2094e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(TotalCaptureResult totalCaptureResult);

        void b(a.C0202a c0202a);

        void c(float f10, c.a<Void> aVar);

        float d();

        float e();

        void f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t3(s sVar, androidx.camera.camera2.internal.compat.f0 f0Var, Executor executor) {
        this.f2090a = sVar;
        this.f2091b = executor;
        b f10 = f(f0Var);
        this.f2094e = f10;
        u3 u3Var = new u3(f10.d(), f10.e());
        this.f2092c = u3Var;
        u3Var.h(1.0f);
        this.f2093d = new androidx.lifecycle.r<>(c0.f.f(u3Var));
        sVar.t(this.f2096g);
    }

    private static b f(androidx.camera.camera2.internal.compat.f0 f0Var) {
        return j(f0Var) ? new androidx.camera.camera2.internal.a(f0Var) : new a2(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x.n1 g(androidx.camera.camera2.internal.compat.f0 f0Var) {
        b f10 = f(f0Var);
        u3 u3Var = new u3(f10.d(), f10.e());
        u3Var.h(1.0f);
        return c0.f.f(u3Var);
    }

    private static Range<Float> h(androidx.camera.camera2.internal.compat.f0 f0Var) {
        try {
            return (Range) f0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            x.r0.l("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    static boolean j(androidx.camera.camera2.internal.compat.f0 f0Var) {
        return Build.VERSION.SDK_INT >= 30 && h(f0Var) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object l(final x.n1 n1Var, final c.a aVar) {
        this.f2091b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.p3
            @Override // java.lang.Runnable
            public final void run() {
                t3.this.k(aVar, n1Var);
            }
        });
        return "setLinearZoom";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(final x.n1 n1Var, final c.a aVar) {
        this.f2091b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.q3
            @Override // java.lang.Runnable
            public final void run() {
                t3.this.m(aVar, n1Var);
            }
        });
        return "setZoomRatio";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m(c.a<Void> aVar, x.n1 n1Var) {
        x.n1 f10;
        if (this.f2095f) {
            s(n1Var);
            this.f2094e.c(n1Var.c(), aVar);
            this.f2090a.f0();
            return;
        }
        synchronized (this.f2092c) {
            this.f2092c.h(1.0f);
            f10 = c0.f.f(this.f2092c);
        }
        s(f10);
        aVar.f(new j.a("Camera is not active."));
    }

    private void s(x.n1 n1Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f2093d.o(n1Var);
        } else {
            this.f2093d.l(n1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(a.C0202a c0202a) {
        this.f2094e.b(c0202a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<x.n1> i() {
        return this.f2093d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(boolean z9) {
        x.n1 f10;
        if (this.f2095f == z9) {
            return;
        }
        this.f2095f = z9;
        if (z9) {
            return;
        }
        synchronized (this.f2092c) {
            this.f2092c.h(1.0f);
            f10 = c0.f.f(this.f2092c);
        }
        s(f10);
        this.f2094e.f();
        this.f2090a.f0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> p(float f10) {
        final x.n1 f11;
        synchronized (this.f2092c) {
            try {
                this.f2092c.g(f10);
                f11 = c0.f.f(this.f2092c);
            } catch (IllegalArgumentException e10) {
                return b0.f.f(e10);
            }
        }
        s(f11);
        return androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.s3
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object l10;
                l10 = t3.this.l(f11, aVar);
                return l10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> q(float f10) {
        final x.n1 f11;
        synchronized (this.f2092c) {
            try {
                this.f2092c.h(f10);
                f11 = c0.f.f(this.f2092c);
            } catch (IllegalArgumentException e10) {
                return b0.f.f(e10);
            }
        }
        s(f11);
        return androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.r3
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object n10;
                n10 = t3.this.n(f11, aVar);
                return n10;
            }
        });
    }
}
