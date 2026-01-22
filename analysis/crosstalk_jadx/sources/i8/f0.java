package i8;

import q7.g;
/* loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.jvm.internal.l implements y7.p<q7.g, g.b, q7.g> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f9717e = new a();

        a() {
            super(2);
        }

        @Override // y7.p
        /* renamed from: a */
        public final q7.g invoke(q7.g gVar, g.b bVar) {
            return bVar instanceof e0 ? gVar.l(((e0) bVar).y()) : gVar.l(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends kotlin.jvm.internal.l implements y7.p<q7.g, g.b, q7.g> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.t<q7.g> f9718e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f9719f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.jvm.internal.t<q7.g> tVar, boolean z9) {
            super(2);
            this.f9718e = tVar;
            this.f9719f = z9;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, q7.g] */
        @Override // y7.p
        /* renamed from: a */
        public final q7.g invoke(q7.g gVar, g.b bVar) {
            if (bVar instanceof e0) {
                g.b b10 = this.f9718e.f11466e.b(bVar.getKey());
                if (b10 != null) {
                    kotlin.jvm.internal.t<q7.g> tVar = this.f9718e;
                    tVar.f11466e = tVar.f11466e.i(bVar.getKey());
                    return gVar.l(((e0) bVar).t(b10));
                }
                e0 e0Var = (e0) bVar;
                if (this.f9719f) {
                    e0Var = e0Var.y();
                }
                return gVar.l(e0Var);
            }
            return gVar.l(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends kotlin.jvm.internal.l implements y7.p<Boolean, g.b, Boolean> {

        /* renamed from: e  reason: collision with root package name */
        public static final c f9720e = new c();

        c() {
            super(2);
        }

        public final Boolean a(boolean z9, g.b bVar) {
            return Boolean.valueOf(z9 || (bVar instanceof e0));
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, g.b bVar) {
            return a(bool.booleanValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final q7.g a(q7.g gVar, q7.g gVar2, boolean z9) {
        boolean c10 = c(gVar);
        boolean c11 = c(gVar2);
        if (c10 || c11) {
            kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
            tVar.f11466e = gVar2;
            q7.h hVar = q7.h.f14064e;
            q7.g gVar3 = (q7.g) gVar.u(hVar, new b(tVar, z9));
            if (c11) {
                tVar.f11466e = ((q7.g) tVar.f11466e).u(hVar, a.f9717e);
            }
            return gVar3.l((q7.g) tVar.f11466e);
        }
        return gVar.l(gVar2);
    }

    public static final String b(q7.g gVar) {
        return null;
    }

    private static final boolean c(q7.g gVar) {
        return ((Boolean) gVar.u(Boolean.FALSE, c.f9720e)).booleanValue();
    }

    public static final q7.g d(j0 j0Var, q7.g gVar) {
        q7.g a10 = a(j0Var.e(), gVar, true);
        return (a10 == w0.a() || a10.b(q7.e.f14061d) != null) ? a10 : a10.l(w0.a());
    }

    public static final q7.g e(q7.g gVar, q7.g gVar2) {
        return !c(gVar2) ? gVar.l(gVar2) : a(gVar, gVar2, false);
    }

    public static final m2<?> f(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof s0) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof m2) {
                return (m2) eVar;
            }
        }
        return null;
    }

    public static final m2<?> g(q7.d<?> dVar, q7.g gVar, Object obj) {
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            if (gVar.b(n2.f9744e) != null) {
                m2<?> f10 = f((kotlin.coroutines.jvm.internal.e) dVar);
                if (f10 != null) {
                    f10.K0(gVar, obj);
                }
                return f10;
            }
            return null;
        }
        return null;
    }
}
