package i8;

import o7.k;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f2<T> extends w1 {

    /* renamed from: i  reason: collision with root package name */
    private final m<T> f9721i;

    /* JADX WARN: Multi-variable type inference failed */
    public f2(m<? super T> mVar) {
        this.f9721i = mVar;
    }

    @Override // y7.l
    public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
        u(th);
        return o7.r.f12379a;
    }

    @Override // i8.b0
    public void u(Throwable th) {
        m<T> mVar;
        Object h10;
        Object a02 = v().a0();
        if (a02 instanceof z) {
            mVar = this.f9721i;
            k.a aVar = o7.k.f12370e;
            h10 = o7.l.a(((z) a02).f9796a);
        } else {
            mVar = this.f9721i;
            k.a aVar2 = o7.k.f12370e;
            h10 = y1.h(a02);
        }
        mVar.resumeWith(o7.k.a(h10));
    }
}
