package c0;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;
import androidx.camera.core.impl.a0;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.v2;
import androidx.camera.core.n;
import androidx.camera.core.s;
import androidx.camera.core.w;
import h0.a1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import x.l1;
import x.m1;
import x.p;
import x.r0;
/* loaded from: classes.dex */
public final class e implements x.i {

    /* renamed from: e  reason: collision with root package name */
    private final h0 f5780e;

    /* renamed from: f  reason: collision with root package name */
    private final LinkedHashSet<h0> f5781f;

    /* renamed from: g  reason: collision with root package name */
    private final c0 f5782g;

    /* renamed from: h  reason: collision with root package name */
    private final v2 f5783h;

    /* renamed from: i  reason: collision with root package name */
    private final b f5784i;

    /* renamed from: l  reason: collision with root package name */
    private final y.a f5787l;

    /* renamed from: r  reason: collision with root package name */
    private w f5793r;

    /* renamed from: s  reason: collision with root package name */
    private j0.d f5794s;

    /* renamed from: t  reason: collision with root package name */
    private final f2 f5795t;

    /* renamed from: u  reason: collision with root package name */
    private final g2 f5796u;

    /* renamed from: j  reason: collision with root package name */
    private final List<w> f5785j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final List<w> f5786k = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private List<x.k> f5788m = Collections.emptyList();

    /* renamed from: n  reason: collision with root package name */
    private androidx.camera.core.impl.w f5789n = a0.a();

    /* renamed from: o  reason: collision with root package name */
    private final Object f5790o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private boolean f5791p = true;

    /* renamed from: q  reason: collision with root package name */
    private t0 f5792q = null;

    /* loaded from: classes.dex */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f5797a = new ArrayList();

        b(LinkedHashSet<h0> linkedHashSet) {
            Iterator<h0> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                this.f5797a.add(it.next().n().b());
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f5797a.equals(((b) obj).f5797a);
            }
            return false;
        }

        public int hashCode() {
            return this.f5797a.hashCode() * 53;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        u2<?> f5798a;

        /* renamed from: b  reason: collision with root package name */
        u2<?> f5799b;

        c(u2<?> u2Var, u2<?> u2Var2) {
            this.f5798a = u2Var;
            this.f5799b = u2Var2;
        }
    }

    public e(LinkedHashSet<h0> linkedHashSet, y.a aVar, c0 c0Var, v2 v2Var) {
        h0 next = linkedHashSet.iterator().next();
        this.f5780e = next;
        LinkedHashSet<h0> linkedHashSet2 = new LinkedHashSet<>(linkedHashSet);
        this.f5781f = linkedHashSet2;
        this.f5784i = new b(linkedHashSet2);
        this.f5787l = aVar;
        this.f5782g = c0Var;
        this.f5783h = v2Var;
        f2 f2Var = new f2(next.h());
        this.f5795t = f2Var;
        this.f5796u = new g2(next.n(), f2Var);
    }

    private static List<v2.b> A(w wVar) {
        ArrayList arrayList = new ArrayList();
        if (M(wVar)) {
            for (w wVar2 : ((j0.d) wVar).b0()) {
                arrayList.add(wVar2.j().D());
            }
        } else {
            arrayList.add(wVar.j().D());
        }
        return arrayList;
    }

    private Map<w, c> B(Collection<w> collection, v2 v2Var, v2 v2Var2) {
        HashMap hashMap = new HashMap();
        for (w wVar : collection) {
            hashMap.put(wVar, new c(wVar.k(false, v2Var), wVar.k(true, v2Var2)));
        }
        return hashMap;
    }

    private int C(boolean z9) {
        int i10;
        synchronized (this.f5790o) {
            x.k kVar = null;
            Iterator<x.k> it = this.f5788m.iterator();
            while (true) {
                i10 = 0;
                if (!it.hasNext()) {
                    break;
                }
                x.k next = it.next();
                if (a1.a(next.f()) > 1) {
                    w0.h.n(kVar == null, "Can only have one sharing effect.");
                    kVar = next;
                }
            }
            if (kVar != null) {
                i10 = kVar.f();
            }
            if (z9) {
                i10 |= 3;
            }
        }
        return i10;
    }

    private Set<w> D(Collection<w> collection, boolean z9) {
        HashSet hashSet = new HashSet();
        int C = C(z9);
        for (w wVar : collection) {
            w0.h.b(!M(wVar), "Only support one level of sharing for now.");
            if (wVar.z(C)) {
                hashSet.add(wVar);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean F(k2 k2Var, h2 h2Var) {
        t0 d10 = k2Var.d();
        t0 d11 = h2Var.d();
        if (d10.c().size() != h2Var.d().c().size()) {
            return true;
        }
        for (t0.a<?> aVar : d10.c()) {
            if (!d11.b(aVar) || !Objects.equals(d11.a(aVar), d10.a(aVar))) {
                return true;
            }
            while (r5.hasNext()) {
            }
        }
        return false;
    }

    private boolean G() {
        boolean z9;
        synchronized (this.f5790o) {
            z9 = this.f5789n == a0.a();
        }
        return z9;
    }

    private boolean H() {
        boolean z9;
        synchronized (this.f5790o) {
            z9 = true;
            if (this.f5789n.A() != 1) {
                z9 = false;
            }
        }
        return z9;
    }

    private boolean I(Collection<w> collection) {
        boolean z9 = false;
        boolean z10 = false;
        for (w wVar : collection) {
            if (L(wVar)) {
                z9 = true;
            } else if (K(wVar)) {
                z10 = true;
            }
        }
        return z9 && !z10;
    }

    private boolean J(Collection<w> collection) {
        boolean z9 = false;
        boolean z10 = false;
        for (w wVar : collection) {
            if (L(wVar)) {
                z10 = true;
            } else if (K(wVar)) {
                z9 = true;
            }
        }
        return z9 && !z10;
    }

    private static boolean K(w wVar) {
        return wVar instanceof androidx.camera.core.n;
    }

    private static boolean L(w wVar) {
        return wVar instanceof s;
    }

    private static boolean M(w wVar) {
        return wVar instanceof j0.d;
    }

    static boolean N(Collection<w> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (w wVar : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (wVar.z(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(Surface surface, SurfaceTexture surfaceTexture, l1.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(l1 l1Var) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(l1Var.k().getWidth(), l1Var.k().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        l1Var.v(surface, a0.a.a(), new w0.a() { // from class: c0.d
            @Override // w0.a
            public final void accept(Object obj) {
                e.O(surface, surfaceTexture, (l1.g) obj);
            }
        });
    }

    private void R() {
        synchronized (this.f5790o) {
            if (this.f5792q != null) {
                this.f5780e.h().d(this.f5792q);
            }
        }
    }

    private static List<x.k> T(List<x.k> list, Collection<w> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (w wVar : collection) {
            wVar.P(null);
            for (x.k kVar : list) {
                if (wVar.z(kVar.f())) {
                    boolean z9 = wVar.l() == null;
                    w0.h.n(z9, wVar + " already has effect" + wVar.l());
                    wVar.P(kVar);
                    arrayList.remove(kVar);
                }
            }
        }
        return arrayList;
    }

    static void V(List<x.k> list, Collection<w> collection, Collection<w> collection2) {
        List<x.k> T = T(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<x.k> T2 = T(T, arrayList);
        if (T2.size() > 0) {
            r0.k("CameraUseCaseAdapter", "Unused effects: " + T2);
        }
    }

    private void Y(Map<w, k2> map, Collection<w> collection) {
        synchronized (this.f5790o) {
        }
    }

    private void p() {
        synchronized (this.f5790o) {
            b0 h10 = this.f5780e.h();
            this.f5792q = h10.i();
            h10.j();
        }
    }

    static Collection<w> q(Collection<w> collection, w wVar, j0.d dVar) {
        ArrayList arrayList = new ArrayList(collection);
        if (wVar != null) {
            arrayList.add(wVar);
        }
        if (dVar != null) {
            arrayList.add(dVar);
            arrayList.removeAll(dVar.b0());
        }
        return arrayList;
    }

    private Map<w, k2> s(int i10, f0 f0Var, Collection<w> collection, Collection<w> collection2, Map<w, c> map) {
        Rect rect;
        ArrayList arrayList = new ArrayList();
        String b10 = f0Var.b();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Iterator<w> it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            w next = it.next();
            androidx.camera.core.impl.a a10 = androidx.camera.core.impl.a.a(this.f5782g.b(i10, b10, next.m(), next.f()), next.m(), next.f(), ((k2) w0.h.k(next.e())).b(), A(next), next.e().d(), next.j().E(null));
            arrayList.add(a10);
            hashMap2.put(a10, next);
            hashMap.put(next, next.e());
        }
        if (!collection.isEmpty()) {
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            try {
                rect = this.f5780e.h().f();
            } catch (NullPointerException unused) {
                rect = null;
            }
            h hVar = new h(f0Var, rect != null ? r.i(rect) : null);
            for (w wVar : collection) {
                c cVar = map.get(wVar);
                u2<?> B = wVar.B(f0Var, cVar.f5798a, cVar.f5799b);
                hashMap3.put(B, wVar);
                hashMap4.put(B, hVar.m(B));
            }
            Pair<Map<u2<?>, k2>, Map<androidx.camera.core.impl.a, k2>> a11 = this.f5782g.a(i10, b10, arrayList, hashMap4);
            for (Map.Entry entry : hashMap3.entrySet()) {
                hashMap.put((w) entry.getValue(), (k2) ((Map) a11.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) a11.second).entrySet()) {
                if (hashMap2.containsKey(entry2.getKey())) {
                    hashMap.put((w) hashMap2.get(entry2.getKey()), (k2) entry2.getValue());
                }
            }
        }
        return hashMap;
    }

    private androidx.camera.core.n t() {
        return new n.b().l("ImageCapture-Extra").c();
    }

    private s u() {
        s c10 = new s.a().k("Preview-Extra").c();
        c10.k0(new s.c() { // from class: c0.c
            @Override // androidx.camera.core.s.c
            public final void a(l1 l1Var) {
                e.P(l1Var);
            }
        });
        return c10;
    }

    private j0.d v(Collection<w> collection, boolean z9) {
        synchronized (this.f5790o) {
            Set<w> D = D(collection, z9);
            if (D.size() < 2) {
                return null;
            }
            j0.d dVar = this.f5794s;
            if (dVar != null && dVar.b0().equals(D)) {
                j0.d dVar2 = this.f5794s;
                Objects.requireNonNull(dVar2);
                return dVar2;
            } else if (N(D)) {
                return new j0.d(this.f5780e, D, this.f5783h);
            } else {
                return null;
            }
        }
    }

    public static b x(LinkedHashSet<h0> linkedHashSet) {
        return new b(linkedHashSet);
    }

    private int z() {
        synchronized (this.f5790o) {
            return this.f5787l.a() == 2 ? 1 : 0;
        }
    }

    public List<w> E() {
        ArrayList arrayList;
        synchronized (this.f5790o) {
            arrayList = new ArrayList(this.f5785j);
        }
        return arrayList;
    }

    public void Q(Collection<w> collection) {
        synchronized (this.f5790o) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f5785j);
            linkedHashSet.removeAll(collection);
            W(linkedHashSet);
        }
    }

    public void S(List<x.k> list) {
        synchronized (this.f5790o) {
            this.f5788m = list;
        }
    }

    public void U(m1 m1Var) {
        synchronized (this.f5790o) {
        }
    }

    void W(Collection<w> collection) {
        X(collection, false);
    }

    void X(Collection<w> collection, boolean z9) {
        k2 k2Var;
        t0 d10;
        synchronized (this.f5790o) {
            w r9 = r(collection);
            j0.d v9 = v(collection, z9);
            Collection<w> q10 = q(collection, r9, v9);
            ArrayList<w> arrayList = new ArrayList(q10);
            arrayList.removeAll(this.f5786k);
            ArrayList<w> arrayList2 = new ArrayList(q10);
            arrayList2.retainAll(this.f5786k);
            ArrayList<w> arrayList3 = new ArrayList(this.f5786k);
            arrayList3.removeAll(q10);
            Map<w, c> B = B(arrayList, this.f5789n.f(), this.f5783h);
            try {
                Map<w, k2> s9 = s(z(), this.f5780e.n(), arrayList, arrayList2, B);
                Y(s9, q10);
                V(this.f5788m, q10, collection);
                for (w wVar : arrayList3) {
                    wVar.S(this.f5780e);
                }
                this.f5780e.l(arrayList3);
                if (!arrayList3.isEmpty()) {
                    for (w wVar2 : arrayList2) {
                        if (s9.containsKey(wVar2) && (d10 = (k2Var = s9.get(wVar2)).d()) != null && F(k2Var, wVar2.t())) {
                            wVar2.V(d10);
                        }
                    }
                }
                for (w wVar3 : arrayList) {
                    c cVar = B.get(wVar3);
                    Objects.requireNonNull(cVar);
                    wVar3.b(this.f5780e, cVar.f5798a, cVar.f5799b);
                    wVar3.U((k2) w0.h.k(s9.get(wVar3)));
                }
                if (this.f5791p) {
                    this.f5780e.k(arrayList);
                }
                for (w wVar4 : arrayList) {
                    wVar4.F();
                }
                this.f5785j.clear();
                this.f5785j.addAll(collection);
                this.f5786k.clear();
                this.f5786k.addAll(q10);
                this.f5793r = r9;
                this.f5794s = v9;
            } catch (IllegalArgumentException e10) {
                if (z9 || !G() || this.f5787l.a() == 2) {
                    throw e10;
                }
                X(collection, true);
            }
        }
    }

    @Override // x.i
    public p a() {
        return this.f5796u;
    }

    @Override // x.i
    public x.j c() {
        return this.f5795t;
    }

    public void f(androidx.camera.core.impl.w wVar) {
        synchronized (this.f5790o) {
            if (wVar == null) {
                wVar = a0.a();
            }
            if (!this.f5785j.isEmpty() && !this.f5789n.L().equals(wVar.L())) {
                throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
            }
            this.f5789n = wVar;
            i2 Q = wVar.Q(null);
            if (Q != null) {
                this.f5795t.k(true, Q.h());
            } else {
                this.f5795t.k(false, null);
            }
            this.f5780e.f(this.f5789n);
        }
    }

    public void g(Collection<w> collection) {
        synchronized (this.f5790o) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f5785j);
            linkedHashSet.addAll(collection);
            try {
                W(linkedHashSet);
            } catch (IllegalArgumentException e10) {
                throw new a(e10.getMessage());
            }
        }
    }

    public void j(boolean z9) {
        this.f5780e.j(z9);
    }

    public void o() {
        synchronized (this.f5790o) {
            if (!this.f5791p) {
                this.f5780e.k(this.f5786k);
                R();
                for (w wVar : this.f5786k) {
                    wVar.F();
                }
                this.f5791p = true;
            }
        }
    }

    w r(Collection<w> collection) {
        w wVar;
        synchronized (this.f5790o) {
            wVar = null;
            if (H()) {
                if (J(collection)) {
                    if (!L(this.f5793r)) {
                        wVar = u();
                    }
                } else if (I(collection)) {
                    wVar = K(this.f5793r) ? this.f5793r : t();
                }
            }
        }
        return wVar;
    }

    public void w() {
        synchronized (this.f5790o) {
            if (this.f5791p) {
                this.f5780e.l(new ArrayList(this.f5786k));
                p();
                this.f5791p = false;
            }
        }
    }

    public b y() {
        return this.f5784i;
    }
}
