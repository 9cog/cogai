package g8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import y7.l;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b<T> implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final y7.a<T> f9001a;

    /* renamed from: b  reason: collision with root package name */
    private final l<T, T> f9002b;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<T>, z7.a {

        /* renamed from: e  reason: collision with root package name */
        private T f9003e;

        /* renamed from: f  reason: collision with root package name */
        private int f9004f = -2;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b<T> f9005g;

        a(b<T> bVar) {
            this.f9005g = bVar;
        }

        private final void b() {
            T t9;
            if (this.f9004f == -2) {
                t9 = (T) ((b) this.f9005g).f9001a.invoke();
            } else {
                l lVar = ((b) this.f9005g).f9002b;
                T t10 = this.f9003e;
                k.b(t10);
                t9 = (T) lVar.invoke(t10);
            }
            this.f9003e = t9;
            this.f9004f = t9 == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9004f < 0) {
                b();
            }
            return this.f9004f == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f9004f < 0) {
                b();
            }
            if (this.f9004f != 0) {
                T t9 = this.f9003e;
                k.c(t9, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f9004f = -1;
                return t9;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(y7.a<? extends T> getInitialValue, l<? super T, ? extends T> getNextValue) {
        k.e(getInitialValue, "getInitialValue");
        k.e(getNextValue, "getNextValue");
        this.f9001a = getInitialValue;
        this.f9002b = getNextValue;
    }

    @Override // g8.c
    public Iterator<T> iterator() {
        return new a(this);
    }
}
