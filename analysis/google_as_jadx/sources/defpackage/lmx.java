package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lmx  reason: default package */
/* loaded from: classes.dex */
public abstract class lmx extends AbstractSet {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(Set set) {
        if (set instanceof lmx) {
            return ((lmx) set).a();
        }
        return set.size();
    }

    public abstract int a();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: b */
    public abstract lnq iterator();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final lhz d() {
        int a = a();
        if (a == 0) {
            return lmi.a;
        }
        lhx E = lhz.E(a);
        lnq it = iterator();
        while (it.hasNext()) {
            Object next = it.next();
            hgz.at(next);
            E.c(next);
        }
        return E.f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }
}
