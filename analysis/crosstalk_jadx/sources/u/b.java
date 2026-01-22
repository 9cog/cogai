package u;

import androidx.camera.core.impl.b2;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15607a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f15608b;

    public b(b2 b2Var) {
        this.f15607a = b2Var.a(t.t.class);
        this.f15608b = t.l.a(t.k.class) != null;
    }

    public int a(int i10) {
        if ((this.f15607a || this.f15608b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
