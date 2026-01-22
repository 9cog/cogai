package defpackage;

import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: mqz  reason: default package */
/* loaded from: classes.dex */
public final class mqz implements ListIterator, ogz {
    private final /* synthetic */ ListIterator a;

    public mqz(ListIterator listIterator) {
        ogo.e(listIterator, "delegate");
        this.a = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a.e();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.a.previousIndex();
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
