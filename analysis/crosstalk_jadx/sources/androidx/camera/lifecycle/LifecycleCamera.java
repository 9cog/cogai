package androidx.camera.lifecycle;

import android.os.Build;
import androidx.camera.core.w;
import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.t;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import x.i;
import x.j;
import x.p;
/* loaded from: classes.dex */
final class LifecycleCamera implements k, i {

    /* renamed from: f  reason: collision with root package name */
    private final l f2595f;

    /* renamed from: g  reason: collision with root package name */
    private final c0.e f2596g;

    /* renamed from: e  reason: collision with root package name */
    private final Object f2594e = new Object();

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f2597h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2598i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f2599j = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleCamera(l lVar, c0.e eVar) {
        this.f2595f = lVar;
        this.f2596g = eVar;
        if (lVar.getLifecycle().b().i(g.b.STARTED)) {
            eVar.o();
        } else {
            eVar.w();
        }
        lVar.getLifecycle().a(this);
    }

    @Override // x.i
    public p a() {
        return this.f2596g.a();
    }

    @Override // x.i
    public j c() {
        return this.f2596g.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Collection<w> collection) {
        synchronized (this.f2594e) {
            this.f2596g.g(collection);
        }
    }

    public void f(androidx.camera.core.impl.w wVar) {
        this.f2596g.f(wVar);
    }

    @t(g.a.ON_DESTROY)
    public void onDestroy(l lVar) {
        synchronized (this.f2594e) {
            c0.e eVar = this.f2596g;
            eVar.Q(eVar.E());
        }
    }

    @t(g.a.ON_PAUSE)
    public void onPause(l lVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f2596g.j(false);
        }
    }

    @t(g.a.ON_RESUME)
    public void onResume(l lVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f2596g.j(true);
        }
    }

    @t(g.a.ON_START)
    public void onStart(l lVar) {
        synchronized (this.f2594e) {
            if (!this.f2598i && !this.f2599j) {
                this.f2596g.o();
                this.f2597h = true;
            }
        }
    }

    @t(g.a.ON_STOP)
    public void onStop(l lVar) {
        synchronized (this.f2594e) {
            if (!this.f2598i && !this.f2599j) {
                this.f2596g.w();
                this.f2597h = false;
            }
        }
    }

    public c0.e p() {
        return this.f2596g;
    }

    public l q() {
        l lVar;
        synchronized (this.f2594e) {
            lVar = this.f2595f;
        }
        return lVar;
    }

    public List<w> r() {
        List<w> unmodifiableList;
        synchronized (this.f2594e) {
            unmodifiableList = Collections.unmodifiableList(this.f2596g.E());
        }
        return unmodifiableList;
    }

    public boolean s(w wVar) {
        boolean contains;
        synchronized (this.f2594e) {
            contains = this.f2596g.E().contains(wVar);
        }
        return contains;
    }

    public void t() {
        synchronized (this.f2594e) {
            if (this.f2598i) {
                return;
            }
            onStop(this.f2595f);
            this.f2598i = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u() {
        synchronized (this.f2594e) {
            c0.e eVar = this.f2596g;
            eVar.Q(eVar.E());
        }
    }

    public void v() {
        synchronized (this.f2594e) {
            if (this.f2598i) {
                this.f2598i = false;
                if (this.f2595f.getLifecycle().b().i(g.b.STARTED)) {
                    onStart(this.f2595f);
                }
            }
        }
    }
}
