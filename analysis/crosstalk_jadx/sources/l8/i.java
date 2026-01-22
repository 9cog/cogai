package l8;

import kotlin.jvm.internal.t;
import o7.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public static final class a<T> implements c<T> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ t f11610e;

        public a(t tVar) {
            this.f11610e = tVar;
        }

        @Override // l8.c
        public Object emit(T t9, q7.d<? super r> dVar) {
            this.f11610e.f11466e = t9;
            throw new m8.a(this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {183}, m = "firstOrNull")
    /* loaded from: classes.dex */
    static final class b<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f11611e;

        /* renamed from: f  reason: collision with root package name */
        Object f11612f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f11613g;

        /* renamed from: h  reason: collision with root package name */
        int f11614h;

        b(q7.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11613g = obj;
            this.f11614h |= Integer.MIN_VALUE;
            return d.d(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object a(l8.b<? extends T> bVar, q7.d<? super T> dVar) {
        b bVar2;
        Object c10;
        int i10;
        t tVar;
        m8.a e10;
        c<? super Object> cVar;
        if (dVar instanceof b) {
            bVar2 = (b) dVar;
            int i11 = bVar2.f11614h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar2.f11614h = i11 - Integer.MIN_VALUE;
                Object obj = bVar2.f11613g;
                c10 = r7.d.c();
                i10 = bVar2.f11614h;
                if (i10 != 0) {
                    o7.l.b(obj);
                    t tVar2 = new t();
                    c<? super Object> aVar = new a<>(tVar2);
                    try {
                        bVar2.f11611e = tVar2;
                        bVar2.f11612f = aVar;
                        bVar2.f11614h = 1;
                        if (bVar.a(aVar, bVar2) == c10) {
                            return c10;
                        }
                        tVar = tVar2;
                    } catch (m8.a e11) {
                        tVar = tVar2;
                        e10 = e11;
                        cVar = aVar;
                        m8.f.a(e10, cVar);
                        return tVar.f11466e;
                    }
                } else if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    cVar = (a) bVar2.f11612f;
                    tVar = (t) bVar2.f11611e;
                    try {
                        o7.l.b(obj);
                    } catch (m8.a e12) {
                        e10 = e12;
                        m8.f.a(e10, cVar);
                        return tVar.f11466e;
                    }
                }
                return tVar.f11466e;
            }
        }
        bVar2 = new b(dVar);
        Object obj2 = bVar2.f11613g;
        c10 = r7.d.c();
        i10 = bVar2.f11614h;
        if (i10 != 0) {
        }
        return tVar.f11466e;
    }
}
