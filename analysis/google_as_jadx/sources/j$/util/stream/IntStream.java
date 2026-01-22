package j$.util.stream;

import j$.util.C0202u;
import j$.util.OptionalDouble;
import j$.util.OptionalInt;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;
/* loaded from: classes2.dex */
public interface IntStream extends BaseStream<Integer, IntStream> {

    /* renamed from: j$.util.stream.IntStream$-CC  reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        /* JADX WARN: Type inference failed for: r2v1, types: [j$.util.stream.IntStream, j$.util.stream.b] */
        /* JADX WARN: Type inference failed for: r3v2, types: [j$.util.stream.IntStream, j$.util.stream.b] */
        public static IntStream range(int i, int i2) {
            if (i >= i2) {
                Spliterator.OfInt c = Spliterators.c();
                return new AbstractC0073b(c, EnumC0165s3.v(c), false);
            }
            Y3 y3 = new Y3(i, i2, 0);
            return new AbstractC0073b(y3, EnumC0165s3.v(y3), false);
        }
    }

    /* loaded from: classes2.dex */
    public final /* synthetic */ class VivifiedWrapper implements IntStream {
        public final /* synthetic */ java.util.stream.IntStream a;

        private /* synthetic */ VivifiedWrapper(java.util.stream.IntStream intStream) {
            this.a = intStream;
        }

        public static /* synthetic */ IntStream convert(java.util.stream.IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof C0128l0 ? ((C0128l0) intStream).a : new VivifiedWrapper(intStream);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ boolean allMatch(IntPredicate intPredicate) {
            return AbstractC0123k0.C(this.a, intPredicate);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ boolean anyMatch(IntPredicate intPredicate) {
            boolean anyMatch;
            anyMatch = this.a.anyMatch(intPredicate);
            return anyMatch;
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ DoubleStream asDoubleStream() {
            return J.j(AbstractC0123k0.m(this.a));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ InterfaceC0177v0 asLongStream() {
            return C0167t0.j(AbstractC0123k0.s(this.a));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ OptionalDouble average() {
            java.util.OptionalDouble average;
            average = this.a.average();
            return j$.util.L.i(average);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ Stream boxed() {
            java.util.stream.Stream boxed;
            boxed = this.a.boxed();
            return C0141n3.j(boxed);
        }

        @Override // j$.util.stream.BaseStream, java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            this.a.close();
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer) {
            Object collect;
            collect = this.a.collect(supplier, objIntConsumer, biConsumer);
            return collect;
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ long count() {
            long count;
            count = this.a.count();
            return count;
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream distinct() {
            java.util.stream.IntStream distinct;
            distinct = this.a.distinct();
            return convert(distinct);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream dropWhile(IntPredicate intPredicate) {
            java.util.stream.IntStream dropWhile;
            dropWhile = this.a.dropWhile(intPredicate);
            return convert(dropWhile);
        }

        public final /* synthetic */ boolean equals(Object obj) {
            java.util.stream.IntStream intStream = this.a;
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).a;
            }
            return intStream.equals(obj);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ DoubleStream f() {
            java.util.stream.DoubleStream mapToDouble;
            mapToDouble = this.a.mapToDouble(null);
            return J.j(mapToDouble);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream filter(IntPredicate intPredicate) {
            java.util.stream.IntStream filter;
            filter = this.a.filter(intPredicate);
            return convert(filter);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ OptionalInt findAny() {
            java.util.OptionalInt findAny;
            findAny = this.a.findAny();
            return j$.util.L.j(findAny);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ OptionalInt findFirst() {
            java.util.OptionalInt findFirst;
            findFirst = this.a.findFirst();
            return j$.util.L.j(findFirst);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ void forEach(IntConsumer intConsumer) {
            AbstractC0123k0.w(this.a, intConsumer);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(IntConsumer intConsumer) {
            AbstractC0123k0.B(this.a, intConsumer);
        }

        public final /* synthetic */ int hashCode() {
            return this.a.hashCode();
        }

        @Override // j$.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            boolean isParallel;
            isParallel = this.a.isParallel();
            return isParallel;
        }

        @Override // j$.util.stream.IntStream, j$.util.stream.BaseStream
        public final /* synthetic */ Iterator<Integer> iterator() {
            return j$.util.C.a(AbstractC0123k0.j(this.a));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ InterfaceC0177v0 l() {
            LongStream mapToLong;
            mapToLong = this.a.mapToLong(null);
            return C0167t0.j(mapToLong);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream limit(long j) {
            java.util.stream.IntStream limit;
            limit = this.a.limit(j);
            return convert(limit);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream map(IntUnaryOperator intUnaryOperator) {
            return convert(AbstractC0123k0.q(this.a, intUnaryOperator));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ Stream mapToObj(IntFunction intFunction) {
            return C0141n3.j(AbstractC0123k0.v(this.a, intFunction));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ OptionalInt max() {
            java.util.OptionalInt max;
            max = this.a.max();
            return j$.util.L.j(max);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ OptionalInt min() {
            java.util.OptionalInt min;
            min = this.a.min();
            return j$.util.L.j(min);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [j$.util.stream.X0, java.lang.Object] */
        @Override // j$.util.stream.IntStream
        public final IntStream n(X0 x0) {
            java.util.stream.IntStream intStream = this.a;
            ?? obj = new Object();
            obj.a = x0;
            return convert(AbstractC0123k0.o(intStream, obj));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ boolean noneMatch(IntPredicate intPredicate) {
            return AbstractC0123k0.y(this.a, intPredicate);
        }

        @Override // j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream onClose(Runnable runnable) {
            java.util.stream.BaseStream onClose;
            onClose = this.a.onClose(runnable);
            return C0102g.j(onClose);
        }

        @Override // j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream parallel() {
            return C0102g.j(AbstractC0123k0.k(this.a));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream peek(IntConsumer intConsumer) {
            return convert(AbstractC0123k0.p(this.a, intConsumer));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ int reduce(int i, IntBinaryOperator intBinaryOperator) {
            return AbstractC0123k0.a(this.a, i, intBinaryOperator);
        }

        @Override // j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream sequential() {
            java.util.stream.BaseStream sequential;
            sequential = this.a.sequential();
            return C0102g.j(sequential);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream skip(long j) {
            java.util.stream.IntStream skip;
            skip = this.a.skip(j);
            return convert(skip);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream sorted() {
            java.util.stream.IntStream sorted;
            sorted = this.a.sorted();
            return convert(sorted);
        }

        @Override // j$.util.stream.IntStream, j$.util.stream.BaseStream
        public final /* synthetic */ Spliterator.OfInt spliterator() {
            Spliterator.OfInt spliterator;
            spliterator = this.a.spliterator();
            return j$.util.Q.a(spliterator);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ int sum() {
            int sum;
            sum = this.a.sum();
            return sum;
        }

        @Override // j$.util.stream.IntStream
        public final C0202u summaryStatistics() {
            this.a.summaryStatistics();
            throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.IntSummaryStatistics");
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ IntStream takeWhile(IntPredicate intPredicate) {
            java.util.stream.IntStream takeWhile;
            takeWhile = this.a.takeWhile(intPredicate);
            return convert(takeWhile);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            int[] array;
            array = this.a.toArray();
            return array;
        }

        @Override // j$.util.stream.BaseStream
        public final /* synthetic */ BaseStream unordered() {
            java.util.stream.BaseStream unordered;
            unordered = this.a.unordered();
            return C0102g.j(unordered);
        }

        @Override // j$.util.stream.BaseStream
        /* renamed from: iterator  reason: avoid collision after fix types in other method */
        public final /* synthetic */ Iterator<Integer> iterator2() {
            Iterator<Integer> it;
            it = this.a.iterator();
            return it;
        }

        @Override // j$.util.stream.IntStream, j$.util.stream.BaseStream
        public final /* synthetic */ IntStream parallel() {
            java.util.stream.IntStream parallel;
            parallel = this.a.parallel();
            return convert(parallel);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ OptionalInt reduce(IntBinaryOperator intBinaryOperator) {
            return j$.util.L.j(AbstractC0123k0.g(this.a, intBinaryOperator));
        }

        @Override // j$.util.stream.IntStream, j$.util.stream.BaseStream
        public final /* synthetic */ IntStream sequential() {
            java.util.stream.IntStream sequential;
            sequential = this.a.sequential();
            return convert(sequential);
        }

        @Override // j$.util.stream.BaseStream
        public final /* synthetic */ j$.util.Spliterator spliterator() {
            java.util.Spliterator spliterator;
            spliterator = this.a.spliterator();
            return j$.util.a0.a(spliterator);
        }
    }

    boolean allMatch(IntPredicate intPredicate);

    boolean anyMatch(IntPredicate intPredicate);

    DoubleStream asDoubleStream();

    InterfaceC0177v0 asLongStream();

    OptionalDouble average();

    Stream boxed();

    Object collect(Supplier supplier, ObjIntConsumer objIntConsumer, BiConsumer biConsumer);

    long count();

    IntStream distinct();

    IntStream dropWhile(IntPredicate intPredicate);

    DoubleStream f();

    IntStream filter(IntPredicate intPredicate);

    OptionalInt findAny();

    OptionalInt findFirst();

    void forEach(IntConsumer intConsumer);

    void forEachOrdered(IntConsumer intConsumer);

    @Override // j$.util.stream.BaseStream
    Iterator<Integer> iterator();

    InterfaceC0177v0 l();

    IntStream limit(long j);

    IntStream map(IntUnaryOperator intUnaryOperator);

    <U> Stream<U> mapToObj(IntFunction<? extends U> intFunction);

    OptionalInt max();

    OptionalInt min();

    IntStream n(X0 x0);

    boolean noneMatch(IntPredicate intPredicate);

    @Override // j$.util.stream.BaseStream
    IntStream parallel();

    IntStream peek(IntConsumer intConsumer);

    int reduce(int i, IntBinaryOperator intBinaryOperator);

    OptionalInt reduce(IntBinaryOperator intBinaryOperator);

    @Override // j$.util.stream.BaseStream
    IntStream sequential();

    IntStream skip(long j);

    IntStream sorted();

    @Override // j$.util.stream.BaseStream
    Spliterator.OfInt spliterator();

    int sum();

    C0202u summaryStatistics();

    IntStream takeWhile(IntPredicate intPredicate);

    int[] toArray();
}
