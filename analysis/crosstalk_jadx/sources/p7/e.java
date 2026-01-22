package p7;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class e<E> extends c<E> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f12643h = new a(null);

    /* renamed from: i  reason: collision with root package name */
    private static final Object[] f12644i = new Object[0];

    /* renamed from: e  reason: collision with root package name */
    private int f12645e;

    /* renamed from: f  reason: collision with root package name */
    private Object[] f12646f = f12644i;

    /* renamed from: g  reason: collision with root package name */
    private int f12647g;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            return i12 - 2147483639 > 0 ? i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i12;
        }
    }

    private final void o(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f12646f.length;
        while (i10 < length && it.hasNext()) {
            this.f12646f[i10] = it.next();
            i10++;
        }
        int i11 = this.f12645e;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f12646f[i12] = it.next();
        }
        this.f12647g = size() + collection.size();
    }

    private final void s(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f12646f;
        i.d(objArr2, objArr, 0, this.f12645e, objArr2.length);
        Object[] objArr3 = this.f12646f;
        int length = objArr3.length;
        int i11 = this.f12645e;
        i.d(objArr3, objArr, length - i11, 0, i11);
        this.f12645e = 0;
        this.f12646f = objArr;
    }

    private final int u(int i10) {
        return i10 == 0 ? j.m(this.f12646f) : i10 - 1;
    }

    private final void v(int i10) {
        int a10;
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f12646f;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr != f12644i) {
            s(f12643h.a(objArr.length, i10));
            return;
        }
        a10 = e8.f.a(i10, 10);
        this.f12646f = new Object[a10];
    }

    private final int w(int i10) {
        if (i10 == j.m(this.f12646f)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int x(int i10) {
        return i10 < 0 ? i10 + this.f12646f.length : i10;
    }

    private final int y(int i10) {
        Object[] objArr = this.f12646f;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        b.f12634e.b(i10, size());
        if (i10 == size()) {
            addLast(e10);
        } else if (i10 == 0) {
            addFirst(e10);
        } else {
            v(size() + 1);
            int y9 = y(this.f12645e + i10);
            if (i10 < ((size() + 1) >> 1)) {
                int u9 = u(y9);
                int u10 = u(this.f12645e);
                int i11 = this.f12645e;
                if (u9 >= i11) {
                    Object[] objArr = this.f12646f;
                    objArr[u10] = objArr[i11];
                    i.d(objArr, objArr, i11, i11 + 1, u9 + 1);
                } else {
                    Object[] objArr2 = this.f12646f;
                    i.d(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                    Object[] objArr3 = this.f12646f;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    i.d(objArr3, objArr3, 0, 1, u9 + 1);
                }
                this.f12646f[u9] = e10;
                this.f12645e = u10;
            } else {
                int y10 = y(this.f12645e + size());
                Object[] objArr4 = this.f12646f;
                if (y9 < y10) {
                    i.d(objArr4, objArr4, y9 + 1, y9, y10);
                } else {
                    i.d(objArr4, objArr4, 1, 0, y10);
                    Object[] objArr5 = this.f12646f;
                    objArr5[0] = objArr5[objArr5.length - 1];
                    i.d(objArr5, objArr5, y9 + 1, y9, objArr5.length - 1);
                }
                this.f12646f[y9] = e10;
            }
            this.f12647g = size() + 1;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends E> elements) {
        kotlin.jvm.internal.k.e(elements, "elements");
        b.f12634e.b(i10, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        v(size() + elements.size());
        int y9 = y(this.f12645e + size());
        int y10 = y(this.f12645e + i10);
        int size = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f12645e;
            int i12 = i11 - size;
            if (y10 < i11) {
                Object[] objArr = this.f12646f;
                i.d(objArr, objArr, i12, i11, objArr.length);
                Object[] objArr2 = this.f12646f;
                if (size >= y10) {
                    i.d(objArr2, objArr2, objArr2.length - size, 0, y10);
                } else {
                    i.d(objArr2, objArr2, objArr2.length - size, 0, size);
                    Object[] objArr3 = this.f12646f;
                    i.d(objArr3, objArr3, 0, size, y10);
                }
            } else if (i12 >= 0) {
                Object[] objArr4 = this.f12646f;
                i.d(objArr4, objArr4, i12, i11, y10);
            } else {
                Object[] objArr5 = this.f12646f;
                i12 += objArr5.length;
                int i13 = y10 - i11;
                int length = objArr5.length - i12;
                if (length >= i13) {
                    i.d(objArr5, objArr5, i12, i11, y10);
                } else {
                    i.d(objArr5, objArr5, i12, i11, i11 + length);
                    Object[] objArr6 = this.f12646f;
                    i.d(objArr6, objArr6, 0, this.f12645e + length, y10);
                }
            }
            this.f12645e = i12;
            o(x(y10 - size), elements);
        } else {
            int i14 = y10 + size;
            if (y10 < y9) {
                int i15 = size + y9;
                Object[] objArr7 = this.f12646f;
                if (i15 > objArr7.length) {
                    if (i14 >= objArr7.length) {
                        i14 -= objArr7.length;
                    } else {
                        int length2 = y9 - (i15 - objArr7.length);
                        i.d(objArr7, objArr7, 0, length2, y9);
                        Object[] objArr8 = this.f12646f;
                        i.d(objArr8, objArr8, i14, y10, length2);
                    }
                }
                i.d(objArr7, objArr7, i14, y10, y9);
            } else {
                Object[] objArr9 = this.f12646f;
                i.d(objArr9, objArr9, size, 0, y9);
                Object[] objArr10 = this.f12646f;
                if (i14 >= objArr10.length) {
                    i.d(objArr10, objArr10, i14 - objArr10.length, y10, objArr10.length);
                } else {
                    i.d(objArr10, objArr10, 0, objArr10.length - size, objArr10.length);
                    Object[] objArr11 = this.f12646f;
                    i.d(objArr11, objArr11, i14, y10, objArr11.length - size);
                }
            }
            o(y10, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.k.e(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        v(size() + elements.size());
        o(y(this.f12645e + size()), elements);
        return true;
    }

    public final void addFirst(E e10) {
        v(size() + 1);
        int u9 = u(this.f12645e);
        this.f12645e = u9;
        this.f12646f[u9] = e10;
        this.f12647g = size() + 1;
    }

    public final void addLast(E e10) {
        v(size() + 1);
        this.f12646f[y(this.f12645e + size())] = e10;
        this.f12647g = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int y9 = y(this.f12645e + size());
        int i10 = this.f12645e;
        if (i10 < y9) {
            i.g(this.f12646f, null, i10, y9);
        } else if (!isEmpty()) {
            Object[] objArr = this.f12646f;
            i.g(objArr, null, this.f12645e, objArr.length);
            i.g(this.f12646f, null, 0, y9);
        }
        this.f12645e = 0;
        this.f12647g = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p7.c
    public int g() {
        return this.f12647g;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        b.f12634e.a(i10, size());
        return (E) this.f12646f[y(this.f12645e + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int y9 = y(this.f12645e + size());
        int i10 = this.f12645e;
        if (i10 < y9) {
            while (i10 < y9) {
                if (!kotlin.jvm.internal.k.a(obj, this.f12646f[i10])) {
                    i10++;
                }
            }
            return -1;
        } else if (i10 < y9) {
            return -1;
        } else {
            int length = this.f12646f.length;
            while (true) {
                if (i10 >= length) {
                    for (int i11 = 0; i11 < y9; i11++) {
                        if (kotlin.jvm.internal.k.a(obj, this.f12646f[i11])) {
                            i10 = i11 + this.f12646f.length;
                        }
                    }
                    return -1;
                } else if (kotlin.jvm.internal.k.a(obj, this.f12646f[i10])) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        return i10 - this.f12645e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int m10;
        int y9 = y(this.f12645e + size());
        int i10 = this.f12645e;
        if (i10 < y9) {
            m10 = y9 - 1;
            if (i10 <= m10) {
                while (!kotlin.jvm.internal.k.a(obj, this.f12646f[m10])) {
                    if (m10 != i10) {
                        m10--;
                    }
                }
                return m10 - this.f12645e;
            }
            return -1;
        }
        if (i10 > y9) {
            int i11 = y9 - 1;
            while (true) {
                if (-1 >= i11) {
                    m10 = j.m(this.f12646f);
                    int i12 = this.f12645e;
                    if (i12 <= m10) {
                        while (!kotlin.jvm.internal.k.a(obj, this.f12646f[m10])) {
                            if (m10 != i12) {
                                m10--;
                            }
                        }
                    }
                } else if (kotlin.jvm.internal.k.a(obj, this.f12646f[i11])) {
                    m10 = i11 + this.f12646f.length;
                    break;
                } else {
                    i11--;
                }
            }
        }
        return -1;
    }

    @Override // p7.c
    public E m(int i10) {
        int e10;
        int e11;
        b.f12634e.a(i10, size());
        e10 = n.e(this);
        if (i10 == e10) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        int y9 = y(this.f12645e + i10);
        E e12 = (E) this.f12646f[y9];
        if (i10 < (size() >> 1)) {
            int i11 = this.f12645e;
            if (y9 >= i11) {
                Object[] objArr = this.f12646f;
                i.d(objArr, objArr, i11 + 1, i11, y9);
            } else {
                Object[] objArr2 = this.f12646f;
                i.d(objArr2, objArr2, 1, 0, y9);
                Object[] objArr3 = this.f12646f;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f12645e;
                i.d(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f12646f;
            int i13 = this.f12645e;
            objArr4[i13] = null;
            this.f12645e = w(i13);
        } else {
            int i14 = this.f12645e;
            e11 = n.e(this);
            int y10 = y(i14 + e11);
            Object[] objArr5 = this.f12646f;
            if (y9 <= y10) {
                i.d(objArr5, objArr5, y9, y9 + 1, y10 + 1);
            } else {
                i.d(objArr5, objArr5, y9, y9 + 1, objArr5.length);
                Object[] objArr6 = this.f12646f;
                objArr6[objArr6.length - 1] = objArr6[0];
                i.d(objArr6, objArr6, 0, 1, y10 + 1);
            }
            this.f12646f[y10] = null;
        }
        this.f12647g = size() - 1;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        int y9;
        kotlin.jvm.internal.k.e(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty()) {
            if (!(this.f12646f.length == 0)) {
                int y10 = y(this.f12645e + size());
                int i10 = this.f12645e;
                if (i10 < y10) {
                    y9 = i10;
                    while (i10 < y10) {
                        Object obj = this.f12646f[i10];
                        if (!elements.contains(obj)) {
                            this.f12646f[y9] = obj;
                            y9++;
                        } else {
                            z9 = true;
                        }
                        i10++;
                    }
                    i.g(this.f12646f, null, y9, y10);
                } else {
                    int length = this.f12646f.length;
                    int i11 = i10;
                    boolean z10 = false;
                    while (i10 < length) {
                        Object[] objArr = this.f12646f;
                        Object obj2 = objArr[i10];
                        objArr[i10] = null;
                        if (!elements.contains(obj2)) {
                            this.f12646f[i11] = obj2;
                            i11++;
                        } else {
                            z10 = true;
                        }
                        i10++;
                    }
                    y9 = y(i11);
                    for (int i12 = 0; i12 < y10; i12++) {
                        Object[] objArr2 = this.f12646f;
                        Object obj3 = objArr2[i12];
                        objArr2[i12] = null;
                        if (!elements.contains(obj3)) {
                            this.f12646f[y9] = obj3;
                            y9 = w(y9);
                        } else {
                            z10 = true;
                        }
                    }
                    z9 = z10;
                }
                if (z9) {
                    this.f12647g = x(y9 - this.f12645e);
                }
            }
        }
        return z9;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f12646f;
        int i10 = this.f12645e;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.f12645e = w(i10);
        this.f12647g = size() - 1;
        return e10;
    }

    public final E removeLast() {
        int e10;
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int i10 = this.f12645e;
        e10 = n.e(this);
        int y9 = y(i10 + e10);
        Object[] objArr = this.f12646f;
        E e11 = (E) objArr[y9];
        objArr[y9] = null;
        this.f12647g = size() - 1;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        int y9;
        kotlin.jvm.internal.k.e(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty()) {
            if (!(this.f12646f.length == 0)) {
                int y10 = y(this.f12645e + size());
                int i10 = this.f12645e;
                if (i10 < y10) {
                    y9 = i10;
                    while (i10 < y10) {
                        Object obj = this.f12646f[i10];
                        if (elements.contains(obj)) {
                            this.f12646f[y9] = obj;
                            y9++;
                        } else {
                            z9 = true;
                        }
                        i10++;
                    }
                    i.g(this.f12646f, null, y9, y10);
                } else {
                    int length = this.f12646f.length;
                    int i11 = i10;
                    boolean z10 = false;
                    while (i10 < length) {
                        Object[] objArr = this.f12646f;
                        Object obj2 = objArr[i10];
                        objArr[i10] = null;
                        if (elements.contains(obj2)) {
                            this.f12646f[i11] = obj2;
                            i11++;
                        } else {
                            z10 = true;
                        }
                        i10++;
                    }
                    y9 = y(i11);
                    for (int i12 = 0; i12 < y10; i12++) {
                        Object[] objArr2 = this.f12646f;
                        Object obj3 = objArr2[i12];
                        objArr2[i12] = null;
                        if (elements.contains(obj3)) {
                            this.f12646f[y9] = obj3;
                            y9 = w(y9);
                        } else {
                            z10 = true;
                        }
                    }
                    z9 = z10;
                }
                if (z9) {
                    this.f12647g = x(y9 - this.f12645e);
                }
            }
        }
        return z9;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        b.f12634e.a(i10, size());
        int y9 = y(this.f12645e + i10);
        Object[] objArr = this.f12646f;
        E e11 = (E) objArr[y9];
        objArr[y9] = e10;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.k.e(array, "array");
        if (array.length < size()) {
            array = (T[]) g.a(array, size());
        }
        int y9 = y(this.f12645e + size());
        int i10 = this.f12645e;
        if (i10 < y9) {
            i.e(this.f12646f, array, 0, i10, y9, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f12646f;
            i.d(objArr, array, 0, this.f12645e, objArr.length);
            Object[] objArr2 = this.f12646f;
            i.d(objArr2, array, objArr2.length - this.f12645e, 0, y9);
        }
        if (array.length > size()) {
            array[size()] = null;
        }
        return array;
    }

    public final E z() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }
}
