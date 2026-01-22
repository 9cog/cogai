package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class w extends c<Float> implements a0.f, RandomAccess, a1 {

    /* renamed from: h  reason: collision with root package name */
    private static final w f4012h;

    /* renamed from: f  reason: collision with root package name */
    private float[] f4013f;

    /* renamed from: g  reason: collision with root package name */
    private int f4014g;

    static {
        w wVar = new w(new float[0], 0);
        f4012h = wVar;
        wVar.h();
    }

    w() {
        this(new float[10], 0);
    }

    private w(float[] fArr, int i10) {
        this.f4013f = fArr;
        this.f4014g = i10;
    }

    private void u(int i10, float f10) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f4014g)) {
            throw new IndexOutOfBoundsException(y(i10));
        }
        float[] fArr = this.f4013f;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f4013f, i10, fArr2, i10 + 1, this.f4014g - i10);
            this.f4013f = fArr2;
        }
        this.f4013f[i10] = f10;
        this.f4014g++;
        ((AbstractList) this).modCount++;
    }

    private void v(int i10) {
        if (i10 < 0 || i10 >= this.f4014g) {
            throw new IndexOutOfBoundsException(y(i10));
        }
    }

    private String y(int i10) {
        return "Index:" + i10 + ", Size:" + this.f4014g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: A */
    public Float remove(int i10) {
        int i11;
        g();
        v(i10);
        float[] fArr = this.f4013f;
        float f10 = fArr[i10];
        if (i10 < this.f4014g - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f4014g--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: B */
    public Float set(int i10, Float f10) {
        return Float.valueOf(C(i10, f10.floatValue()));
    }

    public float C(int i10, float f10) {
        g();
        v(i10);
        float[] fArr = this.f4013f;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        g();
        a0.a(collection);
        if (collection instanceof w) {
            w wVar = (w) collection;
            int i10 = wVar.f4014g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f4014g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                float[] fArr = this.f4013f;
                if (i12 > fArr.length) {
                    this.f4013f = Arrays.copyOf(fArr, i12);
                }
                System.arraycopy(wVar.f4013f, 0, this.f4013f, this.f4014g, wVar.f4014g);
                this.f4014g = i12;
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
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f4014g != wVar.f4014g) {
                return false;
            }
            float[] fArr = wVar.f4013f;
            for (int i10 = 0; i10 < this.f4014g; i10++) {
                if (Float.floatToIntBits(this.f4013f[i10]) != Float.floatToIntBits(fArr[i10])) {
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
        for (int i11 = 0; i11 < this.f4014g; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f4013f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public void add(int i10, Float f10) {
        u(i10, f10.floatValue());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: o */
    public boolean add(Float f10) {
        s(f10.floatValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        g();
        for (int i10 = 0; i10 < this.f4014g; i10++) {
            if (obj.equals(Float.valueOf(this.f4013f[i10]))) {
                float[] fArr = this.f4013f;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f4014g - i10) - 1);
                this.f4014g--;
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
        float[] fArr = this.f4013f;
        System.arraycopy(fArr, i11, fArr, i10, this.f4014g - i11);
        this.f4014g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public void s(float f10) {
        g();
        int i10 = this.f4014g;
        float[] fArr = this.f4013f;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f4013f = fArr2;
        }
        float[] fArr3 = this.f4013f;
        int i11 = this.f4014g;
        this.f4014g = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f4014g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: w */
    public Float get(int i10) {
        return Float.valueOf(x(i10));
    }

    public float x(int i10) {
        v(i10);
        return this.f4013f[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: z */
    public a0.f i(int i10) {
        if (i10 >= this.f4014g) {
            return new w(Arrays.copyOf(this.f4013f, i10), this.f4014g);
        }
        throw new IllegalArgumentException();
    }
}
