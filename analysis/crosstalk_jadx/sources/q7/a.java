package q7;

import kotlin.jvm.internal.k;
import q7.g;
import y7.p;
/* loaded from: classes.dex */
public abstract class a implements g.b {

    /* renamed from: e  reason: collision with root package name */
    private final g.c<?> f14055e;

    public a(g.c<?> key) {
        k.e(key, "key");
        this.f14055e = key;
    }

    @Override // q7.g.b, q7.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // q7.g.b
    public g.c<?> getKey() {
        return this.f14055e;
    }

    @Override // q7.g
    public g i(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // q7.g
    public g l(g gVar) {
        return g.b.a.d(this, gVar);
    }

    @Override // q7.g
    public <R> R u(R r9, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r9, pVar);
    }
}
