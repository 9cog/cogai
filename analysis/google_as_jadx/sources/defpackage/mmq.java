package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mmq  reason: default package */
/* loaded from: classes.dex */
public final class mmq extends mmk implements RandomAccess, moo, mps {
    public static final boolean[] a;
    public int b;
    private boolean[] c;

    static {
        boolean[] zArr = new boolean[0];
        a = zArr;
        new mmq(zArr, 0, false);
    }

    mmq() {
        this(a, 0, true);
    }

    private final String g(int i) {
        int i2 = this.b;
        return "Index:" + i + ", Size:" + i2;
    }

    private final void h(int i) {
        if (i >= 0 && i < this.b) {
            return;
        }
        throw new IndexOutOfBoundsException(g(i));
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        int i2;
        int max;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        by();
        if (i >= 0 && i <= (i2 = this.b)) {
            int i3 = i + 1;
            boolean[] zArr = this.c;
            int length = zArr.length;
            if (i2 < length) {
                System.arraycopy(zArr, i, zArr, i3, i2 - i);
            } else {
                max = Math.max(((length * 3) / 2) + 1, 10);
                boolean[] zArr2 = new boolean[max];
                System.arraycopy(this.c, 0, zArr2, 0, i);
                System.arraycopy(this.c, i, zArr2, i3, this.b - i);
                this.c = zArr2;
            }
            this.c[i] = booleanValue;
            this.b++;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(g(i));
    }

    @Override // defpackage.mmk, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        by();
        mop.b(collection);
        if (!(collection instanceof mmq)) {
            return super.addAll(collection);
        }
        mmq mmqVar = (mmq) collection;
        int i = mmqVar.b;
        if (i == 0) {
            return false;
        }
        int i2 = this.b;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.c;
            if (i3 > zArr.length) {
                this.c = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(mmqVar.c, 0, this.c, this.b, mmqVar.b);
            this.b = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.moo
    public final /* bridge */ /* synthetic */ moo d(int i) {
        boolean[] copyOf;
        if (i >= this.b) {
            if (i == 0) {
                copyOf = a;
            } else {
                copyOf = Arrays.copyOf(this.c, i);
            }
            return new mmq(copyOf, this.b, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(boolean z) {
        int max;
        by();
        int i = this.b;
        int length = this.c.length;
        if (i == length) {
            max = Math.max(((length * 3) / 2) + 1, 10);
            boolean[] zArr = new boolean[max];
            System.arraycopy(this.c, 0, zArr, 0, this.b);
            this.c = zArr;
        }
        boolean[] zArr2 = this.c;
        int i2 = this.b;
        this.b = i2 + 1;
        zArr2[i2] = z;
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mmq)) {
            return super.equals(obj);
        }
        mmq mmqVar = (mmq) obj;
        if (this.b != mmqVar.b) {
            return false;
        }
        boolean[] zArr = mmqVar.c;
        for (int i = 0; i < this.b; i++) {
            if (this.c[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final boolean f(int i) {
        h(i);
        return this.c[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return Boolean.valueOf(f(i));
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            boolean z = this.c[i2];
            byte[] bArr = mop.b;
            i = (i * 31) + a.g(z);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.c[i2] == booleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        int i2;
        by();
        h(i);
        boolean[] zArr = this.c;
        boolean z = zArr[i];
        if (i < this.b - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.b--;
        this.modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        by();
        if (i2 >= i) {
            boolean[] zArr = this.c;
            System.arraycopy(zArr, i2, zArr, i, this.b - i2);
            this.b -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        by();
        h(i);
        boolean[] zArr = this.c;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    public mmq(boolean[] zArr, int i, boolean z) {
        super(z);
        this.c = zArr;
        this.b = i;
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Boolean) obj).booleanValue());
        return true;
    }
}
