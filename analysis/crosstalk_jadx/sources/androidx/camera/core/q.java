package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.e;
import androidx.camera.core.impl.o1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import x.k0;
import x.r0;
/* loaded from: classes.dex */
public class q implements o1, e.a {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2540a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.camera.core.impl.k f2541b;

    /* renamed from: c  reason: collision with root package name */
    private int f2542c;

    /* renamed from: d  reason: collision with root package name */
    private o1.a f2543d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2544e;

    /* renamed from: f  reason: collision with root package name */
    private final o1 f2545f;

    /* renamed from: g  reason: collision with root package name */
    o1.a f2546g;

    /* renamed from: h  reason: collision with root package name */
    private Executor f2547h;

    /* renamed from: i  reason: collision with root package name */
    private final LongSparseArray<k0> f2548i;

    /* renamed from: j  reason: collision with root package name */
    private final LongSparseArray<o> f2549j;

    /* renamed from: k  reason: collision with root package name */
    private int f2550k;

    /* renamed from: l  reason: collision with root package name */
    private final List<o> f2551l;

    /* renamed from: m  reason: collision with root package name */
    private final List<o> f2552m;

    /* loaded from: classes.dex */
    class a extends androidx.camera.core.impl.k {
        a() {
        }

        @Override // androidx.camera.core.impl.k
        public void b(androidx.camera.core.impl.t tVar) {
            super.b(tVar);
            q.this.r(tVar);
        }
    }

    public q(int i10, int i11, int i12, int i13) {
        this(i(i10, i11, i12, i13));
    }

    q(o1 o1Var) {
        this.f2540a = new Object();
        this.f2541b = new a();
        this.f2542c = 0;
        this.f2543d = new o1.a() { // from class: x.s0
            @Override // androidx.camera.core.impl.o1.a
            public final void a(o1 o1Var2) {
                androidx.camera.core.q.this.o(o1Var2);
            }
        };
        this.f2544e = false;
        this.f2548i = new LongSparseArray<>();
        this.f2549j = new LongSparseArray<>();
        this.f2552m = new ArrayList();
        this.f2545f = o1Var;
        this.f2550k = 0;
        this.f2551l = new ArrayList(d());
    }

    private static o1 i(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void j(o oVar) {
        synchronized (this.f2540a) {
            int indexOf = this.f2551l.indexOf(oVar);
            if (indexOf >= 0) {
                this.f2551l.remove(indexOf);
                int i10 = this.f2550k;
                if (indexOf <= i10) {
                    this.f2550k = i10 - 1;
                }
            }
            this.f2552m.remove(oVar);
            if (this.f2542c > 0) {
                m(this.f2545f);
            }
        }
    }

    private void k(u uVar) {
        final o1.a aVar;
        Executor executor;
        synchronized (this.f2540a) {
            aVar = null;
            if (this.f2551l.size() < d()) {
                uVar.a(this);
                this.f2551l.add(uVar);
                aVar = this.f2546g;
                executor = this.f2547h;
            } else {
                r0.a("TAG", "Maximum image number reached.");
                uVar.close();
                executor = null;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: x.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.camera.core.q.this.n(aVar);
                    }
                });
            } else {
                aVar.a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(o1.a aVar) {
        aVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(o1 o1Var) {
        synchronized (this.f2540a) {
            this.f2542c++;
        }
        m(o1Var);
    }

    private void p() {
        synchronized (this.f2540a) {
            for (int size = this.f2548i.size() - 1; size >= 0; size--) {
                k0 valueAt = this.f2548i.valueAt(size);
                long c10 = valueAt.c();
                o oVar = this.f2549j.get(c10);
                if (oVar != null) {
                    this.f2549j.remove(c10);
                    this.f2548i.removeAt(size);
                    k(new u(oVar, valueAt));
                }
            }
            q();
        }
    }

    private void q() {
        synchronized (this.f2540a) {
            if (this.f2549j.size() != 0 && this.f2548i.size() != 0) {
                Long valueOf = Long.valueOf(this.f2549j.keyAt(0));
                Long valueOf2 = Long.valueOf(this.f2548i.keyAt(0));
                w0.h.a(valueOf2.equals(valueOf) ? false : true);
                if (valueOf2.longValue() > valueOf.longValue()) {
                    for (int size = this.f2549j.size() - 1; size >= 0; size--) {
                        if (this.f2549j.keyAt(size) < valueOf2.longValue()) {
                            this.f2549j.valueAt(size).close();
                            this.f2549j.removeAt(size);
                        }
                    }
                } else {
                    for (int size2 = this.f2548i.size() - 1; size2 >= 0; size2--) {
                        if (this.f2548i.keyAt(size2) < valueOf.longValue()) {
                            this.f2548i.removeAt(size2);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.camera.core.e.a
    public void a(o oVar) {
        synchronized (this.f2540a) {
            j(oVar);
        }
    }

    @Override // androidx.camera.core.impl.o1
    public o acquireLatestImage() {
        synchronized (this.f2540a) {
            if (this.f2551l.isEmpty()) {
                return null;
            }
            if (this.f2550k < this.f2551l.size()) {
                ArrayList<o> arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f2551l.size() - 1; i10++) {
                    if (!this.f2552m.contains(this.f2551l.get(i10))) {
                        arrayList.add(this.f2551l.get(i10));
                    }
                }
                for (o oVar : arrayList) {
                    oVar.close();
                }
                int size = this.f2551l.size() - 1;
                List<o> list = this.f2551l;
                this.f2550k = size + 1;
                o oVar2 = list.get(size);
                this.f2552m.add(oVar2);
                return oVar2;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int b() {
        int b10;
        synchronized (this.f2540a) {
            b10 = this.f2545f.b();
        }
        return b10;
    }

    @Override // androidx.camera.core.impl.o1
    public void c() {
        synchronized (this.f2540a) {
            this.f2545f.c();
            this.f2546g = null;
            this.f2547h = null;
            this.f2542c = 0;
        }
    }

    @Override // androidx.camera.core.impl.o1
    public void close() {
        synchronized (this.f2540a) {
            if (this.f2544e) {
                return;
            }
            for (o oVar : new ArrayList(this.f2551l)) {
                oVar.close();
            }
            this.f2551l.clear();
            this.f2545f.close();
            this.f2544e = true;
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int d() {
        int d10;
        synchronized (this.f2540a) {
            d10 = this.f2545f.d();
        }
        return d10;
    }

    @Override // androidx.camera.core.impl.o1
    public o e() {
        synchronized (this.f2540a) {
            if (this.f2551l.isEmpty()) {
                return null;
            }
            if (this.f2550k < this.f2551l.size()) {
                List<o> list = this.f2551l;
                int i10 = this.f2550k;
                this.f2550k = i10 + 1;
                o oVar = list.get(i10);
                this.f2552m.add(oVar);
                return oVar;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    @Override // androidx.camera.core.impl.o1
    public void f(o1.a aVar, Executor executor) {
        synchronized (this.f2540a) {
            this.f2546g = (o1.a) w0.h.k(aVar);
            this.f2547h = (Executor) w0.h.k(executor);
            this.f2545f.f(this.f2543d, executor);
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int getHeight() {
        int height;
        synchronized (this.f2540a) {
            height = this.f2545f.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.o1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2540a) {
            surface = this.f2545f.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.o1
    public int getWidth() {
        int width;
        synchronized (this.f2540a) {
            width = this.f2545f.getWidth();
        }
        return width;
    }

    public androidx.camera.core.impl.k l() {
        return this.f2541b;
    }

    void m(o1 o1Var) {
        synchronized (this.f2540a) {
            if (this.f2544e) {
                return;
            }
            int size = this.f2549j.size() + this.f2551l.size();
            if (size >= o1Var.d()) {
                r0.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                return;
            }
            do {
                o oVar = null;
                try {
                    oVar = o1Var.e();
                    if (oVar != null) {
                        this.f2542c--;
                        size++;
                        this.f2549j.put(oVar.x().c(), oVar);
                        p();
                    }
                } catch (IllegalStateException e10) {
                    r0.b("MetadataImageReader", "Failed to acquire next image.", e10);
                }
                if (oVar == null || this.f2542c <= 0) {
                    break;
                }
            } while (size < o1Var.d());
        }
    }

    void r(androidx.camera.core.impl.t tVar) {
        synchronized (this.f2540a) {
            if (this.f2544e) {
                return;
            }
            this.f2548i.put(tVar.c(), new c0.b(tVar));
            p();
        }
    }
}
