package g8;

import java.util.Iterator;
import kotlin.jvm.internal.k;
import y7.l;
/* loaded from: classes.dex */
public final class j<T, R> implements c<R> {

    /* renamed from: a  reason: collision with root package name */
    private final c<T> f9008a;

    /* renamed from: b  reason: collision with root package name */
    private final l<T, R> f9009b;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<R>, z7.a {

        /* renamed from: e  reason: collision with root package name */
        private final Iterator<T> f9010e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ j<T, R> f9011f;

        a(j<T, R> jVar) {
            this.f9011f = jVar;
            this.f9010e = ((j) jVar).f9008a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9010e.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((j) this.f9011f).f9009b.invoke(this.f9010e.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(c<? extends T> sequence, l<? super T, ? extends R> transformer) {
        k.e(sequence, "sequence");
        k.e(transformer, "transformer");
        this.f9008a = sequence;
        this.f9009b = transformer;
    }

    @Override // g8.c
    public Iterator<R> iterator() {
        return new a(this);
    }
}
