package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class m extends c<Double> implements a0.b, RandomAccess, a1 {

    /* renamed from: h  reason: collision with root package name */
    private static final m f3922h;

    /* renamed from: f  reason: collision with root package name */
    private double[] f3923f;

    /* renamed from: g  reason: collision with root package name */
    private int f3924g;

    static {
        m mVar = new m(new double[0], 0);
        f3922h = mVar;
        mVar.h();
    }

    m() {
        this(new double[10], 0);
    }

    private m(double[] dArr, int i10) {
        this.f3923f = dArr;
        this.f3924g = i10;
    }

    private void u(int i10, double d10) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f3924g)) {
            throw new IndexOutOfBoundsException(y(i10));
        }
        double[] dArr = this.f3923f;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f3923f, i10, dArr2, i10 + 1, this.f3924g - i10);
            this.f3923f = dArr2;
        }
        this.f3923f[i10] = d10;
        this.f3924g++;
        ((AbstractList) this).modCount++;
    }

    private void v(int i10) {
        if (i10 < 0 || i10 >= this.f3924g) {
            throw new IndexOutOfBoundsException(y(i10));
        }
    }

    private String y(int i10) {
        return "Index:" + i10 + ", Size:" + this.f3924g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: A */
    public Double remove(int i10) {
        int i11;
        g();
        v(i10);
        double[] dArr = this.f3923f;
        double d10 = dArr[i10];
        if (i10 < this.f3924g - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f3924g--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: B */
    public Double set(int i10, Double d10) {
        return Double.valueOf(C(i10, d10.doubleValue()));
    }

    public double C(int i10, double d10) {
        g();
        v(i10);
        double[] dArr = this.f3923f;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        g();
        a0.a(collection);
        if (collection instanceof m) {
            m mVar = (m) collection;
            int i10 = mVar.f3924g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f3924g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                double[] dArr = this.f3923f;
                if (i12 > dArr.length) {
                    this.f3923f = Arrays.copyOf(dArr, i12);
                }
                System.arraycopy(mVar.f3923f, 0, this.f3923f, this.f3924g, mVar.f3924g);
                this.f3924g = i12;
                ((AbstractList) this).modCount++;
                return true;
            }
            throw new OutOfMemoryError();
        }
        return super.addAll(collection);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f3924g != mVar.f3924g) {
                return false;
            }
            double[] dArr = mVar.f3923f;
            for (int i10 = 0; i10 < this.f3924g; i10++) {
                if (Double.doubleToLongBits(this.f3923f[i10]) != Double.doubleToLongBits(dArr[i10])) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f3924g; i11++) {
            i10 = (i10 * 31) + a0.f(Double.doubleToLongBits(this.f3923f[i11]));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public void add(int i10, Double d10) {
        u(i10, d10.doubleValue());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: o */
    public boolean add(Double d10) {
        s(d10.doubleValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        g();
        for (int i10 = 0; i10 < this.f3924g; i10++) {
            if (obj.equals(Double.valueOf(this.f3923f[i10]))) {
                double[] dArr = this.f3923f;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f3924g - i10) - 1);
                this.f3924g--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f3923f;
        System.arraycopy(dArr, i11, dArr, i10, this.f3924g - i11);
        this.f3924g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public void s(double d10) {
        g();
        int i10 = this.f3924g;
        double[] dArr = this.f3923f;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f3923f = dArr2;
        }
        double[] dArr3 = this.f3923f;
        int i11 = this.f3924g;
        this.f3924g = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3924g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: w */
    public Double get(int i10) {
        return Double.valueOf(x(i10));
    }

    public double x(int i10) {
        v(i10);
        return this.f3923f[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: z */
    public a0.b i(int i10) {
        if (i10 >= this.f3924g) {
            return new m(Arrays.copyOf(this.f3923f, i10), this.f3924g);
        }
        throw new IllegalArgumentException();
    }
}
