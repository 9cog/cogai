package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
/* loaded from: classes2.dex */
public final class StreamSupport {
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.IntStream, j$.util.stream.b] */
    public static IntStream a(Spliterator.OfInt ofInt) {
        return new AbstractC0073b(ofInt, EnumC0165s3.v(ofInt), false);
    }

    public static <T> Stream<T> stream(Spliterator<T> spliterator, boolean z) {
        Objects.requireNonNull(spliterator);
        return (Stream<T>) new AbstractC0073b(spliterator, EnumC0165s3.v(spliterator), z);
    }
}
