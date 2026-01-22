package j$.util.stream;

import j$.util.Collection;
import j$.util.Spliterator;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class V0 implements R0 {
    private final Collection a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public V0(Collection collection) {
        this.a = collection;
    }

    @Override // j$.util.stream.R0
    public final R0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.R0
    public final long count() {
        return this.a.size();
    }

    @Override // j$.util.stream.R0
    public final void forEach(Consumer consumer) {
        Collection.EL.forEach(this.a, consumer);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.w(this, j, j2, intFunction);
    }

    @Override // j$.util.stream.R0
    public final void i(Object[] objArr, int i) {
        for (Object obj : this.a) {
            objArr[i] = obj;
            i++;
        }
    }

    @Override // j$.util.stream.R0
    public final Object[] o(IntFunction intFunction) {
        java.util.Collection collection = this.a;
        return collection.toArray((Object[]) intFunction.apply(collection.size()));
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ int r() {
        return 0;
    }

    @Override // j$.util.stream.R0
    public final Spliterator spliterator() {
        return Collection.EL.stream(this.a).spliterator();
    }

    public final String toString() {
        java.util.Collection collection = this.a;
        return String.format("CollectionNode[%d][%s]", Integer.valueOf(collection.size()), collection);
    }
}
