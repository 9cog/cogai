package com.google.android.gms.internal.play_billing;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public abstract class j extends g implements List, RandomAccess {

    /* renamed from: f  reason: collision with root package name */
    private static final y f6825f = new h(q.f6895j, 0);

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f6826g = 0;

    public static j A() {
        return q.f6895j;
    }

    public static j B(Object obj) {
        Object[] objArr = {obj};
        p.a(objArr, 1);
        return y(objArr, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j y(Object[] objArr, int i10) {
        return i10 == 0 ? q.f6895j : new q(objArr, i10);
    }

    public static j z(Collection collection) {
        if (!(collection instanceof g)) {
            Object[] array = collection.toArray();
            int length = array.length;
            p.a(array, length);
            return y(array, length);
        }
        j s9 = ((g) collection).s();
        if (s9.v()) {
            Object[] array2 = s9.toArray();
            return y(array2, array2.length);
        }
        return s9;
    }

    @Override // java.util.List
    /* renamed from: C */
    public final y listIterator(int i10) {
        b.b(i10, size(), "index");
        return isEmpty() ? f6825f : new h(this, i10);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.g, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (i7.a(get(i10), list.get(i10))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it2.hasNext()) {
                            if (!i7.a(it.next(), it2.next())) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (!it2.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.g
    int g(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = get(i11);
        }
        return size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = (i10 * 31) + get(i11).hashCode();
        }
        return i10;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.g
    @Deprecated
    public final j s() {
        return this;
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.play_billing.g
    public final x u() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: x */
    public j subList(int i10, int i11) {
        b.d(i10, i11, size());
        int i12 = i11 - i10;
        return i12 == size() ? this : i12 == 0 ? q.f6895j : new i(this, i10, i12);
    }
}
