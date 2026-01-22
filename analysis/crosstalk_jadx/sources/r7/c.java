package r7;

import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import o7.l;
import o7.r;
import q7.g;
import y7.p;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c {

    /* loaded from: classes.dex */
    public static final class a extends j {

        /* renamed from: e  reason: collision with root package name */
        private int f15159e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ p f15160f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Object f15161g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(q7.d dVar, p pVar, Object obj) {
            super(dVar);
            this.f15160f = pVar;
            this.f15161g = obj;
            k.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f15159e;
            if (i10 == 0) {
                this.f15159e = 1;
                l.b(obj);
                k.c(this.f15160f, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) w.b(this.f15160f, 2)).invoke(this.f15161g, this);
            } else if (i10 == 1) {
                this.f15159e = 2;
                l.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        private int f15162e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ p f15163f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Object f15164g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(q7.d dVar, g gVar, p pVar, Object obj) {
            super(dVar, gVar);
            this.f15163f = pVar;
            this.f15164g = obj;
            k.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f15162e;
            if (i10 == 0) {
                this.f15162e = 1;
                l.b(obj);
                k.c(this.f15163f, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) w.b(this.f15163f, 2)).invoke(this.f15164g, this);
            } else if (i10 == 1) {
                this.f15162e = 2;
                l.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    public static <R, T> q7.d<r> a(p<? super R, ? super q7.d<? super T>, ? extends Object> pVar, R r9, q7.d<? super T> completion) {
        k.e(pVar, "<this>");
        k.e(completion, "completion");
        q7.d<?> a10 = h.a(completion);
        if (pVar instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) pVar).create(r9, a10);
        }
        g context = a10.getContext();
        return context == q7.h.f14064e ? new a(a10, pVar, r9) : new b(a10, context, pVar, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> q7.d<T> b(q7.d<? super T> dVar) {
        q7.d<T> dVar2;
        k.e(dVar, "<this>");
        kotlin.coroutines.jvm.internal.d dVar3 = dVar instanceof kotlin.coroutines.jvm.internal.d ? (kotlin.coroutines.jvm.internal.d) dVar : null;
        return (dVar3 == null || (dVar2 = (q7.d<T>) dVar3.intercepted()) == null) ? dVar : dVar2;
    }
}
