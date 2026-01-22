package j$.util.stream;

import java.util.OptionalDouble;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.stream.LongStream;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class H {
    public static /* bridge */ /* synthetic */ OptionalDouble A(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.max();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream B(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.filter(null);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream C(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.map(null);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream D(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.sorted();
    }

    public static /* bridge */ /* synthetic */ double a(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.sum();
    }

    public static /* bridge */ /* synthetic */ long b(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.count();
    }

    public static /* bridge */ /* synthetic */ OptionalDouble c(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.average();
    }

    public static /* bridge */ /* synthetic */ PrimitiveIterator.OfDouble d(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.iterator();
    }

    public static /* bridge */ /* synthetic */ Spliterator.OfDouble e(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.spliterator();
    }

    public static /* bridge */ /* synthetic */ Spliterator f(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.spliterator();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.BaseStream g(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.parallel();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream h(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.distinct();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream i(java.util.stream.DoubleStream doubleStream, long j) {
        return doubleStream.limit(j);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream j(java.util.stream.DoubleStream doubleStream, C0067a c0067a) {
        return doubleStream.flatMap(c0067a);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream k(java.util.stream.DoubleStream doubleStream, DoubleConsumer doubleConsumer) {
        return doubleStream.peek(doubleConsumer);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.IntStream l(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.mapToInt(null);
    }

    public static /* bridge */ /* synthetic */ LongStream m(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.mapToLong(null);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.Stream n(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.boxed();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.Stream o(java.util.stream.DoubleStream doubleStream, DoubleFunction doubleFunction) {
        return doubleStream.mapToObj(doubleFunction);
    }

    public static /* bridge */ /* synthetic */ void p(Z z) {
        z.tryComplete();
    }

    public static /* bridge */ /* synthetic */ void q(java.util.stream.DoubleStream doubleStream) {
        doubleStream.summaryStatistics();
    }

    public static /* bridge */ /* synthetic */ void r(java.util.stream.DoubleStream doubleStream, DoubleConsumer doubleConsumer) {
        doubleStream.forEach(doubleConsumer);
    }

    public static /* bridge */ /* synthetic */ boolean s(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.allMatch(null);
    }

    public static /* bridge */ /* synthetic */ double[] t(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.toArray();
    }

    public static /* bridge */ /* synthetic */ OptionalDouble u(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.findAny();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream v(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.parallel();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream w(java.util.stream.DoubleStream doubleStream, long j) {
        return doubleStream.skip(j);
    }

    public static /* bridge */ /* synthetic */ boolean x(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.noneMatch(null);
    }

    public static /* bridge */ /* synthetic */ OptionalDouble y(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.findFirst();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream z(java.util.stream.DoubleStream doubleStream) {
        return doubleStream.sequential();
    }
}
