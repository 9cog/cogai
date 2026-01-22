package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class z2 extends p1 implements RandomAccess, m3, b5 {

    /* renamed from: h  reason: collision with root package name */
    private static final z2 f6763h = new z2(new float[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private float[] f6764f;

    /* renamed from: g  reason: collision with root package name */
    private int f6765g;

    z2() {
        this(new float[10], 0, true);
    }

    private z2(float[] fArr, int i10, boolean z9) {
        super(z9);
        this.f6764f = fArr;
        this.f6765g = i10;
    }

    public static z2 m() {
        return f6763h;
    }

    private final String o(int i10) {
        int i11 = this.f6765g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6765g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float floatValue = ((Float) obj).floatValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6765g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        float[] fArr = this.f6764f;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f6764f, i10, fArr2, i10 + 1, this.f6765g - i10);
            this.f6764f = fArr2;
        }
        this.f6764f[i10] = floatValue;
        this.f6765g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        p(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = q3.f6641d;
        collection.getClass();
        if (collection instanceof z2) {
            z2 z2Var = (z2) collection;
            int i10 = z2Var.f6765g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6765g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                float[] fArr = this.f6764f;
                if (i12 > fArr.length) {
                    this.f6764f = Arrays.copyOf(fArr, i12);
                }
                System.arraycopy(z2Var.f6764f, 0, this.f6764f, this.f6765g, z2Var.f6765g);
                this.f6765g = i12;
                ((AbstractList) this).modCount++;
                return true;
            }
            throw new OutOfMemoryError();
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p3
    /* renamed from: c */
    public final m3 e(int i10) {
        if (i10 >= this.f6765g) {
            return new z2(Arrays.copyOf(this.f6764f, i10), this.f6765g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z2) {
            z2 z2Var = (z2) obj;
            if (this.f6765g != z2Var.f6765g) {
                return false;
            }
            float[] fArr = z2Var.f6764f;
            for (int i10 = 0; i10 < this.f6765g; i10++) {
                if (Float.floatToIntBits(this.f6764f[i10]) != Float.floatToIntBits(fArr[i10])) {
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
        return Float.valueOf(this.f6764f[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6765g; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f6764f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            int i10 = this.f6765g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6764f[i11] == floatValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.m3
    public final void p(float f10) {
        g();
        int i10 = this.f6765g;
        float[] fArr = this.f6764f;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f6764f = fArr2;
        }
        float[] fArr3 = this.f6764f;
        int i11 = this.f6765g;
        this.f6765g = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        s(i10);
        float[] fArr = this.f6764f;
        float f10 = fArr[i10];
        if (i10 < this.f6765g - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f6765g--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f6764f;
        System.arraycopy(fArr, i11, fArr, i10, this.f6765g - i11);
        this.f6765g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        g();
        s(i10);
        float[] fArr = this.f6764f;
        float f10 = fArr[i10];
        fArr[i10] = floatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6765g;
    }
}
