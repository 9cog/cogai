package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class b3 extends p0 implements RandomAccess, t3 {

    /* renamed from: h  reason: collision with root package name */
    private static final b3 f6776h = new b3(new long[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private long[] f6777f;

    /* renamed from: g  reason: collision with root package name */
    private int f6778g;

    b3() {
        this(new long[10], 0, true);
    }

    private b3(long[] jArr, int i10, boolean z9) {
        super(z9);
        this.f6777f = jArr;
        this.f6778g = i10;
    }

    private final void d(int i10) {
        if (i10 < 0 || i10 >= this.f6778g) {
            throw new IndexOutOfBoundsException(s(i10));
        }
    }

    private final String s(int i10) {
        int i11 = this.f6778g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        long longValue = ((Long) obj).longValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6778g)) {
            throw new IndexOutOfBoundsException(s(i10));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f6777f;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f6777f, i10, jArr2, i12, this.f6778g - i10);
            this.f6777f = jArr2;
        }
        this.f6777f[i10] = longValue;
        this.f6778g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        o(((Long) obj).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = o2.f6865d;
        collection.getClass();
        if (collection instanceof b3) {
            b3 b3Var = (b3) collection;
            int i10 = b3Var.f6778g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6778g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                long[] jArr = this.f6777f;
                if (i12 > jArr.length) {
                    this.f6777f = Arrays.copyOf(jArr, i12);
                }
                System.arraycopy(b3Var.f6777f, 0, this.f6777f, this.f6778g, b3Var.f6778g);
                this.f6778g = i12;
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
        if (i10 >= this.f6778g) {
            return new b3(Arrays.copyOf(this.f6777f, i10), this.f6778g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b3) {
            b3 b3Var = (b3) obj;
            if (this.f6778g != b3Var.f6778g) {
                return false;
            }
            long[] jArr = b3Var.f6777f;
            for (int i10 = 0; i10 < this.f6778g; i10++) {
                if (this.f6777f[i10] != jArr[i10]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        d(i10);
        return Long.valueOf(this.f6777f[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6778g; i11++) {
            long j10 = this.f6777f[i11];
            byte[] bArr = o2.f6865d;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            int i10 = this.f6778g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6777f[i11] == longValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final long m(int i10) {
        d(i10);
        return this.f6777f[i10];
    }

    public final void o(long j10) {
        g();
        int i10 = this.f6778g;
        long[] jArr = this.f6777f;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f6777f = jArr2;
        }
        long[] jArr3 = this.f6777f;
        int i11 = this.f6778g;
        this.f6778g = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        d(i10);
        long[] jArr = this.f6777f;
        long j10 = jArr[i10];
        if (i10 < this.f6778g - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f6778g--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f6777f;
        System.arraycopy(jArr, i11, jArr, i10, this.f6778g - i11);
        this.f6778g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        g();
        d(i10);
        long[] jArr = this.f6777f;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6778g;
    }
}
