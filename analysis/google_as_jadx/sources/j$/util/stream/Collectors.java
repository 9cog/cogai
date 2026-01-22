package j$.util.stream;

import j$.util.stream.Collector;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* loaded from: classes2.dex */
public final class Collectors {
    static final Set a;
    static final Set b;
    static final Set c;

    static {
        Collector.Characteristics characteristics = Collector.Characteristics.CONCURRENT;
        Collector.Characteristics characteristics2 = Collector.Characteristics.UNORDERED;
        Collector.Characteristics characteristics3 = Collector.Characteristics.IDENTITY_FINISH;
        Collections.unmodifiableSet(EnumSet.of(characteristics, characteristics2, characteristics3));
        Collections.unmodifiableSet(EnumSet.of(characteristics, characteristics2));
        a = Collections.unmodifiableSet(EnumSet.of(characteristics3));
        b = Collections.unmodifiableSet(EnumSet.of(characteristics2, characteristics3));
        c = Collections.emptySet();
        Collections.unmodifiableSet(EnumSet.of(characteristics2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(double[] dArr, double d) {
        double d2 = d - dArr[1];
        double d3 = dArr[0];
        double d4 = d3 + d2;
        dArr[1] = (d4 - d3) - d2;
        dArr[0] = d4;
    }

    public static Collector b() {
        return new r(new C0122k(25), new C0122k(26), new C0122k(2), new C0122k(3), c);
    }

    public static <T, A, R, RR> Collector<T, A, RR> collectingAndThen(Collector<T, A, R> collector, Function<R, RR> function) {
        Set characteristics = collector.characteristics();
        Collector.Characteristics characteristics2 = Collector.Characteristics.IDENTITY_FINISH;
        if (characteristics.contains(characteristics2)) {
            if (characteristics.size() == 1) {
                characteristics = c;
            } else {
                EnumSet copyOf = EnumSet.copyOf((Collection) characteristics);
                copyOf.remove(characteristics2);
                characteristics = Collections.unmodifiableSet(copyOf);
            }
        }
        return new r(collector.supplier(), collector.accumulator(), collector.combiner(), collector.finisher().mo39andThen(function), characteristics);
    }

    public static <T, K, D, A, M extends Map<K, D>> Collector<T, ?, M> groupingBy(Function<? super T, ? extends K> function, Supplier<M> supplier, Collector<? super T, A, D> collector) {
        C0132m c0132m = new C0132m(function, collector.supplier(), collector.accumulator(), 1);
        C0142o c0142o = new C0142o(collector.combiner(), 1);
        if (collector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH)) {
            return new r(supplier, c0132m, c0142o, a);
        }
        return new r(supplier, c0132m, c0142o, new C0137n(collector.finisher(), 1), c);
    }

    public static Collector<CharSequence, ?, String> joining(CharSequence charSequence) {
        return new r(new C0067a(2, charSequence), new C0152q(1), new C0152q(2), new C0152q(3), c);
    }

    public static <T, D, A> Collector<T, ?, Map<Boolean, D>> partitioningBy(Predicate<? super T> predicate, Collector<? super T, A, D> collector) {
        C0127l c0127l = new C0127l(1, collector.accumulator(), predicate);
        C0142o c0142o = new C0142o(collector.combiner(), 0);
        C0147p c0147p = new C0147p(collector);
        if (collector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH)) {
            return new r(c0147p, c0127l, c0142o, a);
        }
        return new r(c0147p, c0127l, c0142o, new C0147p(collector), c);
    }

    public static <T, C extends Collection<T>> Collector<T, ?, C> toCollection(Supplier<C> supplier) {
        return new r(supplier, new C0122k(24), new C0122k(1), a);
    }

    public static <T> Collector<T, ?, List<T>> toList() {
        return new r(new C0122k(25), new C0122k(26), new C0122k(4), a);
    }

    public static <T, K, U> Collector<T, ?, Map<K, U>> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends U> function2) {
        return new r(new C0152q(4), new C0127l(0, function, function2), new C0122k(0), a);
    }

    public static <T> Collector<T, ?, Set<T>> toSet() {
        return new r(new C0122k(28), new C0122k(29), new C0122k(6), b);
    }

    public static <T, K, U, M extends Map<K, U>> Collector<T, ?, M> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends U> function2, BinaryOperator<U> binaryOperator, Supplier<M> supplier) {
        return new r(supplier, new C0132m(function, function2, binaryOperator, 0), new C0142o(binaryOperator, 1), a);
    }
}
