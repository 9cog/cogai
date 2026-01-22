package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class p1 extends p0 implements RandomAccess, t3 {

    /* renamed from: h  reason: collision with root package name */
    private static final p1 f6870h = new p1(new double[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private double[] f6871f;

    /* renamed from: g  reason: collision with root package name */
    private int f6872g;

    p1() {
        this(new double[10], 0, true);
    }

    private p1(double[] dArr, int i10, boolean z9) {
        super(z9);
        this.f6871f = dArr;
        this.f6872g = i10;
    }

    private final String o(int i10) {
        int i11 = this.f6872g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6872g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        double doubleValue = ((Double) obj).doubleValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6872g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        int i12 = i10 + 1;
        double[] dArr = this.f6871f;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i12, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f6871f, i10, dArr2, i12, this.f6872g - i10);
            this.f6871f = dArr2;
        }
        this.f6871f[i10] = doubleValue;
        this.f6872g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = o2.f6865d;
        collection.getClass();
        if (collection instanceof p1) {
            p1 p1Var = (p1) collection;
            int i10 = p1Var.f6872g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6872g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                double[] dArr = this.f6871f;
                if (i12 > dArr.length) {
                    this.f6871f = Arrays.copyOf(dArr, i12);
                }
                System.arraycopy(p1Var.f6871f, 0, this.f6871f, this.f6872g, p1Var.f6872g);
                this.f6872g = i12;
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
        if (i10 >= this.f6872g) {
            return new p1(Arrays.copyOf(this.f6871f, i10), this.f6872g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p1) {
            p1 p1Var = (p1) obj;
            if (this.f6872g != p1Var.f6872g) {
                return false;
            }
            double[] dArr = p1Var.f6871f;
            for (int i10 = 0; i10 < this.f6872g; i10++) {
                if (Double.doubleToLongBits(this.f6871f[i10]) != Double.doubleToLongBits(dArr[i10])) {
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
        return Double.valueOf(this.f6871f[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6872g; i11++) {
            long doubleToLongBits = Double.doubleToLongBits(this.f6871f[i11]);
            byte[] bArr = o2.f6865d;
            i10 = (i10 * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            int i10 = this.f6872g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6871f[i11] == doubleValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void m(double d10) {
        g();
        int i10 = this.f6872g;
        double[] dArr = this.f6871f;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f6871f = dArr2;
        }
        double[] dArr3 = this.f6871f;
        int i11 = this.f6872g;
        this.f6872g = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        s(i10);
        double[] dArr = this.f6871f;
        double d10 = dArr[i10];
        if (i10 < this.f6872g - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f6872g--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f6871f;
        System.arraycopy(dArr, i11, dArr, i10, this.f6872g - i11);
        this.f6872g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        g();
        s(i10);
        double[] dArr = this.f6871f;
        double d10 = dArr[i10];
        dArr[i10] = doubleValue;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6872g;
    }
}
