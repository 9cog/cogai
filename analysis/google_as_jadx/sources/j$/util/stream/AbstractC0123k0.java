package j$.util.stream;

import java.util.OptionalInt;
import java.util.PrimitiveIterator;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.stream.LongStream;
/* renamed from: j$.util.stream.k0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0123k0 {
    public static /* bridge */ /* synthetic */ void B(java.util.stream.IntStream intStream, IntConsumer intConsumer) {
        intStream.forEachOrdered(intConsumer);
    }

    public static /* bridge */ /* synthetic */ boolean C(java.util.stream.IntStream intStream, IntPredicate intPredicate) {
        return intStream.allMatch(intPredicate);
    }

    public static /* bridge */ /* synthetic */ int a(java.util.stream.IntStream intStream, int i, IntBinaryOperator intBinaryOperator) {
        return intStream.reduce(i, intBinaryOperator);
    }

    public static /* bridge */ /* synthetic */ OptionalInt g(java.util.stream.IntStream intStream, IntBinaryOperator intBinaryOperator) {
        return intStream.reduce(intBinaryOperator);
    }

    public static /* bridge */ /* synthetic */ PrimitiveIterator.OfInt j(java.util.stream.IntStream intStream) {
        return intStream.iterator();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.BaseStream k(java.util.stream.IntStream intStream) {
        return intStream.parallel();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.DoubleStream m(java.util.stream.IntStream intStream) {
        return intStream.asDoubleStream();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.IntStream o(java.util.stream.IntStream intStream, X0 x0) {
        return intStream.flatMap(x0);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.IntStream p(java.util.stream.IntStream intStream, IntConsumer intConsumer) {
        return intStream.peek(intConsumer);
    }

    public static /* bridge */ /* synthetic */ java.util.stream.IntStream q(java.util.stream.IntStream intStream, IntUnaryOperator intUnaryOperator) {
        return intStream.map(intUnaryOperator);
    }

    public static /* bridge */ /* synthetic */ LongStream s(java.util.stream.IntStream intStream) {
        return intStream.asLongStream();
    }

    public static /* bridge */ /* synthetic */ java.util.stream.Stream v(java.util.stream.IntStream intStream, IntFunction intFunction) {
        return intStream.mapToObj(intFunction);
    }

    public static /* bridge */ /* synthetic */ void w(java.util.stream.IntStream intStream, IntConsumer intConsumer) {
        intStream.forEach(intConsumer);
    }

    public static /* bridge */ /* synthetic */ boolean y(java.util.stream.IntStream intStream, IntPredicate intPredicate) {
        return intStream.noneMatch(intPredicate);
    }
}
