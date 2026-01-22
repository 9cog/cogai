package j$.util.stream;

import j$.util.Optional;
import j$.util.Spliterator;
import j$.util.stream.IntStream;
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
import java.util.stream.LongStream;
/* renamed from: j$.util.stream.n3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0141n3 implements Stream {
    public final /* synthetic */ java.util.stream.Stream a;

    private /* synthetic */ C0141n3(java.util.stream.Stream stream) {
        this.a = stream;
    }

    public static /* synthetic */ Stream j(java.util.stream.Stream stream) {
        if (stream == null) {
            return null;
        }
        return stream instanceof C0146o3 ? ((C0146o3) stream).a : new C0141n3(stream);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ boolean allMatch(Predicate predicate) {
        boolean allMatch;
        allMatch = this.a.allMatch(predicate);
        return allMatch;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ boolean anyMatch(Predicate predicate) {
        boolean anyMatch;
        anyMatch = this.a.anyMatch(predicate);
        return anyMatch;
    }

    @Override // j$.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.a.close();
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Object collect(Collector collector) {
        Object collect;
        collect = this.a.collect(C0117j.a(collector));
        return collect;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ long count() {
        long count;
        count = this.a.count();
        return count;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream distinct() {
        java.util.stream.Stream distinct;
        distinct = this.a.distinct();
        return j(distinct);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream dropWhile(Predicate predicate) {
        java.util.stream.Stream dropWhile;
        dropWhile = this.a.dropWhile(predicate);
        return j(dropWhile);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.util.stream.Stream stream = this.a;
        if (obj instanceof C0141n3) {
            obj = ((C0141n3) obj).a;
        }
        return stream.equals(obj);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream filter(Predicate predicate) {
        java.util.stream.Stream filter;
        filter = this.a.filter(predicate);
        return j(filter);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Optional findAny() {
        java.util.Optional findAny;
        findAny = this.a.findAny();
        return j$.util.L.h(findAny);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Optional findFirst() {
        java.util.Optional findFirst;
        findFirst = this.a.findFirst();
        return j$.util.L.h(findFirst);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream flatMap(Function function) {
        java.util.stream.Stream flatMap;
        flatMap = this.a.flatMap(F0.M(function));
        return j(flatMap);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ void forEach(Consumer consumer) {
        this.a.forEach(consumer);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ void forEachOrdered(Consumer consumer) {
        this.a.forEachOrdered(consumer);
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

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ Iterator iterator() {
        Iterator it;
        it = this.a.iterator();
        return it;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream limit(long j) {
        java.util.stream.Stream limit;
        limit = this.a.limit(j);
        return j(limit);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream map(Function function) {
        java.util.stream.Stream map;
        map = this.a.map(function);
        return j(map);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ DoubleStream mapToDouble(ToDoubleFunction toDoubleFunction) {
        java.util.stream.DoubleStream mapToDouble;
        mapToDouble = this.a.mapToDouble(toDoubleFunction);
        return J.j(mapToDouble);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ IntStream mapToInt(ToIntFunction toIntFunction) {
        java.util.stream.IntStream mapToInt;
        mapToInt = this.a.mapToInt(toIntFunction);
        return IntStream.VivifiedWrapper.convert(mapToInt);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ InterfaceC0177v0 mapToLong(ToLongFunction toLongFunction) {
        LongStream mapToLong;
        mapToLong = this.a.mapToLong(toLongFunction);
        return C0167t0.j(mapToLong);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Optional max(Comparator comparator) {
        java.util.Optional max;
        max = this.a.max(comparator);
        return j$.util.L.h(max);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Optional min(Comparator comparator) {
        java.util.Optional min;
        min = this.a.min(comparator);
        return j$.util.L.h(min);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ boolean noneMatch(Predicate predicate) {
        boolean noneMatch;
        noneMatch = this.a.noneMatch(predicate);
        return noneMatch;
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        java.util.stream.BaseStream onClose;
        onClose = this.a.onClose(runnable);
        return C0102g.j(onClose);
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        java.util.stream.BaseStream parallel;
        parallel = this.a.parallel();
        return C0102g.j(parallel);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream peek(Consumer consumer) {
        java.util.stream.Stream peek;
        peek = this.a.peek(consumer);
        return j(peek);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Optional reduce(BinaryOperator binaryOperator) {
        java.util.Optional reduce;
        reduce = this.a.reduce(binaryOperator);
        return j$.util.L.h(reduce);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ InterfaceC0177v0 s(C0137n c0137n) {
        LongStream flatMapToLong;
        flatMapToLong = this.a.flatMapToLong(F0.M(c0137n));
        return C0167t0.j(flatMapToLong);
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        java.util.stream.BaseStream sequential;
        sequential = this.a.sequential();
        return C0102g.j(sequential);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream skip(long j) {
        java.util.stream.Stream skip;
        skip = this.a.skip(j);
        return j(skip);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream sorted() {
        java.util.stream.Stream sorted;
        sorted = this.a.sorted();
        return j(sorted);
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        java.util.Spliterator spliterator;
        spliterator = this.a.spliterator();
        return j$.util.a0.a(spliterator);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream takeWhile(Predicate predicate) {
        java.util.stream.Stream takeWhile;
        takeWhile = this.a.takeWhile(predicate);
        return j(takeWhile);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Object[] toArray() {
        Object[] array;
        array = this.a.toArray();
        return array;
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        java.util.stream.BaseStream unordered;
        unordered = this.a.unordered();
        return C0102g.j(unordered);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ DoubleStream y(C0137n c0137n) {
        java.util.stream.DoubleStream flatMapToDouble;
        flatMapToDouble = this.a.flatMapToDouble(F0.M(c0137n));
        return J.j(flatMapToDouble);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ IntStream z(C0137n c0137n) {
        java.util.stream.IntStream flatMapToInt;
        flatMapToInt = this.a.flatMapToInt(F0.M(c0137n));
        return IntStream.VivifiedWrapper.convert(flatMapToInt);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Object collect(Supplier supplier, BiConsumer biConsumer, BiConsumer biConsumer2) {
        Object collect;
        collect = this.a.collect(supplier, biConsumer, biConsumer2);
        return collect;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Object reduce(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        Object reduce;
        reduce = this.a.reduce(obj, biFunction, binaryOperator);
        return reduce;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Stream sorted(Comparator comparator) {
        java.util.stream.Stream sorted;
        sorted = this.a.sorted(comparator);
        return j(sorted);
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        Object[] array;
        array = this.a.toArray(intFunction);
        return array;
    }

    @Override // j$.util.stream.Stream
    public final /* synthetic */ Object reduce(Object obj, BinaryOperator binaryOperator) {
        Object reduce;
        reduce = this.a.reduce(obj, binaryOperator);
        return reduce;
    }
}
