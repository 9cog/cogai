package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lmj  reason: default package */
/* loaded from: classes.dex */
public final class lmj extends lif {
    static final lmj a;
    final transient lgq d;

    static {
        int i = lgq.d;
        a = new lmj(lmc.a, llr.a);
    }

    public lmj(lgq lgqVar, Comparator comparator) {
        super(comparator);
        this.d = lgqVar;
    }

    @Override // defpackage.lgh
    public final int A() {
        return this.d.A();
    }

    @Override // defpackage.lgh
    public final Object[] B() {
        return this.d.B();
    }

    @Override // defpackage.lif, java.util.NavigableSet
    /* renamed from: bq */
    public final lnq descendingIterator() {
        return this.d.bv().listIterator();
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return this.d.listIterator();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return this.d.bs();
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int f = f(obj, true);
        if (f == size()) {
            return null;
        }
        return this.d.get(f);
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.d, obj, this.b) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof lln) {
            collection = ((lln) collection).e();
        }
        if (lre.g(this.b, collection) && collection.size() > 1) {
            lnq it = iterator();
            Iterator it2 = collection.iterator();
            if (!it.hasNext()) {
                return false;
            }
            Object next = it2.next();
            Object next2 = it.next();
            while (true) {
                try {
                    int P = P(next2, next);
                    if (P < 0) {
                        if (!it.hasNext()) {
                            return false;
                        }
                        next2 = it.next();
                    } else if (P != 0) {
                        break;
                    } else if (!it2.hasNext()) {
                        return true;
                    } else {
                        next = it2.next();
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        } else {
            return super.containsAll(collection);
        }
        return false;
    }

    final int e(Object obj, boolean z) {
        hgz.at(obj);
        int binarySearch = Collections.binarySearch(this.d, obj, this.b);
        if (binarySearch >= 0) {
            if (z) {
                return binarySearch + 1;
            }
            return binarySearch;
        }
        return ~binarySearch;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[Catch: ClassCastException | NoSuchElementException -> 0x0046, TryCatch #0 {ClassCastException | NoSuchElementException -> 0x0046, blocks: (B:17:0x002a, B:18:0x002e, B:20:0x0034, B:22:0x003e), top: B:29:0x002a }] */
    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (lre.g(this.b, set)) {
            Iterator it = set.iterator();
            try {
                lnq it2 = iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Object next2 = it.next();
                    if (next2 == null || P(next, next2) != 0) {
                        return false;
                    }
                    while (it2.hasNext()) {
                    }
                }
                return true;
            } catch (ClassCastException | NoSuchElementException unused) {
                return false;
            }
        }
        return containsAll(set);
    }

    final int f(Object obj, boolean z) {
        hgz.at(obj);
        int binarySearch = Collections.binarySearch(this.d, obj, this.b);
        if (binarySearch >= 0) {
            if (z) {
                return binarySearch;
            }
            return binarySearch + 1;
        }
        return ~binarySearch;
    }

    @Override // defpackage.lif, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.d.get(0);
        }
        throw new NoSuchElementException();
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object floor(Object obj) {
        int e = e(obj, true) - 1;
        if (e == -1) {
            return null;
        }
        return this.d.get(e);
    }

    final lmj g(int i, int i2) {
        if (i == 0) {
            if (i2 != size()) {
                i = 0;
            } else {
                return this;
            }
        }
        if (i < i2) {
            lgq lgqVar = this.d;
            return new lmj(lgqVar.subList(i, i2), this.b);
        }
        return Q(this.b);
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object higher(Object obj) {
        int f = f(obj, false);
        if (f == size()) {
            return null;
        }
        return this.d.get(f);
    }

    @Override // defpackage.lif
    public final lif k() {
        Comparator reverseOrder = Collections.reverseOrder(this.b);
        if (isEmpty()) {
            return Q(reverseOrder);
        }
        return new lmj(this.d.bv(), reverseOrder);
    }

    @Override // defpackage.lif, java.util.SortedSet
    public final Object last() {
        if (!isEmpty()) {
            return this.d.get(size() - 1);
        }
        throw new NoSuchElementException();
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object lower(Object obj) {
        int e = e(obj, false) - 1;
        if (e == -1) {
            return null;
        }
        return this.d.get(e);
    }

    @Override // defpackage.lif
    public final lif n(Object obj, boolean z) {
        return g(0, e(obj, z));
    }

    @Override // defpackage.lif
    public final lif q(Object obj, boolean z, Object obj2, boolean z2) {
        return t(obj, z).n(obj2, z2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }

    @Override // defpackage.lif
    public final lif t(Object obj, boolean z) {
        return g(f(obj, z), size());
    }

    @Override // defpackage.lhz, defpackage.lgh
    public final lgq w() {
        return this.d;
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        return this.d.y(objArr, i);
    }

    @Override // defpackage.lgh
    public final int z() {
        return this.d.z();
    }
}
