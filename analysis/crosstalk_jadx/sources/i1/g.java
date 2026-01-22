package i1;

import kotlin.coroutines.jvm.internal.k;
import o7.l;
import o7.r;
import y7.p;
/* loaded from: classes.dex */
public final class g {

    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {329}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends k implements p<d, q7.d<? super d>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f9677e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f9678f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ p<i1.a, q7.d<? super r>, Object> f9679g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super i1.a, ? super q7.d<? super r>, ? extends Object> pVar, q7.d<? super a> dVar) {
            super(2, dVar);
            this.f9679g = pVar;
        }

        @Override // y7.p
        /* renamed from: a */
        public final Object invoke(d dVar, q7.d<? super d> dVar2) {
            return ((a) create(dVar, dVar2)).invokeSuspend(r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<r> create(Object obj, q7.d<?> dVar) {
            a aVar = new a(this.f9679g, dVar);
            aVar.f9678f = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f9677e;
            if (i10 != 0) {
                if (i10 == 1) {
                    i1.a aVar = (i1.a) this.f9678f;
                    l.b(obj);
                    return aVar;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            i1.a c11 = ((d) this.f9678f).c();
            p<i1.a, q7.d<? super r>, Object> pVar = this.f9679g;
            this.f9678f = c11;
            this.f9677e = 1;
            return pVar.invoke(c11, this) == c10 ? c10 : c11;
        }
    }

    public static final Object a(f1.f<d> fVar, p<? super i1.a, ? super q7.d<? super r>, ? extends Object> pVar, q7.d<? super d> dVar) {
        return fVar.a(new a(pVar, null), dVar);
    }
}
