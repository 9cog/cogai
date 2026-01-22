package z;

import android.util.Log;
import androidx.camera.core.e;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import z.v0;
/* loaded from: classes.dex */
public class r0 implements e.a, v0.a {

    /* renamed from: b  reason: collision with root package name */
    final q f16618b;

    /* renamed from: c  reason: collision with root package name */
    r f16619c;

    /* renamed from: d  reason: collision with root package name */
    private i0 f16620d;

    /* renamed from: e  reason: collision with root package name */
    private final List<i0> f16621e;

    /* renamed from: a  reason: collision with root package name */
    final Deque<v0> f16617a = new ArrayDeque();

    /* renamed from: f  reason: collision with root package name */
    boolean f16622f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f16623a;

        a(j jVar) {
            this.f16623a = jVar;
        }

        @Override // b0.c
        public void b(Throwable th) {
            if (this.f16623a.b()) {
                return;
            }
            if (th instanceof x.j0) {
                r0.this.f16619c.j((x.j0) th);
            } else {
                r0.this.f16619c.j(new x.j0(2, "Failed to submit capture request", th));
            }
            r0.this.f16618b.c();
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
            r0.this.f16618b.c();
        }
    }

    public r0(q qVar) {
        androidx.camera.core.impl.utils.q.a();
        this.f16618b = qVar;
        this.f16621e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f16620d = null;
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(i0 i0Var) {
        this.f16621e.remove(i0Var);
    }

    private b5.a<Void> m(j jVar) {
        androidx.camera.core.impl.utils.q.a();
        this.f16618b.b();
        b5.a<Void> a10 = this.f16618b.a(jVar.a());
        b0.f.b(a10, new a(jVar), a0.a.d());
        return a10;
    }

    private void n(final i0 i0Var) {
        w0.h.m(!f());
        this.f16620d = i0Var;
        i0Var.m().g(new Runnable() { // from class: z.o0
            @Override // java.lang.Runnable
            public final void run() {
                r0.this.h();
            }
        }, a0.a.a());
        this.f16621e.add(i0Var);
        i0Var.n().g(new Runnable() { // from class: z.p0
            @Override // java.lang.Runnable
            public final void run() {
                r0.this.i(i0Var);
            }
        }, a0.a.a());
    }

    @Override // androidx.camera.core.e.a
    public void a(androidx.camera.core.o oVar) {
        a0.a.d().execute(new Runnable() { // from class: z.q0
            @Override // java.lang.Runnable
            public final void run() {
                r0.this.g();
            }
        });
    }

    @Override // z.v0.a
    public void b(v0 v0Var) {
        androidx.camera.core.impl.utils.q.a();
        x.r0.a("TakePictureManager", "Add a new request for retrying.");
        this.f16617a.addFirst(v0Var);
        g();
    }

    public void e() {
        androidx.camera.core.impl.utils.q.a();
        x.j0 j0Var = new x.j0(3, "Camera is closed.", null);
        for (v0 v0Var : this.f16617a) {
            v0Var.r(j0Var);
        }
        this.f16617a.clear();
        for (i0 i0Var : new ArrayList(this.f16621e)) {
            i0Var.j(j0Var);
        }
    }

    boolean f() {
        return this.f16620d != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        androidx.camera.core.impl.utils.q.a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (f()) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
        } else if (this.f16622f) {
            Log.d("TakePictureManager", "The class is paused.");
        } else if (this.f16619c.h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
        } else {
            v0 poll = this.f16617a.poll();
            if (poll == null) {
                Log.d("TakePictureManager", "No new request.");
                return;
            }
            i0 i0Var = new i0(poll, this);
            n(i0Var);
            w0.d<j, f0> e10 = this.f16619c.e(poll, i0Var, i0Var.m());
            j jVar = e10.f15826a;
            Objects.requireNonNull(jVar);
            f0 f0Var = e10.f15827b;
            Objects.requireNonNull(f0Var);
            this.f16619c.l(f0Var);
            i0Var.s(m(jVar));
        }
    }

    public void j() {
        androidx.camera.core.impl.utils.q.a();
        this.f16622f = true;
        i0 i0Var = this.f16620d;
        if (i0Var != null) {
            i0Var.k();
        }
    }

    public void k() {
        androidx.camera.core.impl.utils.q.a();
        this.f16622f = false;
        g();
    }

    public void l(r rVar) {
        androidx.camera.core.impl.utils.q.a();
        this.f16619c = rVar;
        rVar.k(this);
    }
}
