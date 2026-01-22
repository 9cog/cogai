package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.core.impl.h2;
/* loaded from: classes.dex */
final class i1 implements h2.d {

    /* renamed from: a  reason: collision with root package name */
    static final i1 f1889a = new i1();

    @Override // androidx.camera.core.impl.h2.d
    public void a(Size size, androidx.camera.core.impl.u2<?> u2Var, h2.b bVar) {
        androidx.camera.core.impl.h2 n10 = u2Var.n(null);
        androidx.camera.core.impl.t0 S = androidx.camera.core.impl.x1.S();
        int l10 = androidx.camera.core.impl.h2.a().l();
        if (n10 != null) {
            l10 = n10.l();
            bVar.a(n10.b());
            bVar.c(n10.i());
            bVar.b(n10.g());
            S = n10.d();
        }
        bVar.r(S);
        if (u2Var instanceof androidx.camera.core.impl.z1) {
            u.o.b(size, bVar);
        }
        r.a aVar = new r.a(u2Var);
        bVar.t(aVar.V(l10));
        bVar.e(aVar.W(m1.b()));
        bVar.k(aVar.Z(l1.b()));
        bVar.d(r1.d(aVar.Y(m0.c())));
        androidx.camera.core.impl.u1 V = androidx.camera.core.impl.u1.V();
        V.v(r.a.M, aVar.S(r.c.e()));
        V.v(r.a.O, aVar.X(null));
        V.v(r.a.I, Long.valueOf(aVar.a0(-1L)));
        bVar.g(V);
        bVar.g(aVar.T());
    }
}
