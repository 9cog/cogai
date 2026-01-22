package m8;

import i8.u1;
import kotlin.jvm.internal.l;
import o7.r;
import q7.g;
import y7.p;
import y7.q;
/* loaded from: classes.dex */
public final class i<T> extends kotlin.coroutines.jvm.internal.d implements l8.c<T> {

    /* renamed from: e  reason: collision with root package name */
    public final l8.c<T> f11805e;

    /* renamed from: f  reason: collision with root package name */
    public final q7.g f11806f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11807g;

    /* renamed from: h  reason: collision with root package name */
    private q7.g f11808h;

    /* renamed from: i  reason: collision with root package name */
    private q7.d<? super r> f11809i;

    /* loaded from: classes.dex */
    static final class a extends l implements p<Integer, g.b, Integer> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f11810e = new a();

        a() {
            super(2);
        }

        public final Integer a(int i10, g.b bVar) {
            return Integer.valueOf(i10 + 1);
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, g.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(l8.c<? super T> cVar, q7.g gVar) {
        super(g.f11800e, q7.h.f14064e);
        this.f11805e = cVar;
        this.f11806f = gVar;
        this.f11807g = ((Number) gVar.u(0, a.f11810e)).intValue();
    }

    private final void a(q7.g gVar, q7.g gVar2, T t9) {
        if (gVar2 instanceof e) {
            h((e) gVar2, t9);
        }
        k.a(this, gVar);
    }

    private final Object e(q7.d<? super r> dVar, T t9) {
        q qVar;
        Object c10;
        q7.g context = dVar.getContext();
        u1.f(context);
        q7.g gVar = this.f11808h;
        if (gVar != context) {
            a(context, gVar, t9);
            this.f11808h = context;
        }
        this.f11809i = dVar;
        qVar = j.f11811a;
        l8.c<T> cVar = this.f11805e;
        kotlin.jvm.internal.k.c(cVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        kotlin.jvm.internal.k.c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object b10 = qVar.b(cVar, t9, this);
        c10 = r7.d.c();
        if (!kotlin.jvm.internal.k.a(b10, c10)) {
            this.f11809i = null;
        }
        return b10;
    }

    private final void h(e eVar, Object obj) {
        String e10;
        e10 = h8.g.e("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + eVar.f11798e + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ");
        throw new IllegalStateException(e10.toString());
    }

    @Override // l8.c
    public Object emit(T t9, q7.d<? super r> dVar) {
        Object c10;
        Object c11;
        try {
            Object e10 = e(dVar, t9);
            c10 = r7.d.c();
            if (e10 == c10) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            c11 = r7.d.c();
            return e10 == c11 ? e10 : r.f12379a;
        } catch (Throwable th) {
            this.f11808h = new e(th, dVar.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.a, kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        q7.d<? super r> dVar = this.f11809i;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.d, q7.d
    public q7.g getContext() {
        q7.g gVar = this.f11808h;
        return gVar == null ? q7.h.f14064e : gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public Object invokeSuspend(Object obj) {
        Object c10;
        Throwable b10 = o7.k.b(obj);
        if (b10 != null) {
            this.f11808h = new e(b10, getContext());
        }
        q7.d<? super r> dVar = this.f11809i;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        c10 = r7.d.c();
        return c10;
    }

    @Override // kotlin.coroutines.jvm.internal.d, kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
