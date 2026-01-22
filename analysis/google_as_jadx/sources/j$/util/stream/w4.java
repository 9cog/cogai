package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class w4 extends AbstractC0079c {
    private final AbstractC0073b j;
    private final IntFunction k;
    private final boolean l;
    private long m;
    private boolean n;
    private volatile boolean o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w4(AbstractC0073b abstractC0073b, AbstractC0073b abstractC0073b2, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC0073b2, spliterator);
        this.j = abstractC0073b;
        this.k = intFunction;
        this.l = EnumC0165s3.ORDERED.w(abstractC0073b2.G());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        J0 J = this.a.J(-1L, this.k);
        InterfaceC0199z2 N = this.j.N(this.a.G(), J);
        AbstractC0073b abstractC0073b = this.a;
        boolean t = abstractC0073b.t(this.b, abstractC0073b.S(N));
        this.n = t;
        if (t) {
            i();
        }
        R0 a = J.a();
        this.m = a.count();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new w4(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0079c
    protected final void h() {
        this.i = true;
        if (this.l && this.o) {
            f(F0.H(this.j.E()));
        }
    }

    @Override // j$.util.stream.AbstractC0079c
    protected final Object j() {
        return F0.H(this.j.E());
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object F;
        AbstractC0091e abstractC0091e = this.d;
        if (abstractC0091e != null) {
            this.n = ((w4) abstractC0091e).n | ((w4) this.e).n;
            if (this.l && this.i) {
                this.m = 0L;
                F = F0.H(this.j.E());
            } else {
                if (this.l) {
                    w4 w4Var = (w4) this.d;
                    if (w4Var.n) {
                        this.m = w4Var.m;
                        F = (R0) w4Var.c();
                    }
                }
                w4 w4Var2 = (w4) this.d;
                long j = w4Var2.m;
                w4 w4Var3 = (w4) this.e;
                this.m = j + w4Var3.m;
                if (w4Var2.m == 0) {
                    F = (R0) w4Var3.c();
                } else if (w4Var3.m == 0) {
                    F = (R0) w4Var2.c();
                } else {
                    F = F0.F(this.j.E(), (R0) ((w4) this.d).c(), (R0) ((w4) this.e).c());
                }
            }
            f(F);
        }
        this.o = true;
        super.onCompletion(countedCompleter);
    }

    w4(w4 w4Var, Spliterator spliterator) {
        super(w4Var, spliterator);
        this.j = w4Var.j;
        this.k = w4Var.k;
        this.l = w4Var.l;
    }
}
