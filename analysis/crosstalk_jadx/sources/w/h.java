package w;

import androidx.camera.camera2.internal.l0;
import androidx.camera.core.impl.f0;
import x.p;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final l0 f15822a;

    public h(l0 l0Var) {
        this.f15822a = l0Var;
    }

    public static h a(p pVar) {
        f0 d10 = ((f0) pVar).d();
        w0.h.b(d10 instanceof l0, "CameraInfo doesn't contain Camera2 implementation.");
        return ((l0) d10).m();
    }

    public String b() {
        return this.f15822a.b();
    }
}
