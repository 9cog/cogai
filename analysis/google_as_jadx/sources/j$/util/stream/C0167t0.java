package j$.util.stream;

import j$.util.C0204w;
import j$.util.OptionalDouble;
import j$.util.OptionalLong;
import j$.util.stream.IntStream;
import java.util.Iterator;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
import java.util.stream.LongStream;
/* renamed from: j$.util.stream.t0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0167t0 implements InterfaceC0177v0 {
    public final /* synthetic */ LongStream a;

    private /* synthetic */ C0167t0(LongStream longStream) {
        this.a = longStream;
    }

    public static /* synthetic */ InterfaceC0177v0 j(LongStream longStream) {
        if (longStream == null) {
            return null;
        }
        return longStream instanceof C0172u0 ? ((C0172u0) longStream).a : new C0167t0(longStream);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 a() {
        LongStream takeWhile;
        takeWhile = this.a.takeWhile(null);
        return j(takeWhile);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ DoubleStream asDoubleStream() {
        java.util.stream.DoubleStream asDoubleStream;
        asDoubleStream = this.a.asDoubleStream();
        return J.j(asDoubleStream);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ OptionalDouble average() {
        java.util.OptionalDouble average;
        average = this.a.average();
        return j$.util.L.i(average);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 b() {
        LongStream filter;
        filter = this.a.filter(null);
        return j(filter);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ Stream boxed() {
        java.util.stream.Stream boxed;
        boxed = this.a.boxed();
        return C0141n3.j(boxed);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 c() {
        LongStream dropWhile;
        dropWhile = this.a.dropWhile(null);
        return j(dropWhile);
    }

    @Override // j$.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.a.close();
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Object collect;
        collect = this.a.collect(supplier, objLongConsumer, biConsumer);
        return collect;
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ long count() {
        long count;
        count = this.a.count();
        return count;
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 d() {
        LongStream map;
        map = this.a.map(null);
        return j(map);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 distinct() {
        LongStream distinct;
        distinct = this.a.distinct();
        return j(distinct);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final InterfaceC0177v0 e(C0067a c0067a) {
        LongStream flatMap;
        LongStream longStream = this.a;
        C0067a c0067a2 = new C0067a(10);
        c0067a2.b = c0067a;
        flatMap = longStream.flatMap(c0067a2);
        return j(flatMap);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        LongStream longStream = this.a;
        if (obj instanceof C0167t0) {
            obj = ((C0167t0) obj).a;
        }
        return longStream.equals(obj);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ OptionalLong findAny() {
        java.util.OptionalLong findAny;
        findAny = this.a.findAny();
        return j$.util.L.k(findAny);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ OptionalLong findFirst() {
        java.util.OptionalLong findFirst;
        findFirst = this.a.findFirst();
        return j$.util.L.k(findFirst);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ void forEach(LongConsumer longConsumer) {
        this.a.forEach(longConsumer);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ void forEachOrdered(LongConsumer longConsumer) {
        this.a.forEachOrdered(longConsumer);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ boolean g() {
        boolean noneMatch;
        noneMatch = this.a.noneMatch(null);
        return noneMatch;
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

    @Override // j$.util.stream.InterfaceC0177v0, j$.util.stream.BaseStream
    public final /* synthetic */ j$.util.J iterator() {
        PrimitiveIterator.OfLong it;
        it = this.a.iterator();
        return j$.util.H.a(it);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ DoubleStream k() {
        java.util.stream.DoubleStream mapToDouble;
        mapToDouble = this.a.mapToDouble(null);
        return J.j(mapToDouble);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 limit(long j) {
        LongStream limit;
        limit = this.a.limit(j);
        return j(limit);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ Stream mapToObj(LongFunction longFunction) {
        java.util.stream.Stream mapToObj;
        mapToObj = this.a.mapToObj(longFunction);
        return C0141n3.j(mapToObj);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ OptionalLong max() {
        java.util.OptionalLong max;
        max = this.a.max();
        return j$.util.L.k(max);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ OptionalLong min() {
        java.util.OptionalLong min;
        min = this.a.min();
        return j$.util.L.k(min);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ boolean o() {
        boolean anyMatch;
        anyMatch = this.a.anyMatch(null);
        return anyMatch;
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

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 peek(LongConsumer longConsumer) {
        LongStream peek;
        peek = this.a.peek(longConsumer);
        return j(peek);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ boolean r() {
        boolean allMatch;
        allMatch = this.a.allMatch(null);
        return allMatch;
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ long reduce(long j, LongBinaryOperator longBinaryOperator) {
        long reduce;
        reduce = this.a.reduce(j, longBinaryOperator);
        return reduce;
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        java.util.stream.BaseStream sequential;
        sequential = this.a.sequential();
        return C0102g.j(sequential);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 skip(long j) {
        LongStream skip;
        skip = this.a.skip(j);
        return j(skip);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ InterfaceC0177v0 sorted() {
        LongStream sorted;
        sorted = this.a.sorted();
        return j(sorted);
    }

    @Override // j$.util.stream.InterfaceC0177v0, j$.util.stream.BaseStream
    public final /* synthetic */ j$.util.W spliterator() {
        Spliterator.OfLong spliterator;
        spliterator = this.a.spliterator();
        return j$.util.U.a(spliterator);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ long sum() {
        long sum;
        sum = this.a.sum();
        return sum;
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final C0204w summaryStatistics() {
        this.a.summaryStatistics();
        throw new Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.LongSummaryStatistics");
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ long[] toArray() {
        long[] array;
        array = this.a.toArray();
        return array;
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        java.util.stream.BaseStream unordered;
        unordered = this.a.unordered();
        return C0102g.j(unordered);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ IntStream v() {
        java.util.stream.IntStream mapToInt;
        mapToInt = this.a.mapToInt(null);
        return IntStream.VivifiedWrapper.convert(mapToInt);
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ Iterator iterator() {
        Iterator it;
        it = this.a.iterator();
        return it;
    }

    @Override // j$.util.stream.InterfaceC0177v0, j$.util.stream.BaseStream
    public final /* synthetic */ InterfaceC0177v0 parallel() {
        LongStream parallel;
        parallel = this.a.parallel();
        return j(parallel);
    }

    @Override // j$.util.stream.InterfaceC0177v0
    public final /* synthetic */ OptionalLong reduce(LongBinaryOperator longBinaryOperator) {
        java.util.OptionalLong reduce;
        reduce = this.a.reduce(longBinaryOperator);
        return j$.util.L.k(reduce);
    }

    @Override // j$.util.stream.InterfaceC0177v0, j$.util.stream.BaseStream
    public final /* synthetic */ InterfaceC0177v0 sequential() {
        LongStream sequential;
        sequential = this.a.sequential();
        return j(sequential);
    }

    @Override // j$.util.stream.BaseStream
    public final /* synthetic */ j$.util.Spliterator spliterator() {
        Spliterator spliterator;
        spliterator = this.a.spliterator();
        return j$.util.a0.a(spliterator);
    }
}
