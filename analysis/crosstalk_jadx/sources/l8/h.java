package l8;

import kotlin.jvm.internal.s;
import o7.r;
/* loaded from: classes.dex */
final /* synthetic */ class h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public static final class a<T> implements l8.b<T> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ l8.b f11600e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ y7.p f11601f;

        public a(l8.b bVar, y7.p pVar) {
            this.f11600e = bVar;
            this.f11601f = pVar;
        }

        @Override // l8.b
        public Object a(c<? super T> cVar, q7.d<? super r> dVar) {
            Object c10;
            Object a10 = this.f11600e.a(new b(new s(), cVar, this.f11601f), dVar);
            c10 = r7.d.c();
            return a10 == c10 ? a10 : r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class b<T> implements c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ s f11602e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c<T> f11603f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ y7.p<T, q7.d<? super Boolean>, Object> f11604g;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {37, 38, 40}, m = "emit")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: e  reason: collision with root package name */
            Object f11605e;

            /* renamed from: f  reason: collision with root package name */
            Object f11606f;

            /* renamed from: g  reason: collision with root package name */
            /* synthetic */ Object f11607g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ b<T> f11608h;

            /* renamed from: i  reason: collision with root package name */
            int f11609i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b<? super T> bVar, q7.d<? super a> dVar) {
                super(dVar);
                this.f11608h = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f11607g = obj;
                this.f11609i |= Integer.MIN_VALUE;
                return this.f11608h.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(s sVar, c<? super T> cVar, y7.p<? super T, ? super q7.d<? super Boolean>, ? extends Object> pVar) {
            this.f11602e = sVar;
            this.f11603f = cVar;
            this.f11604g = pVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
        @Override // l8.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t9, q7.d<? super r> dVar) {
            a aVar;
            Object c10;
            int i10;
            b<T> bVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i11 = aVar.f11609i;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    aVar.f11609i = i11 - Integer.MIN_VALUE;
                    Object obj = aVar.f11607g;
                    c10 = r7.d.c();
                    i10 = aVar.f11609i;
                    if (i10 != 0) {
                        o7.l.b(obj);
                        if (this.f11602e.f11465e) {
                            c<T> cVar = this.f11603f;
                            aVar.f11609i = 1;
                            if (cVar.emit(t9, aVar) == c10) {
                                return c10;
                            }
                            return r.f12379a;
                        }
                        y7.p<T, q7.d<? super Boolean>, Object> pVar = this.f11604g;
                        aVar.f11605e = this;
                        aVar.f11606f = t9;
                        aVar.f11609i = 2;
                        obj = pVar.invoke(t9, aVar);
                        if (obj == c10) {
                            return c10;
                        }
                        bVar = this;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } else if (i10 == 1) {
                        o7.l.b(obj);
                        return r.f12379a;
                    } else if (i10 == 2) {
                        t9 = (T) aVar.f11606f;
                        bVar = (b) aVar.f11605e;
                        o7.l.b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            return r.f12379a;
                        }
                        bVar.f11602e.f11465e = true;
                        aVar.f11605e = null;
                        aVar.f11606f = null;
                        aVar.f11609i = 3;
                        if (bVar.f11603f.emit(t9, aVar) == c10) {
                            return c10;
                        }
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        o7.l.b(obj);
                    }
                    return r.f12379a;
                }
            }
            aVar = new a(this, dVar);
            Object obj2 = aVar.f11607g;
            c10 = r7.d.c();
            i10 = aVar.f11609i;
            if (i10 != 0) {
            }
            return r.f12379a;
        }
    }

    public static final <T> l8.b<T> a(l8.b<? extends T> bVar, y7.p<? super T, ? super q7.d<? super Boolean>, ? extends Object> pVar) {
        return new a(bVar, pVar);
    }
}
