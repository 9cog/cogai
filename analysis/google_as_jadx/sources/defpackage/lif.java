package defpackage;

import j$.util.SortedSet;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Comparator;
import java.util.NavigableSet;
/* compiled from: PG */
/* renamed from: lif  reason: default package */
/* loaded from: classes.dex */
public abstract class lif extends lhz implements NavigableSet, SortedSet, lna {
    private static final long serialVersionUID = 912559;
    final transient Comparator b;
    transient lif c;

    public lif(Comparator comparator) {
        this.b = comparator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lmj Q(Comparator comparator) {
        if (llr.a.equals(comparator)) {
            return lmj.a;
        }
        int i = lgq.d;
        return new lmj(lmc.a, comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int P(Object obj, Object obj2) {
        return this.b.compare(obj, obj2);
    }

    @Deprecated
    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* renamed from: bp */
    public lif descendingSet() {
        lif lifVar = this.c;
        if (lifVar == null) {
            lif k = k();
            this.c = k;
            k.c = this;
            return k;
        }
        return lifVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: bq */
    public abstract lnq descendingIterator();

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public abstract lnq iterator();

    public Object ceiling(Object obj) {
        return hgz.u(tailSet(obj, true), null);
    }

    @Override // java.util.SortedSet, defpackage.lna
    public final Comparator comparator() {
        return this.b;
    }

    public Object first() {
        return iterator().next();
    }

    public Object floor(Object obj) {
        return hie.V(headSet(obj, true).descendingIterator(), null);
    }

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    public Object higher(Object obj) {
        return hgz.u(tailSet(obj, false), null);
    }

    public abstract lif k();

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: l */
    public lif headSet(Object obj) {
        return headSet(obj, false);
    }

    public Object last() {
        return descendingIterator().next();
    }

    public Object lower(Object obj) {
        return hie.V(headSet(obj, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    /* renamed from: m */
    public lif headSet(Object obj, boolean z) {
        hgz.at(obj);
        return n(obj, z);
    }

    public abstract lif n(Object obj, boolean z);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: o */
    public lif subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    /* renamed from: p */
    public lif subSet(Object obj, boolean z, Object obj2, boolean z2) {
        boolean z3;
        hgz.at(obj);
        hgz.at(obj2);
        if (this.b.compare(obj, obj2) <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        hgz.aa(z3);
        return q(obj, z, obj2, z2);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public abstract lif q(Object obj, boolean z, Object obj2, boolean z2);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* renamed from: r */
    public lif tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Deprecated
    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* renamed from: s */
    public lif tailSet(Object obj, boolean z) {
        hgz.at(obj);
        return t(obj, z);
    }

    public abstract lif t(Object obj, boolean z);

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new lie(this.b, toArray());
    }
}
