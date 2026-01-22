package n8;

import i8.j2;
import q7.g;
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f12134a = new h0("NO_THREAD_ELEMENTS");

    /* renamed from: b  reason: collision with root package name */
    private static final y7.p<Object, g.b, Object> f12135b = a.f12138e;

    /* renamed from: c  reason: collision with root package name */
    private static final y7.p<j2<?>, g.b, j2<?>> f12136c = b.f12139e;

    /* renamed from: d  reason: collision with root package name */
    private static final y7.p<p0, g.b, p0> f12137d = c.f12140e;

    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.l implements y7.p<Object, g.b, Object> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f12138e = new a();

        a() {
            super(2);
        }

        @Override // y7.p
        /* renamed from: a */
        public final Object invoke(Object obj, g.b bVar) {
            if (bVar instanceof j2) {
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? bVar : Integer.valueOf(intValue + 1);
            }
            return obj;
        }
    }

    /* loaded from: classes.dex */
    static final class b extends kotlin.jvm.internal.l implements y7.p<j2<?>, g.b, j2<?>> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f12139e = new b();

        b() {
            super(2);
        }

        @Override // y7.p
        /* renamed from: a */
        public final j2<?> invoke(j2<?> j2Var, g.b bVar) {
            if (j2Var != null) {
                return j2Var;
            }
            if (bVar instanceof j2) {
                return (j2) bVar;
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    static final class c extends kotlin.jvm.internal.l implements y7.p<p0, g.b, p0> {

        /* renamed from: e  reason: collision with root package name */
        public static final c f12140e = new c();

        c() {
            super(2);
        }

        @Override // y7.p
        /* renamed from: a */
        public final p0 invoke(p0 p0Var, g.b bVar) {
            if (bVar instanceof j2) {
                j2<?> j2Var = (j2) bVar;
                p0Var.a(j2Var, j2Var.O(p0Var.f12152a));
            }
            return p0Var;
        }
    }

    public static final void a(q7.g gVar, Object obj) {
        if (obj == f12134a) {
            return;
        }
        if (obj instanceof p0) {
            ((p0) obj).b(gVar);
            return;
        }
        Object u9 = gVar.u(null, f12136c);
        kotlin.jvm.internal.k.c(u9, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((j2) u9).N(gVar, obj);
    }

    public static final Object b(q7.g gVar) {
        Object u9 = gVar.u(0, f12135b);
        kotlin.jvm.internal.k.b(u9);
        return u9;
    }

    public static final Object c(q7.g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        if (obj == 0) {
            return f12134a;
        }
        if (obj instanceof Integer) {
            return gVar.u(new p0(gVar, ((Number) obj).intValue()), f12137d);
        }
        kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((j2) obj).O(gVar);
    }
}
