package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: i  reason: collision with root package name */
    public static final t0.a<Integer> f2374i = t0.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* renamed from: j  reason: collision with root package name */
    public static final t0.a<Integer> f2375j = t0.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* renamed from: a  reason: collision with root package name */
    final List<x0> f2376a;

    /* renamed from: b  reason: collision with root package name */
    final t0 f2377b;

    /* renamed from: c  reason: collision with root package name */
    final int f2378c;

    /* renamed from: d  reason: collision with root package name */
    final Range<Integer> f2379d;

    /* renamed from: e  reason: collision with root package name */
    final List<k> f2380e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f2381f;

    /* renamed from: g  reason: collision with root package name */
    private final o2 f2382g;

    /* renamed from: h  reason: collision with root package name */
    private final t f2383h;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<x0> f2384a;

        /* renamed from: b  reason: collision with root package name */
        private t1 f2385b;

        /* renamed from: c  reason: collision with root package name */
        private int f2386c;

        /* renamed from: d  reason: collision with root package name */
        private Range<Integer> f2387d;

        /* renamed from: e  reason: collision with root package name */
        private List<k> f2388e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f2389f;

        /* renamed from: g  reason: collision with root package name */
        private v1 f2390g;

        /* renamed from: h  reason: collision with root package name */
        private t f2391h;

        public a() {
            this.f2384a = new HashSet();
            this.f2385b = u1.V();
            this.f2386c = -1;
            this.f2387d = k2.f2344a;
            this.f2388e = new ArrayList();
            this.f2389f = false;
            this.f2390g = v1.g();
        }

        private a(q0 q0Var) {
            HashSet hashSet = new HashSet();
            this.f2384a = hashSet;
            this.f2385b = u1.V();
            this.f2386c = -1;
            this.f2387d = k2.f2344a;
            this.f2388e = new ArrayList();
            this.f2389f = false;
            this.f2390g = v1.g();
            hashSet.addAll(q0Var.f2376a);
            this.f2385b = u1.W(q0Var.f2377b);
            this.f2386c = q0Var.f2378c;
            this.f2387d = q0Var.f2379d;
            this.f2388e.addAll(q0Var.b());
            this.f2389f = q0Var.i();
            this.f2390g = v1.h(q0Var.g());
        }

        public static a j(u2<?> u2Var) {
            b r9 = u2Var.r(null);
            if (r9 != null) {
                a aVar = new a();
                r9.a(u2Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + u2Var.z(u2Var.toString()));
        }

        public static a k(q0 q0Var) {
            return new a(q0Var);
        }

        public void a(Collection<k> collection) {
            for (k kVar : collection) {
                c(kVar);
            }
        }

        public void b(o2 o2Var) {
            this.f2390g.f(o2Var);
        }

        public void c(k kVar) {
            if (this.f2388e.contains(kVar)) {
                return;
            }
            this.f2388e.add(kVar);
        }

        public <T> void d(t0.a<T> aVar, T t9) {
            this.f2385b.v(aVar, t9);
        }

        public void e(t0 t0Var) {
            for (t0.a<?> aVar : t0Var.c()) {
                Object d10 = this.f2385b.d(aVar, null);
                Object a10 = t0Var.a(aVar);
                if (d10 instanceof s1) {
                    ((s1) d10).a(((s1) a10).c());
                } else {
                    if (a10 instanceof s1) {
                        a10 = ((s1) a10).clone();
                    }
                    this.f2385b.o(aVar, t0Var.B(aVar), a10);
                }
            }
        }

        public void f(x0 x0Var) {
            this.f2384a.add(x0Var);
        }

        public void g(String str, Object obj) {
            this.f2390g.i(str, obj);
        }

        public q0 h() {
            return new q0(new ArrayList(this.f2384a), x1.T(this.f2385b), this.f2386c, this.f2387d, new ArrayList(this.f2388e), this.f2389f, o2.c(this.f2390g), this.f2391h);
        }

        public void i() {
            this.f2384a.clear();
        }

        public Range<Integer> l() {
            return this.f2387d;
        }

        public Set<x0> m() {
            return this.f2384a;
        }

        public int n() {
            return this.f2386c;
        }

        public void o(t tVar) {
            this.f2391h = tVar;
        }

        public void p(Range<Integer> range) {
            this.f2387d = range;
        }

        public void q(t0 t0Var) {
            this.f2385b = u1.W(t0Var);
        }

        public void r(int i10) {
            this.f2386c = i10;
        }

        public void s(boolean z9) {
            this.f2389f = z9;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(u2<?> u2Var, a aVar);
    }

    q0(List<x0> list, t0 t0Var, int i10, Range<Integer> range, List<k> list2, boolean z9, o2 o2Var, t tVar) {
        this.f2376a = list;
        this.f2377b = t0Var;
        this.f2378c = i10;
        this.f2379d = range;
        this.f2380e = Collections.unmodifiableList(list2);
        this.f2381f = z9;
        this.f2382g = o2Var;
        this.f2383h = tVar;
    }

    public static q0 a() {
        return new a().h();
    }

    public List<k> b() {
        return this.f2380e;
    }

    public t c() {
        return this.f2383h;
    }

    public Range<Integer> d() {
        return this.f2379d;
    }

    public t0 e() {
        return this.f2377b;
    }

    public List<x0> f() {
        return Collections.unmodifiableList(this.f2376a);
    }

    public o2 g() {
        return this.f2382g;
    }

    public int h() {
        return this.f2378c;
    }

    public boolean i() {
        return this.f2381f;
    }
}
