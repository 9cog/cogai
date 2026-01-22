package j0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.l1;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.x1;
import androidx.camera.core.w;
import h0.o0;
import h0.u;
import h0.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public class d extends w {

    /* renamed from: n  reason: collision with root package name */
    private final f f10797n;

    /* renamed from: o  reason: collision with root package name */
    private final g f10798o;

    /* renamed from: p  reason: collision with root package name */
    private w0 f10799p;

    /* renamed from: q  reason: collision with root package name */
    private w0 f10800q;

    /* renamed from: r  reason: collision with root package name */
    private o0 f10801r;

    /* renamed from: s  reason: collision with root package name */
    private o0 f10802s;

    /* renamed from: t  reason: collision with root package name */
    h2.b f10803t;

    /* loaded from: classes.dex */
    interface a {
        b5.a<Void> a(int i10, int i11);
    }

    public d(h0 h0Var, Set<w> set, v2 v2Var) {
        super(d0(set));
        this.f10797n = d0(set);
        this.f10798o = new g(h0Var, set, v2Var, new a() { // from class: j0.c
            @Override // j0.d.a
            public final b5.a a(int i10, int i11) {
                b5.a g02;
                g02 = d.this.g0(i10, i11);
                return g02;
            }
        });
    }

    private void Y(h2.b bVar, final String str, final u2<?> u2Var, final k2 k2Var) {
        bVar.f(new h2.c() { // from class: j0.b
            @Override // androidx.camera.core.impl.h2.c
            public final void a(h2 h2Var, h2.f fVar) {
                d.this.f0(str, u2Var, k2Var, h2Var, fVar);
            }
        });
    }

    private void Z() {
        o0 o0Var = this.f10801r;
        if (o0Var != null) {
            o0Var.i();
            this.f10801r = null;
        }
        o0 o0Var2 = this.f10802s;
        if (o0Var2 != null) {
            o0Var2.i();
            this.f10802s = null;
        }
        w0 w0Var = this.f10800q;
        if (w0Var != null) {
            w0Var.i();
            this.f10800q = null;
        }
        w0 w0Var2 = this.f10799p;
        if (w0Var2 != null) {
            w0Var2.i();
            this.f10799p = null;
        }
    }

    private h2 a0(String str, u2<?> u2Var, k2 k2Var) {
        q.a();
        h0 h0Var = (h0) w0.h.k(g());
        Matrix s9 = s();
        boolean m10 = h0Var.m();
        Rect c02 = c0(k2Var.e());
        Objects.requireNonNull(c02);
        o0 o0Var = new o0(3, 34, k2Var, s9, m10, c02, p(h0Var), -1, A(h0Var));
        this.f10801r = o0Var;
        this.f10802s = e0(o0Var, h0Var);
        this.f10800q = new w0(h0Var, u.a.a(k2Var.b()));
        Map<w, w0.d> w9 = this.f10798o.w(this.f10802s);
        w0.c m11 = this.f10800q.m(w0.b.c(this.f10802s, new ArrayList(w9.values())));
        HashMap hashMap = new HashMap();
        for (Map.Entry<w, w0.d> entry : w9.entrySet()) {
            hashMap.put(entry.getKey(), m11.get(entry.getValue()));
        }
        this.f10798o.G(hashMap);
        h2.b p10 = h2.b.p(u2Var, k2Var.e());
        p10.l(this.f10801r.o());
        p10.j(this.f10798o.y());
        if (k2Var.d() != null) {
            p10.g(k2Var.d());
        }
        Y(p10, str, u2Var, k2Var);
        this.f10803t = p10;
        return p10.o();
    }

    private Rect c0(Size size) {
        return x() != null ? x() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private static f d0(Set<w> set) {
        t1 a10 = new e().a();
        a10.v(l1.f2347f, 34);
        a10.v(u2.A, v2.b.STREAM_SHARING);
        ArrayList arrayList = new ArrayList();
        for (w wVar : set) {
            if (wVar.j().b(u2.A)) {
                arrayList.add(wVar.j().D());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        a10.v(f.H, arrayList);
        a10.v(n1.f2364k, 2);
        return new f(x1.T(a10));
    }

    private o0 e0(o0 o0Var, h0 h0Var) {
        if (l() == null) {
            return o0Var;
        }
        this.f10799p = new w0(h0Var, l().a());
        w0.d h10 = w0.d.h(o0Var.u(), o0Var.p(), o0Var.n(), r.d(o0Var.n(), 0), 0, false);
        o0 o0Var2 = this.f10799p.m(w0.b.c(o0Var, Collections.singletonList(h10))).get(h10);
        Objects.requireNonNull(o0Var2);
        return o0Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(String str, u2 u2Var, k2 k2Var, h2 h2Var, h2.f fVar) {
        Z();
        if (y(str)) {
            T(a0(str, u2Var, k2Var));
            E();
            this.f10798o.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b5.a g0(int i10, int i11) {
        w0 w0Var = this.f10800q;
        return w0Var != null ? w0Var.e().c(i10, i11) : b0.f.f(new Exception("Failed to take picture: pipeline is not ready."));
    }

    @Override // androidx.camera.core.w
    public void G() {
        super.G();
        this.f10798o.o();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    @Override // androidx.camera.core.w
    protected u2<?> I(f0 f0Var, u2.a<?, ?, ?> aVar) {
        this.f10798o.B(aVar.a());
        return aVar.b();
    }

    @Override // androidx.camera.core.w
    public void J() {
        super.J();
        this.f10798o.C();
    }

    @Override // androidx.camera.core.w
    public void K() {
        super.K();
        this.f10798o.D();
    }

    @Override // androidx.camera.core.w
    protected k2 L(t0 t0Var) {
        this.f10803t.g(t0Var);
        T(this.f10803t.o());
        return e().f().d(t0Var).a();
    }

    @Override // androidx.camera.core.w
    protected k2 M(k2 k2Var) {
        T(a0(i(), j(), k2Var));
        C();
        return k2Var;
    }

    @Override // androidx.camera.core.w
    public void N() {
        super.N();
        Z();
        this.f10798o.H();
    }

    public Set<w> b0() {
        return this.f10798o.v();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    @Override // androidx.camera.core.w
    public u2<?> k(boolean z9, v2 v2Var) {
        t0 a10 = v2Var.a(this.f10797n.D(), 1);
        if (z9) {
            a10 = s0.b(a10, this.f10797n.j());
        }
        if (a10 == null) {
            return null;
        }
        return w(a10).b();
    }

    @Override // androidx.camera.core.w
    public Set<Integer> u() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // androidx.camera.core.w
    public u2.a<?, ?, ?> w(t0 t0Var) {
        return new e(u1.W(t0Var));
    }
}
