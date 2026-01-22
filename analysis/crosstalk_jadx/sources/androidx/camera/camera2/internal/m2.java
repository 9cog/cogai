package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.v2;
import androidx.camera.core.w;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m2 {

    /* renamed from: a  reason: collision with root package name */
    private androidx.camera.core.impl.x0 f1938a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.camera.core.impl.h2 f1939b;

    /* renamed from: d  reason: collision with root package name */
    private final Size f1941d;

    /* renamed from: f  reason: collision with root package name */
    private final c f1943f;

    /* renamed from: e  reason: collision with root package name */
    private final u.r f1942e = new u.r();

    /* renamed from: c  reason: collision with root package name */
    private final b f1940c = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Surface f1944a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f1945b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f1944a = surface;
            this.f1945b = surfaceTexture;
        }

        @Override // b0.c
        public void b(Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
            this.f1944a.release();
            this.f1945b.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements androidx.camera.core.impl.u2<androidx.camera.core.w> {
        private final androidx.camera.core.impl.t0 G;

        b() {
            androidx.camera.core.impl.u1 V = androidx.camera.core.impl.u1.V();
            V.v(androidx.camera.core.impl.u2.f2408t, new i1());
            this.G = V;
        }

        @Override // androidx.camera.core.impl.t0
        public /* synthetic */ t0.c B(t0.a aVar) {
            return androidx.camera.core.impl.c2.c(this, aVar);
        }

        @Override // androidx.camera.core.impl.t0
        public /* synthetic */ Set C(t0.a aVar) {
            return androidx.camera.core.impl.c2.d(this, aVar);
        }

        @Override // androidx.camera.core.impl.u2
        public v2.b D() {
            return v2.b.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ Range E(Range range) {
            return androidx.camera.core.impl.t2.i(this, range);
        }

        @Override // c0.k
        public /* synthetic */ String G() {
            return c0.j.a(this);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ int I(int i10) {
            return androidx.camera.core.impl.t2.h(this, i10);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ x.q K(x.q qVar) {
            return androidx.camera.core.impl.t2.a(this, qVar);
        }

        @Override // c0.o
        public /* synthetic */ w.b M(w.b bVar) {
            return c0.n.a(this, bVar);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ h2.d N(h2.d dVar) {
            return androidx.camera.core.impl.t2.f(this, dVar);
        }

        @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
        public /* synthetic */ Object a(t0.a aVar) {
            return androidx.camera.core.impl.c2.f(this, aVar);
        }

        @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
        public /* synthetic */ boolean b(t0.a aVar) {
            return androidx.camera.core.impl.c2.a(this, aVar);
        }

        @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
        public /* synthetic */ Set c() {
            return androidx.camera.core.impl.c2.e(this);
        }

        @Override // androidx.camera.core.impl.d2, androidx.camera.core.impl.t0
        public /* synthetic */ Object d(t0.a aVar, Object obj) {
            return androidx.camera.core.impl.c2.g(this, aVar, obj);
        }

        @Override // androidx.camera.core.impl.l1
        public /* synthetic */ x.z g() {
            return androidx.camera.core.impl.k1.a(this);
        }

        @Override // androidx.camera.core.impl.d2
        public androidx.camera.core.impl.t0 j() {
            return this.G;
        }

        @Override // androidx.camera.core.impl.l1
        public /* synthetic */ int l() {
            return androidx.camera.core.impl.k1.b(this);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ boolean m(boolean z9) {
            return androidx.camera.core.impl.t2.j(this, z9);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ androidx.camera.core.impl.h2 n(androidx.camera.core.impl.h2 h2Var) {
            return androidx.camera.core.impl.t2.e(this, h2Var);
        }

        @Override // androidx.camera.core.impl.t0
        public /* synthetic */ void p(String str, t0.b bVar) {
            androidx.camera.core.impl.c2.b(this, str, bVar);
        }

        @Override // androidx.camera.core.impl.t0
        public /* synthetic */ Object q(t0.a aVar, t0.c cVar) {
            return androidx.camera.core.impl.c2.h(this, aVar, cVar);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ q0.b r(q0.b bVar) {
            return androidx.camera.core.impl.t2.b(this, bVar);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ boolean t(boolean z9) {
            return androidx.camera.core.impl.t2.k(this, z9);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ int u() {
            return androidx.camera.core.impl.t2.g(this);
        }

        @Override // androidx.camera.core.impl.u2
        public /* synthetic */ androidx.camera.core.impl.q0 w(androidx.camera.core.impl.q0 q0Var) {
            return androidx.camera.core.impl.t2.d(this, q0Var);
        }

        @Override // c0.k
        public /* synthetic */ String z(String str) {
            return c0.j.b(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m2(androidx.camera.camera2.internal.compat.f0 f0Var, b2 b2Var, c cVar) {
        this.f1943f = cVar;
        Size f10 = f(f0Var, b2Var);
        this.f1941d = f10;
        x.r0.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + f10);
        this.f1939b = d();
    }

    private Size f(androidx.camera.camera2.internal.compat.f0 f0Var, b2 b2Var) {
        Size[] b10 = f0Var.b().b(34);
        if (b10 == null) {
            x.r0.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] a10 = this.f1942e.a(b10);
        List asList = Arrays.asList(a10);
        Collections.sort(asList, new Comparator() { // from class: androidx.camera.camera2.internal.l2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int j10;
                j10 = m2.j((Size) obj, (Size) obj2);
                return j10;
            }
        });
        Size f10 = b2Var.f();
        long min = Math.min(f10.getWidth() * f10.getHeight(), 307200L);
        Size size = null;
        int length = a10.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Size size2 = a10[i10];
            int i11 = ((size2.getWidth() * size2.getHeight()) > min ? 1 : ((size2.getWidth() * size2.getHeight()) == min ? 0 : -1));
            if (i11 == 0) {
                return size2;
            }
            if (i11 <= 0) {
                i10++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) asList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(androidx.camera.core.impl.h2 h2Var, h2.f fVar) {
        this.f1939b = d();
        c cVar = this.f1943f;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int j(Size size, Size size2) {
        return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        x.r0.a("MeteringRepeating", "MeteringRepeating clear!");
        androidx.camera.core.impl.x0 x0Var = this.f1938a;
        if (x0Var != null) {
            x0Var.d();
        }
        this.f1938a = null;
    }

    androidx.camera.core.impl.h2 d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f1941d.getWidth(), this.f1941d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        h2.b p10 = h2.b.p(this.f1940c, this.f1941d);
        p10.t(1);
        androidx.camera.core.impl.p1 p1Var = new androidx.camera.core.impl.p1(surface);
        this.f1938a = p1Var;
        b0.f.b(p1Var.k(), new a(surface, surfaceTexture), a0.a.a());
        p10.l(this.f1938a);
        p10.f(new h2.c() { // from class: androidx.camera.camera2.internal.k2
            @Override // androidx.camera.core.impl.h2.c
            public final void a(androidx.camera.core.impl.h2 h2Var, h2.f fVar) {
                m2.this.i(h2Var, fVar);
            }
        });
        return p10.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() {
        return "MeteringRepeating";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.camera.core.impl.h2 g() {
        return this.f1939b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.camera.core.impl.u2<?> h() {
        return this.f1940c;
    }
}
