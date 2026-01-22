package j$.util;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class L {
    public static void a(P p, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            p.forEachRemaining((DoubleConsumer) consumer);
        } else if (!r0.a) {
            Objects.requireNonNull(consumer);
            p.forEachRemaining((DoubleConsumer) new C0205x(consumer));
        } else {
            r0.a(p.getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
            throw null;
        }
    }

    public static void b(Spliterator.OfInt ofInt, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            ofInt.forEachRemaining((IntConsumer) consumer);
        } else if (!r0.a) {
            Objects.requireNonNull(consumer);
            ofInt.forEachRemaining((IntConsumer) new B(consumer));
        } else {
            r0.a(ofInt.getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
            throw null;
        }
    }

    public static void c(W w, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            w.forEachRemaining((LongConsumer) consumer);
        } else if (!r0.a) {
            Objects.requireNonNull(consumer);
            w.forEachRemaining((LongConsumer) new F(consumer));
        } else {
            r0.a(w.getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
            throw null;
        }
    }

    public static Spliterator d(java.util.SortedSet sortedSet) {
        return new M(sortedSet, sortedSet);
    }

    public static boolean e(P p, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            return p.tryAdvance((DoubleConsumer) consumer);
        }
        if (!r0.a) {
            Objects.requireNonNull(consumer);
            return p.tryAdvance((DoubleConsumer) new C0205x(consumer));
        }
        r0.a(p.getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
        throw null;
    }

    public static boolean f(Spliterator.OfInt ofInt, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            return ofInt.tryAdvance((IntConsumer) consumer);
        }
        if (!r0.a) {
            Objects.requireNonNull(consumer);
            return ofInt.tryAdvance((IntConsumer) new B(consumer));
        }
        r0.a(ofInt.getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
        throw null;
    }

    public static boolean g(W w, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            return w.tryAdvance((LongConsumer) consumer);
        }
        if (!r0.a) {
            Objects.requireNonNull(consumer);
            return w.tryAdvance((LongConsumer) new F(consumer));
        }
        r0.a(w.getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
        throw null;
    }

    public static Optional h(java.util.Optional optional) {
        boolean isPresent;
        Object obj;
        if (optional != null) {
            isPresent = optional.isPresent();
            if (isPresent) {
                obj = optional.get();
                return Optional.of(obj);
            }
            return Optional.empty();
        }
        return null;
    }

    public static OptionalDouble i(java.util.OptionalDouble optionalDouble) {
        boolean isPresent;
        double asDouble;
        if (optionalDouble != null) {
            isPresent = optionalDouble.isPresent();
            if (isPresent) {
                asDouble = optionalDouble.getAsDouble();
                return OptionalDouble.d(asDouble);
            }
            return OptionalDouble.a();
        }
        return null;
    }

    public static OptionalInt j(java.util.OptionalInt optionalInt) {
        boolean isPresent;
        int asInt;
        if (optionalInt != null) {
            isPresent = optionalInt.isPresent();
            if (isPresent) {
                asInt = optionalInt.getAsInt();
                return OptionalInt.d(asInt);
            }
            return OptionalInt.a();
        }
        return null;
    }

    public static OptionalLong k(java.util.OptionalLong optionalLong) {
        boolean isPresent;
        long asLong;
        if (optionalLong != null) {
            isPresent = optionalLong.isPresent();
            if (isPresent) {
                asLong = optionalLong.getAsLong();
                return OptionalLong.of(asLong);
            }
            return OptionalLong.empty();
        }
        return null;
    }

    public static java.util.Optional l(Optional optional) {
        java.util.Optional empty;
        java.util.Optional of;
        if (optional == null) {
            return null;
        }
        if (optional.isPresent()) {
            of = java.util.Optional.of(optional.get());
            return of;
        }
        empty = java.util.Optional.empty();
        return empty;
    }

    public static java.util.OptionalDouble m(OptionalDouble optionalDouble) {
        java.util.OptionalDouble empty;
        java.util.OptionalDouble of;
        if (optionalDouble == null) {
            return null;
        }
        if (optionalDouble.c()) {
            of = java.util.OptionalDouble.of(optionalDouble.b());
            return of;
        }
        empty = java.util.OptionalDouble.empty();
        return empty;
    }

    public static java.util.OptionalInt n(OptionalInt optionalInt) {
        java.util.OptionalInt empty;
        java.util.OptionalInt of;
        if (optionalInt == null) {
            return null;
        }
        if (optionalInt.c()) {
            of = java.util.OptionalInt.of(optionalInt.b());
            return of;
        }
        empty = java.util.OptionalInt.empty();
        return empty;
    }

    public static java.util.OptionalLong o(OptionalLong optionalLong) {
        java.util.OptionalLong empty;
        java.util.OptionalLong of;
        if (optionalLong == null) {
            return null;
        }
        if (optionalLong.isPresent()) {
            of = java.util.OptionalLong.of(optionalLong.getAsLong());
            return of;
        }
        empty = java.util.OptionalLong.empty();
        return empty;
    }

    public int characteristics() {
        return 16448;
    }

    public long estimateSize() {
        return 0L;
    }

    public void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
    }

    public boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        return false;
    }

    public Spliterator trySplit() {
        return null;
    }
}
