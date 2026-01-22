package w3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
final class f0<TResult, TContinuationResult> implements h<TContinuationResult>, g, e, g0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f15852a;

    /* renamed from: b  reason: collision with root package name */
    private final k f15853b;

    /* renamed from: c  reason: collision with root package name */
    private final l0 f15854c;

    public f0(Executor executor, k kVar, l0 l0Var) {
        this.f15852a = executor;
        this.f15853b = kVar;
        this.f15854c = l0Var;
    }

    @Override // w3.h
    public final void a(TContinuationResult tcontinuationresult) {
        this.f15854c.p(tcontinuationresult);
    }

    @Override // w3.e
    public final void b() {
        this.f15854c.q();
    }

    @Override // w3.g0
    public final void c(l lVar) {
        this.f15852a.execute(new e0(this, lVar));
    }

    @Override // w3.g
    public final void d(Exception exc) {
        this.f15854c.o(exc);
    }
}
