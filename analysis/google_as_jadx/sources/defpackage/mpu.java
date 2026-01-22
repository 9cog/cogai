package defpackage;

import java.util.Arrays;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mpu  reason: default package */
/* loaded from: classes.dex */
public final class mpu extends mmk implements RandomAccess {
    public static final Object[] a;
    public static final mpu b;
    private Object[] c;
    private int d;

    static {
        Object[] objArr = new Object[0];
        a = objArr;
        b = new mpu(objArr, 0, false);
    }

    mpu() {
        this(a, 0, true);
    }

    private final String f(int i) {
        int i2 = this.d;
        return "Index:" + i + ", Size:" + i2;
    }

    private final void g(int i) {
        if (i >= 0 && i < this.d) {
            return;
        }
        throw new IndexOutOfBoundsException(f(i));
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int max;
        by();
        if (i >= 0 && i <= (i2 = this.d)) {
            int i3 = i + 1;
            Object[] objArr = this.c;
            int length = objArr.length;
            if (i2 < length) {
                System.arraycopy(objArr, i, objArr, i3, i2 - i);
            } else {
                max = Math.max(((length * 3) / 2) + 1, 10);
                Object[] objArr2 = new Object[max];
                System.arraycopy(this.c, 0, objArr2, 0, i);
                System.arraycopy(this.c, i, objArr2, i3, this.d - i);
                this.c = objArr2;
            }
            this.c[i] = obj;
            this.d++;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(f(i));
    }

    @Override // defpackage.moo
    public final /* bridge */ /* synthetic */ moo d(int i) {
        Object[] copyOf;
        if (i >= this.d) {
            if (i == 0) {
                copyOf = a;
            } else {
                copyOf = Arrays.copyOf(this.c, i);
            }
            return new mpu(copyOf, this.d, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(int i) {
        int length = this.c.length;
        if (i <= length) {
            return;
        }
        if (length != 0) {
            while (length < i) {
                length = Math.max(((length * 3) / 2) + 1, 10);
            }
            this.c = Arrays.copyOf(this.c, length);
            return;
        }
        this.c = new Object[Math.max(i, 10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        g(i);
        return this.c[i];
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        int i2;
        by();
        g(i);
        Object[] objArr = this.c;
        Object obj = objArr[i];
        if (i < this.d - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.d--;
        this.modCount++;
        return obj;
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        by();
        g(i);
        Object[] objArr = this.c;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        this.modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    public mpu(Object[] objArr, int i, boolean z) {
        super(z);
        this.c = objArr;
        this.d = i;
    }

    @Override // defpackage.mmk, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int max;
        by();
        int i = this.d;
        int length = this.c.length;
        if (i == length) {
            max = Math.max(((length * 3) / 2) + 1, 10);
            this.c = Arrays.copyOf(this.c, max);
        }
        Object[] objArr = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        objArr[i2] = obj;
        this.modCount++;
        return true;
    }
}
