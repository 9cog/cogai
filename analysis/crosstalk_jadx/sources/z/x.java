package z;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.o2;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class x implements o1 {

    /* renamed from: a  reason: collision with root package name */
    private final o1 f16634a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f16635b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(o1 o1Var) {
        this.f16634a = o1Var;
    }

    private androidx.camera.core.o h(androidx.camera.core.o oVar) {
        if (oVar == null) {
            return null;
        }
        w0.h.n(this.f16635b != null, "Pending request should not be null");
        o2 a10 = o2.a(new Pair(this.f16635b.h(), this.f16635b.g().get(0)));
        this.f16635b = null;
        return new androidx.camera.core.u(oVar, new Size(oVar.getWidth(), oVar.getHeight()), new c0.b(new j0.h(a10, oVar.x().c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(o1.a aVar, o1 o1Var) {
        aVar.a(this);
    }

    @Override // androidx.camera.core.impl.o1
    public androidx.camera.core.o acquireLatestImage() {
        return h(this.f16634a.acquireLatestImage());
    }

    @Override // androidx.camera.core.impl.o1
    public int b() {
        return this.f16634a.b();
    }

    @Override // androidx.camera.core.impl.o1
    public void c() {
        this.f16634a.c();
    }

    @Override // androidx.camera.core.impl.o1
    public void close() {
        this.f16634a.close();
    }

    @Override // androidx.camera.core.impl.o1
    public int d() {
        return this.f16634a.d();
    }

    @Override // androidx.camera.core.impl.o1
    public androidx.camera.core.o e() {
        return h(this.f16634a.e());
    }

    @Override // androidx.camera.core.impl.o1
    public void f(final o1.a aVar, Executor executor) {
        this.f16634a.f(new o1.a() { // from class: z.w
            @Override // androidx.camera.core.impl.o1.a
            public final void a(o1 o1Var) {
                x.this.i(aVar, o1Var);
            }
        }, executor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(f0 f0Var) {
        w0.h.n(this.f16635b == null, "Pending request should be null");
        this.f16635b = f0Var;
    }

    @Override // androidx.camera.core.impl.o1
    public int getHeight() {
        return this.f16634a.getHeight();
    }

    @Override // androidx.camera.core.impl.o1
    public Surface getSurface() {
        return this.f16634a.getSurface();
    }

    @Override // androidx.camera.core.impl.o1
    public int getWidth() {
        return this.f16634a.getWidth();
    }
}
