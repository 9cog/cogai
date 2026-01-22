package i8;
/* loaded from: classes.dex */
public final class m2<T> extends n8.d0<T> {

    /* renamed from: i  reason: collision with root package name */
    private final ThreadLocal<o7.j<q7.g, Object>> f9741i;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m2(q7.g gVar, q7.d<? super T> dVar) {
        super(gVar.b(r0) == null ? gVar.l(r0) : gVar, dVar);
        n2 n2Var = n2.f9744e;
        this.f9741i = new ThreadLocal<>();
        if (dVar.getContext().b(q7.e.f14061d) instanceof g0) {
            return;
        }
        Object c10 = n8.l0.c(gVar, null);
        n8.l0.a(gVar, c10);
        K0(gVar, c10);
    }

    @Override // n8.d0, i8.a
    protected void F0(Object obj) {
        if (this.threadLocalIsSet) {
            o7.j<q7.g, Object> jVar = this.f9741i.get();
            if (jVar != null) {
                n8.l0.a(jVar.a(), jVar.b());
            }
            this.f9741i.remove();
        }
        Object a10 = d0.a(obj, this.f12113h);
        q7.d<T> dVar = this.f12113h;
        q7.g context = dVar.getContext();
        Object c10 = n8.l0.c(context, null);
        m2<?> g10 = c10 != n8.l0.f12134a ? f0.g(dVar, context, c10) : null;
        try {
            this.f12113h.resumeWith(a10);
            o7.r rVar = o7.r.f12379a;
        } finally {
            if (g10 == null || g10.J0()) {
                n8.l0.a(context, c10);
            }
        }
    }

    public final boolean J0() {
        boolean z9 = this.threadLocalIsSet && this.f9741i.get() == null;
        this.f9741i.remove();
        return !z9;
    }

    public final void K0(q7.g gVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f9741i.set(o7.o.a(gVar, obj));
    }
}
