package x;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.o0;
import androidx.camera.core.impl.v2;
import androidx.concurrent.futures.c;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import x.x;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: o  reason: collision with root package name */
    private static final Object f16031o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private static final SparseArray<Integer> f16032p = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private final x f16035c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f16036d;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f16037e;

    /* renamed from: f  reason: collision with root package name */
    private final HandlerThread f16038f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.camera.core.impl.d0 f16039g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.impl.c0 f16040h;

    /* renamed from: i  reason: collision with root package name */
    private v2 f16041i;

    /* renamed from: j  reason: collision with root package name */
    private Context f16042j;

    /* renamed from: k  reason: collision with root package name */
    private final b5.a<Void> f16043k;

    /* renamed from: n  reason: collision with root package name */
    private final Integer f16046n;

    /* renamed from: a  reason: collision with root package name */
    final androidx.camera.core.impl.j0 f16033a = new androidx.camera.core.impl.j0();

    /* renamed from: b  reason: collision with root package name */
    private final Object f16034b = new Object();

    /* renamed from: l  reason: collision with root package name */
    private a f16044l = a.UNINITIALIZED;

    /* renamed from: m  reason: collision with root package name */
    private b5.a<Void> f16045m = b0.f.h(null);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public w(Context context, x.b bVar) {
        if (bVar == null && (bVar = g(context)) == null) {
            throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
        }
        this.f16035c = bVar.getCameraXConfig();
        Executor S = this.f16035c.S(null);
        Handler V = this.f16035c.V(null);
        this.f16036d = S == null ? new m() : S;
        if (V == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f16038f = handlerThread;
            handlerThread.start();
            this.f16037e = androidx.core.os.i.a(handlerThread.getLooper());
        } else {
            this.f16038f = null;
            this.f16037e = V;
        }
        Integer num = (Integer) this.f16035c.d(x.M, null);
        this.f16046n = num;
        j(num);
        this.f16043k = l(context);
    }

    private static x.b g(Context context) {
        Application b10 = androidx.camera.core.impl.utils.g.b(context);
        if (b10 instanceof x.b) {
            return (x.b) b10;
        }
        try {
            Context a10 = androidx.camera.core.impl.utils.g.a(context);
            Bundle bundle = a10.getPackageManager().getServiceInfo(new ComponentName(a10, MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string == null) {
                r0.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                return null;
            }
            return (x.b) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            r0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e10);
            return null;
        }
    }

    private static void j(Integer num) {
        synchronized (f16031o) {
            if (num == null) {
                return;
            }
            w0.h.f(num.intValue(), 3, 6, "minLogLevel");
            SparseArray<Integer> sparseArray = f16032p;
            sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
            q();
        }
    }

    private void k(final Executor executor, final long j10, final Context context, final c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: x.u
            @Override // java.lang.Runnable
            public final void run() {
                w.this.n(context, executor, aVar, j10);
            }
        });
    }

    private b5.a<Void> l(final Context context) {
        b5.a<Void> a10;
        synchronized (this.f16034b) {
            w0.h.n(this.f16044l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f16044l = a.INITIALIZING;
            a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: x.t
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar) {
                    Object o10;
                    o10 = w.this.o(context, aVar);
                    return o10;
                }
            });
        }
        return a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(Executor executor, long j10, c.a aVar) {
        k(executor, j10, this.f16042j, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Context context, final Executor executor, final c.a aVar, final long j10) {
        try {
            Application b10 = androidx.camera.core.impl.utils.g.b(context);
            this.f16042j = b10;
            if (b10 == null) {
                this.f16042j = androidx.camera.core.impl.utils.g.a(context);
            }
            d0.a T = this.f16035c.T(null);
            if (T == null) {
                throw new q0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
            }
            androidx.camera.core.impl.n0 a10 = androidx.camera.core.impl.n0.a(this.f16036d, this.f16037e);
            q R = this.f16035c.R(null);
            this.f16039g = T.a(this.f16042j, a10, R);
            c0.a U = this.f16035c.U(null);
            if (U == null) {
                throw new q0(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
            }
            this.f16040h = U.a(this.f16042j, this.f16039g.c(), this.f16039g.a());
            v2.c W = this.f16035c.W(null);
            if (W == null) {
                throw new q0(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
            }
            this.f16041i = W.a(this.f16042j);
            if (executor instanceof m) {
                ((m) executor).c(this.f16039g);
            }
            this.f16033a.b(this.f16039g);
            androidx.camera.core.impl.o0.a(this.f16042j, this.f16033a, R);
            p();
            aVar.c(null);
        } catch (o0.a | RuntimeException | q0 e10) {
            if (SystemClock.elapsedRealtime() - j10 < 2500) {
                r0.l("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e10);
                androidx.core.os.i.b(this.f16037e, new Runnable() { // from class: x.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        w.this.m(executor, j10, aVar);
                    }
                }, "retry_token", 500L);
                return;
            }
            synchronized (this.f16034b) {
                this.f16044l = a.INITIALIZING_ERROR;
            }
            if (e10 instanceof o0.a) {
                r0.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                aVar.c(null);
            } else if (e10 instanceof q0) {
                aVar.f(e10);
            } else {
                aVar.f(new q0(e10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Context context, c.a aVar) {
        k(this.f16036d, SystemClock.elapsedRealtime(), context, aVar);
        return "CameraX initInternal";
    }

    private void p() {
        synchronized (this.f16034b) {
            this.f16044l = a.INITIALIZED;
        }
    }

    private static void q() {
        SparseArray<Integer> sparseArray = f16032p;
        if (sparseArray.size() == 0) {
            r0.h();
            return;
        }
        int i10 = 3;
        if (sparseArray.get(3) == null) {
            i10 = 4;
            if (sparseArray.get(4) == null) {
                i10 = 5;
                if (sparseArray.get(5) == null) {
                    i10 = 6;
                    if (sparseArray.get(6) == null) {
                        return;
                    }
                }
            }
        }
        r0.i(i10);
    }

    public androidx.camera.core.impl.c0 d() {
        androidx.camera.core.impl.c0 c0Var = this.f16040h;
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public androidx.camera.core.impl.d0 e() {
        androidx.camera.core.impl.d0 d0Var = this.f16039g;
        if (d0Var != null) {
            return d0Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public androidx.camera.core.impl.j0 f() {
        return this.f16033a;
    }

    public v2 h() {
        v2 v2Var = this.f16041i;
        if (v2Var != null) {
            return v2Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public b5.a<Void> i() {
        return this.f16043k;
    }
}
