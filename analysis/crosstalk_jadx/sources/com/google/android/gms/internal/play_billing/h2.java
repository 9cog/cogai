package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class h2 extends p0 implements RandomAccess, l2, t3 {

    /* renamed from: h  reason: collision with root package name */
    private static final h2 f6816h = new h2(new int[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private int[] f6817f;

    /* renamed from: g  reason: collision with root package name */
    private int f6818g;

    h2() {
        this(new int[10], 0, true);
    }

    private h2(int[] iArr, int i10, boolean z9) {
        super(z9);
        this.f6817f = iArr;
        this.f6818g = i10;
    }

    public static h2 o() {
        return f6816h;
    }

    private final String s(int i10) {
        int i11 = this.f6818g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void u(int i10) {
        if (i10 < 0 || i10 >= this.f6818g) {
            throw new IndexOutOfBoundsException(s(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6818g)) {
            throw new IndexOutOfBoundsException(s(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f6817f;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f6817f, i10, iArr2, i12, this.f6818g - i10);
            this.f6817f = iArr2;
        }
        this.f6817f[i10] = intValue;
        this.f6818g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Integer) obj).intValue());
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = o2.f6865d;
        collection.getClass();
        if (collection instanceof h2) {
            h2 h2Var = (h2) collection;
            int i10 = h2Var.f6818g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6818g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                int[] iArr = this.f6817f;
                if (i12 > iArr.length) {
                    this.f6817f = Arrays.copyOf(iArr, i12);
                }
                System.arraycopy(h2Var.f6817f, 0, this.f6817f, this.f6818g, h2Var.f6818g);
                this.f6818g = i12;
                ((AbstractList) this).modCount++;
                return true;
            }
            throw new OutOfMemoryError();
        }
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.play_billing.l2
    public final void d(int i10) {
        g();
        int i11 = this.f6818g;
        int[] iArr = this.f6817f;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f6817f = iArr2;
        }
        int[] iArr3 = this.f6817f;
        int i12 = this.f6818g;
        this.f6818g = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            if (this.f6818g != h2Var.f6818g) {
                return false;
            }
            int[] iArr = h2Var.f6817f;
            for (int i10 = 0; i10 < this.f6818g; i10++) {
                if (this.f6817f[i10] != iArr[i10]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        u(i10);
        return Integer.valueOf(this.f6817f[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6818g; i11++) {
            i10 = (i10 * 31) + this.f6817f[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i10 = this.f6818g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6817f[i11] == intValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final int m(int i10) {
        u(i10);
        return this.f6817f[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.n2
    /* renamed from: q */
    public final l2 e(int i10) {
        if (i10 >= this.f6818g) {
            return new h2(Arrays.copyOf(this.f6817f, i10), this.f6818g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        u(i10);
        int[] iArr = this.f6817f;
        int i12 = iArr[i10];
        if (i10 < this.f6818g - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i11 - i10) - 1);
        }
        this.f6818g--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f6817f;
        System.arraycopy(iArr, i11, iArr, i10, this.f6818g - i11);
        this.f6818g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        g();
        u(i10);
        int[] iArr = this.f6817f;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6818g;
    }
}
