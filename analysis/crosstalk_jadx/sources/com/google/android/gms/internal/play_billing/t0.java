package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class t0 extends p0 implements RandomAccess, t3 {

    /* renamed from: h  reason: collision with root package name */
    private static final t0 f6930h = new t0(new boolean[0], 0, false);

    /* renamed from: f  reason: collision with root package name */
    private boolean[] f6931f;

    /* renamed from: g  reason: collision with root package name */
    private int f6932g;

    t0() {
        this(new boolean[10], 0, true);
    }

    private t0(boolean[] zArr, int i10, boolean z9) {
        super(z9);
        this.f6931f = zArr;
        this.f6932g = i10;
    }

    private final String o(int i10) {
        int i11 = this.f6932g;
        return "Index:" + i10 + ", Size:" + i11;
    }

    private final void s(int i10) {
        if (i10 < 0 || i10 >= this.f6932g) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        g();
        if (i10 < 0 || i10 > (i11 = this.f6932g)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        int i12 = i10 + 1;
        boolean[] zArr = this.f6931f;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i12, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f6931f, i10, zArr2, i12, this.f6932g - i10);
            this.f6931f = zArr2;
        }
        this.f6931f[i10] = booleanValue;
        this.f6932g++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        byte[] bArr = o2.f6865d;
        collection.getClass();
        if (collection instanceof t0) {
            t0 t0Var = (t0) collection;
            int i10 = t0Var.f6932g;
            if (i10 == 0) {
                return false;
            }
            int i11 = this.f6932g;
            if (Integer.MAX_VALUE - i11 >= i10) {
                int i12 = i11 + i10;
                boolean[] zArr = this.f6931f;
                if (i12 > zArr.length) {
                    this.f6931f = Arrays.copyOf(zArr, i12);
                }
                System.arraycopy(t0Var.f6931f, 0, this.f6931f, this.f6932g, t0Var.f6932g);
                this.f6932g = i12;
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
        if (i10 >= this.f6932g) {
            return new t0(Arrays.copyOf(this.f6931f, i10), this.f6932g, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            if (this.f6932g != t0Var.f6932g) {
                return false;
            }
            boolean[] zArr = t0Var.f6931f;
            for (int i10 = 0; i10 < this.f6932g; i10++) {
                if (this.f6931f[i10] != zArr[i10]) {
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
        return Boolean.valueOf(this.f6931f[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f6932g; i11++) {
            i10 = (i10 * 31) + o2.a(this.f6931f[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Boolean) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            int i10 = this.f6932g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f6931f[i11] == booleanValue) {
                    return i11;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void m(boolean z9) {
        g();
        int i10 = this.f6932g;
        boolean[] zArr = this.f6931f;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f6931f = zArr2;
        }
        boolean[] zArr3 = this.f6931f;
        int i11 = this.f6932g;
        this.f6932g = i11 + 1;
        zArr3[i11] = z9;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        int i11;
        g();
        s(i10);
        boolean[] zArr = this.f6931f;
        boolean z9 = zArr[i10];
        if (i10 < this.f6932g - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f6932g--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        g();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f6931f;
        System.arraycopy(zArr, i11, zArr, i10, this.f6932g - i11);
        this.f6932g -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        g();
        s(i10);
        boolean[] zArr = this.f6931f;
        boolean z9 = zArr[i10];
        zArr[i10] = booleanValue;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6932g;
    }
}
