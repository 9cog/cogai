package h0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.concurrent.futures.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import x.a1;
import x.l1;
/* loaded from: classes.dex */
public class u implements s0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    private final a0 f9517a;

    /* renamed from: b  reason: collision with root package name */
    final HandlerThread f9518b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f9519c;

    /* renamed from: d  reason: collision with root package name */
    final Handler f9520d;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f9521e;

    /* renamed from: f  reason: collision with root package name */
    private final float[] f9522f;

    /* renamed from: g  reason: collision with root package name */
    private final float[] f9523g;

    /* renamed from: h  reason: collision with root package name */
    final Map<x.a1, Surface> f9524h;

    /* renamed from: i  reason: collision with root package name */
    private int f9525i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f9526j;

    /* renamed from: k  reason: collision with root package name */
    private final List<b> f9527k;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static n.a<x.z, s0> f9528a = new n.a() { // from class: h0.t
            @Override // n.a
            public final Object apply(Object obj) {
                return new u((x.z) obj);
            }
        };

        public static s0 a(x.z zVar) {
            return f9528a.apply(zVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class b {
        static h0.a d(int i10, int i11, c.a<Void> aVar) {
            return new h0.a(i10, i11, aVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract c.a<Void> a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(x.z zVar) {
        this(zVar, e0.f9429a);
    }

    u(x.z zVar, e0 e0Var) {
        this.f9521e = new AtomicBoolean(false);
        this.f9522f = new float[16];
        this.f9523g = new float[16];
        this.f9524h = new LinkedHashMap();
        this.f9525i = 0;
        this.f9526j = false;
        this.f9527k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f9518b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f9520d = handler;
        this.f9519c = a0.a.e(handler);
        this.f9517a = new a0();
        try {
            u(zVar, e0Var);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(l1 l1Var) {
        this.f9525i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(this.f9517a.v());
        surfaceTexture.setDefaultBufferSize(l1Var.k().getWidth(), l1Var.k().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        l1Var.v(surface, this.f9519c, new w0.a() { // from class: h0.g
            @Override // w0.a
            public final void accept(Object obj) {
                u.this.z(surfaceTexture, surface, (l1.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(this, this.f9520d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(x.a1 a1Var, a1.a aVar) {
        a1Var.close();
        Surface remove = this.f9524h.remove(a1Var);
        if (remove != null) {
            this.f9517a.J(remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(final x.a1 a1Var) {
        Surface H = a1Var.H(this.f9519c, new w0.a() { // from class: h0.s
            @Override // w0.a
            public final void accept(Object obj) {
                u.this.B(a1Var, (a1.a) obj);
            }
        });
        this.f9517a.C(H);
        this.f9524h.put(a1Var, H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        this.f9526j = true;
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(b bVar) {
        this.f9527k.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F(c.a aVar) {
        aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object G(int i10, int i11, final c.a aVar) {
        final h0.a d10 = b.d(i10, i11, aVar);
        r(new Runnable() { // from class: h0.i
            @Override // java.lang.Runnable
            public final void run() {
                u.this.E(d10);
            }
        }, new Runnable() { // from class: h0.j
            @Override // java.lang.Runnable
            public final void run() {
                u.F(c.a.this);
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    private void H(o7.n<Surface, Size, float[]> nVar) {
        if (this.f9527k.isEmpty()) {
            return;
        }
        if (nVar == null) {
            s(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator<b> it = this.f9527k.iterator();
            Bitmap bitmap = null;
            byte[] bArr = null;
            int i10 = -1;
            int i11 = -1;
            while (it.hasNext()) {
                b next = it.next();
                if (i10 != next.c() || bitmap == null) {
                    i10 = next.c();
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    bitmap = t(nVar.b(), nVar.c(), i10);
                    i11 = -1;
                }
                if (i11 != next.b()) {
                    byteArrayOutputStream.reset();
                    i11 = next.b();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i11, byteArrayOutputStream);
                    bArr = byteArrayOutputStream.toByteArray();
                }
                Objects.requireNonNull(bArr);
                ImageProcessingUtil.p(nVar.a(), bArr);
                next.a().c(null);
                it.remove();
            }
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            s(e10);
        }
    }

    private void p() {
        if (this.f9526j && this.f9525i == 0) {
            for (x.a1 a1Var : this.f9524h.keySet()) {
                a1Var.close();
            }
            for (b bVar : this.f9527k) {
                bVar.a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f9524h.clear();
            this.f9517a.D();
            this.f9518b.quit();
        }
    }

    private void q(Runnable runnable) {
        r(runnable, new Runnable() { // from class: h0.r
            @Override // java.lang.Runnable
            public final void run() {
                u.v();
            }
        });
    }

    private void r(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f9519c.execute(new Runnable() { // from class: h0.q
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.w(runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            x.r0.l("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void s(Throwable th) {
        for (b bVar : this.f9527k) {
            bVar.a().f(th);
        }
        this.f9527k.clear();
    }

    private Bitmap t(Size size, float[] fArr, int i10) {
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        androidx.camera.core.impl.utils.o.d(fArr2, 0.5f);
        androidx.camera.core.impl.utils.o.c(fArr2, i10, 0.5f, 0.5f);
        Matrix.multiplyMM(fArr2, 0, fArr2, 0, fArr, 0);
        return this.f9517a.H(androidx.camera.core.impl.utils.r.k(size, i10), fArr2);
    }

    private void u(final x.z zVar, final e0 e0Var) {
        try {
            androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: h0.o
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar) {
                    Object y9;
                    y9 = u.this.y(zVar, e0Var, aVar);
                    return y9;
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Runnable runnable, Runnable runnable2) {
        if (this.f9526j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(x.z zVar, e0 e0Var, c.a aVar) {
        try {
            this.f9517a.w(zVar, e0Var);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object y(final x.z zVar, final e0 e0Var, final c.a aVar) {
        q(new Runnable() { // from class: h0.p
            @Override // java.lang.Runnable
            public final void run() {
                u.this.x(zVar, e0Var, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(SurfaceTexture surfaceTexture, Surface surface, l1.g gVar) {
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        this.f9525i--;
        p();
    }

    @Override // x.b1
    public void a(final x.a1 a1Var) {
        if (this.f9521e.get()) {
            a1Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: h0.f
            @Override // java.lang.Runnable
            public final void run() {
                u.this.C(a1Var);
            }
        };
        Objects.requireNonNull(a1Var);
        r(runnable, new Runnable() { // from class: h0.k
            @Override // java.lang.Runnable
            public final void run() {
                x.a1.this.close();
            }
        });
    }

    @Override // x.b1
    public void b(final l1 l1Var) {
        if (this.f9521e.get()) {
            l1Var.y();
            return;
        }
        Runnable runnable = new Runnable() { // from class: h0.l
            @Override // java.lang.Runnable
            public final void run() {
                u.this.A(l1Var);
            }
        };
        Objects.requireNonNull(l1Var);
        r(runnable, new Runnable() { // from class: h0.m
            @Override // java.lang.Runnable
            public final void run() {
                l1.this.y();
            }
        });
    }

    @Override // h0.s0
    public b5.a<Void> c(final int i10, final int i11) {
        return b0.f.j(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: h0.h
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object G;
                G = u.this.G(i10, i11, aVar);
                return G;
            }
        }));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f9521e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f9522f);
        o7.n<Surface, Size, float[]> nVar = null;
        for (Map.Entry<x.a1, Surface> entry : this.f9524h.entrySet()) {
            Surface value = entry.getValue();
            x.a1 key = entry.getKey();
            key.j(this.f9523g, this.f9522f);
            if (key.getFormat() == 34) {
                try {
                    this.f9517a.G(surfaceTexture.getTimestamp(), this.f9523g, value);
                } catch (RuntimeException e10) {
                    x.r0.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                boolean z9 = key.getFormat() == 256;
                w0.h.n(z9, "Unsupported format: " + key.getFormat());
                w0.h.n(nVar == null, "Only one JPEG output is supported.");
                nVar = new o7.n<>(value, key.M(), (float[]) this.f9523g.clone());
            }
        }
        try {
            H(nVar);
        } catch (RuntimeException e11) {
            s(e11);
        }
    }

    @Override // h0.s0
    public void release() {
        if (this.f9521e.getAndSet(true)) {
            return;
        }
        q(new Runnable() { // from class: h0.n
            @Override // java.lang.Runnable
            public final void run() {
                u.this.D();
            }
        });
    }
}
