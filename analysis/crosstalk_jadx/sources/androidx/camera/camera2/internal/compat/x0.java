package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.x0;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    private final b f1750a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, f0> f1751b = new ArrayMap(4);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends CameraManager.AvailabilityCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f1752a;

        /* renamed from: b  reason: collision with root package name */
        final CameraManager.AvailabilityCallback f1753b;

        /* renamed from: c  reason: collision with root package name */
        private final Object f1754c = new Object();

        /* renamed from: d  reason: collision with root package name */
        private boolean f1755d = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f1752a = executor;
            this.f1753b = availabilityCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            i.a(this.f1753b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(String str) {
            this.f1753b.onCameraAvailable(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(String str) {
            this.f1753b.onCameraUnavailable(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void g() {
            synchronized (this.f1754c) {
                this.f1755d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f1754c) {
                if (!this.f1755d) {
                    this.f1752a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.u0
                        @Override // java.lang.Runnable
                        public final void run() {
                            x0.a.this.d();
                        }
                    });
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f1754c) {
                if (!this.f1755d) {
                    this.f1752a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.w0
                        @Override // java.lang.Runnable
                        public final void run() {
                            x0.a.this.e(str);
                        }
                    });
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f1754c) {
                if (!this.f1755d) {
                    this.f1752a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.v0
                        @Override // java.lang.Runnable
                        public final void run() {
                            x0.a.this.f(str);
                        }
                    });
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        void b(CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics c(String str);

        Set<Set<String>> d();

        void e(String str, Executor executor, CameraDevice.StateCallback stateCallback);

        String[] f();
    }

    private x0(b bVar) {
        this.f1750a = bVar;
    }

    public static x0 a(Context context) {
        return b(context, androidx.camera.core.impl.utils.n.a());
    }

    public static x0 b(Context context, Handler handler) {
        return new x0(y0.a(context, handler));
    }

    public f0 c(String str) {
        f0 f0Var;
        synchronized (this.f1751b) {
            f0Var = this.f1751b.get(str);
            if (f0Var == null) {
                try {
                    f0Var = f0.d(this.f1750a.c(str), str);
                    this.f1751b.put(str, f0Var);
                } catch (AssertionError e10) {
                    throw new j(10002, e10.getMessage(), e10);
                }
            }
        }
        return f0Var;
    }

    public String[] d() {
        return this.f1750a.f();
    }

    public Set<Set<String>> e() {
        return this.f1750a.d();
    }

    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        this.f1750a.e(str, executor, stateCallback);
    }

    public void g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1750a.a(executor, availabilityCallback);
    }

    public void h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1750a.b(availabilityCallback);
    }
}
