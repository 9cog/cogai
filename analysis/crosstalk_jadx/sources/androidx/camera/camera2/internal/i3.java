package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.w2;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i3 {

    /* renamed from: a  reason: collision with root package name */
    private final b f1892a;

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f1893a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f1894b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f1895c;

        /* renamed from: d  reason: collision with root package name */
        private final z1 f1896d;

        /* renamed from: e  reason: collision with root package name */
        private final androidx.camera.core.impl.b2 f1897e;

        /* renamed from: f  reason: collision with root package name */
        private final androidx.camera.core.impl.b2 f1898f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f1899g;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, z1 z1Var, androidx.camera.core.impl.b2 b2Var, androidx.camera.core.impl.b2 b2Var2) {
            this.f1893a = executor;
            this.f1894b = scheduledExecutorService;
            this.f1895c = handler;
            this.f1896d = z1Var;
            this.f1897e = b2Var;
            this.f1898f = b2Var2;
            this.f1899g = new u.i(b2Var, b2Var2).b() || new u.x(b2Var).i() || new u.h(b2Var2).d();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public i3 a() {
            return new i3(this.f1899g ? new h3(this.f1897e, this.f1898f, this.f1896d, this.f1893a, this.f1894b, this.f1895c) : new c3(this.f1896d, this.f1893a, this.f1894b, this.f1895c));
        }
    }

    /* loaded from: classes.dex */
    interface b {
        Executor b();

        s.p k(int i10, List<s.f> list, w2.a aVar);

        b5.a<List<Surface>> l(List<androidx.camera.core.impl.x0> list, long j10);

        b5.a<Void> n(CameraDevice cameraDevice, s.p pVar, List<androidx.camera.core.impl.x0> list);

        boolean stop();
    }

    i3(b bVar) {
        this.f1892a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s.p a(int i10, List<s.f> list, w2.a aVar) {
        return this.f1892a.k(i10, list, aVar);
    }

    public Executor b() {
        return this.f1892a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> c(CameraDevice cameraDevice, s.p pVar, List<androidx.camera.core.impl.x0> list) {
        return this.f1892a.n(cameraDevice, pVar, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<List<Surface>> d(List<androidx.camera.core.impl.x0> list, long j10) {
        return this.f1892a.l(list, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f1892a.stop();
    }
}
