package u;

import androidx.camera.core.impl.b2;
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15621a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f15622b = false;

    public n(b2 b2Var) {
        this.f15621a = b2Var.b(t.d.class) != null;
    }

    public void a() {
        this.f15622b = false;
    }

    public void b() {
        this.f15622b = true;
    }

    public boolean c(int i10) {
        return this.f15622b && i10 == 0 && this.f15621a;
    }
}
