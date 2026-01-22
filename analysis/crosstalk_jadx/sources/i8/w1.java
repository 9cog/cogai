package i8;
/* loaded from: classes.dex */
public abstract class w1 extends b0 implements x0, l1 {

    /* renamed from: h  reason: collision with root package name */
    public x1 f9768h;

    @Override // i8.l1
    public boolean a() {
        return true;
    }

    @Override // i8.l1
    public b2 d() {
        return null;
    }

    @Override // i8.x0
    public void dispose() {
        v().t0(this);
    }

    @Override // n8.s
    public String toString() {
        return n0.a(this) + '@' + n0.b(this) + "[job@" + n0.b(v()) + ']';
    }

    public final x1 v() {
        x1 x1Var = this.f9768h;
        if (x1Var != null) {
            return x1Var;
        }
        kotlin.jvm.internal.k.o("job");
        return null;
    }

    public final void w(x1 x1Var) {
        this.f9768h = x1Var;
    }
}
