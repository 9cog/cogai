package defpackage;

import j$.util.List;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;
/* compiled from: PG */
/* renamed from: lgq  reason: default package */
/* loaded from: classes.dex */
public abstract class lgq extends lgh implements List, RandomAccess, j$.util.List {
    private static final lnr a = new lgm(lmc.a, 0);
    public static final /* synthetic */ int d = 0;
    private static final long serialVersionUID = -889275714;

    public static lgq C(Comparator comparator, Iterable iterable) {
        hgz.at(comparator);
        Object[] array = hgz.y(iterable).toArray();
        hie.C(array);
        Arrays.sort(array, comparator);
        return f(array);
    }

    public static lgl e(int i) {
        hgz.S(i, "expectedSize");
        return new lgl(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lgq f(Object[] objArr) {
        return g(objArr, objArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lgq g(Object[] objArr, int i) {
        if (i == 0) {
            return lmc.a;
        }
        return new lmc(objArr, i);
    }

    public static lgq h(Object... objArr) {
        hie.C(objArr);
        return f(objArr);
    }

    public static lgq i(Iterable iterable) {
        hgz.at(iterable);
        if (iterable instanceof Collection) {
            return j((Collection) iterable);
        }
        return k(iterable.iterator());
    }

    public static lgq j(Collection collection) {
        if (collection instanceof lgh) {
            lgq w = ((lgh) collection).w();
            if (w.bs()) {
                return f(w.toArray());
            }
            return w;
        }
        return h(collection.toArray());
    }

    public static lgq k(Iterator it) {
        if (!it.hasNext()) {
            return lmc.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return m(next);
        }
        lgl lglVar = new lgl();
        lglVar.h(next);
        lglVar.j(it);
        return lglVar.f();
    }

    public static lgq l(Object[] objArr) {
        if (objArr.length == 0) {
            return lmc.a;
        }
        return h((Object[]) objArr.clone());
    }

    public static lgq m(Object obj) {
        return h(obj);
    }

    public static lgq n(Object obj, Object obj2) {
        return h(obj, obj2);
    }

    public static lgq o(Object obj, Object obj2, Object obj3) {
        return h(obj, obj2, obj3);
    }

    public static lgq p(Object obj, Object obj2, Object obj3, Object obj4) {
        return h(obj, obj2, obj3, obj4);
    }

    public static lgq q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return h(obj, obj2, obj3, obj4, obj5);
    }

    public static lgq r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return h(obj, obj2, obj3, obj4, obj5, obj6);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static lgq s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public static lgq t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    public static lgq u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return h(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
    }

    @SafeVarargs
    public static lgq v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        hgz.ab(true, "the total number of elements must fit in an int");
        int length = objArr.length;
        Object[] objArr2 = new Object[length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        return h(objArr2);
    }

    public static lgq x(Iterable iterable) {
        Comparable[] comparableArr = (Comparable[]) hgz.y(iterable).toArray(new Comparable[0]);
        hie.C(comparableArr);
        Arrays.sort(comparableArr);
        return f(comparableArr);
    }

    @Override // java.util.List
    /* renamed from: D */
    public final lnr listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: E */
    public final lnr listIterator(int i) {
        hgz.av(i, size());
        if (isEmpty()) {
            return a;
        }
        return new lgm(this, i);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: b */
    public lgq subList(int i, int i2) {
        hgz.al(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return lmc.a;
        }
        return new lgp(this, i, i3);
    }

    @Override // defpackage.lgh
    public final lnq br() {
        return listIterator();
    }

    public lgq bv() {
        if (size() <= 1) {
            return this;
        }
        return new lgn(this);
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        return hie.T(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = (i * 31) + get(i2).hashCode();
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(Object obj) {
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
    @Deprecated
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, j$.util.List
    public final /* synthetic */ void replaceAll(UnaryOperator unaryOperator) {
        List.CC.$default$replaceAll(this, unaryOperator);
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, j$.util.List
    public final /* synthetic */ void sort(Comparator comparator) {
        List.CC.$default$sort(this, comparator);
    }

    @Override // defpackage.lgh
    public Object writeReplace() {
        return new lgo(toArray());
    }

    @Override // defpackage.lgh
    public int y(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.lgh
    @Deprecated
    public final lgq w() {
        return this;
    }
}
