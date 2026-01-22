package p3;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class f extends b0 {

    /* renamed from: e  reason: collision with root package name */
    private final int f12529e;

    /* renamed from: f  reason: collision with root package name */
    private int f12530f;

    /* JADX INFO: Access modifiers changed from: protected */
    public f(int i10, int i11) {
        d.b(i11, i10, "index");
        this.f12529e = i10;
        this.f12530f = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12530f < this.f12529e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12530f > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i10 = this.f12530f;
            this.f12530f = i10 + 1;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12530f;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.f12530f - 1;
            this.f12530f = i10;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12530f - 1;
    }
}
