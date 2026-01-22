package w3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class v implements g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15874a;

    /* renamed from: b  reason: collision with root package name */
    private final c f15875b;

    /* renamed from: c  reason: collision with root package name */
    private final l0 f15876c;

    public v(Executor executor, c cVar, l0 l0Var) {
        this.f15874a = executor;
        this.f15875b = cVar;
        this.f15876c = l0Var;
    }

    @Override // w3.g0
    public final void c(l lVar) {
        this.f15874a.execute(new u(this, lVar));
    }
}
