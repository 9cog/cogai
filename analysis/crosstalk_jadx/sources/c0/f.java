package c0;

import x.n1;
/* loaded from: classes.dex */
public abstract class f implements n1 {
    public static n1 e(float f10, float f11, float f12, float f13) {
        return new a(f10, f11, f12, f13);
    }

    public static n1 f(n1 n1Var) {
        return new a(n1Var.c(), n1Var.a(), n1Var.b(), n1Var.d());
    }

    @Override // x.n1
    public abstract float a();

    @Override // x.n1
    public abstract float b();

    @Override // x.n1
    public abstract float c();

    @Override // x.n1
    public abstract float d();
}
