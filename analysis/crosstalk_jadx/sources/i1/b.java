package i1;

import kotlin.coroutines.jvm.internal.k;
import o7.l;
import o7.r;
import y7.p;
/* loaded from: classes.dex */
public final class b implements f1.f<d> {

    /* renamed from: a  reason: collision with root package name */
    private final f1.f<d> f9668a;

    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {85}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends k implements p<d, q7.d<? super d>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f9669e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f9670f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ p<d, q7.d<? super d>, Object> f9671g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super d, ? super q7.d<? super d>, ? extends Object> pVar, q7.d<? super a> dVar) {
            super(2, dVar);
            this.f9671g = pVar;
        }

        @Override // y7.p
        /* renamed from: a */
        public final Object invoke(d dVar, q7.d<? super d> dVar2) {
            return ((a) create(dVar, dVar2)).invokeSuspend(r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<r> create(Object obj, q7.d<?> dVar) {
            a aVar = new a(this.f9671g, dVar);
            aVar.f9670f = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f9669e;
            if (i10 == 0) {
                l.b(obj);
                p<d, q7.d<? super d>, Object> pVar = this.f9671g;
                this.f9669e = 1;
                obj = pVar.invoke((d) this.f9670f, this);
                if (obj == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                l.b(obj);
            }
            d dVar = (d) obj;
            ((i1.a) dVar).g();
            return dVar;
        }
    }

    public b(f1.f<d> delegate) {
        kotlin.jvm.internal.k.e(delegate, "delegate");
        this.f9668a = delegate;
    }

    @Override // f1.f
    public Object a(p<? super d, ? super q7.d<? super d>, ? extends Object> pVar, q7.d<? super d> dVar) {
        return this.f9668a.a(new a(pVar, null), dVar);
    }

    @Override // f1.f
    public l8.b<d> getData() {
        return this.f9668a.getData();
    }
}
