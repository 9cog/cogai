package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.v2;
/* loaded from: classes.dex */
public final class j1 implements androidx.camera.core.impl.v2 {

    /* renamed from: b  reason: collision with root package name */
    final b2 f1901b;

    public j1(Context context) {
        this.f1901b = b2.c(context);
    }

    @Override // androidx.camera.core.impl.v2
    public androidx.camera.core.impl.t0 a(v2.b bVar, int i10) {
        androidx.camera.core.impl.u1 V = androidx.camera.core.impl.u1.V();
        h2.b bVar2 = new h2.b();
        bVar2.t(k3.b(bVar, i10));
        V.v(androidx.camera.core.impl.u2.f2406r, bVar2.o());
        V.v(androidx.camera.core.impl.u2.f2408t, i1.f1889a);
        q0.a aVar = new q0.a();
        aVar.r(k3.a(bVar, i10));
        V.v(androidx.camera.core.impl.u2.f2407s, aVar.h());
        V.v(androidx.camera.core.impl.u2.f2409u, bVar == v2.b.IMAGE_CAPTURE ? i2.f1890c : n0.f1949a);
        if (bVar == v2.b.PREVIEW) {
            V.v(androidx.camera.core.impl.n1.f2367n, this.f1901b.f());
        }
        V.v(androidx.camera.core.impl.n1.f2362i, Integer.valueOf(this.f1901b.d(true).getRotation()));
        if (bVar == v2.b.VIDEO_CAPTURE || bVar == v2.b.STREAM_SHARING) {
            V.v(androidx.camera.core.impl.u2.f2413y, Boolean.TRUE);
        }
        return androidx.camera.core.impl.x1.T(V);
    }
}
