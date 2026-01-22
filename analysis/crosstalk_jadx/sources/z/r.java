package z;

import android.util.Size;
import androidx.camera.core.e;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.j1;
import androidx.camera.core.impl.q0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import z.o;
/* loaded from: classes.dex */
public class r {

    /* renamed from: g  reason: collision with root package name */
    static final f0.b f16610g = new f0.b();

    /* renamed from: a  reason: collision with root package name */
    private final j1 f16611a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.core.impl.q0 f16612b;

    /* renamed from: c  reason: collision with root package name */
    private final o f16613c;

    /* renamed from: d  reason: collision with root package name */
    private final m0 f16614d;

    /* renamed from: e  reason: collision with root package name */
    private final e0 f16615e;

    /* renamed from: f  reason: collision with root package name */
    private final o.b f16616f;

    public r(j1 j1Var, Size size, x.k kVar, boolean z9) {
        androidx.camera.core.impl.utils.q.a();
        this.f16611a = j1Var;
        this.f16612b = q0.a.j(j1Var).h();
        o oVar = new o();
        this.f16613c = oVar;
        m0 m0Var = new m0();
        this.f16614d = m0Var;
        Executor W = j1Var.W(a0.a.c());
        Objects.requireNonNull(W);
        e0 e0Var = new e0(W, kVar != null ? new h0.z(kVar) : null);
        this.f16615e = e0Var;
        o.b j10 = o.b.j(size, j1Var.l(), i(), z9, j1Var.V());
        this.f16616f = j10;
        e0Var.q(m0Var.f(oVar.n(j10)));
    }

    private j b(androidx.camera.core.impl.p0 p0Var, v0 v0Var, n0 n0Var) {
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(p0Var.hashCode());
        List<androidx.camera.core.impl.r0> a10 = p0Var.a();
        Objects.requireNonNull(a10);
        for (androidx.camera.core.impl.r0 r0Var : a10) {
            q0.a aVar = new q0.a();
            aVar.r(this.f16612b.h());
            aVar.e(this.f16612b.e());
            aVar.a(v0Var.n());
            aVar.f(this.f16616f.h());
            if (this.f16616f.d() == 256) {
                if (f16610g.a()) {
                    aVar.d(androidx.camera.core.impl.q0.f2374i, Integer.valueOf(v0Var.l()));
                }
                aVar.d(androidx.camera.core.impl.q0.f2375j, Integer.valueOf(g(v0Var)));
            }
            aVar.e(r0Var.a().e());
            aVar.g(valueOf, Integer.valueOf(r0Var.getId()));
            aVar.c(this.f16616f.a());
            arrayList.add(aVar.h());
        }
        return new j(arrayList, n0Var);
    }

    private androidx.camera.core.impl.p0 c() {
        androidx.camera.core.impl.p0 R = this.f16611a.R(x.y.b());
        Objects.requireNonNull(R);
        return R;
    }

    private f0 d(androidx.camera.core.impl.p0 p0Var, v0 v0Var, n0 n0Var, b5.a<Void> aVar) {
        return new f0(p0Var, v0Var.k(), v0Var.g(), v0Var.l(), v0Var.i(), v0Var.m(), n0Var, aVar);
    }

    private int i() {
        Integer num = (Integer) this.f16611a.d(j1.K, null);
        return num != null ? num.intValue() : RecognitionOptions.QR_CODE;
    }

    public void a() {
        androidx.camera.core.impl.utils.q.a();
        this.f16613c.j();
        this.f16614d.d();
        this.f16615e.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w0.d<j, f0> e(v0 v0Var, n0 n0Var, b5.a<Void> aVar) {
        androidx.camera.core.impl.utils.q.a();
        androidx.camera.core.impl.p0 c10 = c();
        return new w0.d<>(b(c10, v0Var, n0Var), d(c10, v0Var, n0Var, aVar));
    }

    public h2.b f(Size size) {
        h2.b p10 = h2.b.p(this.f16611a, size);
        p10.h(this.f16616f.h());
        return p10;
    }

    int g(v0 v0Var) {
        return ((v0Var.j() != null) && androidx.camera.core.impl.utils.r.e(v0Var.g(), this.f16616f.g())) ? v0Var.f() == 0 ? 100 : 95 : v0Var.i();
    }

    public int h() {
        androidx.camera.core.impl.utils.q.a();
        return this.f16613c.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(x.j0 j0Var) {
        androidx.camera.core.impl.utils.q.a();
        this.f16616f.b().accept(j0Var);
    }

    public void k(e.a aVar) {
        androidx.camera.core.impl.utils.q.a();
        this.f16613c.m(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(f0 f0Var) {
        androidx.camera.core.impl.utils.q.a();
        this.f16616f.f().accept(f0Var);
    }
}
