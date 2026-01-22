package j$.nio.file;

import j$.lang.Iterable$EL;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Iterator;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
public final class G implements Iterable, j$.lang.a {
    private final Iterable a;

    public G(Iterable iterable) {
        this.a = iterable;
    }

    @Override // java.lang.Iterable, j$.lang.a
    public final void forEach(Consumer consumer) {
        Iterable$EL.forEach(this.a, new E(consumer, 1));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new H(this.a.iterator());
    }

    @Override // java.lang.Iterable, j$.lang.a
    public final Spliterator spliterator() {
        return Spliterators.m(iterator());
    }
}
