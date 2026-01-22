package androidx.camera.core;

import androidx.camera.core.impl.o1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j extends i {

    /* loaded from: classes.dex */
    class a implements b0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f2511a;

        a(o oVar) {
            this.f2511a = oVar;
        }

        @Override // b0.c
        public void b(Throwable th) {
            this.f2511a.close();
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    @Override // androidx.camera.core.i
    o d(o1 o1Var) {
        return o1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.i
    public void g() {
    }

    @Override // androidx.camera.core.i
    void o(o oVar) {
        b0.f.b(e(oVar), new a(oVar), a0.a.a());
    }
}
