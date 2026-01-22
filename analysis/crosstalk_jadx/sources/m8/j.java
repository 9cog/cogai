package m8;

import kotlin.jvm.internal.w;
import o7.r;
import y7.q;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final q<l8.c<Object>, Object, q7.d<? super r>, Object> f11811a;

    /* loaded from: classes.dex */
    /* synthetic */ class a extends kotlin.jvm.internal.j implements q<l8.c<? super Object>, Object, q7.d<? super r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f11812e = new a();

        a() {
            super(3, l8.c.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // y7.q
        /* renamed from: d */
        public final Object b(l8.c<Object> cVar, Object obj, q7.d<? super r> dVar) {
            return cVar.emit(obj, dVar);
        }
    }

    static {
        a aVar = a.f11812e;
        kotlin.jvm.internal.k.c(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f11811a = (q) w.b(aVar, 3);
    }
}
