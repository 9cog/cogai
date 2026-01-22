package n8;
/*  JADX ERROR: JadxRuntimeException in pass: ClassModifier
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: E
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:53)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:31)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticFields(ClassModifier.java:83)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:61)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:55)
    */
/* loaded from: classes.dex */
public final class z {

    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.l implements y7.l<Throwable, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.l<E, o7.r> f12178e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ E f12179f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ q7.g f12180g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(y7.l<? super E, o7.r> lVar, E e10, q7.g gVar) {
            super(1);
            this.f12178e = lVar;
            this.f12179f = e10;
            this.f12180g = gVar;
        }

        public final void a(Throwable th) {
            z.b(this.f12178e, this.f12179f, this.f12180g);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
            a(th);
            return o7.r.f12379a;
        }
    }

    public static final <E> y7.l<Throwable, o7.r> a(y7.l<? super E, o7.r> lVar, E e10, q7.g gVar) {
        return new a(lVar, e10, gVar);
    }

    public static final <E> void b(y7.l<? super E, o7.r> lVar, E e10, q7.g gVar) {
        q0 c10 = c(lVar, e10, null);
        if (c10 != null) {
            i8.i0.a(gVar, c10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> q0 c(y7.l<? super E, o7.r> lVar, E e10, q0 q0Var) {
        try {
            lVar.invoke(e10);
        } catch (Throwable th) {
            if (q0Var == null || q0Var.getCause() == th) {
                return new q0("Exception in undelivered element handler for " + e10, th);
            }
            o7.b.a(q0Var, th);
        }
        return q0Var;
    }

    public static /* synthetic */ q0 d(y7.l lVar, Object obj, q0 q0Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            q0Var = null;
        }
        return c(lVar, obj, q0Var);
    }
}
