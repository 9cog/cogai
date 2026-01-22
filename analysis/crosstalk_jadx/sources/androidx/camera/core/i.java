package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import android.os.Build;
import androidx.camera.core.f;
import androidx.camera.core.impl.o1;
import androidx.concurrent.futures.c;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import x.p0;
import x.r0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class i implements o1.a {

    /* renamed from: a  reason: collision with root package name */
    private f.a f2234a;

    /* renamed from: b  reason: collision with root package name */
    private volatile int f2235b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f2236c;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f2238e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f2239f;

    /* renamed from: g  reason: collision with root package name */
    private Executor f2240g;

    /* renamed from: h  reason: collision with root package name */
    private t f2241h;

    /* renamed from: i  reason: collision with root package name */
    private ImageWriter f2242i;

    /* renamed from: n  reason: collision with root package name */
    ByteBuffer f2247n;

    /* renamed from: o  reason: collision with root package name */
    ByteBuffer f2248o;

    /* renamed from: p  reason: collision with root package name */
    ByteBuffer f2249p;

    /* renamed from: q  reason: collision with root package name */
    ByteBuffer f2250q;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f2237d = 1;

    /* renamed from: j  reason: collision with root package name */
    private Rect f2243j = new Rect();

    /* renamed from: k  reason: collision with root package name */
    private Rect f2244k = new Rect();

    /* renamed from: l  reason: collision with root package name */
    private Matrix f2245l = new Matrix();

    /* renamed from: m  reason: collision with root package name */
    private Matrix f2246m = new Matrix();

    /* renamed from: r  reason: collision with root package name */
    private final Object f2251r = new Object();

    /* renamed from: s  reason: collision with root package name */
    protected boolean f2252s = true;

    private void h(o oVar) {
        if (this.f2237d != 1) {
            if (this.f2237d == 2 && this.f2247n == null) {
                this.f2247n = ByteBuffer.allocateDirect(oVar.getWidth() * oVar.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.f2248o == null) {
            this.f2248o = ByteBuffer.allocateDirect(oVar.getWidth() * oVar.getHeight());
        }
        this.f2248o.position(0);
        if (this.f2249p == null) {
            this.f2249p = ByteBuffer.allocateDirect((oVar.getWidth() * oVar.getHeight()) / 4);
        }
        this.f2249p.position(0);
        if (this.f2250q == null) {
            this.f2250q = ByteBuffer.allocateDirect((oVar.getWidth() * oVar.getHeight()) / 4);
        }
        this.f2250q.position(0);
    }

    private static t i(int i10, int i11, int i12, int i13, int i14) {
        boolean z9 = i12 == 90 || i12 == 270;
        int i15 = z9 ? i11 : i10;
        if (!z9) {
            i10 = i11;
        }
        return new t(p.a(i15, i10, i13, i14));
    }

    static Matrix k(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), androidx.camera.core.impl.utils.r.f2480a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(androidx.camera.core.impl.utils.r.a(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    static Rect l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(o oVar, Matrix matrix, o oVar2, Rect rect, f.a aVar, c.a aVar2) {
        if (!this.f2252s) {
            aVar2.f(new androidx.core.os.n("ImageAnalysis is detached"));
            return;
        }
        u uVar = new u(oVar2, p0.e(oVar.x().a(), oVar.x().c(), this.f2238e ? 0 : this.f2235b, matrix));
        if (!rect.isEmpty()) {
            uVar.w(rect);
        }
        aVar.b(uVar);
        aVar2.c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Executor executor, final o oVar, final Matrix matrix, final o oVar2, final Rect rect, final f.a aVar, final c.a aVar2) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.h
            @Override // java.lang.Runnable
            public final void run() {
                i.this.m(oVar, matrix, oVar2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    private void p(int i10, int i11, int i12, int i13) {
        Matrix k10 = k(i10, i11, i12, i13, this.f2235b);
        this.f2244k = l(this.f2243j, k10);
        this.f2246m.setConcat(this.f2245l, k10);
    }

    private void q(o oVar, int i10) {
        t tVar = this.f2241h;
        if (tVar == null) {
            return;
        }
        tVar.k();
        this.f2241h = i(oVar.getWidth(), oVar.getHeight(), i10, this.f2241h.b(), this.f2241h.d());
        if (Build.VERSION.SDK_INT < 23 || this.f2237d != 1) {
            return;
        }
        ImageWriter imageWriter = this.f2242i;
        if (imageWriter != null) {
            d0.a.a(imageWriter);
        }
        this.f2242i = d0.a.c(this.f2241h.getSurface(), this.f2241h.d());
    }

    @Override // androidx.camera.core.impl.o1.a
    public void a(o1 o1Var) {
        try {
            o d10 = d(o1Var);
            if (d10 != null) {
                o(d10);
            }
        } catch (IllegalStateException e10) {
            r0.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    abstract o d(o1 o1Var);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b5.a<Void> e(final o oVar) {
        final Executor executor;
        final f.a aVar;
        boolean z9;
        t tVar;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        o oVar2;
        int i10 = this.f2238e ? this.f2235b : 0;
        synchronized (this.f2251r) {
            executor = this.f2240g;
            aVar = this.f2234a;
            z9 = this.f2238e && i10 != this.f2236c;
            if (z9) {
                q(oVar, i10);
            }
            if (this.f2238e) {
                h(oVar);
            }
            tVar = this.f2241h;
            imageWriter = this.f2242i;
            byteBuffer = this.f2247n;
            byteBuffer2 = this.f2248o;
            byteBuffer3 = this.f2249p;
            byteBuffer4 = this.f2250q;
        }
        if (aVar == null || executor == null || !this.f2252s) {
            return b0.f.f(new androidx.core.os.n("No analyzer or executor currently set."));
        }
        if (tVar != null) {
            if (this.f2237d == 2) {
                oVar2 = ImageProcessingUtil.f(oVar, tVar, byteBuffer, i10, this.f2239f);
            } else if (this.f2237d == 1) {
                if (this.f2239f) {
                    ImageProcessingUtil.c(oVar);
                }
                if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                    oVar2 = ImageProcessingUtil.n(oVar, tVar, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                }
            }
            boolean z10 = oVar2 == null;
            final o oVar3 = !z10 ? oVar : oVar2;
            final Rect rect = new Rect();
            final Matrix matrix = new Matrix();
            synchronized (this.f2251r) {
                if (z9 && !z10) {
                    p(oVar.getWidth(), oVar.getHeight(), oVar3.getWidth(), oVar3.getHeight());
                }
                this.f2236c = i10;
                rect.set(this.f2244k);
                matrix.set(this.f2246m);
            }
            return androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.core.g
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar2) {
                    Object n10;
                    n10 = i.this.n(executor, oVar, matrix, oVar3, rect, aVar, aVar2);
                    return n10;
                }
            });
        }
        oVar2 = null;
        if (oVar2 == null) {
        }
        if (!z10) {
        }
        final Rect rect2 = new Rect();
        final Matrix matrix2 = new Matrix();
        synchronized (this.f2251r) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f2252s = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void g();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        this.f2252s = false;
        g();
    }

    abstract void o(o oVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Executor executor, f.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f2251r) {
            this.f2234a = aVar;
            this.f2240g = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z9) {
        this.f2239f = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i10) {
        this.f2237d = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(boolean z9) {
        this.f2238e = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(t tVar) {
        synchronized (this.f2251r) {
            this.f2241h = tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(int i10) {
        this.f2235b = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(Matrix matrix) {
        synchronized (this.f2251r) {
            this.f2245l = matrix;
            this.f2246m = new Matrix(this.f2245l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(Rect rect) {
        synchronized (this.f2251r) {
            this.f2243j = rect;
            this.f2244k = new Rect(this.f2243j);
        }
    }
}
