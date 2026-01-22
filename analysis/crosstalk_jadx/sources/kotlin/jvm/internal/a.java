package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class a<T> implements Iterator<T>, z7.a {

    /* renamed from: e  reason: collision with root package name */
    private final T[] f11451e;

    /* renamed from: f  reason: collision with root package name */
    private int f11452f;

    public a(T[] array) {
        k.e(array, "array");
        this.f11451e = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f11452f < this.f11451e.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f11451e;
            int i10 = this.f11452f;
            this.f11452f = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f11452f--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
