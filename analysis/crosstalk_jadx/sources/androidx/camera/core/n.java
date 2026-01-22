package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.j1;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.l1;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.x1;
import com.google.android.libraries.barhopper.RecognitionOptions;
import i0.c;
import java.io.File;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import x.j0;
import x.z;
import z.r0;
/* loaded from: classes.dex */
public final class n extends w {

    /* renamed from: x  reason: collision with root package name */
    public static final c f2522x = new c();

    /* renamed from: y  reason: collision with root package name */
    static final f0.b f2523y = new f0.b();

    /* renamed from: n  reason: collision with root package name */
    private final o1.a f2524n;

    /* renamed from: o  reason: collision with root package name */
    private final int f2525o;

    /* renamed from: p  reason: collision with root package name */
    private final AtomicReference<Integer> f2526p;

    /* renamed from: q  reason: collision with root package name */
    private final int f2527q;

    /* renamed from: r  reason: collision with root package name */
    private int f2528r;

    /* renamed from: s  reason: collision with root package name */
    private Rational f2529s;

    /* renamed from: t  reason: collision with root package name */
    h2.b f2530t;

    /* renamed from: u  reason: collision with root package name */
    private z.r f2531u;

    /* renamed from: v  reason: collision with root package name */
    private r0 f2532v;

    /* renamed from: w  reason: collision with root package name */
    private final z.q f2533w;

    /* loaded from: classes.dex */
    class a implements z.q {
        a() {
        }

        @Override // z.q
        public b5.a<Void> a(List<q0> list) {
            return n.this.n0(list);
        }

        @Override // z.q
        public void b() {
            n.this.l0();
        }

        @Override // z.q
        public void c() {
            n.this.p0();
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements u2.a<n, j1, b> {

        /* renamed from: a  reason: collision with root package name */
        private final u1 f2535a;

        public b() {
            this(u1.V());
        }

        private b(u1 u1Var) {
            this.f2535a = u1Var;
            Class cls = (Class) u1Var.d(c0.k.D, null);
            if (cls == null || cls.equals(n.class)) {
                k(n.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }

        public static b d(t0 t0Var) {
            return new b(u1.W(t0Var));
        }

        @Override // x.a0
        public t1 a() {
            return this.f2535a;
        }

        public n c() {
            Integer num;
            Integer num2 = (Integer) a().d(j1.K, null);
            if (num2 != null) {
                a().v(l1.f2347f, num2);
            } else {
                a().v(l1.f2347f, Integer.valueOf((int) RecognitionOptions.QR_CODE));
            }
            j1 b10 = b();
            m1.m(b10);
            n nVar = new n(b10);
            Size size = (Size) a().d(n1.f2365l, null);
            if (size != null) {
                nVar.m0(new Rational(size.getWidth(), size.getHeight()));
            }
            w0.h.l((Executor) a().d(c0.g.B, a0.a.c()), "The IO executor can't be null");
            t1 a10 = a();
            t0.a<Integer> aVar = j1.I;
            if (!a10.b(aVar) || ((num = (Integer) a().a(aVar)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
                return nVar;
            }
            throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
        }

        @Override // androidx.camera.core.impl.u2.a
        /* renamed from: e */
        public j1 b() {
            return new j1(x1.T(this.f2535a));
        }

        public b f(v2.b bVar) {
            a().v(u2.A, bVar);
            return this;
        }

        public b g(z zVar) {
            if (Objects.equals(z.f16056d, zVar)) {
                a().v(l1.f2348g, zVar);
                return this;
            }
            throw new UnsupportedOperationException("ImageCapture currently only supports SDR");
        }

        public b h(i0.c cVar) {
            a().v(n1.f2369p, cVar);
            return this;
        }

        public b i(int i10) {
            a().v(u2.f2410v, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public b j(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().v(n1.f2361h, Integer.valueOf(i10));
            return this;
        }

        public b k(Class<n> cls) {
            a().v(c0.k.D, cls);
            if (a().d(c0.k.C, null) == null) {
                l(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public b l(String str) {
            a().v(c0.k.C, str);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private static final i0.c f2536a;

        /* renamed from: b  reason: collision with root package name */
        private static final j1 f2537b;

        /* renamed from: c  reason: collision with root package name */
        private static final z f2538c;

        static {
            i0.c a10 = new c.a().d(i0.a.f9650c).f(i0.d.f9662c).a();
            f2536a = a10;
            z zVar = z.f16056d;
            f2538c = zVar;
            f2537b = new b().i(4).j(0).h(a10).f(v2.b.IMAGE_CAPTURE).g(zVar).b();
        }

        public j1 a() {
            return f2537b;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
    }

    /* loaded from: classes.dex */
    public static abstract class e {
        public abstract void a(o oVar);

        public abstract void b(j0 j0Var);
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(j0 j0Var);

        void b(h hVar);
    }

    /* loaded from: classes.dex */
    public static final class g {
        public ContentResolver a() {
            throw null;
        }

        public ContentValues b() {
            throw null;
        }

        public File c() {
            throw null;
        }

        public d d() {
            throw null;
        }

        public OutputStream e() {
            throw null;
        }

        public Uri f() {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f2539a;

        public h(Uri uri) {
            this.f2539a = uri;
        }
    }

    n(j1 j1Var) {
        super(j1Var);
        this.f2524n = new o1.a() { // from class: x.h0
            @Override // androidx.camera.core.impl.o1.a
            public final void a(o1 o1Var) {
                androidx.camera.core.n.j0(o1Var);
            }
        };
        this.f2526p = new AtomicReference<>(null);
        this.f2528r = -1;
        this.f2529s = null;
        this.f2533w = new a();
        j1 j1Var2 = (j1) j();
        this.f2525o = j1Var2.b(j1.H) ? j1Var2.S() : 1;
        this.f2527q = j1Var2.U(0);
    }

    private void Z() {
        r0 r0Var = this.f2532v;
        if (r0Var != null) {
            r0Var.e();
        }
    }

    private void a0() {
        b0(false);
    }

    private void b0(boolean z9) {
        r0 r0Var;
        Log.d("ImageCapture", "clearPipeline");
        androidx.camera.core.impl.utils.q.a();
        z.r rVar = this.f2531u;
        if (rVar != null) {
            rVar.a();
            this.f2531u = null;
        }
        if (z9 || (r0Var = this.f2532v) == null) {
            return;
        }
        r0Var.e();
        this.f2532v = null;
    }

    private h2.b c0(final String str, final j1 j1Var, final k2 k2Var) {
        androidx.camera.core.impl.utils.q.a();
        boolean z9 = false;
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, k2Var));
        Size e10 = k2Var.e();
        h0 g10 = g();
        Objects.requireNonNull(g10);
        z9 = (!g10.m() || h0()) ? true : true;
        if (this.f2531u != null) {
            w0.h.m(z9);
            this.f2531u.a();
        }
        this.f2531u = new z.r(j1Var, e10, l(), z9);
        if (this.f2532v == null) {
            this.f2532v = new r0(this.f2533w);
        }
        this.f2532v.l(this.f2531u);
        h2.b f10 = this.f2531u.f(k2Var.e());
        if (Build.VERSION.SDK_INT >= 23 && e0() == 2) {
            h().a(f10);
        }
        if (k2Var.d() != null) {
            f10.g(k2Var.d());
        }
        f10.f(new h2.c() { // from class: x.g0
            @Override // androidx.camera.core.impl.h2.c
            public final void a(h2 h2Var, h2.f fVar) {
                androidx.camera.core.n.this.i0(str, j1Var, k2Var, h2Var, fVar);
            }
        });
        return f10;
    }

    private static boolean g0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    private boolean h0() {
        return (g() == null || g().i().Q(null) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(String str, j1 j1Var, k2 k2Var, h2 h2Var, h2.f fVar) {
        if (!y(str)) {
            a0();
            return;
        }
        this.f2532v.j();
        b0(true);
        h2.b c02 = c0(str, j1Var, k2Var);
        this.f2530t = c02;
        T(c02.o());
        E();
        this.f2532v.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j0(o1 o1Var) {
        try {
            o acquireLatestImage = o1Var.acquireLatestImage();
            Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + acquireLatestImage);
            if (acquireLatestImage != null) {
                acquireLatestImage.close();
            }
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void k0(List list) {
        return null;
    }

    private void o0() {
        synchronized (this.f2526p) {
            if (this.f2526p.get() != null) {
                return;
            }
            h().g(f0());
        }
    }

    @Override // androidx.camera.core.w
    public void G() {
        w0.h.l(g(), "Attached camera cannot be null");
    }

    @Override // androidx.camera.core.w
    public void H() {
        o0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
        if (g0(r5, 35) != false) goto L23;
     */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    @Override // androidx.camera.core.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected u2<?> I(f0 f0Var, u2.a<?, ?, ?> aVar) {
        t1 a10;
        t0.a<Integer> aVar2;
        int valueOf;
        if (f0Var.j().a(e0.i.class)) {
            Boolean bool = Boolean.FALSE;
            t1 a11 = aVar.a();
            t0.a<Boolean> aVar3 = j1.N;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(a11.d(aVar3, bool2))) {
                x.r0.k("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                x.r0.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.a().v(aVar3, bool2);
            }
        }
        boolean d02 = d0(aVar.a());
        Integer num = (Integer) aVar.a().d(j1.K, null);
        if (num != null) {
            w0.h.b(!h0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            aVar.a().v(l1.f2347f, Integer.valueOf(d02 ? 35 : num.intValue()));
        } else {
            if (!d02) {
                List list = (List) aVar.a().d(n1.f2368o, null);
                if (list == null || g0(list, RecognitionOptions.QR_CODE)) {
                    a10 = aVar.a();
                    aVar2 = l1.f2347f;
                    valueOf = Integer.valueOf((int) RecognitionOptions.QR_CODE);
                    a10.v(aVar2, valueOf);
                }
            }
            a10 = aVar.a();
            aVar2 = l1.f2347f;
            valueOf = 35;
            a10.v(aVar2, valueOf);
        }
        return aVar.b();
    }

    @Override // androidx.camera.core.w
    public void K() {
        Z();
    }

    @Override // androidx.camera.core.w
    protected k2 L(t0 t0Var) {
        this.f2530t.g(t0Var);
        T(this.f2530t.o());
        return e().f().d(t0Var).a();
    }

    @Override // androidx.camera.core.w
    protected k2 M(k2 k2Var) {
        h2.b c02 = c0(i(), (j1) j(), k2Var);
        this.f2530t = c02;
        T(c02.o());
        C();
        return k2Var;
    }

    @Override // androidx.camera.core.w
    public void N() {
        Z();
        a0();
    }

    boolean d0(t1 t1Var) {
        Boolean bool = Boolean.TRUE;
        t0.a<Boolean> aVar = j1.N;
        Boolean bool2 = Boolean.FALSE;
        boolean z9 = false;
        if (bool.equals(t1Var.d(aVar, bool2))) {
            boolean z10 = true;
            if (h0()) {
                x.r0.k("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            }
            Integer num = (Integer) t1Var.d(j1.K, null);
            if (num == null || num.intValue() == 256) {
                z9 = z10;
            } else {
                x.r0.k("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z9) {
                x.r0.k("ImageCapture", "Unable to support software JPEG. Disabling.");
                t1Var.v(aVar, bool2);
            }
        }
        return z9;
    }

    public int e0() {
        return this.f2525o;
    }

    public int f0() {
        int i10;
        synchronized (this.f2526p) {
            i10 = this.f2528r;
            if (i10 == -1) {
                i10 = ((j1) j()).T(2);
            }
        }
        return i10;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.u2] */
    @Override // androidx.camera.core.w
    public u2<?> k(boolean z9, v2 v2Var) {
        c cVar = f2522x;
        t0 a10 = v2Var.a(cVar.a().D(), e0());
        if (z9) {
            a10 = s0.b(a10, cVar.a());
        }
        if (a10 == null) {
            return null;
        }
        return w(a10).b();
    }

    void l0() {
        synchronized (this.f2526p) {
            if (this.f2526p.get() != null) {
                return;
            }
            this.f2526p.set(Integer.valueOf(f0()));
        }
    }

    public void m0(Rational rational) {
        this.f2529s = rational;
    }

    b5.a<Void> n0(List<q0> list) {
        androidx.camera.core.impl.utils.q.a();
        return b0.f.o(h().c(list, this.f2525o, this.f2527q), new n.a() { // from class: x.i0
            @Override // n.a
            public final Object apply(Object obj) {
                Void k02;
                k02 = androidx.camera.core.n.k0((List) obj);
                return k02;
            }
        }, a0.a.a());
    }

    void p0() {
        synchronized (this.f2526p) {
            Integer andSet = this.f2526p.getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (andSet.intValue() != f0()) {
                o0();
            }
        }
    }

    public String toString() {
        return "ImageCapture:" + o();
    }

    @Override // androidx.camera.core.w
    public Set<Integer> u() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // androidx.camera.core.w
    public u2.a<?, ?, ?> w(t0 t0Var) {
        return b.d(t0Var);
    }
}
