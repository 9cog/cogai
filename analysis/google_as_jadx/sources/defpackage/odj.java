package defpackage;

import java.util.List;
import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: odj  reason: default package */
/* loaded from: classes.dex */
public final class odj implements ListIterator, ogz {
    final /* synthetic */ odk a;
    private final ListIterator b;

    public odj(odk odkVar, int i) {
        this.a = odkVar;
        List list = odkVar.a;
        if (i >= 0 && i <= odkVar.a()) {
            this.b = list.listIterator(odkVar.a() - i);
            return;
        }
        ohj ohjVar = new ohj(0, odkVar.a());
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + ohjVar + "].");
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a.e();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.b.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return obr.ab(this.a, this.b.previousIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.b.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return obr.ab(this.a, this.b.nextIndex());
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a.b();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a.e();
    }
}
