package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d1<E> extends c<E> implements RandomAccess {

    /* renamed from: h  reason: collision with root package name */
    private static final d1<Object> f3792h;

    /* renamed from: f  reason: collision with root package name */
    private E[] f3793f;

    /* renamed from: g  reason: collision with root package name */
    private int f3794g;

    static {
        d1<Object> d1Var = new d1<>(new Object[0], 0);
        f3792h = d1Var;
        d1Var.h();
    }

    private d1(E[] eArr, int i10) {
        this.f3793f = eArr;
        this.f3794g = i10;
    }

    private static <E> E[] m(int i10) {
        return (E[]) new Object[i10];
    }

    public static <E> d1<E> o() {
        return (d1<E>) f3792h;
    }

    private void s(int i10) {
        if (i10 < 0 || i10 >= this.f3794g) {
            throw new IndexOutOfBoundsException(u(i10));
        }
    }

    private String u(int i10) {
        return "Index:" + i10 + ", Size:" + this.f3794g;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f3794g)) {
            throw new IndexOutOfBoundsException(u(i10));
        }
        E[] eArr = this.f3793f;
        if (i11 < eArr.length) {
            System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
        } else {
            E[] eArr2 = (E[]) m(((i11 * 3) / 2) + 1);
            System.arraycopy(this.f3793f, 0, eArr2, 0, i10);
            System.arraycopy(this.f3793f, i10, eArr2, i10 + 1, this.f3794g - i10);
            this.f3793f = eArr2;
        }
        this.f3793f[i10] = e10;
        this.f3794g++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        g();
        int i10 = this.f3794g;
        E[] eArr = this.f3793f;
        if (i10 == eArr.length) {
            this.f3793f = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f3793f;
        int i11 = this.f3794g;
        this.f3794g = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        s(i10);
        return this.f3793f[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i10) {
        int i11;
        g();
        s(i10);
        E[] eArr = this.f3793f;
        E e10 = eArr[i10];
        if (i10 < this.f3794g - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f3794g--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        g();
        s(i10);
        E[] eArr = this.f3793f;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3794g;
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: v */
    public d1<E> i(int i10) {
        if (i10 >= this.f3794g) {
            return new d1<>(Arrays.copyOf(this.f3793f, i10), this.f3794g);
        }
        throw new IllegalArgumentException();
    }
}
