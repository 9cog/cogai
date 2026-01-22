package o3;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class r0 extends z0 {

    /* renamed from: e  reason: collision with root package name */
    private final int f12315e;

    /* renamed from: f  reason: collision with root package name */
    private int f12316f;

    /* JADX INFO: Access modifiers changed from: protected */
    public r0(int i10, int i11) {
        p0.b(i11, i10, "index");
        this.f12315e = i10;
        this.f12316f = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12316f < this.f12315e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12316f > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i10 = this.f12316f;
            this.f12316f = i10 + 1;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12316f;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.f12316f - 1;
            this.f12316f = i10;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12316f - 1;
    }
}
