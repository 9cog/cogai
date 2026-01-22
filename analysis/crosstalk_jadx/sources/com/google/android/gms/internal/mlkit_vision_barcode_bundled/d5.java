package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class d5 extends p1 implements RandomAccess {

    /* renamed from: h  reason: collision with root package name */
    private static final d5 f6526h = new d5(new Object[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private Object[] f6527f;

    /* renamed from: g  reason: collision with root package name */
    private int f6528g;

    private d5(Object[] objArr, int i10, boolean z9) {
        super(z9);
        this.f6527f = objArr;
        this.f6528g = i10;
    }

    public static d5 m() {
        return f6526h;
    }

    private final String o(int i10) {
        int i11 = this.f6528g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6528g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f6528g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        Object[] objArr = this.f6527f;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        } else {
            Object[] objArr2 = new Object[((i11 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f6527f, i10, objArr2, i10 + 1, this.f6528g - i10);
            this.f6527f = objArr2;
        }
        this.f6527f[i10] = obj;
        this.f6528g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        int i10 = this.f6528g;
        Object[] objArr = this.f6527f;
        if (i10 == objArr.length) {
            this.f6527f = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6527f;
        int i11 = this.f6528g;
        this.f6528g = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p3
    public final /* bridge */ /* synthetic */ p3 e(int i10) {
        if (i10 >= this.f6528g) {
            return new d5(Arrays.copyOf(this.f6527f, i10), this.f6528g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        s(i10);
        return this.f6527f[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        int i11;
        g();
        s(i10);
        Object[] objArr = this.f6527f;
        Object obj = objArr[i10];
        if (i10 < this.f6528g - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f6528g--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        g();
        s(i10);
        Object[] objArr = this.f6527f;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6528g;
    }
}
