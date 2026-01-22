package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class J2 extends AbstractC0079c {
    private final AbstractC0073b j;
    private final IntFunction k;
    private final long l;
    private final long m;
    private long n;
    private volatile boolean o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public J2(AbstractC0073b abstractC0073b, AbstractC0073b abstractC0073b2, Spliterator spliterator, IntFunction intFunction, long j, long j2) {
        super(abstractC0073b2, spliterator);
        this.j = abstractC0073b;
        this.k = intFunction;
        this.l = j;
        this.m = j2;
    }

    private long k(long j) {
        if (this.o) {
            return this.n;
        }
        J2 j2 = (J2) this.d;
        J2 j22 = (J2) this.e;
        if (j2 != null && j22 != null) {
            long k = j2.k(j);
            if (k < j) {
                return k + j22.k(j);
            }
            return k;
        }
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        long j = -1;
        if (d()) {
            if (EnumC0165s3.SIZED.A(this.j.c)) {
                j = this.j.C(this.b);
            }
            J0 J = this.j.J(j, this.k);
            InterfaceC0199z2 N = this.j.N(this.a.G(), J);
            AbstractC0073b abstractC0073b = this.a;
            abstractC0073b.t(this.b, abstractC0073b.S(N));
            return J.a();
        }
        J0 J2 = this.j.J(-1L, this.k);
        if (this.l == 0) {
            InterfaceC0199z2 N2 = this.j.N(this.a.G(), J2);
            AbstractC0073b abstractC0073b2 = this.a;
            abstractC0073b2.t(this.b, abstractC0073b2.S(N2));
        } else {
            this.a.R(this.b, J2);
        }
        R0 a = J2.a();
        this.n = a.count();
        this.o = true;
        this.b = null;
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new J2(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0079c
    protected final void h() {
        this.i = true;
        if (this.o) {
            f(F0.H(this.j.E()));
        }
    }

    @Override // j$.util.stream.AbstractC0079c
    protected final Object j() {
        return F0.H(this.j.E());
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e9, code lost:
        if (r2 >= r0) goto L51;
     */
    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        boolean z;
        long k;
        CountedCompleter completer;
        CountedCompleter completer2;
        J2 j2;
        R0 F;
        long j;
        AbstractC0091e abstractC0091e = this.d;
        if (abstractC0091e == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.n = ((J2) abstractC0091e).n + ((J2) this.e).n;
            if (this.i) {
                this.n = 0L;
                F = F0.H(this.j.E());
            } else if (this.n == 0) {
                F = F0.H(this.j.E());
            } else if (((J2) this.d).n == 0) {
                F = (R0) ((J2) this.e).c();
            } else {
                F = F0.F(this.j.E(), (R0) ((J2) this.d).c(), (R0) ((J2) this.e).c());
            }
            R0 r0 = F;
            if (d()) {
                if (this.m >= 0) {
                    j = Math.min(r0.count(), this.l + this.m);
                } else {
                    j = this.n;
                }
                r0 = r0.h(this.l, j, this.k);
            }
            f(r0);
            this.o = true;
        }
        if (this.m >= 0 && !d()) {
            long j3 = this.l + this.m;
            if (this.o) {
                k = this.n;
            } else {
                k = k(j3);
            }
            if (k < j3) {
                completer = getCompleter();
                J2 j22 = (J2) ((AbstractC0091e) completer);
                J2 j23 = this;
                while (true) {
                    if (j22 != null) {
                        if (j23 == j22.e && (j2 = (J2) j22.d) != null) {
                            k += j2.k(j3);
                            if (k >= j3) {
                                break;
                            }
                        }
                        completer2 = j22.getCompleter();
                        J2 j24 = (J2) ((AbstractC0091e) completer2);
                        j23 = j22;
                        j22 = j24;
                    }
                }
            }
            i();
        }
        super.onCompletion(countedCompleter);
    }

    J2(J2 j2, Spliterator spliterator) {
        super(j2, spliterator);
        this.j = j2.j;
        this.k = j2.k;
        this.l = j2.l;
        this.m = j2.m;
    }
}
