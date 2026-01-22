package i8;

import q7.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n2 implements g.b, g.c<n2> {

    /* renamed from: e  reason: collision with root package name */
    public static final n2 f9744e = new n2();

    private n2() {
    }

    @Override // q7.g.b, q7.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // q7.g.b
    public g.c<?> getKey() {
        return this;
    }

    @Override // q7.g
    public q7.g i(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // q7.g
    public q7.g l(q7.g gVar) {
        return g.b.a.d(this, gVar);
    }

    @Override // q7.g
    public <R> R u(R r9, y7.p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r9, pVar);
    }
}
