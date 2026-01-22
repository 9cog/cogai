package i8;
/* loaded from: classes.dex */
public abstract class a<T> extends x1 implements q7.d<T>, j0 {

    /* renamed from: g  reason: collision with root package name */
    private final q7.g f9698g;

    public a(q7.g gVar, boolean z9, boolean z10) {
        super(z10);
        if (z9) {
            d0((q1) gVar.b(q1.f9756b));
        }
        this.f9698g = gVar.l(this);
    }

    protected void F0(Object obj) {
        s(obj);
    }

    protected void G0(Throwable th, boolean z9) {
    }

    protected void H0(T t9) {
    }

    public final <R> void I0(l0 l0Var, R r9, y7.p<? super R, ? super q7.d<? super T>, ? extends Object> pVar) {
        l0Var.i(pVar, r9, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // i8.x1
    public String L() {
        return n0.a(this) + " was cancelled";
    }

    @Override // i8.x1, i8.q1
    public boolean a() {
        return super.a();
    }

    @Override // i8.x1
    public final void c0(Throwable th) {
        i0.a(this.f9698g, th);
    }

    @Override // i8.j0
    public q7.g e() {
        return this.f9698g;
    }

    @Override // q7.d
    public final q7.g getContext() {
        return this.f9698g;
    }

    @Override // i8.x1
    public String k0() {
        String b10 = f0.b(this.f9698g);
        if (b10 == null) {
            return super.k0();
        }
        return '\"' + b10 + "\":" + super.k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i8.x1
    protected final void p0(Object obj) {
        if (!(obj instanceof z)) {
            H0(obj);
            return;
        }
        z zVar = (z) obj;
        G0(zVar.f9796a, zVar.a());
    }

    @Override // q7.d
    public final void resumeWith(Object obj) {
        Object i02 = i0(d0.d(obj, null, 1, null));
        if (i02 == y1.f9789b) {
            return;
        }
        F0(i02);
    }
}
