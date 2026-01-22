package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.e;
import androidx.camera.core.impl.o1;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class t implements o1 {

    /* renamed from: d  reason: collision with root package name */
    private final o1 f2570d;

    /* renamed from: e  reason: collision with root package name */
    private final Surface f2571e;

    /* renamed from: f  reason: collision with root package name */
    private e.a f2572f;

    /* renamed from: a  reason: collision with root package name */
    private final Object f2567a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private int f2568b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2569c = false;

    /* renamed from: g  reason: collision with root package name */
    private final e.a f2573g = new e.a() { // from class: x.y0
        @Override // androidx.camera.core.e.a
        public final void a(androidx.camera.core.o oVar) {
            androidx.camera.core.t.this.i(oVar);
        }
    };

    public t(o1 o1Var) {
        this.f2570d = o1Var;
        this.f2571e = o1Var.getSurface();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(o oVar) {
        e.a aVar;
        synchronized (this.f2567a) {
            int i10 = this.f2568b - 1;
            this.f2568b = i10;
            if (this.f2569c && i10 == 0) {
                close();
            }
            aVar = this.f2572f;
        }
        if (aVar != null) {
            aVar.a(oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(o1.a aVar, o1 o1Var) {
        aVar.a(this);
    }

    private o m(o oVar) {
        if (oVar != null) {
            this.f2568b++;
            v vVar = new v(oVar);
            vVar.a(this.f2573g);
            return vVar;
        }
        return null;
    }

    @Override // androidx.camera.core.impl.o1
    public o acquireLatestImage() {
        o m10;
        synchronized (this.f2567a) {
            m10 = m(this.f2570d.acquireLatestImage());
        }
        return m10;
    }

    @Override // androidx.camera.core.impl.o1
    public int b() {
        int b10;
        synchronized (this.f2567a) {
            b10 = this.f2570d.b();
        }
        return b10;
    }

    @Override // androidx.camera.core.impl.o1
    public void c() {
        synchronized (this.f2567a) {
            this.f2570d.c();
        }
    }

    @Override // androidx.camera.core.impl.o1
    public void close() {
        synchronized (this.f2567a) {
            Surface surface = this.f2571e;
            if (surface != null) {
                surface.release();
            }
            this.f2570d.close();
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int d() {
        int d10;
        synchronized (this.f2567a) {
            d10 = this.f2570d.d();
        }
        return d10;
    }

    @Override // androidx.camera.core.impl.o1
    public o e() {
        o m10;
        synchronized (this.f2567a) {
            m10 = m(this.f2570d.e());
        }
        return m10;
    }

    @Override // androidx.camera.core.impl.o1
    public void f(final o1.a aVar, Executor executor) {
        synchronized (this.f2567a) {
            this.f2570d.f(new o1.a() { // from class: x.z0
                @Override // androidx.camera.core.impl.o1.a
                public final void a(o1 o1Var) {
                    androidx.camera.core.t.this.j(aVar, o1Var);
                }
            }, executor);
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int getHeight() {
        int height;
        synchronized (this.f2567a) {
            height = this.f2570d.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.o1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2567a) {
            surface = this.f2570d.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.o1
    public int getWidth() {
        int width;
        synchronized (this.f2567a) {
            width = this.f2570d.getWidth();
        }
        return width;
    }

    public int h() {
        int d10;
        synchronized (this.f2567a) {
            d10 = this.f2570d.d() - this.f2568b;
        }
        return d10;
    }

    public void k() {
        synchronized (this.f2567a) {
            this.f2569c = true;
            this.f2570d.c();
            if (this.f2568b == 0) {
                close();
            }
        }
    }

    public void l(e.a aVar) {
        synchronized (this.f2567a) {
            this.f2572f = aVar;
        }
    }
}
