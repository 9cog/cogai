package j$.nio.file;

import j$.lang.Iterable$EL;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.nio.file.DirectoryStream;
import java.util.Iterator;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
public final class F implements DirectoryStream, j$.lang.a {
    private final DirectoryStream a;

    public F(DirectoryStream directoryStream) {
        this.a = directoryStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.lang.Iterable, j$.lang.a
    public final void forEach(Consumer consumer) {
        Iterable$EL.forEach(this.a, new E(consumer, 0));
    }

    @Override // java.nio.file.DirectoryStream, java.lang.Iterable
    public final Iterator iterator() {
        return new H(this.a.iterator());
    }

    @Override // java.lang.Iterable, j$.lang.a
    public final Spliterator spliterator() {
        return Spliterators.m(iterator());
    }
}
