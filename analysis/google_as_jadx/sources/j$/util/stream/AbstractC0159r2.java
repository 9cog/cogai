package j$.util.stream;

import j$.util.Objects;
import j$.util.Optional;
import j$.util.Spliterator;
import j$.util.Spliterators;
import j$.util.stream.Collector;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.r2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0159r2 extends AbstractC0073b implements Stream {
    @Override // j$.util.stream.AbstractC0073b
    final R0 B(AbstractC0073b abstractC0073b, Spliterator spliterator, boolean z, IntFunction intFunction) {
        return F0.B(abstractC0073b, spliterator, z, intFunction);
    }

    @Override // j$.util.stream.AbstractC0073b
    final boolean D(Spliterator spliterator, InterfaceC0199z2 interfaceC0199z2) {
        boolean n;
        do {
            n = interfaceC0199z2.n();
            if (n) {
                break;
            }
        } while (spliterator.tryAdvance(interfaceC0199z2));
        return n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final EnumC0170t3 E() {
        return EnumC0170t3.REFERENCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final J0 J(long j, IntFunction intFunction) {
        return F0.A(j, intFunction);
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator Q(AbstractC0073b abstractC0073b, Supplier supplier, boolean z) {
        return new AbstractC0175u3(abstractC0073b, supplier, z);
    }

    @Override // j$.util.stream.Stream
    public final boolean allMatch(Predicate predicate) {
        return ((Boolean) x(F0.S(C0.ALL, predicate))).booleanValue();
    }

    @Override // j$.util.stream.Stream
    public final boolean anyMatch(Predicate predicate) {
        return ((Boolean) x(F0.S(C0.ANY, predicate))).booleanValue();
    }

    @Override // j$.util.stream.Stream
    public final Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(biConsumer);
        Objects.requireNonNull(biConsumer2);
        return x(new N1(EnumC0170t3.REFERENCE, biConsumer2, biConsumer, supplier, 3));
    }

    @Override // j$.util.stream.Stream
    public final long count() {
        return ((Long) x(new P1(2))).longValue();
    }

    @Override // j$.util.stream.Stream
    public final Stream distinct() {
        return new AbstractC0155q2(this, EnumC0165s3.m | EnumC0165s3.t, 0);
    }

    @Override // j$.util.stream.Stream
    public final Stream dropWhile(Predicate predicate) {
        int i = E4.a;
        Objects.requireNonNull(predicate);
        return new g4(this, E4.b, predicate);
    }

    @Override // j$.util.stream.Stream
    public final Stream filter(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return new A(this, EnumC0165s3.t, predicate, 4);
    }

    @Override // j$.util.stream.Stream
    public final Optional findAny() {
        return (Optional) x(P.d);
    }

    @Override // j$.util.stream.Stream
    public final Optional findFirst() {
        return (Optional) x(P.c);
    }

    @Override // j$.util.stream.Stream
    public final Stream flatMap(Function function) {
        Objects.requireNonNull(function);
        return new C0140n2(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, function, 1);
    }

    public void forEach(Consumer consumer) {
        Objects.requireNonNull(consumer);
        x(new W(consumer, false));
    }

    public void forEachOrdered(Consumer consumer) {
        Objects.requireNonNull(consumer);
        x(new W(consumer, true));
    }

    @Override // j$.util.stream.BaseStream
    public final Iterator iterator() {
        return Spliterators.i(spliterator());
    }

    @Override // j$.util.stream.Stream
    public final Stream limit(long j) {
        if (j >= 0) {
            return K2.h(this, 0L, j);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.Stream
    public final Stream map(Function function) {
        Objects.requireNonNull(function);
        return new C0140n2(this, EnumC0165s3.p | EnumC0165s3.n, function, 0);
    }

    @Override // j$.util.stream.Stream
    public final DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction) {
        Objects.requireNonNull(toDoubleFunction);
        return new F(this, EnumC0165s3.p | EnumC0165s3.n, toDoubleFunction, 2);
    }

    @Override // j$.util.stream.Stream
    public final IntStream mapToInt(ToIntFunction toIntFunction) {
        Objects.requireNonNull(toIntFunction);
        return new C0092e0(this, EnumC0165s3.p | EnumC0165s3.n, toIntFunction, 4);
    }

    @Override // j$.util.stream.Stream
    public final InterfaceC0177v0 mapToLong(ToLongFunction toLongFunction) {
        Objects.requireNonNull(toLongFunction);
        return new C0153q0(this, EnumC0165s3.p | EnumC0165s3.n, toLongFunction, 3);
    }

    @Override // j$.util.stream.Stream
    public final Optional max(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new j$.util.function.b(comparator, 0));
    }

    @Override // j$.util.stream.Stream
    public final Optional min(Comparator comparator) {
        Objects.requireNonNull(comparator);
        return reduce(new j$.util.function.b(comparator, 1));
    }

    @Override // j$.util.stream.Stream
    public final boolean noneMatch(Predicate predicate) {
        return ((Boolean) x(F0.S(C0.NONE, predicate))).booleanValue();
    }

    @Override // j$.util.stream.Stream
    public final Stream peek(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return new A(this, consumer);
    }

    @Override // j$.util.stream.Stream
    public final Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(binaryOperator);
        return x(new N1(EnumC0170t3.REFERENCE, binaryOperator, biFunction, obj, 2));
    }

    @Override // j$.util.stream.Stream
    public final InterfaceC0177v0 s(C0137n c0137n) {
        Objects.requireNonNull(c0137n);
        return new C0153q0(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, c0137n, 2);
    }

    @Override // j$.util.stream.Stream
    public final Stream skip(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return this;
            }
            return K2.h(this, j, -1L);
        }
        throw new IllegalArgumentException(Long.toString(j));
    }

    @Override // j$.util.stream.Stream
    public final Stream sorted() {
        return new V2(this);
    }

    @Override // j$.util.stream.Stream
    public final Stream takeWhile(Predicate predicate) {
        int i = E4.a;
        Objects.requireNonNull(predicate);
        return new C0096e4(this, E4.a, predicate);
    }

    @Override // j$.util.stream.Stream
    public final Object[] toArray(IntFunction intFunction) {
        return F0.I(A(intFunction), intFunction).o(intFunction);
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream unordered() {
        if (!H()) {
            return this;
        }
        return new AbstractC0155q2(this, EnumC0165s3.r, 1);
    }

    @Override // j$.util.stream.Stream
    public final DoubleStream y(C0137n c0137n) {
        Objects.requireNonNull(c0137n);
        return new F(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, c0137n, 3);
    }

    @Override // j$.util.stream.Stream
    public final IntStream z(C0137n c0137n) {
        Objects.requireNonNull(c0137n);
        return new C0092e0(this, EnumC0165s3.p | EnumC0165s3.n | EnumC0165s3.t, c0137n, 5);
    }

    @Override // j$.util.stream.Stream
    public final Stream sorted(Comparator comparator) {
        return new V2(this, comparator);
    }

    @Override // j$.util.stream.Stream
    public final Object[] toArray() {
        return toArray(new C0080c0(16));
    }

    @Override // j$.util.stream.Stream
    public final Object reduce(Object obj, BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        Objects.requireNonNull(binaryOperator);
        return x(new N1(EnumC0170t3.REFERENCE, binaryOperator, binaryOperator, obj, 2));
    }

    @Override // j$.util.stream.Stream
    public final Object collect(Collector collector) {
        Object x;
        if (isParallel() && collector.characteristics().contains(Collector.Characteristics.CONCURRENT) && (!H() || collector.characteristics().contains(Collector.Characteristics.UNORDERED))) {
            x = collector.supplier().get();
            forEach(new C0127l(6, collector.accumulator(), x));
        } else {
            Supplier supplier = ((Collector) Objects.requireNonNull(collector)).supplier();
            x = x(new U1(EnumC0170t3.REFERENCE, collector.combiner(), collector.accumulator(), supplier, collector));
        }
        return collector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH) ? x : collector.finisher().apply(x);
    }

    @Override // j$.util.stream.Stream
    public final Optional reduce(BinaryOperator binaryOperator) {
        Objects.requireNonNull(binaryOperator);
        return (Optional) x(new L1(EnumC0170t3.REFERENCE, binaryOperator, 2));
    }
}
