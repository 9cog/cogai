package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class z1 extends p0 implements RandomAccess, t3 {

    /* renamed from: h  reason: collision with root package name */
    private static final z1 f6978h = new z1(new float[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private float[] f6979f;

    /* renamed from: g  reason: collision with root package name */
    private int f6980g;

    z1() {
        this(new float[10], 0, true);
    }

    private z1(float[] fArr, int i10, boolean z9) {
        super(z9);
        this.f6979f = fArr;
        this.f6980g = i10;
    }

    private final String o(int i10) {
        int i11 = this.f6980g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6980g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        float floatValue = ((Float) obj).floatValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6980g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        int i12 = i10 + 1;
        float[] fArr = this.f6979f;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i12, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f6979f, i10, fArr2, i12, this.f6980g - i10);
            this.f6979f = fArr2;
        }
        this.f6979f[i10] = floatValue;
        this.f6980g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = o2.f6865d;
        collection.getClass();
        if (collection instanceof z1) {
            z1 z1Var = (z1) collection;
            int i10 = z1Var.f6980g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6980g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                float[] fArr = this.f6979f;
                if (i12 > fArr.length) {
                    this.f6979f = Arrays.copyOf(fArr, i12);
                }
                System.arraycopy(z1Var.f6979f, 0, this.f6979f, this.f6980g, z1Var.f6980g);
                this.f6980g = i12;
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

    @Override // com.google.android.gms.internal.play_billing.n2
    public final /* bridge */ /* synthetic */ n2 e(int i10) {
        if (i10 >= this.f6980g) {
            return new z1(Arrays.copyOf(this.f6979f, i10), this.f6980g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z1) {
            z1 z1Var = (z1) obj;
            if (this.f6980g != z1Var.f6980g) {
                return false;
            }
            float[] fArr = z1Var.f6979f;
            for (int i10 = 0; i10 < this.f6980g; i10++) {
                if (Float.floatToIntBits(this.f6979f[i10]) != Float.floatToIntBits(fArr[i10])) {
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
        return Float.valueOf(this.f6979f[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6980g; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f6979f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            int i10 = this.f6980g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6979f[i11] == floatValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void m(float f10) {
        g();
        int i10 = this.f6980g;
        float[] fArr = this.f6979f;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f6979f = fArr2;
        }
        float[] fArr3 = this.f6979f;
        int i11 = this.f6980g;
        this.f6980g = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        s(i10);
        float[] fArr = this.f6979f;
        float f10 = fArr[i10];
        if (i10 < this.f6980g - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f6980g--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f6979f;
        System.arraycopy(fArr, i11, fArr, i10, this.f6980g - i11);
        this.f6980g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        g();
        s(i10);
        float[] fArr = this.f6979f;
        float f10 = fArr[i10];
        fArr[i10] = floatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6980g;
    }
}
