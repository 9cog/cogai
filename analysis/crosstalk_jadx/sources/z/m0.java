package z;

import java.util.Objects;
import z.e0;
import z.o;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m0 {

    /* renamed from: a  reason: collision with root package name */
    f0 f16590a;

    /* renamed from: b  reason: collision with root package name */
    private e0.a f16591b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f16592a;

        a(f0 f0Var) {
            this.f16592a = f0Var;
        }

        @Override // b0.c
        public void b(Throwable th) {
            androidx.camera.core.impl.utils.q.a();
            f0 f0Var = this.f16592a;
            m0 m0Var = m0.this;
            if (f0Var == m0Var.f16590a) {
                m0Var.f16590a = null;
            }
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(androidx.camera.core.o oVar) {
        androidx.camera.core.impl.utils.q.a();
        w0.h.m(this.f16590a != null);
        Object d10 = oVar.x().a().d(this.f16590a.h());
        Objects.requireNonNull(d10);
        w0.h.m(((Integer) d10).intValue() == this.f16590a.g().get(0).intValue());
        this.f16591b.a().accept(e0.b.c(this.f16590a, oVar));
        this.f16590a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(f0 f0Var) {
        androidx.camera.core.impl.utils.q.a();
        w0.h.n(f0Var.g().size() == 1, "Cannot handle multi-image capture.");
        w0.h.n(this.f16590a == null, "Already has an existing request.");
        this.f16590a = f0Var;
        b0.f.b(f0Var.a(), new a(f0Var), a0.a.a());
    }

    public void d() {
    }

    public e0.a f(o.c cVar) {
        cVar.a().a(new w0.a() { // from class: z.k0
            @Override // w0.a
            public final void accept(Object obj) {
                m0.this.c((androidx.camera.core.o) obj);
            }
        });
        cVar.d().a(new w0.a() { // from class: z.l0
            @Override // w0.a
            public final void accept(Object obj) {
                m0.this.e((f0) obj);
            }
        });
        e0.a d10 = e0.a.d(cVar.b(), cVar.c());
        this.f16591b = d10;
        return d10;
    }
}
