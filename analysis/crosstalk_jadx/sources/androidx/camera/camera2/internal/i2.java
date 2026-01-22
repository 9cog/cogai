package androidx.camera.camera2.internal;

import androidx.camera.core.impl.q0;
import r.a;
/* loaded from: classes.dex */
final class i2 extends n0 {

    /* renamed from: c  reason: collision with root package name */
    static final i2 f1890c = new i2(new u.j());

    /* renamed from: b  reason: collision with root package name */
    private final u.j f1891b;

    private i2(u.j jVar) {
        this.f1891b = jVar;
    }

    @Override // androidx.camera.camera2.internal.n0, androidx.camera.core.impl.q0.b
    public void a(androidx.camera.core.impl.u2<?> u2Var, q0.a aVar) {
        super.a(u2Var, aVar);
        if (!(u2Var instanceof androidx.camera.core.impl.j1)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        androidx.camera.core.impl.j1 j1Var = (androidx.camera.core.impl.j1) u2Var;
        a.C0202a c0202a = new a.C0202a();
        if (j1Var.X()) {
            this.f1891b.a(j1Var.S(), c0202a);
        }
        aVar.e(c0202a.c());
    }
}
