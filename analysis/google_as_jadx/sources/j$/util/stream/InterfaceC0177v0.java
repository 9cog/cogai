package j$.util.stream;

import j$.util.C0204w;
import j$.util.OptionalDouble;
import j$.util.OptionalLong;
import java.util.function.BiConsumer;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;
/* renamed from: j$.util.stream.v0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC0177v0 extends BaseStream {
    InterfaceC0177v0 a();

    DoubleStream asDoubleStream();

    OptionalDouble average();

    InterfaceC0177v0 b();

    Stream boxed();

    InterfaceC0177v0 c();

    Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer);

    long count();

    InterfaceC0177v0 d();

    InterfaceC0177v0 distinct();

    InterfaceC0177v0 e(C0067a c0067a);

    OptionalLong findAny();

    OptionalLong findFirst();

    void forEach(LongConsumer longConsumer);

    void forEachOrdered(LongConsumer longConsumer);

    boolean g();

    @Override // j$.util.stream.BaseStream
    j$.util.J iterator();

    DoubleStream k();

    InterfaceC0177v0 limit(long j);

    Stream mapToObj(LongFunction longFunction);

    OptionalLong max();

    OptionalLong min();

    boolean o();

    @Override // j$.util.stream.BaseStream
    InterfaceC0177v0 parallel();

    InterfaceC0177v0 peek(LongConsumer longConsumer);

    boolean r();

    long reduce(long j, LongBinaryOperator longBinaryOperator);

    OptionalLong reduce(LongBinaryOperator longBinaryOperator);

    @Override // j$.util.stream.BaseStream
    InterfaceC0177v0 sequential();

    InterfaceC0177v0 skip(long j);

    InterfaceC0177v0 sorted();

    @Override // j$.util.stream.BaseStream
    j$.util.W spliterator();

    long sum();

    C0204w summaryStatistics();

    long[] toArray();

    IntStream v();
}
