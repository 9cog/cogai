package j$.util.stream;

import j$.util.C0202u;
import j$.util.Objects;
import j$.util.OptionalDouble;
import j$.util.OptionalInt;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.j0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0118j0 extends AbstractC0073b implements IntStream {
    /* JADX INFO: Access modifiers changed from: private */
    public static Spliterator.OfInt V(Spliterator spliterator) {
        if (spliterator instanceof Spliterator.OfInt) {
            return (Spliterator.OfInt) spliterator;
        }
        if (AbstractC0090d4.a) {
            AbstractC0090d4.a(AbstractC0073b.class, "using IntStream.adapt(Spliterator<Integer> s)");
            throw null;
        }
        throw new UnsupportedOperationException("IntStream.adapt(Spliterator<Integer> s)");
    }

    @Override // j$.util.stream.AbstractC0073b
    final R0 B(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z, IntFunction intFunction) {
        return F0.D(abstractC0073b, spliterator, z);
    }

    @Override // j$.util.stream.AbstractC0073b
    final boolean D(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        IntConsumer c0074b0;
        boolean n;
        Spliterator.OfInt V = V(spliterator);
        if (interfaceC0199z2 instanceof IntConsumer) {
            c0074b0 = (IntConsumer) interfaceC0199z2;
        } else if (!AbstractC0090d4.a) {
            Objects.requireNonNull(interfaceC0199z2);
            c0074b0 = new C0074b0(interfaceC0199z2);
        } else {
            AbstractC0090d4.a(AbstractC0073b.class, "using IntStream.adapt(Sink<Integer> s)");
            throw null;
        }
        do {
            n = interfaceC0199z2.n();
            if (n) {
                break;
            }
        } while (V.tryAdvance(c0074b0));
        return n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final EnumC0170t3 E() {
        return EnumC0170t3.INT_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final J0 J(long j, IntFunction intFunction) {
        return F0.N(j);
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator Q(AbstractC0073b abstractC0073b, Supplier supplier, boolean z) {
        return new AbstractC0175u3(abstractC0073b, supplier, z);
    }

    @Override // j$.util.stream.IntStream
    public final boolean allMatch(IntPredicate intPredicate) {
        return ((Boolean) x(F0.Q(C0.ALL, intPredicate))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final boolean anyMatch(IntPredicate intPredicate) {
        return ((Boolean) x(F0.Q(C0.ANY, intPredicate))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final DoubleStream asDoubleStream() {
        return new B(this, 0, 3);
    }

    @Override // j$.util.stream.IntStream
    public final InterfaceC0177v0 asLongStream() {
        return new D(this, 0, 1);
    }

    @Override // j$.util.stream.IntStream
    public final OptionalDouble average() {
        long[] jArr = (long[]) collect(new C0080c0(0), new C0080c0(1), new C0080c0(2));
        long j = jArr[0];
        if (j > 0) {
            return OptionalDouble.d(jArr[1] / j);
        }
        return OptionalDouble.a();
    }

    @Override // j$.util.stream.IntStream
    public final Stream boxed() {
        return new A(this, 0, new C0152q(24), 1);
    }

    @Override // j$.util.stream.IntStream
    public final Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        C0191y c0191y = new C0191y(biConsumer, 1);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objIntConsumer);
        Objects.requireNonNull(c0191y);
        return x(new N1(EnumC0170t3.INT_VALUE, c0191y, objIntConsumer, supplier, 4));
    }

    @Override // j$.util.stream.IntStream
    public final long count() {
        return ((Long) x(new P1(3))).longValue();
    }

    @Override // j$.util.stream.IntStream
    public final IntStream distinct() {
        return ((AbstractC0159r2) boxed()).distinct().mapToInt(new C0152q(23));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream dropWhile(IntPredicate intPredicate) {
        int i = E4.a;
        Objects.requireNonNull(intPredicate);
        return new k4(this, E4.b, intPredicate);
    }

    @Override // j$.util.stream.IntStream
    public final DoubleStream f() {
        Objects.requireNonNull(null);
        return new B(this, EnumC0165s3.p | EnumC0165s3.n, 4);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream filter(IntPredicate intPredicate) {
        Objects.requireNonNull(intPredicate);
        return new C0092e0(this, EnumC0165s3.t, intPredicate, 3);
    }

    @Override // j$.util.stream.IntStream
    public final OptionalInt findAny() {
        return (OptionalInt) x(N.d);
    }

    @Override // j$.util.stream.IntStream
    public final OptionalInt findFirst() {
        return (OptionalInt) x(N.c);
    }

    public void forEach(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        x(new U(intConsumer, false));
    }

    public void forEachOrdered(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        x(new U(intConsumer, true));
    }

    @Override // j$.util.stream.IntStream
    public final InterfaceC0177v0 l() {
        Objects.requireNonNull(null);
        return new D(this, EnumC0165s3.p | EnumC0165s3.n, 2);
    }

    @Override // j$.util.stream.IntStream
    public final IntStream limit(long j) {
        if (j >= 0) {
            return K2.f(this, 0L, j);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream map(IntUnaryOperator intUnaryOperator) {
        Objects.requireNonNull(intUnaryOperator);
        return new C0092e0(this, EnumC0165s3.p | EnumC0165s3.n, intUnaryOperator, 1);
    }

    @Override // j$.util.stream.IntStream
    public final Stream mapToObj(IntFunction intFunction) {
        Objects.requireNonNull(intFunction);
        return new A(this, EnumC0165s3.p | EnumC0165s3.n, intFunction, 1);
    }

    @Override // j$.util.stream.IntStream
    public final OptionalInt max() {
        return reduce(new C0152q(29));
    }

    @Override // j$.util.stream.IntStream
    public final OptionalInt min() {
        return reduce(new C0152q(25));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream n(X0 x0) {
        Objects.requireNonNull(x0);
        return new C0092e0(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, x0, 2);
    }

    @Override // j$.util.stream.IntStream
    public final boolean noneMatch(IntPredicate intPredicate) {
        return ((Boolean) x(F0.Q(C0.NONE, intPredicate))).booleanValue();
    }

    @Override // j$.util.stream.IntStream
    public final IntStream peek(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return new C0092e0(this, intConsumer);
    }

    @Override // j$.util.stream.IntStream
    public final int reduce(int i, IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return ((Integer) x(new Y1(EnumC0170t3.INT_VALUE, intBinaryOperator, i))).intValue();
    }

    @Override // j$.util.stream.IntStream
    public final IntStream skip(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return this;
            }
            return K2.f(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream sorted() {
        return new AbstractC0113i0(this, EnumC0165s3.q | EnumC0165s3.o, 0);
    }

    @Override // j$.util.stream.IntStream
    public final int sum() {
        return reduce(0, new C0152q(28));
    }

    @Override // j$.util.stream.IntStream
    public final C0202u summaryStatistics() {
        return (C0202u) collect(new C0122k(27), new C0152q(26), new C0152q(27));
    }

    @Override // j$.util.stream.IntStream
    public final IntStream takeWhile(IntPredicate intPredicate) {
        int i = E4.a;
        Objects.requireNonNull(intPredicate);
        return new i4(this, E4.a, intPredicate);
    }

    @Override // j$.util.stream.IntStream
    public final int[] toArray() {
        return (int[]) F0.K((N0) A(new C0152q(22))).d();
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream unordered() {
        if (!H()) {
            return this;
        }
        return new C(this, EnumC0165s3.r, 1);
    }

    @Override // j$.util.stream.BaseStream
    /* renamed from: iterator */
    public final Iterator<Integer> iterator2() {
        return Spliterators.g(spliterator());
    }

    @Override // j$.util.stream.AbstractC0073b, j$.util.stream.BaseStream
    public final Spliterator.OfInt spliterator() {
        return V(super.spliterator());
    }

    @Override // j$.util.stream.IntStream
    public final OptionalInt reduce(IntBinaryOperator intBinaryOperator) {
        Objects.requireNonNull(intBinaryOperator);
        return (OptionalInt) x(new L1(EnumC0170t3.INT_VALUE, intBinaryOperator, 3));
    }
}
