package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class i3 extends p1 implements RandomAccess, n3, b5 {

    /* renamed from: h  reason: collision with root package name */
    private static final i3 f6564h = new i3(new int[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private int[] f6565f;

    /* renamed from: g  reason: collision with root package name */
    private int f6566g;

    i3() {
        this(new int[10], 0, true);
    }

    private i3(int[] iArr, int i10, boolean z9) {
        super(z9);
        this.f6565f = iArr;
        this.f6566g = i10;
    }

    public static i3 o() {
        return f6564h;
    }

    private final String u(int i10) {
        int i11 = this.f6566g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void v(int i10) {
        if (i10 < 0 || i10 >= this.f6566g) {
            throw new IndexOutOfBoundsException(u(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6566g)) {
            throw new IndexOutOfBoundsException(u(i10));
        }
        int[] iArr = this.f6565f;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f6565f, i10, iArr2, i10 + 1, this.f6566g - i10);
            this.f6565f = iArr2;
        }
        this.f6565f[i10] = intValue;
        this.f6566g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        s(((Integer) obj).intValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = q3.f6641d;
        collection.getClass();
        if (collection instanceof i3) {
            i3 i3Var = (i3) collection;
            int i10 = i3Var.f6566g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6566g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                int[] iArr = this.f6565f;
                if (i12 > iArr.length) {
                    this.f6565f = Arrays.copyOf(iArr, i12);
                }
                System.arraycopy(i3Var.f6565f, 0, this.f6565f, this.f6566g, i3Var.f6566g);
                this.f6566g = i12;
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p3
    public final /* bridge */ /* synthetic */ p3 e(int i10) {
        if (i10 >= this.f6566g) {
            return new i3(Arrays.copyOf(this.f6565f, i10), this.f6566g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i3) {
            i3 i3Var = (i3) obj;
            if (this.f6566g != i3Var.f6566g) {
                return false;
            }
            int[] iArr = i3Var.f6565f;
            for (int i10 = 0; i10 < this.f6566g; i10++) {
                if (this.f6565f[i10] != iArr[i10]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        v(i10);
        return Integer.valueOf(this.f6565f[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6566g; i11++) {
            i10 = (i10 * 31) + this.f6565f[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i10 = this.f6566g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6565f[i11] == intValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final int m(int i10) {
        v(i10);
        return this.f6565f[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        v(i10);
        int[] iArr = this.f6565f;
        int i12 = iArr[i10];
        if (i10 < this.f6566g - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i11 - i10) - 1);
        }
        this.f6566g--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f6565f;
        System.arraycopy(iArr, i11, iArr, i10, this.f6566g - i11);
        this.f6566g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        g();
        int i11 = this.f6566g;
        int[] iArr = this.f6565f;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f6565f = iArr2;
        }
        int[] iArr3 = this.f6565f;
        int i12 = this.f6566g;
        this.f6566g = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        g();
        v(i10);
        int[] iArr = this.f6565f;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6566g;
    }
}
