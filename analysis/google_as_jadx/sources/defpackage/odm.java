package defpackage;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* compiled from: PG */
/* renamed from: odm  reason: default package */
/* loaded from: classes.dex */
public final class odm extends ocw implements List, RandomAccess, Serializable, oha {
    public Object[] a;
    public final int b;
    public int c;
    public final odo d;
    private final odm e;

    public odm(Object[] objArr, int i, int i2, odm odmVar, odo odoVar) {
        ogo.e(objArr, "backing");
        ogo.e(odoVar, "root");
        this.a = objArr;
        this.b = i;
        this.c = i2;
        this.e = odmVar;
        this.d = odoVar;
        odo odoVar2 = odo.a;
        this.modCount = odoVar.modCount;
    }

    private final int d(int i, int i2, Collection collection, boolean z) {
        int d;
        odm odmVar = this.e;
        if (odmVar != null) {
            d = odmVar.d(i, i2, collection, z);
        } else {
            odo odoVar = this.d;
            odo odoVar2 = odo.a;
            d = odoVar.d(i, i2, collection, z);
        }
        if (d > 0) {
            j();
        }
        this.c -= d;
        return d;
    }

    private final Object e(int i) {
        Object e;
        j();
        odm odmVar = this.e;
        if (odmVar != null) {
            e = odmVar.e(i);
        } else {
            odo odoVar = this.d;
            odo odoVar2 = odo.a;
            e = odoVar.e(i);
        }
        this.c--;
        return e;
    }

    private final void f(int i, Collection collection, int i2) {
        j();
        odm odmVar = this.e;
        if (odmVar != null) {
            odmVar.f(i, collection, i2);
        } else {
            odo odoVar = this.d;
            odo odoVar2 = odo.a;
            odoVar.f(i, collection, i2);
        }
        odo odoVar3 = this.d;
        odo odoVar4 = odo.a;
        this.a = odoVar3.b;
        this.c += i2;
    }

    private final void g(int i, Object obj) {
        j();
        odm odmVar = this.e;
        if (odmVar != null) {
            odmVar.g(i, obj);
        } else {
            odo odoVar = this.d;
            odo odoVar2 = odo.a;
            odoVar.g(i, obj);
        }
        odo odoVar3 = this.d;
        odo odoVar4 = odo.a;
        this.a = odoVar3.b;
        this.c++;
    }

    private final void h() {
        odo odoVar = odo.a;
        if (this.d.modCount == this.modCount) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    private final void i() {
        if (!l()) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    private final void j() {
        this.modCount++;
    }

    private final void k(int i, int i2) {
        if (i2 > 0) {
            j();
        }
        odm odmVar = this.e;
        if (odmVar != null) {
            odmVar.k(i, i2);
        } else {
            odo odoVar = this.d;
            odo odoVar2 = odo.a;
            odoVar.i(i, i2);
        }
        this.c -= i2;
    }

    private final boolean l() {
        odo odoVar = odo.a;
        return this.d.d;
    }

    private final Object writeReplace() {
        if (l()) {
            return new odw(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // defpackage.ocw
    public final int a() {
        h();
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        i();
        h();
        obr.g(i, this.c);
        g(this.b + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        ogo.e(collection, "elements");
        i();
        h();
        obr.g(i, this.c);
        int i2 = this.b + i;
        int size = collection.size();
        f(i2, collection, size);
        return size > 0;
    }

    @Override // defpackage.ocw
    public final Object b(int i) {
        i();
        h();
        obr.f(i, this.c);
        return e(this.b + i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        h();
        k(this.b, this.c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        h();
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (obr.u(this.a, this.b, this.c, (List) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        h();
        obr.f(i, this.c);
        return this.a[this.b + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        h();
        return obr.q(this.a, this.b, this.c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        h();
        for (int i = 0; i < this.c; i++) {
            if (ogo.i(this.a[this.b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        h();
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        h();
        for (int i = this.c - 1; i >= 0; i--) {
            if (ogo.i(this.a[this.b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        i();
        h();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            b(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        ogo.e(collection, "elements");
        i();
        h();
        if (d(this.b, this.c, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        ogo.e(collection, "elements");
        i();
        h();
        if (d(this.b, this.c, collection, true) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        i();
        h();
        obr.f(i, this.c);
        int i2 = this.b;
        Object[] objArr = this.a;
        int i3 = i2 + i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        obr.h(i, i2, this.c);
        return new odm(this.a, this.b + i, i2 - i, this, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        h();
        Object[] objArr = this.a;
        int i = this.b;
        return obr.aQ(objArr, i, this.c + i);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        h();
        return obr.r(this.a, this.b, this.c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        h();
        obr.g(i, this.c);
        return new odn(this, i, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        ogo.e(objArr, "array");
        h();
        int length = objArr.length;
        int i = this.c;
        if (length < i) {
            Object[] objArr2 = this.a;
            int i2 = this.b;
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            ogo.d(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        Object[] objArr3 = this.a;
        int i3 = this.b;
        obr.ba(objArr3, objArr, 0, i3, i + i3);
        obr.aI(this.c, objArr);
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        h();
        g(this.b + this.c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ogo.e(collection, "elements");
        i();
        h();
        int size = collection.size();
        f(this.b + this.c, collection, size);
        return size > 0;
    }
}
