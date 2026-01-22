package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class v3 extends p0 implements RandomAccess {

    /* renamed from: h  reason: collision with root package name */
    private static final v3 f6953h = new v3(new Object[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private Object[] f6954f;

    /* renamed from: g  reason: collision with root package name */
    private int f6955g;

    private v3(Object[] objArr, int i10, boolean z9) {
        super(z9);
        this.f6954f = objArr;
        this.f6955g = i10;
    }

    public static v3 m() {
        return f6953h;
    }

    private final String o(int i10) {
        int i11 = this.f6955g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6955g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f6955g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f6954f;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[((i11 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f6954f, i10, objArr2, i12, this.f6955g - i10);
            this.f6954f = objArr2;
        }
        this.f6954f[i10] = obj;
        this.f6955g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        int i10 = this.f6955g;
        Object[] objArr = this.f6954f;
        if (i10 == objArr.length) {
            this.f6954f = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6954f;
        int i11 = this.f6955g;
        this.f6955g = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.n2
    public final /* bridge */ /* synthetic */ n2 e(int i10) {
        if (i10 >= this.f6955g) {
            return new v3(Arrays.copyOf(this.f6954f, i10), this.f6955g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        s(i10);
        return this.f6954f[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        int i11;
        g();
        s(i10);
        Object[] objArr = this.f6954f;
        Object obj = objArr[i10];
        if (i10 < this.f6955g - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f6955g--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        g();
        s(i10);
        Object[] objArr = this.f6954f;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6955g;
    }
}
