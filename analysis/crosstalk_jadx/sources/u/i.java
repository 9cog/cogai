package u;

import androidx.camera.core.impl.b2;
import androidx.camera.core.impl.x0;
import java.util.List;
import t.b0;
import t.g0;
import x.r0;
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15613a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f15614b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f15615c;

    public i(b2 b2Var, b2 b2Var2) {
        this.f15613a = b2Var2.a(g0.class);
        this.f15614b = b2Var.a(b0.class);
        this.f15615c = b2Var.a(t.j.class);
    }

    public void a(List<x0> list) {
        if (!b() || list == null) {
            return;
        }
        for (x0 x0Var : list) {
            x0Var.d();
        }
        r0.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean b() {
        return this.f15613a || this.f15614b || this.f15615c;
    }
}
