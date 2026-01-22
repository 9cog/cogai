package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import u.h;
import u.x;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h3 extends c3 {

    /* renamed from: o  reason: collision with root package name */
    private final Object f1881o;

    /* renamed from: p  reason: collision with root package name */
    private List<androidx.camera.core.impl.x0> f1882p;

    /* renamed from: q  reason: collision with root package name */
    b5.a<Void> f1883q;

    /* renamed from: r  reason: collision with root package name */
    private final u.i f1884r;

    /* renamed from: s  reason: collision with root package name */
    private final u.x f1885s;

    /* renamed from: t  reason: collision with root package name */
    private final u.h f1886t;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h3(androidx.camera.core.impl.b2 b2Var, androidx.camera.core.impl.b2 b2Var2, z1 z1Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(z1Var, executor, scheduledExecutorService, handler);
        this.f1881o = new Object();
        this.f1884r = new u.i(b2Var, b2Var2);
        this.f1885s = new u.x(b2Var);
        this.f1886t = new u.h(b2Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        N("Session call super.close()");
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(w2 w2Var) {
        super.r(w2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b5.a Q(CameraDevice cameraDevice, s.p pVar, List list) {
        return super.n(cameraDevice, pVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int R(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.j(captureRequest, captureCallback);
    }

    void N(String str) {
        x.r0.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.w2
    public void close() {
        N("Session call close()");
        this.f1885s.f();
        this.f1885s.c().g(new Runnable() { // from class: androidx.camera.camera2.internal.e3
            @Override // java.lang.Runnable
            public final void run() {
                h3.this.O();
            }
        }, b());
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.w2
    public int j(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f1885s.h(captureRequest, captureCallback, new x.c() { // from class: androidx.camera.camera2.internal.d3
            @Override // u.x.c
            public final int a(CaptureRequest captureRequest2, CameraCaptureSession.CaptureCallback captureCallback2) {
                int R;
                R = h3.this.R(captureRequest2, captureCallback2);
                return R;
            }
        });
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.i3.b
    public b5.a<List<Surface>> l(List<androidx.camera.core.impl.x0> list, long j10) {
        b5.a<List<Surface>> l10;
        synchronized (this.f1881o) {
            this.f1882p = list;
            l10 = super.l(list, j10);
        }
        return l10;
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.w2
    public b5.a<Void> m() {
        return this.f1885s.c();
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.i3.b
    public b5.a<Void> n(CameraDevice cameraDevice, s.p pVar, List<androidx.camera.core.impl.x0> list) {
        b5.a<Void> j10;
        synchronized (this.f1881o) {
            b5.a<Void> g10 = this.f1885s.g(cameraDevice, pVar, list, this.f1647b.e(), new x.b() { // from class: androidx.camera.camera2.internal.f3
                @Override // u.x.b
                public final b5.a a(CameraDevice cameraDevice2, s.p pVar2, List list2) {
                    b5.a Q;
                    Q = h3.this.Q(cameraDevice2, pVar2, list2);
                    return Q;
                }
            });
            this.f1883q = g10;
            j10 = b0.f.j(g10);
        }
        return j10;
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.w2.a
    public void p(w2 w2Var) {
        synchronized (this.f1881o) {
            this.f1884r.a(this.f1882p);
        }
        N("onClosed()");
        super.p(w2Var);
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.w2.a
    public void r(w2 w2Var) {
        N("Session onConfigured()");
        this.f1886t.c(w2Var, this.f1647b.f(), this.f1647b.d(), new h.a() { // from class: androidx.camera.camera2.internal.g3
            @Override // u.h.a
            public final void a(w2 w2Var2) {
                h3.this.P(w2Var2);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.c3, androidx.camera.camera2.internal.i3.b
    public boolean stop() {
        boolean stop;
        synchronized (this.f1881o) {
            if (C()) {
                this.f1884r.a(this.f1882p);
            } else {
                b5.a<Void> aVar = this.f1883q;
                if (aVar != null) {
                    aVar.cancel(true);
                }
            }
            stop = super.stop();
        }
        return stop;
    }
}
