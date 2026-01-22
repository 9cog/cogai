package m8;

import q7.g;
import y7.p;
/* loaded from: classes.dex */
public final class e implements q7.g {

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f11798e;

    /* renamed from: f  reason: collision with root package name */
    private final /* synthetic */ q7.g f11799f;

    public e(Throwable th, q7.g gVar) {
        this.f11798e = th;
        this.f11799f = gVar;
    }

    @Override // q7.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) this.f11799f.b(cVar);
    }

    @Override // q7.g
    public q7.g i(g.c<?> cVar) {
        return this.f11799f.i(cVar);
    }

    @Override // q7.g
    public q7.g l(q7.g gVar) {
        return this.f11799f.l(gVar);
    }

    @Override // q7.g
    public <R> R u(R r9, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) this.f11799f.u(r9, pVar);
    }
}
