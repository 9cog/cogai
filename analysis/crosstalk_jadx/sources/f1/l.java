package f1;

import i8.j0;
import i8.k0;
import i8.q1;
import java.util.concurrent.atomic.AtomicInteger;
import k8.g;
import o7.r;
import y7.p;
/* loaded from: classes.dex */
public final class l<T> {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f8626a;

    /* renamed from: b  reason: collision with root package name */
    private final p<T, q7.d<? super r>, Object> f8627b;

    /* renamed from: c  reason: collision with root package name */
    private final k8.d<T> f8628c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicInteger f8629d;

    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.l implements y7.l<Throwable, r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.l<Throwable, r> f8630e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ l<T> f8631f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ p<T, Throwable, r> f8632g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(y7.l<? super Throwable, r> lVar, l<T> lVar2, p<? super T, ? super Throwable, r> pVar) {
            super(1);
            this.f8630e = lVar;
            this.f8631f = lVar2;
            this.f8632g = pVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Throwable th) {
            r rVar;
            this.f8630e.invoke(th);
            ((l) this.f8631f).f8628c.b(th);
            do {
                Object f10 = k8.g.f(((l) this.f8631f).f8628c.a());
                if (f10 == null) {
                    rVar = null;
                    continue;
                } else {
                    this.f8632g.invoke(f10, th);
                    rVar = r.f12379a;
                    continue;
                }
            } while (rVar != null);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ r invoke(Throwable th) {
            a(th);
            return r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {122, 122}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class b extends kotlin.coroutines.jvm.internal.k implements p<j0, q7.d<? super r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        Object f8633e;

        /* renamed from: f  reason: collision with root package name */
        int f8634f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ l<T> f8635g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l<T> lVar, q7.d<? super b> dVar) {
            super(2, dVar);
            this.f8635g = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<r> create(Object obj, q7.d<?> dVar) {
            return new b(this.f8635g, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super r> dVar) {
            return ((b) create(j0Var, dVar)).invokeSuspend(r.f12379a);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006c -> B:24:0x006e). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object c10;
            b bVar;
            p pVar;
            Object obj2;
            b bVar2;
            Object d10;
            c10 = r7.d.c();
            int i10 = this.f8634f;
            if (i10 == 0) {
                o7.l.b(obj);
                if (!(((l) this.f8635g).f8629d.get() > 0)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                bVar = this;
                k0.b(((l) bVar.f8635g).f8626a);
                p pVar2 = ((l) bVar.f8635g).f8627b;
                k8.d dVar = ((l) bVar.f8635g).f8628c;
                bVar.f8633e = pVar2;
                bVar.f8634f = 1;
                d10 = dVar.d(bVar);
                if (d10 == c10) {
                }
            } else if (i10 == 1) {
                o7.l.b(obj);
                pVar = (p) this.f8633e;
                obj2 = c10;
                bVar2 = this;
                bVar2.f8633e = null;
                bVar2.f8634f = 2;
                if (pVar.invoke(obj, bVar2) != obj2) {
                }
            } else if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
                bVar = this;
                if (((l) bVar.f8635g).f8629d.decrementAndGet() == 0) {
                    return r.f12379a;
                }
                k0.b(((l) bVar.f8635g).f8626a);
                p pVar22 = ((l) bVar.f8635g).f8627b;
                k8.d dVar2 = ((l) bVar.f8635g).f8628c;
                bVar.f8633e = pVar22;
                bVar.f8634f = 1;
                d10 = dVar2.d(bVar);
                if (d10 == c10) {
                    return c10;
                }
                Object obj3 = c10;
                bVar2 = bVar;
                obj = d10;
                pVar = pVar22;
                obj2 = obj3;
                bVar2.f8633e = null;
                bVar2.f8634f = 2;
                if (pVar.invoke(obj, bVar2) != obj2) {
                    return obj2;
                }
                bVar = bVar2;
                c10 = obj2;
                if (((l) bVar.f8635g).f8629d.decrementAndGet() == 0) {
                }
                k0.b(((l) bVar.f8635g).f8626a);
                p pVar222 = ((l) bVar.f8635g).f8627b;
                k8.d dVar22 = ((l) bVar.f8635g).f8628c;
                bVar.f8633e = pVar222;
                bVar.f8634f = 1;
                d10 = dVar22.d(bVar);
                if (d10 == c10) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(j0 scope, y7.l<? super Throwable, r> onComplete, p<? super T, ? super Throwable, r> onUndeliveredElement, p<? super T, ? super q7.d<? super r>, ? extends Object> consumeMessage) {
        kotlin.jvm.internal.k.e(scope, "scope");
        kotlin.jvm.internal.k.e(onComplete, "onComplete");
        kotlin.jvm.internal.k.e(onUndeliveredElement, "onUndeliveredElement");
        kotlin.jvm.internal.k.e(consumeMessage, "consumeMessage");
        this.f8626a = scope;
        this.f8627b = consumeMessage;
        this.f8628c = k8.f.b(Integer.MAX_VALUE, null, null, 6, null);
        this.f8629d = new AtomicInteger(0);
        q1 q1Var = (q1) scope.e().b(q1.f9756b);
        if (q1Var == null) {
            return;
        }
        q1Var.h(new a(onComplete, this, onUndeliveredElement));
    }

    public final void e(T t9) {
        Object c10 = this.f8628c.c(t9);
        if (c10 instanceof g.a) {
            Throwable e10 = k8.g.e(c10);
            if (e10 != null) {
                throw e10;
            }
            throw new k8.k("Channel was closed normally");
        } else if (!k8.g.i(c10)) {
            throw new IllegalStateException("Check failed.".toString());
        } else {
            if (this.f8629d.getAndIncrement() == 0) {
                i8.i.b(this.f8626a, null, null, new b(this, null), 3, null);
            }
        }
    }
}
