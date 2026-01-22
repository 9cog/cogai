package l0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f11481i = new int[0];

    /* renamed from: j  reason: collision with root package name */
    private static final Object[] f11482j = new Object[0];

    /* renamed from: k  reason: collision with root package name */
    private static Object[] f11483k;

    /* renamed from: l  reason: collision with root package name */
    private static int f11484l;

    /* renamed from: m  reason: collision with root package name */
    private static Object[] f11485m;

    /* renamed from: n  reason: collision with root package name */
    private static int f11486n;

    /* renamed from: e  reason: collision with root package name */
    private int[] f11487e;

    /* renamed from: f  reason: collision with root package name */
    Object[] f11488f;

    /* renamed from: g  reason: collision with root package name */
    int f11489g;

    /* renamed from: h  reason: collision with root package name */
    private f<E, E> f11490h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends f<E, E> {
        a() {
        }

        @Override // l0.f
        protected void a() {
            b.this.clear();
        }

        @Override // l0.f
        protected Object b(int i10, int i11) {
            return b.this.f11488f[i10];
        }

        @Override // l0.f
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // l0.f
        protected int d() {
            return b.this.f11489g;
        }

        @Override // l0.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // l0.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // l0.f
        protected void g(E e10, E e11) {
            b.this.add(e10);
        }

        @Override // l0.f
        protected void h(int i10) {
            b.this.w(i10);
        }

        @Override // l0.f
        protected E i(int i10, E e10) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    public b(int i10) {
        if (i10 == 0) {
            this.f11487e = f11481i;
            this.f11488f = f11482j;
        } else {
            g(i10);
        }
        this.f11489g = 0;
    }

    private void g(int i10) {
        if (i10 == 8) {
            synchronized (b.class) {
                Object[] objArr = f11485m;
                if (objArr != null) {
                    this.f11488f = objArr;
                    f11485m = (Object[]) objArr[0];
                    this.f11487e = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f11486n--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f11483k;
                if (objArr2 != null) {
                    this.f11488f = objArr2;
                    f11483k = (Object[]) objArr2[0];
                    this.f11487e = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f11484l--;
                    return;
                }
            }
        }
        this.f11487e = new int[i10];
        this.f11488f = new Object[i10];
    }

    private static void o(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f11486n < 10) {
                    objArr[0] = f11485m;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f11485m = objArr;
                    f11486n++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (f11484l < 10) {
                    objArr[0] = f11483k;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f11483k = objArr;
                    f11484l++;
                }
            }
        }
    }

    private f<E, E> s() {
        if (this.f11490h == null) {
            this.f11490h = new a();
        }
        return this.f11490h;
    }

    private int u(Object obj, int i10) {
        int i11 = this.f11489g;
        if (i11 == 0) {
            return -1;
        }
        int a10 = c.a(this.f11487e, i11, i10);
        if (a10 >= 0 && !obj.equals(this.f11488f[a10])) {
            int i12 = a10 + 1;
            while (i12 < i11 && this.f11487e[i12] == i10) {
                if (obj.equals(this.f11488f[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = a10 - 1; i13 >= 0 && this.f11487e[i13] == i10; i13--) {
                if (obj.equals(this.f11488f[i13])) {
                    return i13;
                }
            }
            return ~i12;
        }
        return a10;
    }

    private int v() {
        int i10 = this.f11489g;
        if (i10 == 0) {
            return -1;
        }
        int a10 = c.a(this.f11487e, i10, 0);
        if (a10 >= 0 && this.f11488f[a10] != null) {
            int i11 = a10 + 1;
            while (i11 < i10 && this.f11487e[i11] == 0) {
                if (this.f11488f[i11] == null) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = a10 - 1; i12 >= 0 && this.f11487e[i12] == 0; i12--) {
                if (this.f11488f[i12] == null) {
                    return i12;
                }
            }
            return ~i11;
        }
        return a10;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e10) {
        int i10;
        int u9;
        if (e10 == null) {
            u9 = v();
            i10 = 0;
        } else {
            int hashCode = e10.hashCode();
            i10 = hashCode;
            u9 = u(e10, hashCode);
        }
        if (u9 >= 0) {
            return false;
        }
        int i11 = ~u9;
        int i12 = this.f11489g;
        int[] iArr = this.f11487e;
        if (i12 >= iArr.length) {
            int i13 = 4;
            if (i12 >= 8) {
                i13 = (i12 >> 1) + i12;
            } else if (i12 >= 4) {
                i13 = 8;
            }
            Object[] objArr = this.f11488f;
            g(i13);
            int[] iArr2 = this.f11487e;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f11488f, 0, objArr.length);
            }
            o(iArr, objArr, this.f11489g);
        }
        int i14 = this.f11489g;
        if (i11 < i14) {
            int[] iArr3 = this.f11487e;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr2 = this.f11488f;
            System.arraycopy(objArr2, i11, objArr2, i15, this.f11489g - i11);
        }
        this.f11487e[i11] = i10;
        this.f11488f[i11] = e10;
        this.f11489g++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        m(this.f11489g + collection.size());
        boolean z9 = false;
        for (E e10 : collection) {
            z9 |= add(e10);
        }
        return z9;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i10 = this.f11489g;
        if (i10 != 0) {
            o(this.f11487e, this.f11488f, i10);
            this.f11487e = f11481i;
            this.f11488f = f11482j;
            this.f11489g = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f11489g; i10++) {
                try {
                    if (!set.contains(x(i10))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f11487e;
        int i10 = this.f11489g;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    public int indexOf(Object obj) {
        return obj == null ? v() : u(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f11489g <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return s().m().iterator();
    }

    public void m(int i10) {
        int[] iArr = this.f11487e;
        if (iArr.length < i10) {
            Object[] objArr = this.f11488f;
            g(i10);
            int i11 = this.f11489g;
            if (i11 > 0) {
                System.arraycopy(iArr, 0, this.f11487e, 0, i11);
                System.arraycopy(objArr, 0, this.f11488f, 0, this.f11489g);
            }
            o(iArr, objArr, this.f11489g);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            w(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            z9 |= remove(it.next());
        }
        return z9;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z9 = false;
        for (int i10 = this.f11489g - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f11488f[i10])) {
                w(i10);
                z9 = true;
            }
        }
        return z9;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f11489g;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i10 = this.f11489g;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f11488f, 0, objArr, 0, i10);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f11489g) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f11489g));
        }
        System.arraycopy(this.f11488f, 0, tArr, 0, this.f11489g);
        int length = tArr.length;
        int i10 = this.f11489g;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11489g * 14);
        sb.append('{');
        for (int i10 = 0; i10 < this.f11489g; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            E x9 = x(i10);
            if (x9 != this) {
                sb.append(x9);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public E w(int i10) {
        Object[] objArr = this.f11488f;
        E e10 = (E) objArr[i10];
        int i11 = this.f11489g;
        if (i11 <= 1) {
            o(this.f11487e, objArr, i11);
            this.f11487e = f11481i;
            this.f11488f = f11482j;
            this.f11489g = 0;
        } else {
            int[] iArr = this.f11487e;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                int i12 = i11 - 1;
                this.f11489g = i12;
                if (i10 < i12) {
                    int i13 = i10 + 1;
                    System.arraycopy(iArr, i13, iArr, i10, i12 - i10);
                    Object[] objArr2 = this.f11488f;
                    System.arraycopy(objArr2, i13, objArr2, i10, this.f11489g - i10);
                }
                this.f11488f[this.f11489g] = null;
            } else {
                g(i11 > 8 ? i11 + (i11 >> 1) : 8);
                this.f11489g--;
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.f11487e, 0, i10);
                    System.arraycopy(objArr, 0, this.f11488f, 0, i10);
                }
                int i14 = this.f11489g;
                if (i10 < i14) {
                    int i15 = i10 + 1;
                    System.arraycopy(iArr, i15, this.f11487e, i10, i14 - i10);
                    System.arraycopy(objArr, i15, this.f11488f, i10, this.f11489g - i10);
                }
            }
        }
        return e10;
    }

    public E x(int i10) {
        return (E) this.f11488f[i10];
    }
}
