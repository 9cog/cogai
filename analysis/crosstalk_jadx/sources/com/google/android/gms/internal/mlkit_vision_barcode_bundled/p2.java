package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class p2 extends p1 implements RandomAccess, b5 {

    /* renamed from: h  reason: collision with root package name */
    private static final p2 f6612h = new p2(new double[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private double[] f6613f;

    /* renamed from: g  reason: collision with root package name */
    private int f6614g;

    p2() {
        this(new double[10], 0, true);
    }

    private p2(double[] dArr, int i10, boolean z9) {
        super(z9);
        this.f6613f = dArr;
        this.f6614g = i10;
    }

    private final String o(int i10) {
        int i11 = this.f6614g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6614g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double doubleValue = ((Double) obj).doubleValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6614g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        double[] dArr = this.f6613f;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f6613f, i10, dArr2, i10 + 1, this.f6614g - i10);
            this.f6613f = dArr2;
        }
        this.f6613f[i10] = doubleValue;
        this.f6614g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = q3.f6641d;
        collection.getClass();
        if (collection instanceof p2) {
            p2 p2Var = (p2) collection;
            int i10 = p2Var.f6614g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6614g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                double[] dArr = this.f6613f;
                if (i12 > dArr.length) {
                    this.f6613f = Arrays.copyOf(dArr, i12);
                }
                System.arraycopy(p2Var.f6613f, 0, this.f6613f, this.f6614g, p2Var.f6614g);
                this.f6614g = i12;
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
        if (i10 >= this.f6614g) {
            return new p2(Arrays.copyOf(this.f6613f, i10), this.f6614g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p2) {
            p2 p2Var = (p2) obj;
            if (this.f6614g != p2Var.f6614g) {
                return false;
            }
            double[] dArr = p2Var.f6613f;
            for (int i10 = 0; i10 < this.f6614g; i10++) {
                if (Double.doubleToLongBits(this.f6613f[i10]) != Double.doubleToLongBits(dArr[i10])) {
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
        return Double.valueOf(this.f6613f[i10]);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6614g; i11++) {
            long doubleToLongBits = Double.doubleToLongBits(this.f6613f[i11]);
            byte[] bArr = q3.f6641d;
            i10 = (i10 * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            int i10 = this.f6614g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6613f[i11] == doubleValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void m(double d10) {
        g();
        int i10 = this.f6614g;
        double[] dArr = this.f6613f;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f6613f = dArr2;
        }
        double[] dArr3 = this.f6613f;
        int i11 = this.f6614g;
        this.f6614g = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        s(i10);
        double[] dArr = this.f6613f;
        double d10 = dArr[i10];
        if (i10 < this.f6614g - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f6614g--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f6613f;
        System.arraycopy(dArr, i11, dArr, i10, this.f6614g - i11);
        this.f6614g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        g();
        s(i10);
        double[] dArr = this.f6613f;
        double d10 = dArr[i10];
        dArr[i10] = doubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6614g;
    }
}
