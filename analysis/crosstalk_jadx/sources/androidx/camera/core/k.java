package androidx.camera.core;

import androidx.camera.core.e;
import androidx.camera.core.impl.o1;
import androidx.camera.core.k;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k extends i {

    /* renamed from: t  reason: collision with root package name */
    final Executor f2513t;

    /* renamed from: u  reason: collision with root package name */
    private final Object f2514u = new Object();

    /* renamed from: v  reason: collision with root package name */
    o f2515v;

    /* renamed from: w  reason: collision with root package name */
    private b f2516w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f2517a;

        a(b bVar) {
            this.f2517a = bVar;
        }

        @Override // b0.c
        public void b(Throwable th) {
            this.f2517a.close();
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends e {

        /* renamed from: h  reason: collision with root package name */
        final WeakReference<k> f2519h;

        b(o oVar, k kVar) {
            super(oVar);
            this.f2519h = new WeakReference<>(kVar);
            a(new e.a() { // from class: androidx.camera.core.l
                @Override // androidx.camera.core.e.a
                public final void a(o oVar2) {
                    k.b.this.i(oVar2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(o oVar) {
            final k kVar = this.f2519h.get();
            if (kVar != null) {
                kVar.f2513t.execute(new Runnable() { // from class: androidx.camera.core.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.this.z();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Executor executor) {
        this.f2513t = executor;
    }

    @Override // androidx.camera.core.i
    o d(o1 o1Var) {
        return o1Var.acquireLatestImage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.i
    public void g() {
        synchronized (this.f2514u) {
            o oVar = this.f2515v;
            if (oVar != null) {
                oVar.close();
                this.f2515v = null;
            }
        }
    }

    @Override // androidx.camera.core.i
    void o(o oVar) {
        synchronized (this.f2514u) {
            if (!this.f2252s) {
                oVar.close();
            } else if (this.f2516w == null) {
                b bVar = new b(oVar, this);
                this.f2516w = bVar;
                b0.f.b(e(bVar), new a(bVar), a0.a.a());
            } else {
                if (oVar.x().c() <= this.f2516w.x().c()) {
                    oVar.close();
                } else {
                    o oVar2 = this.f2515v;
                    if (oVar2 != null) {
                        oVar2.close();
                    }
                    this.f2515v = oVar;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        synchronized (this.f2514u) {
            this.f2516w = null;
            o oVar = this.f2515v;
            if (oVar != null) {
                this.f2515v = null;
                o(oVar);
            }
        }
    }
}
