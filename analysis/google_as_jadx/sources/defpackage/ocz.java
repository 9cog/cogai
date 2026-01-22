package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ocz  reason: default package */
/* loaded from: classes.dex */
public final class ocz extends ocw {
    private static final Object[] b = new Object[0];
    public int a;
    private int c;
    private Object[] d;

    public ocz() {
        this.d = b;
    }

    private final int c(int i) {
        if (i == 0) {
            return obr.aR(this.d);
        }
        return i - 1;
    }

    private final int d(int i) {
        if (i == obr.aR(this.d)) {
            return 0;
        }
        return i + 1;
    }

    private final int e(int i) {
        if (i < 0) {
            return i + this.d.length;
        }
        return i;
    }

    private final int f(int i) {
        int length = this.d.length;
        if (i >= length) {
            return i - length;
        }
        return i;
    }

    private final void g(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.d.length;
        while (i < length && it.hasNext()) {
            this.d[i] = it.next();
            i++;
        }
        int i2 = this.c;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.d[i3] = it.next();
        }
        this.a += collection.size();
    }

    private final void h(int i) {
        if (i >= 0) {
            Object[] objArr = this.d;
            int length = objArr.length;
            if (i <= length) {
                return;
            }
            if (objArr == b) {
                this.d = new Object[ogl.i(i, 10)];
                return;
            }
            Object[] objArr2 = new Object[obr.i(length, i)];
            obr.ba(objArr, objArr2, 0, this.c, length);
            Object[] objArr3 = this.d;
            int length2 = objArr3.length;
            int i2 = this.c;
            obr.ba(objArr3, objArr2, length2 - i2, 0, i2);
            this.c = 0;
            this.d = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    private final void i(int i, int i2) {
        if (i < i2) {
            obr.aP(this.d, null, i, i2);
            return;
        }
        Object[] objArr = this.d;
        obr.aP(objArr, null, i, objArr.length);
        obr.aP(this.d, null, 0, i2);
    }

    private final void j() {
        this.modCount++;
    }

    @Override // defpackage.ocw
    public final int a() {
        return this.a;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        obr.g(i, this.a);
        if (i == this.a) {
            addLast(obj);
        } else if (i == 0) {
            addFirst(obj);
        } else {
            j();
            h(this.a + 1);
            int f = f(this.c + i);
            int i2 = this.a;
            if (i < ((i2 + 1) >> 1)) {
                int c = c(f);
                int c2 = c(this.c);
                int i3 = this.c;
                if (c >= i3) {
                    Object[] objArr = this.d;
                    objArr[c2] = objArr[i3];
                    obr.ba(objArr, objArr, i3, i3 + 1, c + 1);
                } else {
                    Object[] objArr2 = this.d;
                    obr.ba(objArr2, objArr2, i3 - 1, i3, objArr2.length);
                    Object[] objArr3 = this.d;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    obr.ba(objArr3, objArr3, 0, 1, c + 1);
                }
                this.d[c] = obj;
                this.c = c2;
            } else {
                int f2 = f(this.c + i2);
                if (f < f2) {
                    Object[] objArr4 = this.d;
                    obr.ba(objArr4, objArr4, f + 1, f, f2);
                } else {
                    Object[] objArr5 = this.d;
                    obr.ba(objArr5, objArr5, 1, 0, f2);
                    Object[] objArr6 = this.d;
                    int length = objArr6.length - 1;
                    objArr6[0] = objArr6[length];
                    obr.ba(objArr6, objArr6, f + 1, f, length);
                }
                this.d[f] = obj;
            }
            this.a++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        ogo.e(collection, "elements");
        obr.g(i, this.a);
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.a) {
            return addAll(collection);
        }
        j();
        h(this.a + collection.size());
        int f = f(this.c + this.a);
        int f2 = f(this.c + i);
        int size = collection.size();
        if (i < ((this.a + 1) >> 1)) {
            int i2 = this.c;
            int i3 = i2 - size;
            if (f2 < i2) {
                Object[] objArr = this.d;
                obr.ba(objArr, objArr, i3, i2, objArr.length);
                if (size >= f2) {
                    Object[] objArr2 = this.d;
                    obr.ba(objArr2, objArr2, objArr2.length - size, 0, f2);
                } else {
                    Object[] objArr3 = this.d;
                    obr.ba(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.d;
                    obr.ba(objArr4, objArr4, 0, size, f2);
                }
            } else if (i3 >= 0) {
                Object[] objArr5 = this.d;
                obr.ba(objArr5, objArr5, i3, i2, f2);
            } else {
                Object[] objArr6 = this.d;
                int length = objArr6.length;
                i3 += length;
                int i4 = length - i3;
                if (i4 >= f2 - i2) {
                    obr.ba(objArr6, objArr6, i3, i2, f2);
                } else {
                    obr.ba(objArr6, objArr6, i3, i2, i2 + i4);
                    Object[] objArr7 = this.d;
                    obr.ba(objArr7, objArr7, 0, this.c + i4, f2);
                }
            }
            this.c = i3;
            g(e(f2 - size), collection);
        } else {
            int i5 = f2 + size;
            if (f2 < f) {
                int i6 = size + f;
                Object[] objArr8 = this.d;
                int length2 = objArr8.length;
                if (i6 <= length2) {
                    obr.ba(objArr8, objArr8, i5, f2, f);
                } else if (i5 >= length2) {
                    obr.ba(objArr8, objArr8, i5 - length2, f2, f);
                } else {
                    int i7 = f - (i6 - length2);
                    obr.ba(objArr8, objArr8, 0, i7, f);
                    Object[] objArr9 = this.d;
                    obr.ba(objArr9, objArr9, i5, f2, i7);
                }
            } else {
                Object[] objArr10 = this.d;
                obr.ba(objArr10, objArr10, size, 0, f);
                Object[] objArr11 = this.d;
                int length3 = objArr11.length;
                if (i5 >= length3) {
                    obr.ba(objArr11, objArr11, i5 - length3, f2, length3);
                } else {
                    obr.ba(objArr11, objArr11, 0, length3 - size, length3);
                    Object[] objArr12 = this.d;
                    obr.ba(objArr12, objArr12, i5, f2, objArr12.length - size);
                }
            }
            g(f2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        j();
        h(this.a + 1);
        int c = c(this.c);
        this.c = c;
        this.d[c] = obj;
        this.a++;
    }

    public final void addLast(Object obj) {
        j();
        h(this.a + 1);
        this.d[f(this.c + this.a)] = obj;
        this.a++;
    }

    @Override // defpackage.ocw
    public final Object b(int i) {
        obr.f(i, this.a);
        if (i == obr.O(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        j();
        int f = f(this.c + i);
        Object[] objArr = this.d;
        Object obj = objArr[f];
        if (i < (this.a >> 1)) {
            int i2 = this.c;
            if (f >= i2) {
                obr.ba(objArr, objArr, i2 + 1, i2, f);
            } else {
                obr.ba(objArr, objArr, 1, 0, f);
                Object[] objArr2 = this.d;
                int length = objArr2.length - 1;
                objArr2[0] = objArr2[length];
                int i3 = this.c;
                obr.ba(objArr2, objArr2, i3 + 1, i3, length);
            }
            Object[] objArr3 = this.d;
            int i4 = this.c;
            objArr3[i4] = null;
            this.c = d(i4);
        } else {
            int f2 = f(this.c + obr.O(this));
            if (f <= f2) {
                Object[] objArr4 = this.d;
                obr.ba(objArr4, objArr4, f, f + 1, f2 + 1);
            } else {
                Object[] objArr5 = this.d;
                obr.ba(objArr5, objArr5, f, f + 1, objArr5.length);
                Object[] objArr6 = this.d;
                objArr6[objArr6.length - 1] = objArr6[0];
                obr.ba(objArr6, objArr6, 0, 1, f2 + 1);
            }
            this.d[f2] = null;
        }
        this.a--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            j();
            i(this.c, f(this.c + this.a));
        }
        this.c = 0;
        this.a = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        obr.f(i, this.a);
        return this.d[f(this.c + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int f = f(this.c + this.a);
        int i2 = this.c;
        if (i2 < f) {
            while (i2 < f) {
                if (!ogo.i(obj, this.d[i2])) {
                    i2++;
                }
            }
            return -1;
        } else if (i2 >= f) {
            int length = this.d.length;
            while (i2 < length) {
                if (!ogo.i(obj, this.d[i2])) {
                    i2++;
                }
            }
            for (int i3 = 0; i3 < f; i3++) {
                if (ogo.i(obj, this.d[i3])) {
                    i2 = i3 + this.d.length;
                    i = this.c;
                    return i2 - i;
                }
            }
            return -1;
        } else {
            return -1;
        }
        i = this.c;
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int aR;
        int i;
        int f = f(this.c + this.a);
        int i2 = this.c;
        if (i2 < f) {
            aR = f - 1;
            if (i2 <= aR) {
                while (!ogo.i(obj, this.d[aR])) {
                    if (aR != i2) {
                        aR--;
                    }
                }
                i = this.c;
            }
            return -1;
        }
        if (i2 > f) {
            for (int i3 = f - 1; i3 >= 0; i3--) {
                if (ogo.i(obj, this.d[i3])) {
                    aR = i3 + this.d.length;
                    i = this.c;
                    break;
                }
            }
            aR = obr.aR(this.d);
            int i4 = this.c;
            if (i4 <= aR) {
                while (!ogo.i(obj, this.d[aR])) {
                    if (aR != i4) {
                        aR--;
                    }
                }
                i = this.c;
            }
        }
        return -1;
        return aR - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        b(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int f;
        ogo.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.d.length != 0) {
            int f2 = f(this.c + this.a);
            int i = this.c;
            if (i < f2) {
                f = i;
                while (i < f2) {
                    Object obj = this.d[i];
                    if (!collection.contains(obj)) {
                        this.d[f] = obj;
                        f++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                obr.aP(this.d, null, f, f2);
            } else {
                int length = this.d.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.d;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.d[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                f = f(i2);
                for (int i3 = 0; i3 < f2; i3++) {
                    Object[] objArr2 = this.d;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.d[f] = obj3;
                        f = d(f);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                j();
                this.a = e(f - this.c);
                return true;
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            j();
            Object[] objArr = this.d;
            int i = this.c;
            Object obj = objArr[i];
            objArr[i] = null;
            this.c = d(i);
            this.a--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            j();
            int f = f(this.c + obr.O(this));
            Object[] objArr = this.d;
            Object obj = objArr[f];
            objArr[f] = null;
            this.a--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        obr.h(i, i2, this.a);
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 == this.a) {
                clear();
            } else if (i3 == 1) {
                b(i);
            } else {
                j();
                if (i < this.a - i2) {
                    int f = f(this.c + (i - 1));
                    int f2 = f(this.c + (i2 - 1));
                    while (i > 0) {
                        int i4 = f + 1;
                        int min = Math.min(i, Math.min(i4, f2 + 1));
                        Object[] objArr = this.d;
                        int i5 = f2 - min;
                        int i6 = f - min;
                        obr.ba(objArr, objArr, i5 + 1, i6 + 1, i4);
                        f = e(i6);
                        f2 = e(i5);
                        i -= min;
                    }
                    int f3 = f(this.c + i3);
                    i(this.c, f3);
                    this.c = f3;
                } else {
                    int f4 = f(this.c + i2);
                    int f5 = f(this.c + i);
                    int i7 = this.a;
                    while (true) {
                        i7 -= i2;
                        if (i7 <= 0) {
                            break;
                        }
                        int length = this.d.length;
                        i2 = Math.min(i7, Math.min(length - f4, length - f5));
                        Object[] objArr2 = this.d;
                        int i8 = f4 + i2;
                        obr.ba(objArr2, objArr2, f5, f4, i8);
                        f4 = f(i8);
                        f5 = f(f5 + i2);
                    }
                    int f6 = f(this.c + this.a);
                    i(e(f6 - i3), f6);
                }
                this.a -= i3;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int f;
        ogo.e(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.d.length != 0) {
            int f2 = f(this.c + this.a);
            int i = this.c;
            if (i < f2) {
                f = i;
                while (i < f2) {
                    Object obj = this.d[i];
                    if (collection.contains(obj)) {
                        this.d[f] = obj;
                        f++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                obr.aP(this.d, null, f, f2);
            } else {
                int length = this.d.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.d;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.d[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                f = f(i2);
                for (int i3 = 0; i3 < f2; i3++) {
                    Object[] objArr2 = this.d;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.d[f] = obj3;
                        f = d(f);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                j();
                this.a = e(f - this.c);
                return true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        obr.f(i, this.a);
        int f = f(this.c + i);
        Object[] objArr = this.d;
        Object obj2 = objArr[f];
        objArr[f] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.a]);
    }

    public ocz(byte[] bArr) {
        this.d = new Object[10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        ogo.e(objArr, "array");
        int length = objArr.length;
        int i = this.a;
        if (length < i) {
            ogo.e(objArr, "reference");
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            ogo.c(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int f = f(this.c + this.a);
        int i2 = this.c;
        if (i2 < f) {
            obr.bd(this.d, objArr, i2, f, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.d;
            obr.ba(objArr2, objArr, 0, i2, objArr2.length);
            Object[] objArr3 = this.d;
            obr.ba(objArr3, objArr, objArr3.length - this.c, 0, f);
        }
        obr.aI(this.a, objArr);
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ogo.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        j();
        h(this.a + collection.size());
        g(f(this.c + this.a), collection);
        return true;
    }
}
