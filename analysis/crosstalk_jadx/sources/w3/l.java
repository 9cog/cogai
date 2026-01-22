package w3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class l<TResult> {
    public abstract l<TResult> a(Executor executor, e eVar);

    public abstract l<TResult> b(Executor executor, f<TResult> fVar);

    public abstract l<TResult> c(f<TResult> fVar);

    public abstract l<TResult> d(Executor executor, g gVar);

    public abstract l<TResult> e(g gVar);

    public abstract l<TResult> f(Executor executor, h<? super TResult> hVar);

    public abstract l<TResult> g(h<? super TResult> hVar);

    public abstract <TContinuationResult> l<TContinuationResult> h(Executor executor, c<TResult, TContinuationResult> cVar);

    public abstract Exception i();

    public abstract TResult j();

    public abstract boolean k();

    public abstract boolean l();

    public abstract boolean m();

    public abstract <TContinuationResult> l<TContinuationResult> n(k<TResult, TContinuationResult> kVar);
}
