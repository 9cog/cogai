package l8;

import o7.r;
/* loaded from: classes.dex */
public final class o<T> implements c<T> {

    /* renamed from: e  reason: collision with root package name */
    private final c<T> f11629e;

    /* renamed from: f  reason: collision with root package name */
    private final y7.p<c<? super T>, q7.d<? super r>, Object> f11630f;

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {419, 423}, m = "onSubscription")
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f11631e;

        /* renamed from: f  reason: collision with root package name */
        Object f11632f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f11633g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ o<T> f11634h;

        /* renamed from: i  reason: collision with root package name */
        int f11635i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o<T> oVar, q7.d<? super a> dVar) {
            super(dVar);
            this.f11634h = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11633g = obj;
            this.f11635i |= Integer.MIN_VALUE;
            return this.f11634h.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [m8.i] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(q7.d<? super r> dVar) {
        a aVar;
        Object c10;
        ?? r22;
        m8.i iVar;
        o<T> oVar;
        try {
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i10 = aVar.f11635i;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f11635i = i10 - Integer.MIN_VALUE;
                    Object obj = aVar.f11633g;
                    c10 = r7.d.c();
                    r22 = aVar.f11635i;
                    if (r22 != 0) {
                        o7.l.b(obj);
                        iVar = new m8.i(this.f11629e, aVar.getContext());
                        y7.p<c<? super T>, q7.d<? super r>, Object> pVar = this.f11630f;
                        aVar.f11631e = this;
                        aVar.f11632f = iVar;
                        aVar.f11635i = 1;
                        if (pVar.invoke(iVar, aVar) == c10) {
                            return c10;
                        }
                        oVar = this;
                    } else if (r22 != 1) {
                        if (r22 == 2) {
                            o7.l.b(obj);
                            return r.f12379a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        iVar = (m8.i) aVar.f11632f;
                        oVar = (o) aVar.f11631e;
                        o7.l.b(obj);
                    }
                    iVar.releaseIntercepted();
                    c<T> cVar = oVar.f11629e;
                    r22 = cVar instanceof o;
                    if (r22 == 0) {
                        aVar.f11631e = null;
                        aVar.f11632f = null;
                        aVar.f11635i = 2;
                        if (((o) cVar).a(aVar) == c10) {
                            return c10;
                        }
                        return r.f12379a;
                    }
                    return r.f12379a;
                }
            }
            if (r22 != 0) {
            }
            iVar.releaseIntercepted();
            c<T> cVar2 = oVar.f11629e;
            r22 = cVar2 instanceof o;
            if (r22 == 0) {
            }
        } catch (Throwable th) {
            r22.releaseIntercepted();
            throw th;
        }
        aVar = new a(this, dVar);
        Object obj2 = aVar.f11633g;
        c10 = r7.d.c();
        r22 = aVar.f11635i;
    }

    @Override // l8.c
    public Object emit(T t9, q7.d<? super r> dVar) {
        return this.f11629e.emit(t9, dVar);
    }
}
