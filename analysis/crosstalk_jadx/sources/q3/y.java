package q3;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class y extends j2 {

    /* renamed from: e  reason: collision with root package name */
    private final int f13948e;

    /* renamed from: f  reason: collision with root package name */
    private int f13949f;

    /* JADX INFO: Access modifiers changed from: protected */
    public y(int i10, int i11) {
        w.b(i11, i10, "index");
        this.f13948e = i10;
        this.f13949f = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f13949f < this.f13948e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f13949f > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i10 = this.f13949f;
            this.f13949f = i10 + 1;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f13949f;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.f13949f - 1;
            this.f13949f = i10;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f13949f - 1;
    }
}
