package j0;

import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.x0;
import androidx.camera.core.n;
import androidx.camera.core.s;
import androidx.camera.core.w;
import com.google.android.libraries.barhopper.RecognitionOptions;
import h0.o0;
import h0.w0;
import j0.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import x.j;
import x.p;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g implements h0 {

    /* renamed from: e  reason: collision with root package name */
    final Set<w> f10805e;

    /* renamed from: h  reason: collision with root package name */
    private final v2 f10808h;

    /* renamed from: i  reason: collision with root package name */
    private final h0 f10809i;

    /* renamed from: k  reason: collision with root package name */
    private final i f10811k;

    /* renamed from: f  reason: collision with root package name */
    final Map<w, o0> f10806f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    final Map<w, Boolean> f10807g = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final k f10810j = p();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends k {
        a() {
        }

        @Override // androidx.camera.core.impl.k
        public void b(t tVar) {
            super.b(tVar);
            for (w wVar : g.this.f10805e) {
                g.F(tVar, wVar.t());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(h0 h0Var, Set<w> set, v2 v2Var, d.a aVar) {
        this.f10809i = h0Var;
        this.f10808h = v2Var;
        this.f10805e = set;
        this.f10811k = new i(h0Var.h(), aVar);
        for (w wVar : set) {
            this.f10807g.put(wVar, Boolean.FALSE);
        }
    }

    private boolean A(w wVar) {
        Boolean bool = this.f10807g.get(wVar);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    static void F(t tVar, h2 h2Var) {
        for (k kVar : h2Var.g()) {
            kVar.b(new h(h2Var.h().g(), tVar));
        }
    }

    private void q(o0 o0Var, x0 x0Var, h2 h2Var) {
        o0Var.w();
        try {
            o0Var.C(x0Var);
        } catch (x0.a unused) {
            for (h2.c cVar : h2Var.c()) {
                cVar.a(h2Var, h2.f.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    private static int r(w wVar) {
        if (wVar instanceof n) {
            return RecognitionOptions.QR_CODE;
        }
        return 34;
    }

    private int s(w wVar) {
        if (wVar instanceof s) {
            return this.f10809i.a().h(((s) wVar).d0());
        }
        return 0;
    }

    static x0 t(w wVar) {
        boolean z9 = wVar instanceof n;
        h2 t9 = wVar.t();
        List<x0> k10 = z9 ? t9.k() : t9.h().f();
        w0.h.m(k10.size() <= 1);
        if (k10.size() == 1) {
            return k10.get(0);
        }
        return null;
    }

    private static int u(w wVar) {
        if (wVar instanceof s) {
            return 1;
        }
        return wVar instanceof n ? 4 : 2;
    }

    private static int x(Set<u2<?>> set) {
        int i10 = 0;
        for (u2<?> u2Var : set) {
            i10 = Math.max(i10, u2Var.u());
        }
        return i10;
    }

    private o0 z(w wVar) {
        o0 o0Var = this.f10806f.get(wVar);
        Objects.requireNonNull(o0Var);
        return o0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(t1 t1Var) {
        HashSet hashSet = new HashSet();
        for (w wVar : this.f10805e) {
            hashSet.add(wVar.B(this.f10809i.n(), null, wVar.k(true, this.f10808h)));
        }
        t1Var.v(n1.f2370q, j0.a.a(new ArrayList(this.f10809i.n().k(34)), r.i(this.f10809i.h().f()), hashSet));
        t1Var.v(u2.f2410v, Integer.valueOf(x(hashSet)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        for (w wVar : this.f10805e) {
            wVar.J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D() {
        for (w wVar : this.f10805e) {
            wVar.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E() {
        q.a();
        for (w wVar : this.f10805e) {
            e(wVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(Map<w, o0> map) {
        this.f10806f.clear();
        this.f10806f.putAll(map);
        for (Map.Entry<w, o0> entry : this.f10806f.entrySet()) {
            w key = entry.getKey();
            o0 value = entry.getValue();
            key.R(value.n());
            key.Q(value.s());
            key.U(value.t());
            key.F();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        for (w wVar : this.f10805e) {
            wVar.S(this);
        }
    }

    @Override // androidx.camera.core.impl.h0, x.i
    public /* synthetic */ p a() {
        return g0.b(this);
    }

    @Override // androidx.camera.core.w.d
    public void b(w wVar) {
        q.a();
        if (A(wVar)) {
            return;
        }
        this.f10807g.put(wVar, Boolean.TRUE);
        x0 t9 = t(wVar);
        if (t9 != null) {
            q(z(wVar), t9, wVar.t());
        }
    }

    @Override // x.i
    public /* synthetic */ j c() {
        return g0.a(this);
    }

    @Override // androidx.camera.core.impl.h0
    public /* synthetic */ boolean d() {
        return g0.e(this);
    }

    @Override // androidx.camera.core.w.d
    public void e(w wVar) {
        x0 t9;
        q.a();
        o0 z9 = z(wVar);
        z9.w();
        if (A(wVar) && (t9 = t(wVar)) != null) {
            q(z9, t9, wVar.t());
        }
    }

    @Override // androidx.camera.core.impl.h0
    public /* synthetic */ void f(androidx.camera.core.impl.w wVar) {
        g0.g(this, wVar);
    }

    @Override // androidx.camera.core.w.d
    public void g(w wVar) {
        q.a();
        if (A(wVar)) {
            this.f10807g.put(wVar, Boolean.FALSE);
            z(wVar).l();
        }
    }

    @Override // androidx.camera.core.impl.h0
    public b0 h() {
        return this.f10811k;
    }

    @Override // androidx.camera.core.impl.h0
    public /* synthetic */ androidx.camera.core.impl.w i() {
        return g0.c(this);
    }

    @Override // androidx.camera.core.impl.h0
    public /* synthetic */ void j(boolean z9) {
        g0.f(this, z9);
    }

    @Override // androidx.camera.core.impl.h0
    public void k(Collection<w> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.h0
    public void l(Collection<w> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.h0
    public boolean m() {
        return false;
    }

    @Override // androidx.camera.core.impl.h0
    public f0 n() {
        return this.f10809i.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o() {
        for (w wVar : this.f10805e) {
            wVar.b(this, null, wVar.k(true, this.f10808h));
        }
    }

    k p() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<w> v() {
        return this.f10805e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<w, w0.d> w(o0 o0Var) {
        HashMap hashMap = new HashMap();
        for (w wVar : this.f10805e) {
            int s9 = s(wVar);
            hashMap.put(wVar, w0.d.h(u(wVar), r(wVar), o0Var.n(), r.d(o0Var.n(), s9), s9, wVar.A(this)));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k y() {
        return this.f10810j;
    }
}
