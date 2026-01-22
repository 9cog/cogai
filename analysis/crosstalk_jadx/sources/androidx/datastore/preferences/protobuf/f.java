package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class f extends c<Boolean> implements a0.a, RandomAccess, a1 {

    /* renamed from: h  reason: collision with root package name */
    private static final f f3812h;

    /* renamed from: f  reason: collision with root package name */
    private boolean[] f3813f;

    /* renamed from: g  reason: collision with root package name */
    private int f3814g;

    static {
        f fVar = new f(new boolean[0], 0);
        f3812h = fVar;
        fVar.h();
    }

    f() {
        this(new boolean[10], 0);
    }

    private f(boolean[] zArr, int i10) {
        this.f3813f = zArr;
        this.f3814g = i10;
    }

    private void s(int i10, boolean z9) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f3814g)) {
            throw new IndexOutOfBoundsException(y(i10));
        }
        boolean[] zArr = this.f3813f;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f3813f, i10, zArr2, i10 + 1, this.f3814g - i10);
            this.f3813f = zArr2;
        }
        this.f3813f[i10] = z9;
        this.f3814g++;
        ((AbstractList) this).modCount++;
    }

    private void v(int i10) {
        if (i10 < 0 || i10 >= this.f3814g) {
            throw new IndexOutOfBoundsException(y(i10));
        }
    }

    private String y(int i10) {
        return "Index:" + i10 + ", Size:" + this.f3814g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: A */
    public Boolean remove(int i10) {
        int i11;
        g();
        v(i10);
        boolean[] zArr = this.f3813f;
        boolean z9 = zArr[i10];
        if (i10 < this.f3814g - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f3814g--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: B */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(C(i10, bool.booleanValue()));
    }

    public boolean C(int i10, boolean z9) {
        g();
        v(i10);
        boolean[] zArr = this.f3813f;
        boolean z10 = zArr[i10];
        zArr[i10] = z9;
        return z10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        g();
        a0.a(collection);
        if (collection instanceof f) {
            f fVar = (f) collection;
            int i10 = fVar.f3814g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f3814g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                boolean[] zArr = this.f3813f;
                if (i12 > zArr.length) {
                    this.f3813f = Arrays.copyOf(zArr, i12);
                }
                System.arraycopy(fVar.f3813f, 0, this.f3813f, this.f3814g, fVar.f3814g);
                this.f3814g = i12;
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
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f3814g != fVar.f3814g) {
                return false;
            }
            boolean[] zArr = fVar.f3813f;
            for (int i10 = 0; i10 < this.f3814g; i10++) {
                if (this.f3813f[i10] != zArr[i10]) {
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
        for (int i11 = 0; i11 < this.f3814g; i11++) {
            i10 = (i10 * 31) + a0.c(this.f3813f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public void add(int i10, Boolean bool) {
        s(i10, bool.booleanValue());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: o */
    public boolean add(Boolean bool) {
        u(bool.booleanValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        g();
        for (int i10 = 0; i10 < this.f3814g; i10++) {
            if (obj.equals(Boolean.valueOf(this.f3813f[i10]))) {
                boolean[] zArr = this.f3813f;
                System.arraycopy(zArr, i10 + 1, zArr, i10, (this.f3814g - i10) - 1);
                this.f3814g--;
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
        boolean[] zArr = this.f3813f;
        System.arraycopy(zArr, i11, zArr, i10, this.f3814g - i11);
        this.f3814g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3814g;
    }

    public void u(boolean z9) {
        g();
        int i10 = this.f3814g;
        boolean[] zArr = this.f3813f;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f3813f = zArr2;
        }
        boolean[] zArr3 = this.f3813f;
        int i11 = this.f3814g;
        this.f3814g = i11 + 1;
        zArr3[i11] = z9;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: w */
    public Boolean get(int i10) {
        return Boolean.valueOf(x(i10));
    }

    public boolean x(int i10) {
        v(i10);
        return this.f3813f[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: z */
    public a0.a i(int i10) {
        if (i10 >= this.f3814g) {
            return new f(Arrays.copyOf(this.f3813f, i10), this.f3814g);
        }
        throw new IllegalArgumentException();
    }
}
