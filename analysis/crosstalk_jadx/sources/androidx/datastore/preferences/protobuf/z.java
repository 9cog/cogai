package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class z extends c<Integer> implements a0.g, RandomAccess, a1 {

    /* renamed from: h  reason: collision with root package name */
    private static final z f4029h;

    /* renamed from: f  reason: collision with root package name */
    private int[] f4030f;

    /* renamed from: g  reason: collision with root package name */
    private int f4031g;

    static {
        z zVar = new z(new int[0], 0);
        f4029h = zVar;
        zVar.h();
    }

    z() {
        this(new int[10], 0);
    }

    private z(int[] iArr, int i10) {
        this.f4030f = iArr;
        this.f4031g = i10;
    }

    private void u(int i10, int i11) {
        int i12;
        g();
        if (i10 < 0 || i10 > (i12 = this.f4031g)) {
            throw new IndexOutOfBoundsException(y(i10));
        }
        int[] iArr = this.f4030f;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f4030f, i10, iArr2, i10 + 1, this.f4031g - i10);
            this.f4030f = iArr2;
        }
        this.f4030f[i10] = i11;
        this.f4031g++;
        ((AbstractList) this).modCount++;
    }

    private void v(int i10) {
        if (i10 < 0 || i10 >= this.f4031g) {
            throw new IndexOutOfBoundsException(y(i10));
        }
    }

    private String y(int i10) {
        return "Index:" + i10 + ", Size:" + this.f4031g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: A */
    public Integer remove(int i10) {
        int i11;
        g();
        v(i10);
        int[] iArr = this.f4030f;
        int i12 = iArr[i10];
        if (i10 < this.f4031g - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i11 - i10) - 1);
        }
        this.f4031g--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: B */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(C(i10, num.intValue()));
    }

    public int C(int i10, int i11) {
        g();
        v(i10);
        int[] iArr = this.f4030f;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        g();
        a0.a(collection);
        if (collection instanceof z) {
            z zVar = (z) collection;
            int i10 = zVar.f4031g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f4031g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                int[] iArr = this.f4030f;
                if (i12 > iArr.length) {
                    this.f4030f = Arrays.copyOf(iArr, i12);
                }
                System.arraycopy(zVar.f4030f, 0, this.f4030f, this.f4031g, zVar.f4031g);
                this.f4031g = i12;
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
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f4031g != zVar.f4031g) {
                return false;
            }
            int[] iArr = zVar.f4030f;
            for (int i10 = 0; i10 < this.f4031g; i10++) {
                if (this.f4030f[i10] != iArr[i10]) {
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
        for (int i11 = 0; i11 < this.f4031g; i11++) {
            i10 = (i10 * 31) + this.f4030f[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public void add(int i10, Integer num) {
        u(i10, num.intValue());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: o */
    public boolean add(Integer num) {
        s(num.intValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        g();
        for (int i10 = 0; i10 < this.f4031g; i10++) {
            if (obj.equals(Integer.valueOf(this.f4030f[i10]))) {
                int[] iArr = this.f4030f;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f4031g - i10) - 1);
                this.f4031g--;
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
        int[] iArr = this.f4030f;
        System.arraycopy(iArr, i11, iArr, i10, this.f4031g - i11);
        this.f4031g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public void s(int i10) {
        g();
        int i11 = this.f4031g;
        int[] iArr = this.f4030f;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f4030f = iArr2;
        }
        int[] iArr3 = this.f4030f;
        int i12 = this.f4031g;
        this.f4031g = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f4031g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: w */
    public Integer get(int i10) {
        return Integer.valueOf(x(i10));
    }

    public int x(int i10) {
        v(i10);
        return this.f4030f[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: z */
    public a0.g i(int i10) {
        if (i10 >= this.f4031g) {
            return new z(Arrays.copyOf(this.f4030f, i10), this.f4031g);
        }
        throw new IllegalArgumentException();
    }
}
