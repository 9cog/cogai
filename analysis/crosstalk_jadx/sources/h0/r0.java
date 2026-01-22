package h0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import x.a1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class r0 implements x.a1 {

    /* renamed from: f  reason: collision with root package name */
    private final Surface f9496f;

    /* renamed from: g  reason: collision with root package name */
    private final int f9497g;

    /* renamed from: h  reason: collision with root package name */
    private final int f9498h;

    /* renamed from: i  reason: collision with root package name */
    private final Size f9499i;

    /* renamed from: j  reason: collision with root package name */
    private final Size f9500j;

    /* renamed from: k  reason: collision with root package name */
    private final Rect f9501k;

    /* renamed from: l  reason: collision with root package name */
    private final int f9502l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f9503m;

    /* renamed from: p  reason: collision with root package name */
    private w0.a<a1.a> f9506p;

    /* renamed from: q  reason: collision with root package name */
    private Executor f9507q;

    /* renamed from: t  reason: collision with root package name */
    private final b5.a<Void> f9510t;

    /* renamed from: u  reason: collision with root package name */
    private c.a<Void> f9511u;

    /* renamed from: v  reason: collision with root package name */
    private androidx.camera.core.impl.h0 f9512v;

    /* renamed from: w  reason: collision with root package name */
    private Matrix f9513w;

    /* renamed from: e  reason: collision with root package name */
    private final Object f9495e = new Object();

    /* renamed from: n  reason: collision with root package name */
    private final float[] f9504n = new float[16];

    /* renamed from: o  reason: collision with root package name */
    private final float[] f9505o = new float[16];

    /* renamed from: r  reason: collision with root package name */
    private boolean f9508r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f9509s = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r0(Surface surface, int i10, int i11, Size size, Size size2, Rect rect, int i12, boolean z9, androidx.camera.core.impl.h0 h0Var, Matrix matrix) {
        this.f9496f = surface;
        this.f9497g = i10;
        this.f9498h = i11;
        this.f9499i = size;
        this.f9500j = size2;
        this.f9501k = new Rect(rect);
        this.f9503m = z9;
        this.f9502l = i12;
        this.f9512v = h0Var;
        this.f9513w = matrix;
        c();
        this.f9510t = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: h0.p0
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object i13;
                i13 = r0.this.i(aVar);
                return i13;
            }
        });
    }

    private void c() {
        android.opengl.Matrix.setIdentityM(this.f9504n, 0);
        androidx.camera.core.impl.utils.o.d(this.f9504n, 0.5f);
        androidx.camera.core.impl.utils.o.c(this.f9504n, this.f9502l, 0.5f, 0.5f);
        if (this.f9503m) {
            android.opengl.Matrix.translateM(this.f9504n, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(this.f9504n, 0, -1.0f, 1.0f, 1.0f);
        }
        Size k10 = androidx.camera.core.impl.utils.r.k(this.f9500j, this.f9502l);
        Matrix c10 = androidx.camera.core.impl.utils.r.c(androidx.camera.core.impl.utils.r.n(this.f9500j), androidx.camera.core.impl.utils.r.n(k10), this.f9502l, this.f9503m);
        RectF rectF = new RectF(this.f9501k);
        c10.mapRect(rectF);
        float width = rectF.left / k10.getWidth();
        float height = ((k10.getHeight() - rectF.height()) - rectF.top) / k10.getHeight();
        float height2 = rectF.height() / k10.getHeight();
        android.opengl.Matrix.translateM(this.f9504n, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(this.f9504n, 0, rectF.width() / k10.getWidth(), height2, 1.0f);
        g();
        float[] fArr = this.f9504n;
        android.opengl.Matrix.multiplyMM(fArr, 0, this.f9505o, 0, fArr, 0);
    }

    private void g() {
        android.opengl.Matrix.setIdentityM(this.f9505o, 0);
        androidx.camera.core.impl.utils.o.d(this.f9505o, 0.5f);
        androidx.camera.core.impl.h0 h0Var = this.f9512v;
        if (h0Var != null) {
            w0.h.n(h0Var.m(), "Camera has no transform.");
            androidx.camera.core.impl.utils.o.c(this.f9505o, this.f9512v.a().a(), 0.5f, 0.5f);
            if (this.f9512v.d()) {
                android.opengl.Matrix.translateM(this.f9505o, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(this.f9505o, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        float[] fArr = this.f9505o;
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i(c.a aVar) {
        this.f9511u = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(AtomicReference atomicReference) {
        ((w0.a) atomicReference.get()).accept(a1.a.c(0, this));
    }

    @Override // x.a1
    public Surface H(Executor executor, w0.a<a1.a> aVar) {
        boolean z9;
        synchronized (this.f9495e) {
            this.f9507q = executor;
            this.f9506p = aVar;
            z9 = this.f9508r;
        }
        if (z9) {
            n();
        }
        return this.f9496f;
    }

    @Override // x.a1
    public Size M() {
        return this.f9499i;
    }

    @Override // x.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f9495e) {
            if (!this.f9509s) {
                this.f9509s = true;
            }
        }
        this.f9511u.c(null);
    }

    @Override // x.a1
    public int getFormat() {
        return this.f9498h;
    }

    public b5.a<Void> h() {
        return this.f9510t;
    }

    @Override // x.a1
    public void j(float[] fArr, float[] fArr2) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, this.f9504n, 0);
    }

    public void n() {
        Executor executor;
        w0.a<a1.a> aVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f9495e) {
            if (this.f9507q != null && (aVar = this.f9506p) != null) {
                if (!this.f9509s) {
                    atomicReference.set(aVar);
                    executor = this.f9507q;
                    this.f9508r = false;
                }
                executor = null;
            }
            this.f9508r = true;
            executor = null;
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: h0.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        r0.this.l(atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                x.r0.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }
}
