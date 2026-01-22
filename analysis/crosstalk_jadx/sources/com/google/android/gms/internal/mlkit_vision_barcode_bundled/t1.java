package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class t1 extends p1 implements RandomAccess, b5 {

    /* renamed from: h  reason: collision with root package name */
    private static final t1 f6682h = new t1(new boolean[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private boolean[] f6683f;

    /* renamed from: g  reason: collision with root package name */
    private int f6684g;

    t1() {
        this(new boolean[10], 0, true);
    }

    private t1(boolean[] zArr, int i10, boolean z9) {
        super(z9);
        this.f6683f = zArr;
        this.f6684g = i10;
    }

    private final String o(int i10) {
        int i11 = this.f6684g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6684g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6684g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        boolean[] zArr = this.f6683f;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f6683f, i10, zArr2, i10 + 1, this.f6684g - i10);
            this.f6683f = zArr2;
        }
        this.f6683f[i10] = booleanValue;
        this.f6684g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = q3.f6641d;
        collection.getClass();
        if (collection instanceof t1) {
            t1 t1Var = (t1) collection;
            int i10 = t1Var.f6684g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6684g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                boolean[] zArr = this.f6683f;
                if (i12 > zArr.length) {
                    this.f6683f = Arrays.copyOf(zArr, i12);
                }
                System.arraycopy(t1Var.f6683f, 0, this.f6683f, this.f6684g, t1Var.f6684g);
                this.f6684g = i12;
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
        if (i10 >= this.f6684g) {
            return new t1(Arrays.copyOf(this.f6683f, i10), this.f6684g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t1) {
            t1 t1Var = (t1) obj;
            if (this.f6684g != t1Var.f6684g) {
                return false;
            }
            boolean[] zArr = t1Var.f6683f;
            for (int i10 = 0; i10 < this.f6684g; i10++) {
                if (this.f6683f[i10] != zArr[i10]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        s(i10);
        return Boolean.valueOf(this.f6683f[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6684g; i11++) {
            i10 = (i10 * 31) + q3.a(this.f6683f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Boolean) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            int i10 = this.f6684g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6683f[i11] == booleanValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void m(boolean z9) {
        g();
        int i10 = this.f6684g;
        boolean[] zArr = this.f6683f;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f6683f = zArr2;
        }
        boolean[] zArr3 = this.f6683f;
        int i11 = this.f6684g;
        this.f6684g = i11 + 1;
        zArr3[i11] = z9;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        s(i10);
        boolean[] zArr = this.f6683f;
        boolean z9 = zArr[i10];
        if (i10 < this.f6684g - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f6684g--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f6683f;
        System.arraycopy(zArr, i11, zArr, i10, this.f6684g - i11);
        this.f6684g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        g();
        s(i10);
        boolean[] zArr = this.f6683f;
        boolean z9 = zArr[i10];
        zArr[i10] = booleanValue;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6684g;
    }
}
