package j$.util.stream;

import j$.util.C0204w;
import j$.util.Objects;
import j$.util.OptionalDouble;
import j$.util.OptionalLong;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.r0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0157r0 extends AbstractC0073b implements InterfaceC0177v0 {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractC0157r0(AbstractC0073b abstractC0073b, int i, int i2) {
        super(abstractC0073b, i);
        this.l = i2;
    }

    @Override // j$.util.stream.AbstractC0073b
    final R0 B(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z, IntFunction intFunction) {
        return F0.E(abstractC0073b, spliterator, z);
    }

    @Override // j$.util.stream.AbstractC0073b
    final boolean D(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        LongConsumer c0133m0;
        boolean n;
        if (spliterator instanceof j$.util.W) {
            j$.util.W w = (j$.util.W) spliterator;
            if (interfaceC0199z2 instanceof LongConsumer) {
                c0133m0 = (LongConsumer) interfaceC0199z2;
            } else if (!AbstractC0090d4.a) {
                Objects.requireNonNull(interfaceC0199z2);
                c0133m0 = new C0133m0(interfaceC0199z2);
            } else {
                AbstractC0090d4.a(AbstractC0073b.class, "using LongStream.adapt(Sink<Long> s)");
                throw null;
            }
            do {
                n = interfaceC0199z2.n();
                if (n) {
                    break;
                }
            } while (w.tryAdvance(c0133m0));
            return n;
        } else if (AbstractC0090d4.a) {
            AbstractC0090d4.a(AbstractC0073b.class, "using LongStream.adapt(Spliterator<Long> s)");
            throw null;
        } else {
            throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final EnumC0170t3 E() {
        return EnumC0170t3.LONG_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final J0 J(long j, IntFunction intFunction) {
        return F0.O(j);
    }

    @Override // j$.util.stream.AbstractC0073b
    final boolean M() {
        switch (this.l) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator Q(AbstractC0073b abstractC0073b, Supplier supplier, boolean z) {
        return new AbstractC0175u3(abstractC0073b, supplier, z);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 a() {
        int i = E4.a;
        Objects.requireNonNull(null);
        return new AbstractC0157r0(this, E4.a, 0);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final DoubleStream asDoubleStream() {
        return new B(this, EnumC0165s3.n, 5);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final OptionalDouble average() {
        long[] jArr = (long[]) collect(new C0080c0(9), new C0080c0(10), new C0080c0(11));
        long j = jArr[0];
        if (j > 0) {
            return OptionalDouble.d(jArr[1] / j);
        }
        return OptionalDouble.a();
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 b() {
        Objects.requireNonNull(null);
        return new D(this, EnumC0165s3.t, 5);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final Stream boxed() {
        return new A(this, 0, new C0080c0(8), 2);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 c() {
        int i = E4.a;
        Objects.requireNonNull(null);
        return new AbstractC0157r0(this, E4.b, 0);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C0191y c0191y = new C0191y(biConsumer, 2);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objLongConsumer);
        Objects.requireNonNull(c0191y);
        return x(new N1(EnumC0170t3.LONG_VALUE, c0191y, objLongConsumer, supplier, 0));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final long count() {
        return ((Long) x(new P1(0))).longValue();
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 d() {
        Objects.requireNonNull(null);
        return new D(this, EnumC0165s3.p | EnumC0165s3.n, 3);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 distinct() {
        return ((AbstractC0159r2) boxed()).distinct().mapToLong(new C0080c0(5));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 e(C0067a c0067a) {
        Objects.requireNonNull(c0067a);
        return new C0153q0(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, c0067a, 0);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final OptionalLong findAny() {
        return (OptionalLong) x(O.d);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final OptionalLong findFirst() {
        return (OptionalLong) x(O.c);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final void forEach(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        x(new V(longConsumer, false));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final void forEachOrdered(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        x(new V(longConsumer, true));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final boolean g() {
        return ((Boolean) x(F0.R(C0.NONE))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final DoubleStream k() {
        Objects.requireNonNull(null);
        return new B(this, EnumC0165s3.p | EnumC0165s3.n, 6);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 limit(long j) {
        if (j >= 0) {
            return K2.g(this, 0L, j);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final Stream mapToObj(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new A(this, EnumC0165s3.p | EnumC0165s3.n, longFunction, 2);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final OptionalLong max() {
        return reduce(new C0080c0(12));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final OptionalLong min() {
        return reduce(new C0080c0(4));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final boolean o() {
        return ((Boolean) x(F0.R(C0.ANY))).booleanValue();
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ InterfaceC0177v0 parallel() {
        switch (this.l) {
            case 0:
                parallel();
                return this;
            default:
                parallel();
                return this;
        }
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 peek(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return new C0153q0(this, longConsumer);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final boolean r() {
        return ((Boolean) x(F0.R(C0.ALL))).booleanValue();
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final long reduce(long j, LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return ((Long) x(new J1(EnumC0170t3.LONG_VALUE, longBinaryOperator, j))).longValue();
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ InterfaceC0177v0 sequential() {
        switch (this.l) {
            case 0:
                sequential();
                return this;
            default:
                sequential();
                return this;
        }
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 skip(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return this;
            }
            return K2.g(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 sorted() {
        return new AbstractC0157r0(this, EnumC0165s3.q | EnumC0165s3.o, 0);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final long sum() {
        return reduce(0L, new C0080c0(13));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final C0204w summaryStatistics() {
        return (C0204w) collect(new C0152q(0), new C0080c0(3), new C0080c0(6));
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final long[] toArray() {
        return (long[]) F0.L((P0) A(new C0080c0(7))).d();
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream unordered() {
        if (!H()) {
            return this;
        }
        return new D(this, EnumC0165s3.r, 4);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final IntStream v() {
        Objects.requireNonNull(null);
        return new C(this, EnumC0165s3.p | EnumC0165s3.n, 2);
    }

    @Override // j$.util.stream.BaseStream
    public final j$.util.J iterator() {
        return Spliterators.h(spliterator());
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final j$.util.W spliterator() {
        Spliterator spliterator = super.spliterator();
        if (spliterator instanceof j$.util.W) {
            return (j$.util.W) spliterator;
        }
        if (AbstractC0090d4.a) {
            AbstractC0090d4.a(AbstractC0073b.class, "using LongStream.adapt(Spliterator<Long> s)");
            throw null;
        }
        throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final OptionalLong reduce(LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return (OptionalLong) x(new L1(EnumC0170t3.LONG_VALUE, longBinaryOperator, 0));
    }
}
