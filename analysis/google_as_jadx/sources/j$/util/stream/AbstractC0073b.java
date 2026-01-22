package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.b  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0073b implements BaseStream {
    private final AbstractC0073b a;
    private final AbstractC0073b b;
    protected final int c;
    private AbstractC0073b d;
    private int e;
    private int f;
    private Spliterator g;
    private boolean h;
    private boolean i;
    private Runnable j;
    private boolean k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0073b(Spliterator spliterator, int i, boolean z) {
        this.b = null;
        this.g = spliterator;
        this.a = this;
        int i2 = EnumC0165s3.g & i;
        this.c = i2;
        this.f = (~(i2 << 1)) & EnumC0165s3.l;
        this.e = 0;
        this.k = z;
    }

    private Spliterator O(int i) {
        int i2;
        int i3;
        AbstractC0073b abstractC0073b = this.a;
        Spliterator spliterator = abstractC0073b.g;
        if (spliterator != null) {
            abstractC0073b.g = null;
            if (abstractC0073b.k && abstractC0073b.i) {
                AbstractC0073b abstractC0073b2 = abstractC0073b.d;
                int i4 = 1;
                while (abstractC0073b != this) {
                    int i5 = abstractC0073b2.c;
                    if (abstractC0073b2.M()) {
                        if (EnumC0165s3.SHORT_CIRCUIT.w(i5)) {
                            i5 &= ~EnumC0165s3.u;
                        }
                        spliterator = abstractC0073b2.L(abstractC0073b, spliterator);
                        if (spliterator.hasCharacteristics(64)) {
                            i2 = (~EnumC0165s3.t) & i5;
                            i3 = EnumC0165s3.s;
                        } else {
                            i2 = (~EnumC0165s3.s) & i5;
                            i3 = EnumC0165s3.t;
                        }
                        i5 = i2 | i3;
                        i4 = 0;
                    }
                    abstractC0073b2.e = i4;
                    abstractC0073b2.f = EnumC0165s3.o(i5, abstractC0073b.f);
                    i4++;
                    AbstractC0073b abstractC0073b3 = abstractC0073b2;
                    abstractC0073b2 = abstractC0073b2.d;
                    abstractC0073b = abstractC0073b3;
                }
            }
            if (i != 0) {
                this.f = EnumC0165s3.o(i, this.f);
            }
            return spliterator;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final R0 A(IntFunction intFunction) {
        AbstractC0073b abstractC0073b;
        if (!this.h) {
            this.h = true;
            if (this.a.k && (abstractC0073b = this.b) != null && M()) {
                this.e = 0;
                return K(abstractC0073b, abstractC0073b.O(0), intFunction);
            }
            return u(O(0), true, intFunction);
        }
        throw new IllegalStateException("stream has already been operated upon or closed");
    }

    abstract R0 B(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z, IntFunction intFunction);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long C(Spliterator spliterator) {
        if (EnumC0165s3.SIZED.w(this.f)) {
            return spliterator.getExactSizeIfKnown();
        }
        return -1L;
    }

    abstract boolean D(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract EnumC0170t3 E();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final EnumC0170t3 F() {
        AbstractC0073b abstractC0073b = this;
        while (abstractC0073b.e > 0) {
            abstractC0073b = abstractC0073b.b;
        }
        return abstractC0073b.E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int G() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean H() {
        return EnumC0165s3.ORDERED.w(this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Spliterator I() {
        return O(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract J0 J(long j, IntFunction intFunction);

    R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    Spliterator L(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        return K(abstractC0073b, spliterator, new C0122k(22)).spliterator();
    }

    abstract boolean M();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Spliterator P() {
        AbstractC0073b abstractC0073b = this.a;
        if (this == abstractC0073b) {
            if (!this.h) {
                this.h = true;
                Spliterator spliterator = abstractC0073b.g;
                if (spliterator != null) {
                    abstractC0073b.g = null;
                    return spliterator;
                }
                throw new IllegalStateException("source already consumed or closed");
            }
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        throw new IllegalStateException();
    }

    abstract Spliterator Q(AbstractC0073b abstractC0073b, Supplier supplier, boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final InterfaceC0199z2 R(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        p(spliterator, S((InterfaceC0199z2) Objects.requireNonNull(interfaceC0199z2)));
        return interfaceC0199z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final InterfaceC0199z2 S(InterfaceC0199z2 interfaceC0199z2) {
        Objects.requireNonNull(interfaceC0199z2);
        AbstractC0073b abstractC0073b = this;
        while (abstractC0073b.e > 0) {
            AbstractC0073b abstractC0073b2 = abstractC0073b.b;
            interfaceC0199z2 = abstractC0073b.N(abstractC0073b2.f, interfaceC0199z2);
            abstractC0073b = abstractC0073b2;
        }
        return interfaceC0199z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Spliterator T(Spliterator spliterator) {
        if (this.e == 0) {
            return spliterator;
        }
        return Q(this, new C0067a(8, spliterator), this.a.k);
    }

    @Override // j$.util.stream.BaseStream, java.lang.AutoCloseable
    public final void close() {
        this.h = true;
        this.g = null;
        AbstractC0073b abstractC0073b = this.a;
        Runnable runnable = abstractC0073b.j;
        if (runnable != null) {
            abstractC0073b.j = null;
            runnable.run();
        }
    }

    @Override // j$.util.stream.BaseStream
    public final boolean isParallel() {
        return this.a.k;
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream onClose(Runnable runnable) {
        if (!this.h) {
            Objects.requireNonNull(runnable);
            AbstractC0073b abstractC0073b = this.a;
            Runnable runnable2 = abstractC0073b.j;
            if (runnable2 != null) {
                runnable = new X3(runnable2, runnable);
            }
            abstractC0073b.j = runnable;
            return this;
        }
        throw new IllegalStateException("stream has already been operated upon or closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        Objects.requireNonNull(interfaceC0199z2);
        if (!EnumC0165s3.SHORT_CIRCUIT.w(this.f)) {
            interfaceC0199z2.l(spliterator.getExactSizeIfKnown());
            spliterator.forEachRemaining(interfaceC0199z2);
            interfaceC0199z2.k();
            return;
        }
        t(spliterator, interfaceC0199z2);
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream parallel() {
        this.a.k = true;
        return this;
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream sequential() {
        this.a.k = false;
        return this;
    }

    @Override // j$.util.stream.BaseStream
    public Spliterator spliterator() {
        if (!this.h) {
            this.h = true;
            AbstractC0073b abstractC0073b = this.a;
            if (this == abstractC0073b) {
                Spliterator spliterator = abstractC0073b.g;
                if (spliterator != null) {
                    abstractC0073b.g = null;
                    return spliterator;
                }
                throw new IllegalStateException("source already consumed or closed");
            }
            return Q(this, new C0067a(0, this), abstractC0073b.k);
        }
        throw new IllegalStateException("stream has already been operated upon or closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean t(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        AbstractC0073b abstractC0073b = this;
        while (abstractC0073b.e > 0) {
            abstractC0073b = abstractC0073b.b;
        }
        interfaceC0199z2.l(spliterator.getExactSizeIfKnown());
        boolean D = abstractC0073b.D(spliterator, interfaceC0199z2);
        interfaceC0199z2.k();
        return D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final R0 u(Spliterator spliterator, boolean z, IntFunction intFunction) {
        if (this.a.k) {
            return B(this, spliterator, z, intFunction);
        }
        J0 J = J(C(spliterator), intFunction);
        R(spliterator, J);
        return J.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object x(InterfaceC0072a4 interfaceC0072a4) {
        if (!this.h) {
            this.h = true;
            if (this.a.k) {
                return interfaceC0072a4.c(this, O(interfaceC0072a4.d()));
            }
            return interfaceC0072a4.b(this, O(interfaceC0072a4.d()));
        }
        throw new IllegalStateException("stream has already been operated upon or closed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0073b(AbstractC0073b abstractC0073b, int i) {
        if (!abstractC0073b.h) {
            abstractC0073b.h = true;
            abstractC0073b.d = this;
            this.b = abstractC0073b;
            this.c = EnumC0165s3.h & i;
            this.f = EnumC0165s3.o(i, abstractC0073b.f);
            AbstractC0073b abstractC0073b2 = abstractC0073b.a;
            this.a = abstractC0073b2;
            if (M()) {
                abstractC0073b2.i = true;
            }
            this.e = abstractC0073b.e + 1;
            return;
        }
        throw new IllegalStateException("stream has already been operated upon or closed");
    }
}
