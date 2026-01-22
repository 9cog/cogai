package w3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l0<TResult> extends l<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Object f15860a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final h0 f15861b = new h0();

    /* renamed from: c  reason: collision with root package name */
    private boolean f15862c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f15863d;

    /* renamed from: e  reason: collision with root package name */
    private Object f15864e;

    /* renamed from: f  reason: collision with root package name */
    private Exception f15865f;

    private final void t() {
        b3.r.o(this.f15862c, "Task is not yet complete");
    }

    private final void u() {
        if (this.f15863d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void v() {
        if (this.f15862c) {
            throw d.a(this);
        }
    }

    private final void w() {
        synchronized (this.f15860a) {
            if (this.f15862c) {
                this.f15861b.b(this);
            }
        }
    }

    @Override // w3.l
    public final l<TResult> a(Executor executor, e eVar) {
        this.f15861b.a(new x(executor, eVar));
        w();
        return this;
    }

    @Override // w3.l
    public final l<TResult> b(Executor executor, f<TResult> fVar) {
        this.f15861b.a(new z(executor, fVar));
        w();
        return this;
    }

    @Override // w3.l
    public final l<TResult> c(f<TResult> fVar) {
        this.f15861b.a(new z(n.f15867a, fVar));
        w();
        return this;
    }

    @Override // w3.l
    public final l<TResult> d(Executor executor, g gVar) {
        this.f15861b.a(new b0(executor, gVar));
        w();
        return this;
    }

    @Override // w3.l
    public final l<TResult> e(g gVar) {
        d(n.f15867a, gVar);
        return this;
    }

    @Override // w3.l
    public final l<TResult> f(Executor executor, h<? super TResult> hVar) {
        this.f15861b.a(new d0(executor, hVar));
        w();
        return this;
    }

    @Override // w3.l
    public final l<TResult> g(h<? super TResult> hVar) {
        f(n.f15867a, hVar);
        return this;
    }

    @Override // w3.l
    public final <TContinuationResult> l<TContinuationResult> h(Executor executor, c<TResult, TContinuationResult> cVar) {
        l0 l0Var = new l0();
        this.f15861b.a(new v(executor, cVar, l0Var));
        w();
        return l0Var;
    }

    @Override // w3.l
    public final Exception i() {
        Exception exc;
        synchronized (this.f15860a) {
            exc = this.f15865f;
        }
        return exc;
    }

    @Override // w3.l
    public final TResult j() {
        TResult tresult;
        synchronized (this.f15860a) {
            t();
            u();
            Exception exc = this.f15865f;
            if (exc != null) {
                throw new j(exc);
            }
            tresult = (TResult) this.f15864e;
        }
        return tresult;
    }

    @Override // w3.l
    public final boolean k() {
        return this.f15863d;
    }

    @Override // w3.l
    public final boolean l() {
        boolean z9;
        synchronized (this.f15860a) {
            z9 = this.f15862c;
        }
        return z9;
    }

    @Override // w3.l
    public final boolean m() {
        boolean z9;
        synchronized (this.f15860a) {
            z9 = false;
            if (this.f15862c && !this.f15863d && this.f15865f == null) {
                z9 = true;
            }
        }
        return z9;
    }

    @Override // w3.l
    public final <TContinuationResult> l<TContinuationResult> n(k<TResult, TContinuationResult> kVar) {
        Executor executor = n.f15867a;
        l0 l0Var = new l0();
        this.f15861b.a(new f0(executor, kVar, l0Var));
        w();
        return l0Var;
    }

    public final void o(Exception exc) {
        b3.r.l(exc, "Exception must not be null");
        synchronized (this.f15860a) {
            v();
            this.f15862c = true;
            this.f15865f = exc;
        }
        this.f15861b.b(this);
    }

    public final void p(Object obj) {
        synchronized (this.f15860a) {
            v();
            this.f15862c = true;
            this.f15864e = obj;
        }
        this.f15861b.b(this);
    }

    public final boolean q() {
        synchronized (this.f15860a) {
            if (this.f15862c) {
                return false;
            }
            this.f15862c = true;
            this.f15863d = true;
            this.f15861b.b(this);
            return true;
        }
    }

    public final boolean r(Exception exc) {
        b3.r.l(exc, "Exception must not be null");
        synchronized (this.f15860a) {
            if (this.f15862c) {
                return false;
            }
            this.f15862c = true;
            this.f15865f = exc;
            this.f15861b.b(this);
            return true;
        }
    }

    public final boolean s(Object obj) {
        synchronized (this.f15860a) {
            if (this.f15862c) {
                return false;
            }
            this.f15862c = true;
            this.f15864e = obj;
            this.f15861b.b(this);
            return true;
        }
    }
}
