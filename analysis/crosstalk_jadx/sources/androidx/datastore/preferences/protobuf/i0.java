package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class i0 extends c<Long> implements a0.h, RandomAccess, a1 {

    /* renamed from: h  reason: collision with root package name */
    private static final i0 f3856h;

    /* renamed from: f  reason: collision with root package name */
    private long[] f3857f;

    /* renamed from: g  reason: collision with root package name */
    private int f3858g;

    static {
        i0 i0Var = new i0(new long[0], 0);
        f3856h = i0Var;
        i0Var.h();
    }

    i0() {
        this(new long[10], 0);
    }

    private i0(long[] jArr, int i10) {
        this.f3857f = jArr;
        this.f3858g = i10;
    }

    private void s(int i10, long j10) {
        int i11;
        g();
        if (i10 < 0 || i10 > (i11 = this.f3858g)) {
            throw new IndexOutOfBoundsException(y(i10));
        }
        long[] jArr = this.f3857f;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f3857f, i10, jArr2, i10 + 1, this.f3858g - i10);
            this.f3857f = jArr2;
        }
        this.f3857f[i10] = j10;
        this.f3858g++;
        ((AbstractList) this).modCount++;
    }

    private void v(int i10) {
        if (i10 < 0 || i10 >= this.f3858g) {
            throw new IndexOutOfBoundsException(y(i10));
        }
    }

    private String y(int i10) {
        return "Index:" + i10 + ", Size:" + this.f3858g;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: A */
    public Long remove(int i10) {
        int i11;
        g();
        v(i10);
        long[] jArr = this.f3857f;
        long j10 = jArr[i10];
        if (i10 < this.f3858g - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f3858g--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: B */
    public Long set(int i10, Long l10) {
        return Long.valueOf(C(i10, l10.longValue()));
    }

    public long C(int i10, long j10) {
        g();
        v(i10);
        long[] jArr = this.f3857f;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        g();
        a0.a(collection);
        if (collection instanceof i0) {
            i0 i0Var = (i0) collection;
            int i10 = i0Var.f3858g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f3858g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                long[] jArr = this.f3857f;
                if (i12 > jArr.length) {
                    this.f3857f = Arrays.copyOf(jArr, i12);
                }
                System.arraycopy(i0Var.f3857f, 0, this.f3857f, this.f3858g, i0Var.f3858g);
                this.f3858g = i12;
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
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            if (this.f3858g != i0Var.f3858g) {
                return false;
            }
            long[] jArr = i0Var.f3857f;
            for (int i10 = 0; i10 < this.f3858g; i10++) {
                if (this.f3857f[i10] != jArr[i10]) {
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
        for (int i11 = 0; i11 < this.f3858g; i11++) {
            i10 = (i10 * 31) + a0.f(this.f3857f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public void add(int i10, Long l10) {
        s(i10, l10.longValue());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: o */
    public boolean add(Long l10) {
        u(l10.longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        g();
        for (int i10 = 0; i10 < this.f3858g; i10++) {
            if (obj.equals(Long.valueOf(this.f3857f[i10]))) {
                long[] jArr = this.f3857f;
                System.arraycopy(jArr, i10 + 1, jArr, i10, (this.f3858g - i10) - 1);
                this.f3858g--;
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
        long[] jArr = this.f3857f;
        System.arraycopy(jArr, i11, jArr, i10, this.f3858g - i11);
        this.f3858g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3858g;
    }

    public void u(long j10) {
        g();
        int i10 = this.f3858g;
        long[] jArr = this.f3857f;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f3857f = jArr2;
        }
        long[] jArr3 = this.f3857f;
        int i11 = this.f3858g;
        this.f3858g = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: w */
    public Long get(int i10) {
        return Long.valueOf(x(i10));
    }

    public long x(int i10) {
        v(i10);
        return this.f3857f[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: z */
    public a0.h i(int i10) {
        if (i10 >= this.f3858g) {
            return new i0(Arrays.copyOf(this.f3857f, i10), this.f3858g);
        }
        throw new IllegalArgumentException();
    }
}
