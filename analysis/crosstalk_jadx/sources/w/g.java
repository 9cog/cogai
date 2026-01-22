package w;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.s;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.t0;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import r.a;
import x.j;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: c  reason: collision with root package name */
    private final s f15816c;

    /* renamed from: d  reason: collision with root package name */
    final Executor f15817d;

    /* renamed from: g  reason: collision with root package name */
    c.a<Void> f15820g;

    /* renamed from: a  reason: collision with root package name */
    private boolean f15814a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f15815b = false;

    /* renamed from: e  reason: collision with root package name */
    final Object f15818e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private a.C0202a f15819f = new a.C0202a();

    /* renamed from: h  reason: collision with root package name */
    private final s.c f15821h = new s.c() { // from class: w.f
        @Override // androidx.camera.camera2.internal.s.c
        public final boolean a(TotalCaptureResult totalCaptureResult) {
            boolean q10;
            q10 = g.this.q(totalCaptureResult);
            return q10;
        }
    };

    public g(s sVar, Executor executor) {
        this.f15816c = sVar;
        this.f15817d = executor;
    }

    private void h(j jVar) {
        synchronized (this.f15818e) {
            for (t0.a aVar : jVar.c()) {
                this.f15819f.a().v(aVar, jVar.a(aVar));
            }
        }
    }

    private void j() {
        synchronized (this.f15818e) {
            this.f15819f = new a.C0202a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(final c.a aVar) {
        this.f15817d.execute(new Runnable() { // from class: w.a
            @Override // java.lang.Runnable
            public final void run() {
                g.this.m(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p(final c.a aVar) {
        this.f15817d.execute(new Runnable() { // from class: w.b
            @Override // java.lang.Runnable
            public final void run() {
                g.this.o(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ boolean q(TotalCaptureResult totalCaptureResult) {
        c.a<Void> aVar;
        Integer num;
        if (this.f15820g != null) {
            Object tag = totalCaptureResult.getRequest().getTag();
            if ((tag instanceof o2) && (num = (Integer) ((o2) tag).d("Camera2CameraControl")) != null && num.equals(Integer.valueOf(this.f15820g.hashCode()))) {
                aVar = this.f15820g;
                this.f15820g = null;
                if (aVar == null) {
                    aVar.c(null);
                    return false;
                }
                return false;
            }
        }
        aVar = null;
        if (aVar == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void r(boolean z9) {
        if (this.f15814a == z9) {
            return;
        }
        this.f15814a = z9;
        if (z9) {
            if (this.f15815b) {
                v();
                return;
            }
            return;
        }
        c.a<Void> aVar = this.f15820g;
        if (aVar != null) {
            aVar.f(new j.a("The camera control has became inactive."));
            this.f15820g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void o(c.a<Void> aVar) {
        this.f15815b = true;
        c.a<Void> aVar2 = this.f15820g;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.f15820g = aVar;
        if (this.f15814a) {
            v();
        }
        if (aVar2 != null) {
            aVar2.f(new j.a("Camera2CameraControl was updated with new options."));
        }
    }

    private void v() {
        this.f15816c.d0();
        this.f15815b = false;
    }

    public b5.a<Void> g(j jVar) {
        h(jVar);
        return b0.f.j(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: w.e
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object n10;
                n10 = g.this.n(aVar);
                return n10;
            }
        }));
    }

    public b5.a<Void> i() {
        j();
        return b0.f.j(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: w.d
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object p10;
                p10 = g.this.p(aVar);
                return p10;
            }
        }));
    }

    public r.a k() {
        r.a c10;
        synchronized (this.f15818e) {
            if (this.f15820g != null) {
                this.f15819f.a().v(r.a.N, Integer.valueOf(this.f15820g.hashCode()));
            }
            c10 = this.f15819f.c();
        }
        return c10;
    }

    public s.c l() {
        return this.f15821h;
    }

    public void s(final boolean z9) {
        this.f15817d.execute(new Runnable() { // from class: w.c
            @Override // java.lang.Runnable
            public final void run() {
                g.this.r(z9);
            }
        });
    }
}
