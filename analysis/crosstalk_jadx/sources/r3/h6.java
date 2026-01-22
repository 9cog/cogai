package r3;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class h6 extends d {

    /* renamed from: e  reason: collision with root package name */
    private final int f14386e;

    /* renamed from: f  reason: collision with root package name */
    private int f14387f;

    /* JADX INFO: Access modifiers changed from: protected */
    public h6(int i10, int i11) {
        f4.b(i11, i10, "index");
        this.f14386e = i10;
        this.f14387f = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f14387f < this.f14386e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f14387f > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i10 = this.f14387f;
            this.f14387f = i10 + 1;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f14387f;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.f14387f - 1;
            this.f14387f = i10;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f14387f - 1;
    }
}
