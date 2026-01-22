package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class i4 extends p1 implements RandomAccess, b5 {

    /* renamed from: h  reason: collision with root package name */
    private static final i4 f6567h = new i4(new long[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private long[] f6568f;

    /* renamed from: g  reason: collision with root package name */
    private int f6569g;

    i4() {
        this(new long[10], 0, true);
    }

    private i4(long[] jArr, int i10, boolean z9) {
        super(z9);
        this.f6568f = jArr;
        this.f6569g = i10;
    }

    private final void d(int i10) {
        if (i10 < 0 || i10 >= this.f6569g) {
            throw new IndexOutOfBoundsException(s(i10));
        }
    }

    private final String s(int i10) {
        int i11 = this.f6569g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long longValue = ((Long) obj).longValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6569g)) {
            throw new IndexOutOfBoundsException(s(i10));
        }
        long[] jArr = this.f6568f;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f6568f, i10, jArr2, i10 + 1, this.f6569g - i10);
            this.f6568f = jArr2;
        }
        this.f6568f[i10] = longValue;
        this.f6569g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        o(((Long) obj).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = q3.f6641d;
        collection.getClass();
        if (collection instanceof i4) {
            i4 i4Var = (i4) collection;
            int i10 = i4Var.f6569g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6569g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                long[] jArr = this.f6568f;
                if (i12 > jArr.length) {
                    this.f6568f = Arrays.copyOf(jArr, i12);
                }
                System.arraycopy(i4Var.f6568f, 0, this.f6568f, this.f6569g, i4Var.f6569g);
                this.f6569g = i12;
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
        if (i10 >= this.f6569g) {
            return new i4(Arrays.copyOf(this.f6568f, i10), this.f6569g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i4) {
            i4 i4Var = (i4) obj;
            if (this.f6569g != i4Var.f6569g) {
                return false;
            }
            long[] jArr = i4Var.f6568f;
            for (int i10 = 0; i10 < this.f6569g; i10++) {
                if (this.f6568f[i10] != jArr[i10]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        d(i10);
        return Long.valueOf(this.f6568f[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6569g; i11++) {
            long j10 = this.f6568f[i11];
            byte[] bArr = q3.f6641d;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            int i10 = this.f6569g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6568f[i11] == longValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final long m(int i10) {
        d(i10);
        return this.f6568f[i10];
    }

    public final void o(long j10) {
        g();
        int i10 = this.f6569g;
        long[] jArr = this.f6568f;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f6568f = jArr2;
        }
        long[] jArr3 = this.f6568f;
        int i11 = this.f6569g;
        this.f6569g = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        d(i10);
        long[] jArr = this.f6568f;
        long j10 = jArr[i10];
        if (i10 < this.f6569g - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f6569g--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f6568f;
        System.arraycopy(jArr, i11, jArr, i10, this.f6569g - i11);
        this.f6569g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        g();
        d(i10);
        long[] jArr = this.f6568f;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6569g;
    }
}
