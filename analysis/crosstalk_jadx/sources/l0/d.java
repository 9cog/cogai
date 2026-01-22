package l0;
/* loaded from: classes.dex */
public class d<E> implements Cloneable {

    /* renamed from: i  reason: collision with root package name */
    private static final Object f11495i = new Object();

    /* renamed from: e  reason: collision with root package name */
    private boolean f11496e;

    /* renamed from: f  reason: collision with root package name */
    private long[] f11497f;

    /* renamed from: g  reason: collision with root package name */
    private Object[] f11498g;

    /* renamed from: h  reason: collision with root package name */
    private int f11499h;

    public d() {
        this(10);
    }

    public d(int i10) {
        this.f11496e = false;
        if (i10 == 0) {
            this.f11497f = c.f11493b;
            this.f11498g = c.f11494c;
            return;
        }
        int f10 = c.f(i10);
        this.f11497f = new long[f10];
        this.f11498g = new Object[f10];
    }

    private void f() {
        int i10 = this.f11499h;
        long[] jArr = this.f11497f;
        Object[] objArr = this.f11498g;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f11495i) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f11496e = false;
        this.f11499h = i11;
    }

    public void c(long j10, E e10) {
        int i10 = this.f11499h;
        if (i10 != 0 && j10 <= this.f11497f[i10 - 1]) {
            l(j10, e10);
            return;
        }
        if (this.f11496e && i10 >= this.f11497f.length) {
            f();
        }
        int i11 = this.f11499h;
        if (i11 >= this.f11497f.length) {
            int f10 = c.f(i11 + 1);
            long[] jArr = new long[f10];
            Object[] objArr = new Object[f10];
            long[] jArr2 = this.f11497f;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f11498g;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11497f = jArr;
            this.f11498g = objArr;
        }
        this.f11497f[i11] = j10;
        this.f11498g[i11] = e10;
        this.f11499h = i11 + 1;
    }

    public void d() {
        int i10 = this.f11499h;
        Object[] objArr = this.f11498g;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f11499h = 0;
        this.f11496e = false;
    }

    /* renamed from: e */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.f11497f = (long[]) this.f11497f.clone();
            dVar.f11498g = (Object[]) this.f11498g.clone();
            return dVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public E h(long j10) {
        return i(j10, null);
    }

    public E i(long j10, E e10) {
        E e11;
        int b10 = c.b(this.f11497f, this.f11499h, j10);
        return (b10 < 0 || (e11 = (E) this.f11498g[b10]) == f11495i) ? e10 : e11;
    }

    public int j(long j10) {
        if (this.f11496e) {
            f();
        }
        return c.b(this.f11497f, this.f11499h, j10);
    }

    public long k(int i10) {
        if (this.f11496e) {
            f();
        }
        return this.f11497f[i10];
    }

    public void l(long j10, E e10) {
        int b10 = c.b(this.f11497f, this.f11499h, j10);
        if (b10 >= 0) {
            this.f11498g[b10] = e10;
            return;
        }
        int i10 = ~b10;
        int i11 = this.f11499h;
        if (i10 < i11) {
            Object[] objArr = this.f11498g;
            if (objArr[i10] == f11495i) {
                this.f11497f[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f11496e && i11 >= this.f11497f.length) {
            f();
            i10 = ~c.b(this.f11497f, this.f11499h, j10);
        }
        int i12 = this.f11499h;
        if (i12 >= this.f11497f.length) {
            int f10 = c.f(i12 + 1);
            long[] jArr = new long[f10];
            Object[] objArr2 = new Object[f10];
            long[] jArr2 = this.f11497f;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f11498g;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11497f = jArr;
            this.f11498g = objArr2;
        }
        int i13 = this.f11499h;
        if (i13 - i10 != 0) {
            long[] jArr3 = this.f11497f;
            int i14 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i14, i13 - i10);
            Object[] objArr4 = this.f11498g;
            System.arraycopy(objArr4, i10, objArr4, i14, this.f11499h - i10);
        }
        this.f11497f[i10] = j10;
        this.f11498g[i10] = e10;
        this.f11499h++;
    }

    public void n(long j10) {
        int b10 = c.b(this.f11497f, this.f11499h, j10);
        if (b10 >= 0) {
            Object[] objArr = this.f11498g;
            Object obj = objArr[b10];
            Object obj2 = f11495i;
            if (obj != obj2) {
                objArr[b10] = obj2;
                this.f11496e = true;
            }
        }
    }

    public void p(int i10) {
        Object[] objArr = this.f11498g;
        Object obj = objArr[i10];
        Object obj2 = f11495i;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f11496e = true;
        }
    }

    public int q() {
        if (this.f11496e) {
            f();
        }
        return this.f11499h;
    }

    public E r(int i10) {
        if (this.f11496e) {
            f();
        }
        return (E) this.f11498g[i10];
    }

    public String toString() {
        if (q() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11499h * 28);
        sb.append('{');
        for (int i10 = 0; i10 < this.f11499h; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(k(i10));
            sb.append('=');
            E r9 = r(i10);
            if (r9 != this) {
                sb.append(r9);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
