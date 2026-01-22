package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f3656a;

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<e0> f3657b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<e0, a> f3658c = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final androidx.lifecycle.g f3659a;

        /* renamed from: b  reason: collision with root package name */
        private androidx.lifecycle.j f3660b;

        a(androidx.lifecycle.g gVar, androidx.lifecycle.j jVar) {
            this.f3659a = gVar;
            this.f3660b = jVar;
            gVar.a(jVar);
        }

        void a() {
            this.f3659a.c(this.f3660b);
            this.f3660b = null;
        }
    }

    public p(Runnable runnable) {
        this.f3656a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(e0 e0Var, androidx.lifecycle.l lVar, g.a aVar) {
        if (aVar == g.a.ON_DESTROY) {
            l(e0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(g.b bVar, e0 e0Var, androidx.lifecycle.l lVar, g.a aVar) {
        if (aVar == g.a.m(bVar)) {
            c(e0Var);
        } else if (aVar == g.a.ON_DESTROY) {
            l(e0Var);
        } else if (aVar == g.a.i(bVar)) {
            this.f3657b.remove(e0Var);
            this.f3656a.run();
        }
    }

    public void c(e0 e0Var) {
        this.f3657b.add(e0Var);
        this.f3656a.run();
    }

    public void d(final e0 e0Var, androidx.lifecycle.l lVar) {
        c(e0Var);
        androidx.lifecycle.g lifecycle = lVar.getLifecycle();
        a remove = this.f3658c.remove(e0Var);
        if (remove != null) {
            remove.a();
        }
        this.f3658c.put(e0Var, new a(lifecycle, new androidx.lifecycle.j() { // from class: androidx.core.view.n
            @Override // androidx.lifecycle.j
            public final void g(androidx.lifecycle.l lVar2, g.a aVar) {
                p.this.f(e0Var, lVar2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void e(final e0 e0Var, androidx.lifecycle.l lVar, final g.b bVar) {
        androidx.lifecycle.g lifecycle = lVar.getLifecycle();
        a remove = this.f3658c.remove(e0Var);
        if (remove != null) {
            remove.a();
        }
        this.f3658c.put(e0Var, new a(lifecycle, new androidx.lifecycle.j() { // from class: androidx.core.view.o
            @Override // androidx.lifecycle.j
            public final void g(androidx.lifecycle.l lVar2, g.a aVar) {
                p.this.g(bVar, e0Var, lVar2, aVar);
            }
        }));
    }

    public void h(Menu menu, MenuInflater menuInflater) {
        Iterator<e0> it = this.f3657b.iterator();
        while (it.hasNext()) {
            it.next().c(menu, menuInflater);
        }
    }

    public void i(Menu menu) {
        Iterator<e0> it = this.f3657b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public boolean j(MenuItem menuItem) {
        Iterator<e0> it = this.f3657b.iterator();
        while (it.hasNext()) {
            if (it.next().a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void k(Menu menu) {
        Iterator<e0> it = this.f3657b.iterator();
        while (it.hasNext()) {
            it.next().d(menu);
        }
    }

    public void l(e0 e0Var) {
        this.f3657b.remove(e0Var);
        a remove = this.f3658c.remove(e0Var);
        if (remove != null) {
            remove.a();
        }
        this.f3656a.run();
    }
}
