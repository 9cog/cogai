package androidx.camera.camera2.internal;

import androidx.camera.core.impl.q0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n0 implements q0.b {

    /* renamed from: a  reason: collision with root package name */
    static final n0 f1949a = new n0();

    @Override // androidx.camera.core.impl.q0.b
    public void a(androidx.camera.core.impl.u2<?> u2Var, q0.a aVar) {
        androidx.camera.core.impl.q0 w9 = u2Var.w(null);
        androidx.camera.core.impl.t0 S = androidx.camera.core.impl.x1.S();
        int h10 = androidx.camera.core.impl.q0.a().h();
        if (w9 != null) {
            h10 = w9.h();
            aVar.a(w9.b());
            S = w9.e();
        }
        aVar.q(S);
        r.a aVar2 = new r.a(u2Var);
        aVar.r(aVar2.V(h10));
        aVar.c(r1.d(aVar2.Y(m0.c())));
        aVar.e(aVar2.T());
    }
}
