package l8;

import o7.r;
/* loaded from: classes.dex */
final class k<T> extends a<T> {

    /* renamed from: e  reason: collision with root package name */
    private final y7.p<c<? super T>, q7.d<? super r>, Object> f11615e;

    /* JADX WARN: Multi-variable type inference failed */
    public k(y7.p<? super c<? super T>, ? super q7.d<? super r>, ? extends Object> pVar) {
        this.f11615e = pVar;
    }

    @Override // l8.a
    public Object b(c<? super T> cVar, q7.d<? super r> dVar) {
        Object c10;
        Object invoke = this.f11615e.invoke(cVar, dVar);
        c10 = r7.d.c();
        return invoke == c10 ? invoke : r.f12379a;
    }
}
