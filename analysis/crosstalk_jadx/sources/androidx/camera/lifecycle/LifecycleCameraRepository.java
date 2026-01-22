package androidx.camera.lifecycle;

import androidx.camera.core.w;
import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.t;
import c0.e;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import w0.h;
import x.m1;
/* loaded from: classes.dex */
final class LifecycleCameraRepository {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2600a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<a, LifecycleCamera> f2601b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f2602c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayDeque<l> f2603d = new ArrayDeque<>();

    /* renamed from: e  reason: collision with root package name */
    y.a f2604e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LifecycleCameraRepositoryObserver implements k {

        /* renamed from: e  reason: collision with root package name */
        private final LifecycleCameraRepository f2605e;

        /* renamed from: f  reason: collision with root package name */
        private final l f2606f;

        LifecycleCameraRepositoryObserver(l lVar, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f2606f = lVar;
            this.f2605e = lifecycleCameraRepository;
        }

        l a() {
            return this.f2606f;
        }

        @t(g.a.ON_DESTROY)
        public void onDestroy(l lVar) {
            this.f2605e.l(lVar);
        }

        @t(g.a.ON_START)
        public void onStart(l lVar) {
            this.f2605e.h(lVar);
        }

        @t(g.a.ON_STOP)
        public void onStop(l lVar) {
            this.f2605e.i(lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class a {
        static a a(l lVar, e.b bVar) {
            return new androidx.camera.lifecycle.a(lVar, bVar);
        }

        public abstract e.b b();

        public abstract l c();
    }

    private LifecycleCameraRepositoryObserver d(l lVar) {
        synchronized (this.f2600a) {
            for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.f2602c.keySet()) {
                if (lVar.equals(lifecycleCameraRepositoryObserver.a())) {
                    return lifecycleCameraRepositoryObserver;
                }
            }
            return null;
        }
    }

    private boolean f(l lVar) {
        synchronized (this.f2600a) {
            LifecycleCameraRepositoryObserver d10 = d(lVar);
            if (d10 == null) {
                return false;
            }
            for (a aVar : this.f2602c.get(d10)) {
                if (!((LifecycleCamera) h.k(this.f2601b.get(aVar))).r().isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    private void g(LifecycleCamera lifecycleCamera) {
        synchronized (this.f2600a) {
            l q10 = lifecycleCamera.q();
            a a10 = a.a(q10, lifecycleCamera.p().y());
            LifecycleCameraRepositoryObserver d10 = d(q10);
            Set<a> hashSet = d10 != null ? this.f2602c.get(d10) : new HashSet<>();
            hashSet.add(a10);
            this.f2601b.put(a10, lifecycleCamera);
            if (d10 == null) {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(q10, this);
                this.f2602c.put(lifecycleCameraRepositoryObserver, hashSet);
                q10.getLifecycle().a(lifecycleCameraRepositoryObserver);
            }
        }
    }

    private void j(l lVar) {
        synchronized (this.f2600a) {
            LifecycleCameraRepositoryObserver d10 = d(lVar);
            if (d10 == null) {
                return;
            }
            for (a aVar : this.f2602c.get(d10)) {
                ((LifecycleCamera) h.k(this.f2601b.get(aVar))).t();
            }
        }
    }

    private void m(l lVar) {
        synchronized (this.f2600a) {
            for (a aVar : this.f2602c.get(d(lVar))) {
                LifecycleCamera lifecycleCamera = this.f2601b.get(aVar);
                if (!((LifecycleCamera) h.k(lifecycleCamera)).r().isEmpty()) {
                    lifecycleCamera.v();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LifecycleCamera lifecycleCamera, m1 m1Var, List<x.k> list, Collection<w> collection, y.a aVar) {
        synchronized (this.f2600a) {
            h.a(!collection.isEmpty());
            this.f2604e = aVar;
            l q10 = lifecycleCamera.q();
            Set<a> set = this.f2602c.get(d(q10));
            y.a aVar2 = this.f2604e;
            if (aVar2 == null || aVar2.a() != 2) {
                for (a aVar3 : set) {
                    LifecycleCamera lifecycleCamera2 = (LifecycleCamera) h.k(this.f2601b.get(aVar3));
                    if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.r().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                lifecycleCamera.p().U(m1Var);
                lifecycleCamera.p().S(list);
                lifecycleCamera.e(collection);
                if (q10.getLifecycle().b().i(g.b.STARTED)) {
                    h(q10);
                }
            } catch (e.a e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleCamera b(l lVar, c0.e eVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f2600a) {
            h.b(this.f2601b.get(a.a(lVar, eVar.y())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
            if (lVar.getLifecycle().b() == g.b.DESTROYED) {
                throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
            }
            lifecycleCamera = new LifecycleCamera(lVar, eVar);
            if (eVar.E().isEmpty()) {
                lifecycleCamera.t();
            }
            g(lifecycleCamera);
        }
        return lifecycleCamera;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleCamera c(l lVar, e.b bVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f2600a) {
            lifecycleCamera = this.f2601b.get(a.a(lVar, bVar));
        }
        return lifecycleCamera;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Collection<LifecycleCamera> e() {
        Collection<LifecycleCamera> unmodifiableCollection;
        synchronized (this.f2600a) {
            unmodifiableCollection = Collections.unmodifiableCollection(this.f2601b.values());
        }
        return unmodifiableCollection;
    }

    void h(l lVar) {
        ArrayDeque<l> arrayDeque;
        synchronized (this.f2600a) {
            if (f(lVar)) {
                if (!this.f2603d.isEmpty()) {
                    y.a aVar = this.f2604e;
                    if (aVar == null || aVar.a() != 2) {
                        l peek = this.f2603d.peek();
                        if (!lVar.equals(peek)) {
                            j(peek);
                            this.f2603d.remove(lVar);
                            arrayDeque = this.f2603d;
                        }
                    }
                    m(lVar);
                }
                arrayDeque = this.f2603d;
                arrayDeque.push(lVar);
                m(lVar);
            }
        }
    }

    void i(l lVar) {
        synchronized (this.f2600a) {
            this.f2603d.remove(lVar);
            j(lVar);
            if (!this.f2603d.isEmpty()) {
                m(this.f2603d.peek());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        synchronized (this.f2600a) {
            for (a aVar : this.f2601b.keySet()) {
                LifecycleCamera lifecycleCamera = this.f2601b.get(aVar);
                lifecycleCamera.u();
                i(lifecycleCamera.q());
            }
        }
    }

    void l(l lVar) {
        synchronized (this.f2600a) {
            LifecycleCameraRepositoryObserver d10 = d(lVar);
            if (d10 == null) {
                return;
            }
            i(lVar);
            for (a aVar : this.f2602c.get(d10)) {
                this.f2601b.remove(aVar);
            }
            this.f2602c.remove(d10);
            d10.a().getLifecycle().c(d10);
        }
    }
}
